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

package gurux.dlms.asn.enums;

/**
 * Defines the pkcs object identifier constants.
 */
public enum PkcsObjectIdentifier implements GXOid {
    /**
     * pkcs-1 OBJECT IDENTIFIER ::= { iso(1) member-body(2) us(840)
     * rsadsi(113549) pkcs(1) 1 }
     */
    /**
     * Rsa encryption.
     */
    RsaEncryption("1.2.840.113549.1.1.1"),
    /**
     * Object identifier for md2 with RSA encryption (1.2.840.113549.1.1.2).
     */
    MD2WithRsaEncryption("1.2.840.113549.1.1.2"),
    /**
     * Object identifier for md4 with RSA encryption (1.2.840.113549.1.1.3).
     */
    MD4WithRsaEncryption("1.2.840.113549.1.1.3"),
    /**
     * Object identifier for md5 with RSA encryption (1.2.840.113549.1.1.4).
     */
    MD5WithRsaEncryption("1.2.840.113549.1.1.4"),
    /**
     * Object identifier for sha1 with RSA encryption (1.2.840.113549.1.1.5).
     */
    Sha1WithRsaEncryption("1.2.840.113549.1.1.5"),
    /**
     * Object identifier for srsa oaep encryption set (1.2.840.113549.1.1.6).
     */
    SrsaOaepEncryptionSet("1.2.840.113549.1.1.6"),
    /**
     * Object identifier for ID rsaes oaep (1.2.840.113549.1.1.7).
     */
    IdRsaesOaep("1.2.840.113549.1.1.7"),
    /**
     * Object identifier for ID mgf1 (1.2.840.113549.1.1.8).
     */
    IdMgf1("1.2.840.113549.1.1.8"),
    /**
     * Object identifier for ID p specified (1.2.840.113549.1.1.9).
     */
    IdPSpecified("1.2.840.113549.1.1.9"),
    /**
     * Object identifier for ID rsassa pss (1.2.840.113549.1.1.10).
     */
    IdRsassaPss("1.2.840.113549.1.1.10"),
    /**
     * Object identifier for sha256 with RSA encryption (1.2.840.113549.1.1.11).
     */
    Sha256WithRsaEncryption("1.2.840.113549.1.1.11"),
    /**
     * Object identifier for sha384 with RSA encryption (1.2.840.113549.1.1.12).
     */
    Sha384WithRsaEncryption("1.2.840.113549.1.1.12"),
    /**
     * Object identifier for sha512 with RSA encryption (1.2.840.113549.1.1.13).
     */
    Sha512WithRsaEncryption("1.2.840.113549.1.1.13"),
    /**
     * Object identifier for sha224 with RSA encryption (1.2.840.113549.1.1.14).
     */
    Sha224WithRsaEncryption("1.2.840.113549.1.1.14"),
    //
    // pkcs-3 OBJECT IDENTIFIER ::= {
    // iso(1) member-body(2) us(840) rsadsi(113549) pkcs(1) 3 }
    //

    /**
     * Object identifier for dh key agree1ment (1.2.840.113549.1.3.1).
     */
    DhKeyAgree1ment("1.2.840.113549.1.3.1"),
    //
    // pkcs-5 OBJECT IDENTIFIER ::= {
    // iso(1) member-body(2) us(840) rsadsi(113549) pkcs(1) 5 }
    //

    /**
     * Object identifier for pbe with md2 and des cbc (1.2.840.113549.1.5.1).
     */
    PbeWithMD2AndDesCbc("1.2.840.113549.1.5.1"),
    /**
     * Object identifier for pbe with md2 and rc2 cbc (1.2.840.113549.1.5.4).
     */
    PbeWithMD2AndRC2Cbc("1.2.840.113549.1.5.4"),
    /**
     * Object identifier for pbe with md5 and des cbc (1.2.840.113549.1.5.3).
     */
    PbeWithMD5AndDesCbc("1.2.840.113549.1.5.3"),
    /**
     * Object identifier for pbe with md5 and rc2 cbc (1.2.840.113549.1.5.6).
     */
    PbeWithMD5AndRC2Cbc("1.2.840.113549.1.5.6"),
    /**
     * Object identifier for pbe with sha1 and des cbc (1.2.840.113549.1.5.10).
     */
    PbeWithSha1AndDesCbc("1.2.840.113549.1.5.10"),
    /**
     * Object identifier for pbe with sha1 and rc2 cbc (1.2.840.113549.1.5.11).
     */
    PbeWithSha1AndRC2Cbc("1.2.840.113549.1.5.11"),
    /**
     * Object identifier for ID pbe s2 (1.2.840.113549.1.5.13).
     */
    IdPbeS2("1.2.840.113549.1.5.13"),
    /**
     * Object identifier for ID pbkdf2 (1.2.840.113549.1.5.12).
     */
    IdPbkdf2("1.2.840.113549.1.5.12"),

