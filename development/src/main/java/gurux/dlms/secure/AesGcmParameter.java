//
// --------------------------------------------------------------------------
//  Gurux Ltd
// 
//
//
// Filename:        $HeadURL$
//
// Version:         $Revision$,
//                  $Date$
//                  $Author$
//
// Copyright (c) Gurux Ltd
//
//---------------------------------------------------------------------------
//
//  DESCRIPTION
//
// This file is a part of Gurux Device Framework.
//
// Gurux Device Framework is Open Source software; you can redistribute it
// and/or modify it under the terms of the GNU General Public License 
// as published by the Free Software Foundation; version 2 of the License.
// Gurux Device Framework is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of 
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. 
// See the GNU General Public License for more details.
//
// More information of Gurux products: https://www.gurux.org
//
// This code is licensed under the GNU General Public License v2. 
// Full text may be retrieved at http://www.gnu.org/licenses/gpl-2.0.txt
//---------------------------------------------------------------------------

package gurux.dlms.secure;

import java.math.BigInteger;

import gurux.dlms.GXDLMSSettings;
import gurux.dlms.GXDLMSTranslatorStructure;
import gurux.dlms.enums.Security;
import gurux.dlms.internal.GXCommon;
import gurux.dlms.objects.enums.SecuritySuite;

/**
 * Collects the inputs and results of an AES-GCM operation
 */
public class AesGcmParameter {

    private int tag;

    /*
     * DLMS settings.
     */
    private GXDLMSSettings settings;

    private Security security;

    /**
     * Invocation counter.
     */
    private long invocationCounter;

    /**
     * System title.
     */
    private byte[] systemTitle;
    /**
     * Block cipher key.
     */
    private byte[] blockCipherKey;
    /**
     * Authentication key.
     */
    private byte[] authenticationKey;
    /**
     * Count type.
     */
    private int type;

    /**
     * Recipient system title.
     */
    private byte[] recipientSystemTitle;
    /**
     * Date time.
     */
    private byte[] dateTime;
    /**
     * Other information.
     */
    private byte[] otherInformation;

    /**
     * Key parameters.
     */
    private int keyParameters;

    /**
     * Key ciphered data.
     */
    private byte[] keyCipheredData;

    /**
     * Ciphered content.
     */
    private byte[] cipheredContent;

    /**
     * Signature.
     */
    private byte[] signature;

    /*
     * Used security suite.
     */
    private SecuritySuite securitySuite = SecuritySuite.SUITE_0;

    /*
     * Is data compressed.
     */
    private boolean compressed;
    /*
     * System title is not send on pre-established connections.
     */
    private boolean ignoreSystemTitle;

    /*
     * Is data send as a broadcast or unicast.
     */
    private boolean broadcast;

    /*
     * V.44 Compression is used.
     */
    private boolean compression;

    private GXDLMSTranslatorStructure xml;

    /**
     * Constructor.
     *
     * @param forTag
     *            Tag.
     * @param forSecurity
     *            Security level.
     * @param forSecuritySuite
     *            Security suite.
     * @param forInvocationCounter
     *            Invocation counter.
     * @param forSystemTitle
     *            System title.
     * @param forBlockCipherKey
     *            Block cipher key. A.k.a EK.
     * @param forAuthenticationKey
     *            Authentication key.
     * @param s DLMS session settings.
     */
    public AesGcmParameter(final GXDLMSSettings s, final int forTag, final Security forSecurity,
            final SecuritySuite forSecuritySuite, final long forInvocationCounter, final byte[] forSystemTitle,
            final byte[] forBlockCipherKey, final byte[] forAuthenticationKey) {
        settings = s;
        tag = forTag;
        security = forSecurity;
        securitySuite = forSecuritySuite;
        invocationCounter = forInvocationCounter;
        systemTitle = forSystemTitle;
        broadcast = s != null && s.isBroadcast();
        if (broadcast) {
            blockCipherKey = s.getCipher().getBroadcastBlockCipherKey();
            if (blockCipherKey == null || blockCipherKey.length == 0) {
                throw new IllegalArgumentException("Missing broadcast block cipher key.");
            }
        } else {
            blockCipherKey = forBlockCipherKey;
        }
        authenticationKey = forAuthenticationKey;
        type = CountType.PACKET;
    }

