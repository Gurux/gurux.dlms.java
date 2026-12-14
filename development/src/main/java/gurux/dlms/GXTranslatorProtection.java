// --------------------------------------------------------------------------
// Gurux Ltd
//
// Copyright (c) Gurux Ltd.
//
// This file is part of Gurux Device Framework.
//
// Commit: $Format:%H$
// Date:   $Format:%cI$
//
// This software is available under either of the following licenses:
//
// 1. GNU General Public License, version 2 only (GPL-2.0-only).
//    See the LICENSE file included with this distribution.
//
// 2. A commercial license granted by Gurux Ltd under a separate written
//    agreement. Use under this option requires a valid commercial license
//    and is governed by the terms of that agreement.
//
// If you have not obtained a commercial license from Gurux Ltd,
// use of this software is governed by GPL-2.0-only.
//
// Commercial licensing: https://www.gurux.fi/
//
// SPDX-License-Identifier: GPL-2.0-only OR LicenseRef-Gurux-Commercial
// --------------------------------------------------------------------------
package gurux.dlms;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import gurux.dlms.enums.Command;
import gurux.dlms.internal.GXCommon;
import gurux.dlms.objects.enums.CertificateType;

/** Native authenticated handling of offline general protection envelopes. */
final class GXTranslatorProtection {
    /** XML tag for a signed content octet string. */
    static final int CONTENT = 0xFF86;
    /** XML tag for a raw ECDSA signature. */
    static final int SIGNATURE = 0xFF87;
    /** Utility class. */
    private GXTranslatorProtection() { }

    /** Parsed fields and the exact encoded header authenticated by the protocol. */
    private static final class Envelope {
        /** Encoded command. */
        int command;
        /** Five header values in protocol order. */
        byte[][] fields = new byte[5][];
        /** Header including A-XDR field lengths. */
        byte[] header;
        /** Protected content. */
        byte[] content;
        /** Raw ECDSA signature. */
        byte[] signature;
        /** Encoded key-agreement data. */
        byte[] keyData = new byte[0];
        /** Zero for configured symmetric keys, one/two for agreement schemes. */
        int scheme;
    }

    /** Reads one bounded octet string.
     * @param data Source buffer.
     * @return Field bytes.
     */
    private static byte[] read(final GXByteBuffer data) {
        int count = GXCommon.getObjectCount(data);
        if (count < 0 || count > data.available()) { throw new IllegalArgumentException("Truncated protection field."); }
        byte[] value = new byte[count];data.get(value);return value;
    }