    //
    // encryptionAlgorithm OBJECT IDENTIFIER ::= {
    // iso(1) member-body(2) us(840) rsadsi(113549) 3 }
    //
    /**
     * Object identifier for des ede3 cbc (1.2.840.113549.3.7).
     */
    DesEde3Cbc("1.2.840.113549.3.7"),
    /** Object identifier for rc2 cbc (1.2.840.113549.3.2). */
    RC2Cbc("1.2.840.113549.3.2"),

    // md2 OBJECT IDENTIFIER ::=
    // {iso(1) member-body(2) US(840) rsadsi(113549) DigestAlgorithm(2) 2}
    //
    /**
     * Object identifier for md2 (1.2.840.113549.2.2).
     */
    MD2("1.2.840.113549.2.2"),

    //
    // md4 OBJECT IDENTIFIER ::=
    // {iso(1) member-body(2) US(840) rsadsi(113549) DigestAlgorithm(2) 4}
    //
    /**
     * Object identifier for md4 (1.2.840.113549.2.4).
     */
    MD4("1.2.840.113549.2.4"),

    //
    // md5 OBJECT IDENTIFIER ::=
    // {iso(1) member-body(2) US(840) rsadsi(113549) DigestAlgorithm(2) 5}
    //
    /**
     * Object identifier for md5 (1.2.840.113549.2.5).
     */
    MD5("1.2.840.113549.2.5"),

    /**
     * Object identifier for ID hmac with sha1 (1.2.840.113549.2.7).
     */
    IdHmacWithSha1("1.2.840.113549.2.7"),
    /**
     * Object identifier for ID hmac with sha224 (1.2.840.113549.2.8).
     */
    IdHmacWithSha224("1.2.840.113549.2.8"),
    /**
     * Object identifier for ID hmac with sha256 (1.2.840.113549.2.9).
     */
    IdHmacWithSha256("1.2.840.113549.2.9"),
    /**
     * Object identifier for ID hmac with sha384 (1.2.840.113549.2.10).
     */
    IdHmacWithSha384("1.2.840.113549.2.10"),
    /**
     * Object identifier for ID hmac with sha512 (1.2.840.113549.2.11).
     */
    IdHmacWithSha512("1.2.840.113549.2.11"),

    //
    // pkcs-7 OBJECT IDENTIFIER ::= {
    // iso(1) member-body(2) us(840) rsadsi(113549) pkcs(1) 7 }
    //

    /**
     * Object identifier for data (1.2.840.113549.1.7.1).
     */
    Data("1.2.840.113549.1.7.1"),
    /** Object identifier for signed data (1.2.840.113549.1.7.2). */
    SignedData("1.2.840.113549.1.7.2"),
    /**
     * Object identifier for enveloped data (1.2.840.113549.1.7.3).
     */
    EnvelopedData("1.2.840.113549.1.7.3"),
    /**
     * Object identifier for signed and enveloped data (1.2.840.113549.1.7.4).
     */
    SignedAndEnvelopedData("1.2.840.113549.1.7.4"),
    /**
     * Object identifier for digested data (1.2.840.113549.1.7.5).
     */
    DigestedData("1.2.840.113549.1.7.5"),
    /** Object identifier for encrypted data (1.2.840.113549.1.7.6). */
    EncryptedData("1.2.840.113549.1.7.6"),