    /**
     * Constructor.
     * 
     * @param forTag
     *            Tag.
     * @param forSettings
     *            DLMS settings.
     * @param forSecurity
     *            Security level.
     * @param forSecuritySuite
     *            Security suite.
     * @param forInvocationCounter
     *            Invocation counter.
     * @param kdf
     *            KDF.
     * @param forAuthenticationKey
     *            Authentication key.
     * @param forOriginatorSystemTitle
     *            Originator system title.
     * @param forRecipientSystemTitle
     *            Recipient system title.
     * @param forDateTime
     *            Date and time.
     * @param forOtherInformation
     *            Other information.
     */
    public AesGcmParameter(final int forTag, GXDLMSSettings forSettings, final Security forSecurity,
            final SecuritySuite forSecuritySuite, final long forInvocationCounter, final byte[] kdf,
            final byte[] forAuthenticationKey, final byte[] forOriginatorSystemTitle,
            final byte[] forRecipientSystemTitle, final byte[] forDateTime, final byte[] forOtherInformation) {
        settings = forSettings;
        tag = forTag;
        security = forSecurity;
        invocationCounter = forInvocationCounter;
        securitySuite = forSecuritySuite;
        blockCipherKey = kdf;
        authenticationKey = forAuthenticationKey;
        systemTitle = forOriginatorSystemTitle;
        recipientSystemTitle = forRecipientSystemTitle;
        type = CountType.PACKET;
        dateTime = forDateTime;
        otherInformation = forOtherInformation;
    }

    /**
     * Constructor.
     * 
     * @param forSettings
     *            DLMS settings.
     * @param forsystemTitle
     *            System title.
     * @param forblockCipherKey
     *            Block cipher key.
     * @param forauthenticationKey
     *            Authentication key.
     */
    public AesGcmParameter(final GXDLMSSettings forSettings, final byte[] forsystemTitle,
            final byte[] forblockCipherKey, final byte[] forauthenticationKey) {
        systemTitle = forsystemTitle;
        blockCipherKey = forblockCipherKey;
        authenticationKey = forauthenticationKey;
        type = CountType.PACKET;
        settings = forSettings;
    }

    /**
     * Returns the tag.
     * @return Tag.
     */
    public final int getTag() {
        return tag;
    }

    /**
     * Used transaction ID.
     */
    BigInteger transactionId;

    /**
     * Returns the transaction ID.
     * @return Used transaction ID.
     */
    public final BigInteger getTransactionId() {
        return transactionId;
    }

    /**
     * Sets the transaction ID.
     * @param value
     *            Used transaction ID.
     */
    public final void setTransactionId(final BigInteger value) {
        transactionId = value;
    }

    /**
     * Returns the security.
     * @return Security.
     */
    public final Security getSecurity() {
        return security;
    }

    /**
     * Sets the security.
     * @param value New security.
     */
    public final void setSecurity(final Security value) {
        security = value;
    }

    /**
     * Returns the invocation counter.
     * @return Invocation counter.
     */
    public final long getInvocationCounter() {
        return invocationCounter;
    }

    /**
     * Sets the invocation counter.
     * @param value
     *            Invocation counter.
     */
    public final void setInvocationCounter(final long value) {
        invocationCounter = value;
    }

    /**
     * Returns the system title.
     * @return System title.
     */
    public final byte[] getSystemTitle() {
        return systemTitle;
    }

    /**
     * Sets the system title.
     * @param value New system title.
     */
    public final void setSystemTitle(final byte[] value) {
        systemTitle = value;
    }

    /**
     * Returns the block cipher key.
     * @return Block cipher key.
     */
    public final byte[] getBlockCipherKey() {
        return blockCipherKey;
    }

    /**
     * Sets the block cipher key.
     * @param value New block cipher key.
     */
    public final void setBlockCipherKey(final byte[] value) {
        blockCipherKey = value;
    }

    /**
     * Returns the authentication key.
     * @return Authentication key.
     */
    public final byte[] getAuthenticationKey() {
        return authenticationKey;
    }

    /**
     * Sets the authentication key.
     * @param value New authentication key.
     */
    public final void setAuthenticationKey(final byte[] value) {
        authenticationKey = value;
    }

    /**
     * Returns the type.
     * @return Type.
     */
    public final int getType() {
        return type;
    }

    /**
     * Sets the type.
     * @param value New type.
     */
    public final void setType(final int value) {
        type = value;
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Security: ");
        sb.append(getSecurity());
        sb.append(" InvocationCounter: ");
        sb.append(getInvocationCounter());
        sb.append(" SystemTitle: ");
        sb.append(GXCommon.toHex(systemTitle, true));
        sb.append(" AuthenticationKey: ");
        sb.append(GXCommon.toHex(authenticationKey, true));
        sb.append(" BlockCipherKey: ");
        sb.append(GXCommon.toHex(blockCipherKey, true));
        return sb.toString();
    }