    /** Concatenates owned input byte arrays.
     * @param values Arrays to concatenate.
     * @return New combined array.
     */
    private static byte[] join(final byte[]... values) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        for (byte[] value : values) {if (value != null) {output.write(value,0,value.length);}}
        return output.toByteArray();
    }

    /** Parses a complete general protection envelope.
     * @param packet Encoded packet.
     * @return Validated fields.
     */
    private static Envelope parse(final byte[] packet) {
        GXByteBuffer data = new GXByteBuffer(packet);Envelope e = new Envelope();e.command = data.getUInt8();
        for (int index=0;index<e.fields.length;++index) {e.fields[index]=read(data);}
        if (e.fields[0].length>8 || e.fields[1].length!=8 || e.fields[2].length!=8 || (e.fields[3].length!=0 && e.fields[3].length!=12)) {throw new IllegalArgumentException("Invalid protection header.");}
        e.header=Arrays.copyOfRange(packet,1,data.position());
        if (e.command==Command.GENERAL_CIPHERING) {
            int present=data.getUInt8();if (present>1) {throw new IllegalArgumentException("Invalid key-info presence.");}
            if (present==1) {
                if (data.getUInt8()!=2 || GXCommon.getObjectCount(data)!=1) {throw new IllegalArgumentException("Unsupported key-info choice.");}
                e.scheme=data.getUInt8();if (e.scheme!=1 && e.scheme!=2) {throw new IllegalArgumentException("Unsupported key agreement scheme.");}e.keyData=read(data);
            }
        }
        e.content=read(data);if (e.content.length==0) {throw new IllegalArgumentException("Empty protected content.");}
        if (e.command==Command.GENERAL_SIGNING) {e.signature=read(data);if (e.signature.length!=64 && e.signature.length!=96) {throw new IllegalArgumentException("Invalid signature length.");}}
        if (data.available()!=0) {throw new IllegalArgumentException("Extra protection data.");}return e;
    }

    /** Resolves a configured asymmetric key or invokes the key callback.
     * @param translator Translator settings.
     * @param agreement Whether a key agreement key is requested.
     * @param privateKey Whether to return a private key.
     * @param title Key owner system title.
     * @return Resolved key, or null.
     */
    private static Object key(final GXDLMSTranslator translator, final boolean agreement, final boolean privateKey, final byte[] title) {
        KeyPair pair=agreement?translator.getKeyAgreementKeyPair():translator.getSigningKeyPair();
        Object result=pair==null?null:privateKey?pair.getPrivate():pair.getPublic();
        if (result==null && translator.getKeys()!=null) {for (java.util.Map.Entry<gurux.dlms.asn.GXPkcs8,gurux.dlms.asn.GXx509Certificate> entry:translator.getKeys()) {if (entry==null || entry.getValue()==null) {continue;}gurux.dlms.asn.GXx509Certificate certificate=entry.getValue();if (!certificate.getKeyUsage().contains(agreement?gurux.dlms.asn.enums.KeyUsage.KEY_AGREEMENT:gurux.dlms.asn.enums.KeyUsage.DIGITAL_SIGNATURE)) {continue;}if (!Arrays.equals(gurux.dlms.asn.GXAsn1Converter.systemTitleFromSubject(certificate.getSubject()),title)) {continue;}result=privateKey?(entry.getKey()==null?null:entry.getKey().getPrivateKey()):certificate.getPublicKey();if (result!=null) {break;}}}
if (result==null && translator.getCryptoNotifier()!=null) {
            GXCryptoKeyParameter args=new GXCryptoKeyParameter();args.setCertificateType(agreement?CertificateType.KEY_AGREEMENT:CertificateType.DIGITAL_SIGNATURE);args.setEncrypt(privateKey);args.setSystemTitle(title);translator.getCryptoNotifier().onKey(translator,args);result=privateKey?args.getPrivateKey():args.getPublicKey();
        }
        return result;
    }

    /** Verifies protocol raw r||s ECDSA signatures.
     * @param key Verification key.
     * @param signature Raw fixed-width signature.
     * @param message Signed protocol preimage.
     * @throws GeneralSecurityException If verification fails.
     */
    private static void verify(final PublicKey key, final byte[] signature, final byte[] message) throws GeneralSecurityException {
        if (!(key instanceof ECPublicKey)) {throw new GeneralSecurityException("Missing signing public key.");}
        int width=(((ECPublicKey)key).getParams().getCurve().getField().getFieldSize()+7)/8;
        if (signature.length!=width*2 || (width!=32 && width!=48)) {throw new GeneralSecurityException("Signature curve mismatch.");}
        byte[] r=new BigInteger(1,Arrays.copyOfRange(signature,0,width)).toByteArray();byte[] s=new BigInteger(1,Arrays.copyOfRange(signature,width,signature.length)).toByteArray();
        byte[] der=join(new byte[]{0x30,(byte)(r.length+s.length+4),2,(byte)r.length},r,new byte[]{2,(byte)s.length},s);
        Signature verifier=Signature.getInstance(width==32?"SHA256withECDSA":"SHA384withECDSA");verifier.initVerify(key);verifier.update(message);if (!verifier.verify(der)) {throw new GeneralSecurityException("Invalid protection signature.");}
    }

    /** Decrypts a symmetric content field, authenticating the supplied header.
     * @param body Security control, counter and ciphertext.
     * @param header Encoded general header, or empty.
     * @param title Originator system title.
     * @param blockKey AES key.
     * @param authKey Authentication key.
     * @param suite Expected suite number.
     * @return Authenticated plaintext.
     * @throws GeneralSecurityException On invalid keys or authentication failure.
     */
    private static byte[] symmetric(final byte[] body,final byte[] header,final byte[] title,final byte[] blockKey,final byte[] authKey,final int suite,final GXDLMSTranslator translator) throws GeneralSecurityException {
byte[] effectiveBlock=blockKey,effectiveAuth=authKey;if (translator.getCryptoNotifier()!=null) {for (int index=0;index<2;++index) {if ((index==0?effectiveBlock:effectiveAuth)!=null) {continue;}GXCryptoKeyParameter args=new GXCryptoKeyParameter();args.setSecuritySuite(translator.getSecuritySuite());args.setSystemTitle(title);args.setKeyType(index==0?gurux.dlms.enums.CryptoKeyType.BLOCK_CIPHER:gurux.dlms.enums.CryptoKeyType.AUTHENTICATION);translator.getCryptoNotifier().onKey(translator,args);if (index==0) {effectiveBlock=args.getBlockCipherKey();}else {effectiveAuth=args.getAuthenticationKey();}}}if (effectiveBlock==null || effectiveAuth==null || effectiveBlock.length!=(suite==2?32:16) || effectiveAuth.length!=(suite==2?32:16)) {throw new GeneralSecurityException("Invalid symmetric key length.");}
        if (body.length<5 || title==null || title.length!=8 || (body[0]&15)!=suite || (body[0]&0xC0)!=0) {throw new GeneralSecurityException("Invalid protected content.");}
        byte[] nonce=join(title,Arrays.copyOfRange(body,1,5));byte[] content=Arrays.copyOfRange(body,5,body.length);byte[] aad=join(new byte[]{body[0]},effectiveAuth,header);Cipher cipher;
        if ((body[0]&0x30)==0x20) {cipher=Cipher.getInstance("AES/CTR/NoPadding");cipher.init(Cipher.DECRYPT_MODE,new SecretKeySpec(effectiveBlock,"AES"),new IvParameterSpec(join(nonce,new byte[]{0,0,0,2})));return cipher.doFinal(content);}
        cipher=Cipher.getInstance("AES/GCM/NoPadding");cipher.init(Cipher.DECRYPT_MODE,new SecretKeySpec(effectiveBlock,"AES"),new GCMParameterSpec(96,nonce));
        if ((body[0]&0x30)==0x10) {if (content.length<12) {throw new GeneralSecurityException("Missing authentication tag.");}byte[] plain=Arrays.copyOf(content,content.length-12);cipher.updateAAD(join(aad,plain));cipher.doFinal(Arrays.copyOfRange(content,content.length-12,content.length));return plain;}
        if ((body[0]&0x30)!=0x30) {throw new GeneralSecurityException("Missing content protection.");}cipher.updateAAD(aad);return cipher.doFinal(content);
    }

    /** Authenticates a complete protected packet using only native Java crypto.
     * @param translator Settings and key callbacks.
     * @param packet Encoded packet.
     * @return Verified plaintext.
     * @throws GeneralSecurityException If protection verification fails.
     */
    static byte[] decrypt(final GXDLMSTranslator translator,final byte[] packet) throws GeneralSecurityException {
        if (packet==null || packet.length==0) {throw new GeneralSecurityException("Empty protected PDU.");}
int suite=translator.getSecuritySuite().getValue();int command=packet[0]&255;
if (translator.getCryptoNotifier()!=null) {GXCryptoKeyParameter args=new GXCryptoKeyParameter();args.setEncrypted(packet.clone());args.setEncrypt(false);args.setSecuritySuite(translator.getSecuritySuite());args.setCommand(command);translator.getCryptoNotifier().onCrypto(translator,args);if (args.getPlainText()!=null) {return args.getPlainText().clone();}}
        if (command!=Command.GENERAL_CIPHERING && command!=Command.GENERAL_SIGNING) {
            GXByteBuffer data=new GXByteBuffer(packet);data.getUInt8();byte[] title=translator.getServerSystemTitle();if (title==null) {title=translator.getSystemTitle();}
            if (command==Command.GENERAL_GLO_CIPHERING || command==Command.GENERAL_DED_CIPHERING) {title=read(data);}
            byte[] content=read(data);if (data.available()!=0) {throw new GeneralSecurityException("Extra ciphered bytes.");}
            byte[] blockKey=command==Command.GENERAL_DED_CIPHERING && translator.getDedicatedKey()!=null?translator.getDedicatedKey():translator.getBlockCipherKey();return symmetric(content,new byte[0],title,blockKey,translator.getAuthenticationKey(),suite,translator);
        }
        Envelope e=parse(packet);
        if ((translator.getServerSystemTitle()!=null && !Arrays.equals(translator.getServerSystemTitle(),e.fields[1])) || (translator.getSystemTitle()!=null && !Arrays.equals(translator.getSystemTitle(),e.fields[2]))) {throw new GeneralSecurityException("Protection system titles mismatch.");}
        if (command==Command.GENERAL_SIGNING) {
            verify((PublicKey)key(translator,false,false,e.fields[1]),e.signature,join(e.header,e.content));
            if (e.signature.length!=(suite==2?96:64)) {throw new GeneralSecurityException("Signing suite mismatch.");}
            if (!GXCommon.isCiphered((short)(e.content[0]&255))) {return e.content;}
            GXByteBuffer content=new GXByteBuffer(e.content);content.getUInt8();return symmetric(read(content),new byte[0],e.fields[1],translator.getBlockCipherKey(),translator.getAuthenticationKey(),suite,translator);
        }
        byte[] blockKey=translator.getBlockCipherKey();
        if (e.scheme!=0) {
            PrivateKey privateKey=(PrivateKey)key(translator,true,true,e.fields[2]);if (!(privateKey instanceof ECPrivateKey)) {throw new GeneralSecurityException("Missing agreement private key.");}
            PublicKey publicKey;int width=suite==2?48:32;
            if (e.scheme==1) {
                if (e.keyData.length!=width*4) {throw new GeneralSecurityException("Invalid ephemeral key data.");}
                verify((PublicKey)key(translator,false,false,e.fields[1]),Arrays.copyOfRange(e.keyData,width*2,e.keyData.length),join(new byte[]{1},Arrays.copyOf(e.keyData,width*2)));
                ECPoint point=new ECPoint(new BigInteger(1,Arrays.copyOf(e.keyData,width)),new BigInteger(1,Arrays.copyOfRange(e.keyData,width,width*2)));publicKey=KeyFactory.getInstance("EC").generatePublic(new ECPublicKeySpec(point,((ECPrivateKey)privateKey).getParams()));
            } else {if (e.keyData.length!=0) {throw new GeneralSecurityException("Unexpected static key data.");}publicKey=(PublicKey)key(translator,true,false,e.fields[1]);}
            KeyAgreement agreement=KeyAgreement.getInstance("ECDH");agreement.init(privateKey);agreement.doPhase(publicKey,true);byte[] secret=agreement.generateSecret();
            byte[] transaction=e.scheme==2?join(new byte[]{(byte)e.fields[0].length},e.fields[0]):new byte[0];byte[] context=join(new byte[]{0,0,0,1},secret,new byte[]{0x60,(byte)0x85,0x74,5,8,3,(byte)(suite==2?1:0)},e.fields[1],transaction,e.fields[2]);
            blockKey=Arrays.copyOf(MessageDigest.getInstance(suite==2?"SHA-384":"SHA-256").digest(context),suite==2?32:16);
        }
        return symmetric(e.content,e.header,e.fields[1],blockKey,translator.getAuthenticationKey(),suite,translator);
    }

    /** Renders the envelope and verified plaintext while preserving ciphertext.
     * @param translator Translator settings.
     * @param packet Encoded envelope.
     * @param xml Destination XML writer.
     * @throws GeneralSecurityException If configured verification fails.
     */
    static void render(final GXDLMSTranslator translator,final byte[] packet,final GXDLMSTranslatorStructure xml) throws GeneralSecurityException {
        Envelope e=parse(packet);
        if (translator.isComments() && (translator.getSigningKeyPair()!=null || translator.getKeyAgreementKeyPair()!=null || translator.getCryptoNotifier()!=null)) {byte[] plain=decrypt(translator,packet);xml.appendComment("Decrypt data: "+GXDLMSTranslator.toHex(plain,true)+"\r\n"+translator.pduToXml(plain).replace("--","- -"));}
        xml.appendStartTag(e.command);int[] tags={TranslatorTags.TRANSACTION_ID,TranslatorTags.ORIGINATOR_SYSTEM_TITLE,TranslatorTags.RECIPIENT_SYSTEM_TITLE,TranslatorTags.DATE_TIME,TranslatorTags.OTHER_INFORMATION};for (int index=0;index<tags.length;++index) {xml.appendLine(tags[index],null,GXDLMSTranslator.toHex(e.fields[index],false));}
        if (e.command==Command.GENERAL_CIPHERING) {if (e.scheme!=0) {xml.appendStartTag(TranslatorTags.KEY_INFO);xml.appendStartTag(TranslatorTags.AGREED_KEY);xml.appendLine(TranslatorTags.KEY_PARAMETERS,null,xml.integerToHex(e.scheme,2));xml.appendLine(TranslatorTags.KEY_CIPHERED_DATA,null,GXDLMSTranslator.toHex(e.keyData,false));xml.appendEndTag(TranslatorTags.AGREED_KEY);xml.appendEndTag(TranslatorTags.KEY_INFO);}xml.appendLine(TranslatorTags.CIPHERED_CONTENT,null,GXDLMSTranslator.toHex(e.content,false));}
        else {xml.appendLine(CONTENT,null,GXDLMSTranslator.toHex(e.content,false));xml.appendLine(SIGNATURE,null,GXDLMSTranslator.toHex(e.signature,false));}xml.appendEndTag(e.command);
    }
}