    //
    // pkcs-9 OBJECT IDENTIFIER ::= {
    // iso(1) member-body(2) us(840) rsadsi(113549) pkcs(1) 9 }
    //

    /**
     * Object identifier for pkcs9 at email address (1.2.840.113549.1.9.1).
     */
    Pkcs9AtEmailAddress("1.2.840.113549.1.9.1"),
    /**
     * Object identifier for pkcs9 at unstructured name (1.2.840.113549.1.9.2).
     */
    Pkcs9AtUnstructuredName("1.2.840.113549.1.9.2"),
    /**
     * Object identifier for pkcs9 at content type (1.2.840.113549.1.9.3).
     */
    Pkcs9AtContentType("1.2.840.113549.1.9.3"),
    /**
     * Object identifier for pkcs9 at message digest (1.2.840.113549.1.9.4).
     */
    Pkcs9AtMessageDigest("1.2.840.113549.1.9.4"),
    /**
     * Object identifier for pkcs9 at signing time (1.2.840.113549.1.9.5).
     */
    Pkcs9AtSigningTime("1.2.840.113549.1.9.5"),
    /**
     * Object identifier for pkcs9 at counter signature (1.2.840.113549.1.9.6).
     */
    Pkcs9AtCounterSignature("1.2.840.113549.1.9.6"),
    /**
     * Object identifier for pkcs9 at challenge password (1.2.840.113549.1.9.7).
     */
    Pkcs9AtChallengePassword("1.2.840.113549.1.9.7"),
    /**
     * Object identifier for pkcs9 at unstructured address (1.2.840.113549.1.9.8).
     */
    Pkcs9AtUnstructuredAddress("1.2.840.113549.1.9.8"),
    /**
     * Object identifier for pkcs9 at extended certificate attributes (1.2.840.113549.1.9.9).
     */
    Pkcs9AtExtendedCertificateAttributes("1.2.840.113549.1.9.9"),
    /**
     * Object identifier for pkcs9 at signing description (1.2.840.113549.1.9.13).
     */
    Pkcs9AtSigningDescription("1.2.840.113549.1.9.13"),
    /**
     * Object identifier for pkcs9 at extension request (1.2.840.113549.1.9.14).
     */
    Pkcs9AtExtensionRequest("1.2.840.113549.1.9.14"),
    /**
     * Object identifier for pkcs9 at smime capabilities (1.2.840.113549.1.9.15).
     */
    Pkcs9AtSmimeCapabilities("1.2.840.113549.1.9.15"),
    /**
     * Object identifier for ID smime (1.2.840.113549.1.9.16).
     */
    IdSmime("1.2.840.113549.1.9.16"),

    /**
     * Object identifier for pkcs9 at friendly name (1.2.840.113549.1.9.20).
     */
    Pkcs9AtFriendlyName("1.2.840.113549.1.9.20"),
    /**
     * Object identifier for pkcs9 at local key ID (1.2.840.113549.1.9.21).
     */
    Pkcs9AtLocalKeyID("1.2.840.113549.1.9.21"),

    /**
     * Object identifier for X.509 cert type (1.2.840.113549.1.9.22.1).
     */
    X509CertType("1.2.840.113549.1.9.22.1"),

    /**
     * Object identifier for X.509 certificate (1.2.840.113549.1.9.22.1).
     */
    X509Certificate("1.2.840.113549.1.9.22.1"),
    /**
     * Object identifier for sdsi certificate (1.2.840.113549.1.9.22.2).
     */
    SdsiCertificate("1.2.840.113549.1.9.22.2"),

    /**
     * Object identifier for X.509 crl (1.2.840.113549.1.9.23.1).
     */
    X509Crl("1.2.840.113549.1.9.23.1"),

    /**
     * ID alg.
     */
    IdAlg(IdSmime + ".3"),

    /**
     * ID alg esdh.
     */
    IdAlgEsdh(IdAlg + "5"),
    /** ID alg cms3 des wrap. */
    IdAlgCms3DesWrap(IdAlg + ".6"),
    /**
     * ID alg cms rc2 wrap.
     */
    IdAlgCmsRC2Wrap(IdAlg + "7"),
    /** ID alg pwri kek. */
    IdAlgPwriKek(IdAlg + ".9"),
    /**
     * ID alg ssdh.
     */
    IdAlgSsdh(IdAlg + ".10"),