    /**
     * Returns the date time.
     * @return Optional Date time.
     */
    public byte[] getDateTime() {
        return dateTime;
    }

    /**
     * Sets the date time.
     * @param value
     *            Date time.
     */
    public final void setDateTime(final byte[] value) {
        dateTime = value;
    }

    /**
     * Returns the other information.
     * @return Optional other information.
     */
    public byte[] getOtherInformation() {
        return otherInformation;
    }

    /**
     * Sets the other information.
     * @param value
     *            Other information.
     */
    public final void setOtherInformation(final byte[] value) {
        otherInformation = value;
    }

    /**
     * Returns the recipient system title.
     * @return Recipient system title.
     */
    public byte[] getRecipientSystemTitle() {
        return recipientSystemTitle;
    }

    /**
     * Sets the recipient system title.
     * @param value
     *            Recipient system title.
     */
    public final void setRecipientSystemTitle(final byte[] value) {
        recipientSystemTitle = value;
    }

    /**
     * Returns the security suite.
     * @return Used security suite.
     */
    public SecuritySuite getSecuritySuite() {
        return securitySuite;
    }

    /**
     * Sets the security suite.
     * @param value
     *            Used security suite.
     */
    public void setSecuritySuite(final SecuritySuite value) {
        securitySuite = value;
    }

    /**
     * Returns whether to omit the system title.
     * @return System title is not send on pre-established connections.
     */
    public boolean getIgnoreSystemTitle() {
        return ignoreSystemTitle;
    }

    /**
     * Specifies whether to omit the system title.
     * @param value
     *            System title is not send on pre-established connections.
     */
    public void setIgnoreSystemTitle(final boolean value) {
        ignoreSystemTitle = value;
    }

    /**
     * Returns the key parameters.
     * @return Key parameters.
     */
    public int getKeyParameters() {
        return keyParameters;
    }

    /**
     * Sets the key parameters.
     * @param value
     *            Key parameters.
     */
    public void setKeyParameters(final int value) {
        keyParameters = value;
    }

    /**
     * Returns the key ciphered data.
     * @return Key ciphered data.
     */
    public byte[] getKeyCipheredData() {
        return keyCipheredData;
    }

    /**
     * Sets the key ciphered data.
     * @param value
     *            Key ciphered data.
     */
    public void setKeyCipheredData(final byte[] value) {
        keyCipheredData = value;
    }

    /**
     * Returns the ciphered content.
     * @return Ciphered content.
     */
    public byte[] getCipheredContent() {
        return cipheredContent;
    }

    /**
     * Sets the ciphered content.
     * @param value
     *            Ciphered content.
     */
    public void setCipheredContent(final byte[] value) {
        cipheredContent = value;
    }

    /**
     * Sets the XML.
     * @param value New XML.
     */
    public final void setXml(final GXDLMSTranslatorStructure value) {
        xml = value;
    }

    /**
     * Returns the XML.
     * @return XML.
     */
    public final GXDLMSTranslatorStructure getXml() {
        return xml;
    }

    /**
     * Returns the settings.
     * @return DLMS settings.
     */
    public GXDLMSSettings getSettings() {
        return settings;
    }

    /**
     * Returns the signature.
     * @return Signature.
     */
    public byte[] getSignature() {
        return signature;
    }

    /**
     * Sets the signature.
     * @param value
     *            Signature.
     */
    public void setSignature(final byte[] value) {
        signature = value;
    }

    /**
     * Checks whether the compressed flag is set.
     * @return Is the data compressed.
     */
    public boolean isCompressed() {
        return compressed;
    }

    /**
     * Sets the compressed.
     * @param value
     *            Is the data compressed.
     */
    public void setCompressed(final boolean value) {
        compressed = value;
    }

    /**
     * Checks whether the broadcast flag is set.
     * @return Is data send as a broadcast or unicast.
     */
    public boolean isBroadcast() {
        return broadcast;
    }

    /**
     * Sets the broadcast.
     * @param value
     *            Is data send as a broadcast or unicast.
     */
    public void setBroadcast(final boolean value) {
        broadcast = value;
    }

    /**
     * Checks whether the compression flag is set.
     * @return V.44 Compression is used.
     */
    public boolean isCompression() {
        return compression;
    }

    /**
     * Sets the compression.
     * @param value
     *            V.44 Compression is used.
     */
    public void setCompression(final boolean value) {
        compression = value;
    }
}