    /**
     * <pre> -- RSA-KEM Key Transport Algorithm id-rsa-kem OID ::= { iso(1)
     * member-body(2) us(840) rsadsi(113549) pkcs(1) pkcs-9(9) smime(16) alg(3)
     * 14 } </pre>
     */
    IdRsaKem(IdAlg + ".14"),

    //
    // SMIME capability sub oids.
    //
    /**
     * Prefer signed data.
     */
    PreferSignedData(Pkcs9AtSmimeCapabilities + ".1"),
    /**
     * Cannot decrypt any.
     */
    CannotDecryptAny(Pkcs9AtSmimeCapabilities + ".2"),
    /**
     * Smime capabilities versions.
     */
    SmimeCapabilitiesVersions(Pkcs9AtSmimeCapabilities + ".3"),

    //
    // other SMIME attributes
    //
    /**
     * ID aa receipt request.
     */
    IdAAReceiptRequest(IdSmime + ".2.1"),

    //
    // id-ct OBJECT IDENTIFIER ::= {iso(1) member-body(2) usa(840)
    // rsadsi(113549) pkcs(1) pkcs-9(9) smime(16) ct(1)}
    //
    /**
     * Object identifier for ID ct auth data (1.2.840.113549.1.9.16.1.2).
     */
    IdCTAuthData("1.2.840.113549.1.9.16.1.2"),
    /**
     * Object identifier for ID ct tst info (1.2.840.113549.1.9.16.1.4).
     */
    IdCTTstInfo("1.2.840.113549.1.9.16.1.4"),
    /**
     * Object identifier for ID ct compressed data (1.2.840.113549.1.9.16.1.9).
     */
    IdCTCompressedData("1.2.840.113549.1.9.16.1.9"),
    /**
     * Object identifier for ID ct auth enveloped data (1.2.840.113549.1.9.16.1.23).
     */
    IdCTAuthEnvelopedData("1.2.840.113549.1.9.16.1.23"),
    /**
     * Object identifier for ID ct timestamped data (1.2.840.113549.1.9.16.1.31).
     */
    IdCTTimestampedData("1.2.840.113549.1.9.16.1.31"),

    //
    // id-cti OBJECT IDENTIFIER ::= {iso(1) member-body(2) usa(840)
    // rsadsi(113549) pkcs(1) pkcs-9(9) smime(16) cti(6)}
    //
    /**
     * Object identifier for ID cti ets proof of origin (1.2.840.113549.1.9.16.6.1).
     */
    IdCtiEtsProofOfOrigin("1.2.840.113549.1.9.16.6.1"),
    /**
     * Object identifier for ID cti ets proof of receipt (1.2.840.113549.1.9.16.6.2).
     */
    IdCtiEtsProofOfReceipt("1.2.840.113549.1.9.16.6.2"),
    /**
     * Object identifier for ID cti ets proof of delivery (1.2.840.113549.1.9.16.6.3).
     */
    IdCtiEtsProofOfDelivery("1.2.840.113549.1.9.16.6.3"),
    /**
     * Object identifier for ID cti ets proof of sender (1.2.840.113549.1.9.16.6.4).
     */
    IdCtiEtsProofOfSender("1.2.840.113549.1.9.16.6.4"),
    /**
     * Object identifier for ID cti ets proof of approval (1.2.840.113549.1.9.16.6.5).
     */
    IdCtiEtsProofOfApproval("1.2.840.113549.1.9.16.6.5"),
    /**
     * Object identifier for ID cti ets proof of creation (1.2.840.113549.1.9.16.6.6).
     */
    IdCtiEtsProofOfCreation("1.2.840.113549.1.9.16.6.6"),

    //
    // id-aa OBJECT IDENTIFIER ::= {iso(1) member-body(2) usa(840)
    // rsadsi(113549) pkcs(1) pkcs-9(9) smime(16) attributes(2)}
    //
    /**
     * Object identifier for ID aa content hint (1.2.840.113549.1.9.16.2.4).
     */
    IdAAContentHint("1.2.840.113549.1.9.16.2.4"), // See RFC 2634
    /**
     * Object identifier for ID aa msg sig digest (1.2.840.113549.1.9.16.2.5).
     */
    IdAAMsgSigDigest("1.2.840.113549.1.9.16.2.5"),
    /**
     * Object identifier for ID aa content reference (1.2.840.113549.1.9.16.2.10).
     */
    IdAAContentReference("1.2.840.113549.1.9.16.2.10"),

    /**
     * id-aa-encrypKeyPref OBJECT IDENTIFIER ::= {id-aa 11}
     */
    IdAAEncrypKeyPref("1.2.840.113549.1.9.16.2.11"),
    /**
     * Object identifier for ID aa signing certificate (1.2.840.113549.1.9.16.2.12).
     */
    IdAASigningCertificate("1.2.840.113549.1.9.16.2.12"),
    /**
     * Object identifier for ID aa signing certificate v2 (1.2.840.113549.1.9.16.2.47).
     */
    IdAASigningCertificateV2("1.2.840.113549.1.9.16.2.47"),

    /**
     * Object identifier for ID aa content identifier (1.2.840.113549.1.9.16.2.7).
     */
    IdAAContentIdentifier("1.2.840.113549.1.9.16.2.7"), // See RFC 2634

    /**
     * RFC 3126
     */
    IdAASignatureTimeStampToken("1.2.840.113549.1.9.16.2.14"),

    /**
     * Object identifier for ID aa ets sig policy ID (1.2.840.113549.1.9.16.2.15).
     */
    IdAAEtsSigPolicyID("1.2.840.113549.1.9.16.2.15"),
    /**
     * Object identifier for ID aa ets commitment type (1.2.840.113549.1.9.16.2.16).
     */
    IdAAEtsCommitmentType("1.2.840.113549.1.9.16.2.16"),
    /**
     * Object identifier for ID aa ets signer location (1.2.840.113549.1.9.16.2.17).
     */
    IdAAEtsSignerLocation("1.2.840.113549.1.9.16.2.17"),
    /**
     * Object identifier for ID aa ets signer attr (1.2.840.113549.1.9.16.2.18).
     */
    IdAAEtsSignerAttr("1.2.840.113549.1.9.16.2.18"),
    /**
     * Object identifier for ID aa ets other sig cert (1.2.840.113549.1.9.16.2.19).
     */
    IdAAEtsOtherSigCert("1.2.840.113549.1.9.16.2.19"),
    /**
     * Object identifier for ID aa ets content timestamp (1.2.840.113549.1.9.16.2.20).
     */
    IdAAEtsContentTimestamp("1.2.840.113549.1.9.16.2.20"),
    /**
     * Object identifier for ID aa ets certificate refs (1.2.840.113549.1.9.16.2.21).
     */
    IdAAEtsCertificateRefs("1.2.840.113549.1.9.16.2.21"),
    /**
     * Object identifier for ID aa ets revocation refs (1.2.840.113549.1.9.16.2.22).
     */
    IdAAEtsRevocationRefs("1.2.840.113549.1.9.16.2.22"),
    /**
     * Object identifier for ID aa ets cert values (1.2.840.113549.1.9.16.2.23).
     */
    IdAAEtsCertValues("1.2.840.113549.1.9.16.2.23"),
    /**
     * Object identifier for ID aa ets revocation values (1.2.840.113549.1.9.16.2.24).
     */
    IdAAEtsRevocationValues("1.2.840.113549.1.9.16.2.24"),
    /**
     * Object identifier for ID aa ets esc time stamp (1.2.840.113549.1.9.16.2.25).
     */
    IdAAEtsEscTimeStamp("1.2.840.113549.1.9.16.2.25"),
    /**
     * Object identifier for ID aa ets cert crl timestamp (1.2.840.113549.1.9.16.2.26).
     */
    IdAAEtsCertCrlTimestamp("1.2.840.113549.1.9.16.2.26"),
    /**
     * Object identifier for ID aa ets archive timestamp (1.2.840.113549.1.9.16.2.27).
     */
    IdAAEtsArchiveTimestamp("1.2.840.113549.1.9.16.2.27"),
    //
    // id-spq OBJECT IDENTIFIER ::= {iso(1) member-body(2) usa(840)
    // rsadsi(113549) pkcs(1) pkcs-9(9) smime(16) id-spq(5)}
    //

    /**
     * Object identifier for ID spq ets uri (1.2.840.113549.1.9.16.5.1).
     */
    IdSpqEtsUri("1.2.840.113549.1.9.16.5.1"),
    /**
     * Object identifier for ID spq ets u notice (1.2.840.113549.1.9.16.5.2).
     */
    IdSpqEtsUNotice("1.2.840.113549.1.9.16.5.2"),

    //
    // pkcs-12 OBJECT IDENTIFIER ::= {
    // iso(1) member-body(2) us(840) rsadsi(113549) pkcs(1) 12 }
    //

    /**
     * Object identifier for key bag (1.2.840.113549.1.12.10.1.1).
     */
    KeyBag("1.2.840.113549.1.12.10.1.1"),
    /**
     * Object identifier for pkcs8 shrouded key bag (1.2.840.113549.1.12.10.1.2).
     */
    Pkcs8ShroudedKeyBag("1.2.840.113549.1.12.10.1.2"),
    /**
     * Object identifier for cert bag (1.2.840.113549.1.12.10.1.3).
     */
    CertBag("1.2.840.113549.1.12.10.1.3"),
    /** Object identifier for crl bag (1.2.840.113549.1.12.10.1.4). */
    CrlBag("1.2.840.113549.1.12.10.1.4"),
    /**
     * Object identifier for secret bag (1.2.840.113549.1.12.10.1.5).
     */
    SecretBag("1.2.840.113549.1.12.10.1.5"),
    /**
     * Object identifier for safe contents bag (1.2.840.113549.1.12.10.1.6).
     */
    SafeContentsBag("1.2.840.113549.1.12.10.1.6"),

    /**
     * Object identifier for pbe with SHA and128 bit rc4 (1.2.840.113549.1.12.1.1).
     */
    PbeWithShaAnd128BitRC4("1.2.840.113549.1.12.1.1"),
    /**
     * Object identifier for pbe with SHA and40 bit rc4 (1.2.840.113549.1.12.1.2).
     */
    PbeWithShaAnd40BitRC4("1.2.840.113549.1.12.1.2"),
    /**
     * Object identifier for pbe with SHA and3 key triple des cbc (1.2.840.113549.1.12.1.3).
     */
    PbeWithShaAnd3KeyTripleDesCbc("1.2.840.113549.1.12.1.3"),
    /**
     * Object identifier for pbe with SHA and2 key triple des cbc (1.2.840.113549.1.12.1.4).
     */
    PbeWithShaAnd2KeyTripleDesCbc("1.2.840.113549.1.12.1.4"),
    /**
     * Object identifier for pbe with SHA and128 bit rc2 cbc (1.2.840.113549.1.12.1.5).
     */
    PbeWithShaAnd128BitRC2Cbc("1.2.840.113549.1.12.1.5"),
    /**
     * Object identifier for pbewith SHA and40 bit rc2 cbc (1.2.840.113549.1.12.1.6).
     */
    PbewithShaAnd40BitRC2Cbc("1.2.840.113549.1.12.1.6");

    private String value;
    private static java.util.HashMap<String, PkcsObjectIdentifier> mappings;

    private static java.util.HashMap<String, PkcsObjectIdentifier>
            getMappings() {
        synchronized (PkcsObjectIdentifier.class) {
            if (mappings == null) {
                mappings =
                        new java.util.HashMap<String, PkcsObjectIdentifier>();
            }
        }
        return mappings;
    }

    PkcsObjectIdentifier(final String mode) {
        value = mode;
        getMappings().put(new String(mode), this);
    }

    /*
     * Get string value for enum.
     */
    public final String getValue() {
        return value;
    }

    /**
     * Convert string for enum value.
     * @param value Encoded value to look up.
     * @return Matching pkcs object identifier constant.
     */
    public static PkcsObjectIdentifier forValue(final String value) {
        return getMappings().get(value);
    }
}
