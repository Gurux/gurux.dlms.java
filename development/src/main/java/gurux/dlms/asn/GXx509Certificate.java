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

package gurux.dlms.asn;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.cert.CertificateFactory;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.security.KeyPair;
import java.security.PublicKey;
import gurux.dlms.ecdsa.GXEcdsa;
import java.util.Date;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import gurux.dlms.GXBitString;
import gurux.dlms.GXByteBuffer;
import gurux.dlms.GXDLMSCertificateException;
import gurux.dlms.asn.enums.ExtendedKeyUsage;
import gurux.dlms.asn.enums.HashAlgorithm;
import gurux.dlms.asn.enums.KeyUsage;
import gurux.dlms.asn.enums.X509Certificate;
import gurux.dlms.asn.enums.X509Name;
import gurux.dlms.enums.BerType;
import gurux.dlms.internal.GXCommon;

/**
 * x509 Certificate. https://tools.ietf.org/html/rfc5280
 */
public class GXx509Certificate {
    /**
     * Loaded x509 Certificate certificate as a raw data.
     */
    private byte[] rawData;

    /**
     * This extension identifies the public key being certified.
     */
    private byte[] subjectKeyIdentifier;
    /**
     * May be used either as a certificate or CRL extension. It identifies the
     * public key to be used to verify the signature on this certificate or CRL.
     * It enables distinct keys used by the same CA to be distinguished.
     */
    private byte[] authorityKeyIdentifier;

    /**
     * Authority certification serial number.
     */
    private byte[] authorityCertificationSerialNumber;

    /**
     * Indicates if the subject may act as a CA.
     */
    private boolean basicConstraints;

    /**
     * Signature algorithm.
     */
    private HashAlgorithm signatureAlgorithm;
    /**
     * Signature parameters.
     */
    private Object signatureParameters;

    /**
     * Public key.
     */
    private PublicKey publicKey;

    /**
     * Public Key algorithm.
     */
    private HashAlgorithm publicKeyAlgorithm;

    /**
     * Parameters.
     */
    private Object publicKeyParameters;

    /**
     * Signature.
     */
    private byte[] signature;

    /**
     * Subject. Example: "CN=4142434445464748, O=Gurux, L=Tampere, C=FI".
     */
    private String subject;

    /**
     * Issuer. Example: "CN=Gurux O=Gurux, L=Tampere, C=FI".
     */
    private String issuer;

    /**
     * Raw Issuer in ASN1 format.
     */
    private byte[] issuerRaw;

    /**
     * Authority Cert Issuer. Example: "CN=Test O=Gurux, L=Tampere, C=FI".
     */
    private String authorityCertIssuer;

    /**
     * Serial number.
     */
    private BigInteger serialNumber;

    /**
     * Version.
     */
    private CertificateVersion version;
    /**
     * Validity from.
     */
    private Date validFrom;
    /**
     * Validity to.
     */
    private Date validTo;

    /**
     * Indicates the purpose for which the certified public key is used.
     */
    private Set<KeyUsage> keyUsage = new HashSet<KeyUsage>();

    /**
     * Indicates that a certificate can be used as an TLS server or client
     * certificate.
     */
    private Set<ExtendedKeyUsage> extendedKeyUsage = new HashSet<ExtendedKeyUsage>();

    /**
     * Constructor.
     */
    public GXx509Certificate() {
        version = CertificateVersion.V3;
    }

    /**
     * Returns the file path.
     * @param cert
     *            Certificate.
     * @return Return default file path.
     */
    public static Path getFilePath(GXx509Certificate cert) {
        String path;
        if (cert.getKeyUsage().contains(KeyUsage.DIGITAL_SIGNATURE)
                && cert.getKeyUsage().contains(KeyUsage.KEY_AGREEMENT)) {
            path = "T";
        } else if (cert.getKeyUsage().contains(KeyUsage.DIGITAL_SIGNATURE)) {
            path = "D";
        } else if (cert.getKeyUsage().contains(KeyUsage.KEY_AGREEMENT)) {
            path = "A";
        } else {
            throw new IllegalArgumentException("Unknown certificate type.");
        }
        path += GXAsn1Converter.hexSystemTitleFromSubject(cert.getSubject()).trim() + ".pem";
        if (cert.getPublicKey().getEncoded().length < 100) {
            path = Paths.get("Certificates", path).toString();
        } else {
            path = Paths.get("Certificates384", path).toString();
        }
        return Paths.get(path);
    }

    /**
     * Constructor.
     * 
     * @param data
     *            Base64 string.
     * @deprecated use {@link fromPem} instead.
     */
    public GXx509Certificate(final String data) {
        final String START = "BEGIN CERTIFICATE-----\n";
        final String END = "-----END";
        final String tmp = data.replace("\r\n", "\n");
        int start = tmp.indexOf(START);
        if (start == -1) {
            throw new IllegalArgumentException("Invalid PEM file.");
        }
        int end = tmp.indexOf(END);
        if (end == -1) {
            throw new IllegalArgumentException("Invalid PEM file.");
        }
        init(GXCommon.fromBase64(tmp.substring(start + START.length(), end)));
    }

    /**
     * Create x509Certificate from the hex string.
     * 
     * @param data
     *            x509Certificate as a hex string.
     * @return x509 certificate
     */
    public static GXx509Certificate fromHexString(String data) {
        GXx509Certificate cert = new GXx509Certificate();
        cert.init(GXCommon.hexToBytes(data));
        return cert;
    }

    /**
     * Create x509Certificate from PEM string.
     * 
     * @param data
     *            PEM string.
     * @return x509 certificate.
     */
    public static GXx509Certificate fromPem(final String data) {
        final String START = "BEGIN CERTIFICATE-----\n";
        final String END = "-----END";
        final String tmp = data.replace("\r\n", "\n");
        int start = tmp.indexOf(START);
        if (start == -1) {
            throw new IllegalArgumentException("Invalid PEM file.");
        }
        int end = tmp.indexOf(END);
        if (end == -1) {
            throw new IllegalArgumentException("Invalid PEM file.");
        }
        return fromDer(tmp.substring(start + START.length(), end));
    }

    /**
     * Create x509Certificate from DER Base64 encoded string.
     * 
     * @param data
     *            Base64 DER string.
     * @return x509 certificate.
     */
    public static GXx509Certificate fromDer(final String data) {
        GXx509Certificate cert = new GXx509Certificate();
        cert.init(GXCommon.fromBase64(data));
        return cert;
    }

    private static java.security.cert.X509Certificate parseCertificate(final byte[] data)
            throws java.security.cert.CertificateException {
        ByteArrayInputStream input = new ByteArrayInputStream(data);
        CertificateFactory factory = CertificateFactory.getInstance("X.509");
        java.security.cert.X509Certificate cert = (java.security.cert.X509Certificate)
                factory.generateCertificate(input);
        if (input.available() != 0 || !java.util.Arrays.equals(cert.getEncoded(), data)) {
            throw new java.security.cert.CertificateException("Expected a single DER certificate.");
        }
        return cert;
    }

    // JCA exposes the key identifier extensions as wrapped OCTET STRINGs.
    private void readAuthority(final byte[] data) {
        Object value = GXAsn1Converter.fromByteArray(data);
        for (Object i : (GXAsn1Sequence) value) {
            GXAsn1Context a = (GXAsn1Context) i;
            switch (a.getIndex()) {
            case 0:
                // Authority Key Identifier.
                authorityKeyIdentifier = (byte[]) a.get(0);
                break;
            case 1: {
                StringBuilder sb = new StringBuilder();
                // authorityCertIssuer
                for (Object kp : ((GXAsn1Sequence) ((GXAsn1Context) a.get(0)).get(0))) {
                    Map.Entry<?, ?> it2 = (Map.Entry<?, ?>) kp;
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    sb.append(X509Name.forValue(String.valueOf(it2.getKey())));
                    sb.append("=");
                    sb.append(String.valueOf(it2.getValue()));
                }
                authorityCertIssuer = sb.toString();
            }
                break;
            case 2:
                // Authority cert serial number.
                authorityCertificationSerialNumber = (byte[]) a.get(0);
                break;
            default:
                throw new IllegalArgumentException("Invalid context." + a.getIndex());
            }
        }
    }

    private void init(final byte[] data) {
        java.security.cert.X509Certificate cert;
        try {
            cert = parseCertificate(data);
            java.util.List<String> usages = cert.getExtendedKeyUsage();
            if (usages != null) {
                for (String oid : usages) {
                    if ("1.3.6.1.5.5.7.3.1".equals(oid)) {
                        extendedKeyUsage.add(ExtendedKeyUsage.SERVER_AUTH);
                    } else if ("1.3.6.1.5.5.7.3.2".equals(oid)) {
                        extendedKeyUsage.add(ExtendedKeyUsage.CLIENT_AUTH);
                    } else {
                        throw new IllegalArgumentException("Invalid extended key usage.");
                    }
                }
            }
        } catch (java.security.cert.CertificateException e) {
            throw new GXDLMSCertificateException(e.getMessage());
        }
        rawData = data;
        version = CertificateVersion.forValue((byte) (cert.getVersion() - 1));
        serialNumber = cert.getSerialNumber();
        signatureAlgorithm = HashAlgorithm.forValue(cert.getSigAlgOID());
        if (signatureAlgorithm != HashAlgorithm.SHA_256_WITH_ECDSA
                && signatureAlgorithm != HashAlgorithm.SHA_384_WITH_ECDSA) {
            throw new IllegalArgumentException("DLMS requires ECDSA with SHA256 or SHA384.");
        }
        publicKeyAlgorithm = signatureAlgorithm;
        signature = cert.getSignature();
        publicKey = cert.getPublicKey();
        if (!(publicKey instanceof java.security.interfaces.ECPublicKey)) {
            throw new IllegalArgumentException("Expected an EC public key.");
        }
        int bits = ((java.security.interfaces.ECPublicKey) publicKey).getParams().getCurve().getField().getFieldSize();
        if (bits != 256 && bits != 384) {
            throw new IllegalArgumentException("Unsupported DLMS curve.");
        }
        validFrom = cert.getNotBefore();
        validTo = cert.getNotAfter();
        issuerRaw = cert.getIssuerX500Principal().getEncoded();
        issuer = GXAsn1Converter.getSubject((GXAsn1Sequence) GXAsn1Converter.fromByteArray(issuerRaw));
        GXAsn1Sequence subjectName = (GXAsn1Sequence) GXAsn1Converter.fromByteArray(
                cert.getSubjectX500Principal().getEncoded());
        subject = GXAsn1Converter.getSubject(subjectName);
        boolean basicConstraintsExists = cert.getExtensionValue(X509Certificate.BASIC_CONSTRAINTS.getValue()) != null;
        basicConstraints = cert.getBasicConstraints() >= 0;
        boolean[] flags = cert.getKeyUsage();
        int usage = 0;
        if (flags != null) {
            for (int i = 0; i < Math.min(flags.length, 9); ++i) {
                if (flags[i]) {
                    usage |= 1 << i;
                }
            }
        }
        keyUsage = KeyUsage.forValue(usage);
        byte[] ski = cert.getExtensionValue(X509Certificate.SUBJECT_KEY_IDENTIFIER.getValue());
        if (ski != null) {
            GXByteBuffer value = new GXByteBuffer((byte[]) GXAsn1Converter.fromByteArray(ski));
            if (value.getUInt8() != BerType.OCTET_STRING || GXCommon.getObjectCount(value) != value.available()) {
                throw new IllegalArgumentException("Invalid subject key identifier.");
            }
            subjectKeyIdentifier = value.subArray(value.position(), value.available());
        }
        byte[] aki = cert.getExtensionValue(X509Certificate.AUTHORITY_KEY_IDENTIFIER.getValue());
        if (aki != null) {
            readAuthority(aki);
        }
        if (!basicConstraintsExists) {
            // Verify that Common Name is included to system title.
            boolean commonNameFound = false;
            for (Object tmp2 : subjectName) {
                Map.Entry<?, ?> it = (Map.Entry<?, ?>) tmp2;
                if (X509Name.CN.getValue().equals((String.valueOf(it.getKey())))) {
                    if (it.getValue().toString().length() != 16) {
                        throw new GXDLMSCertificateException("System title is not included in Common Name.");
                    }
                    commonNameFound = true;
                    break;
                }
            }
            if (!commonNameFound) {
                throw new GXDLMSCertificateException("common name doesn't exist.");
            }

        }
        if (keyUsage == null || keyUsage.isEmpty()) {
            throw new IllegalArgumentException("Key usage not present. It's mandatory.");
        }
        if ((keyUsage.contains(KeyUsage.KEY_CERT_SIGN) || keyUsage.contains(KeyUsage.CRL_SIGN))
                && !basicConstraintsExists) {
            throw new IllegalArgumentException("Basic Constraints value not present. It's mandatory.");
        }
        boolean tls = keyUsage.size() == 2 && keyUsage.contains(KeyUsage.DIGITAL_SIGNATURE)
                && keyUsage.contains(KeyUsage.KEY_AGREEMENT);
        boolean hasExtendedUsage = !extendedKeyUsage.isEmpty();
        if (tls != hasExtendedUsage) {
            throw new IllegalArgumentException("Extended key usage is required only for TLS.");
        }
    }

    /**
     * Constructor.
     * 
     * @param data
     *            Encoded bytes.
     */
    public GXx509Certificate(final byte[] data) {
        init(data);
    }

    /**
     * Returns the subject.
     * @return Subject.
     */
    public final String getSubject() {
        return subject;
    }

    /**
     * Sets the subject.
     * @param value
     *            Subject.
     */
    public final void setSubject(final String value) {
        subject = value;
    }

    /**
     * Returns the issuer.
     * @return Issuer.
     */
    public final String getIssuer() {
        return issuer;
    }

    /**
     * Sets the issuer.
     * @param value
     *            Issuer.
     */
    public final void setIssuer(final String value) {
        issuer = value;
    }

    /**
     * Returns the serial number.
     * @return Serial number.
     */
    public final BigInteger getSerialNumber() {
        return serialNumber;
    }

    /**
     * Sets the serial number.
     * @param value
     *            Serial number.
     */
    public final void setSerialNumber(final BigInteger value) {
        serialNumber = value;
    }

    /**
     * Returns the version.
     * @return Version number.
     */
    public final CertificateVersion getVersion() {
        return version;
    }

    /**
     * Sets the version.
     * @param value
     *            Version number.
     */
    public final void setVersion(final CertificateVersion value) {
        version = value;
    }

    /**
     * Returns the valid from.
     * @return Validity from.
     */
    public final Date getValidFrom() {
        return validFrom;
    }

    /**
     * Sets the valid from.
     * @param value
     *            Validity from.
     */
    public final void setValidFrom(final Date value) {
        validFrom = value;
    }

    /**
     * Returns the valid to.
     * @return Validity to.
     */
    public final Date getValidTo() {
        return validTo;
    }

    /**
     * Sets the valid to.
     * @param value
     *            Validity to.
     */
    public final void setValidTo(final Date value) {
        validTo = value;
    }

    /**
     * Returns the signature algorithm.
     * @return Signature algorithm
     */
    public final HashAlgorithm getSignatureAlgorithm() {
        return signatureAlgorithm;
    }

    /**
     * Sets the signature algorithm.
     * @param value
     *            Signature algorithm.
     */
    public final void setSignatureAlgorithm(final HashAlgorithm value) {
        signatureAlgorithm = value;
    }

    /**
     * Returns the parameters.
     * @return Parameters.
     */
    public final Object getParameters() {
        return publicKeyParameters;
    }

    /**
     * Sets the parameters.
     * @param value
     *            Parameters.
     */
    public final void setParameters(final Object value) {
        publicKeyParameters = value;
    }

    /**
     * Returns the public key.
     * @return Public key.
     */
    public final PublicKey getPublicKey() {
        return publicKey;
    }

    /**
     * Sets the public key.
     * @param value
     *            Public key.
     */
    public final void setPublicKey(final PublicKey value) {
        publicKey = value;
    }

    /**
     * Returns the signature.
     * @return Signature.
     */
    public final byte[] getSignature() {
        return signature;
    }

    /**
     * Sets the signature.
     * @param value
     *            Signature.
     */
    public final void setSignature(final byte[] value) {
        signature = value;
    }

    private Object[] getdata() {
        GXAsn1ObjectIdentifier a = new GXAsn1ObjectIdentifier(signatureAlgorithm.getValue());
        GXAsn1Context p = new GXAsn1Context();
        p.add(version.getValue());
        GXAsn1Sequence s = new GXAsn1Sequence();
        GXAsn1Sequence s1;
        if (subjectKeyIdentifier != null) {
            s1 = new GXAsn1Sequence();
            s1.add(new GXAsn1ObjectIdentifier(X509Certificate.SUBJECT_KEY_IDENTIFIER.getValue()));
            GXByteBuffer bb = new GXByteBuffer();
            bb.setUInt8(BerType.OCTET_STRING);
            GXCommon.setObjectCount(subjectKeyIdentifier.length, bb);
            bb.set(subjectKeyIdentifier);
            s1.add(bb.array());
            s.add(s1);
        }
        if (authorityKeyIdentifier != null || authorityCertIssuer != null
                || authorityCertificationSerialNumber != null) {
            s1 = new GXAsn1Sequence();
            s1.add(new GXAsn1ObjectIdentifier(X509Certificate.AUTHORITY_KEY_IDENTIFIER.getValue()));
            s.add(s1);
            GXAsn1Context s2 = new GXAsn1Context();
            s2.setIndex(3);
            GXAsn1Sequence c1 = new GXAsn1Sequence();
            if (authorityKeyIdentifier != null) {
                GXAsn1Context c4 = new GXAsn1Context();
                c4.setConstructed(false);
                c4.setIndex(0);
                c4.add(authorityKeyIdentifier);
                c1.add(c4);
                s1.add(GXAsn1Converter.toByteArray(c1));
            }
            if (authorityCertIssuer != null) {
                GXAsn1Context c2 = new GXAsn1Context();
                c2.setIndex(1);
                c1.add(c2);
                GXAsn1Context c3 = new GXAsn1Context();
                c3.setIndex(4);
                c2.add(c3);
                c3.add(GXAsn1Converter.encodeSubject(authorityCertIssuer));
                s2.add(c1);
            }
            if (authorityCertificationSerialNumber != null) {
                GXAsn1Context c4 = new GXAsn1Context();
                c4.setConstructed(false);
                c4.setIndex(2);
                c4.add(authorityCertificationSerialNumber);
                c1.add(c4);
                s1.add(GXAsn1Converter.toByteArray(c1));
            }
        }
        // BasicConstraints
        s1 = new GXAsn1Sequence();
        s1.add(new GXAsn1ObjectIdentifier(X509Certificate.BASIC_CONSTRAINTS.getValue()));
        GXAsn1Sequence seq = new GXAsn1Sequence();
        if (basicConstraints) {
            s1.add(true); // critical
            seq.add(true); // cA
        }
        s1.add(GXAsn1Converter.toByteArray(seq));
        s.add(s1);
        if (keyUsage == null || keyUsage.isEmpty()) {
            throw new IllegalArgumentException("Key usage not present.");
        }
        s1 = new GXAsn1Sequence();
        s1.add(new GXAsn1ObjectIdentifier(X509Certificate.KEY_USAGE.getValue()));
        int value = 0;
        int min = 255;
        for (KeyUsage it : keyUsage) {
            short val = GXCommon.swapBits((byte) it.getValue());
            value |= val;
            if (val < min) {
                min = val;
            }
        }
        int ignore = 0;
        while ((min >>= 1) != 0) {
            ++ignore;
        }
        byte[] tmp = GXAsn1Converter.toByteArray(new GXBitString(new byte[] { (byte) (ignore % 8), (byte) value }));
        s1.add(tmp);
        s.add(s1);

        GXAsn1Sequence valid = new GXAsn1Sequence();
        valid.add(validFrom);
        valid.add(validTo);
        Object[] list;
        GXAsn1Context tmp4 = new GXAsn1Context();
        tmp4.setIndex(3);
        tmp4.add(s);
        Object tmp2 = GXAsn1Converter.fromByteArray(publicKey.getEncoded());
        Object[] p2;
        if (signatureParameters == null) {
            p2 = new Object[] { a };
        } else {
            p2 = new Object[] { a, signatureParameters };
        }
        list = new Object[] { p, new GXAsn1Integer(serialNumber.toByteArray()), p2,
                GXAsn1Converter.encodeSubject(issuer), valid, GXAsn1Converter.encodeSubject(subject), tmp2, tmp4 };
        return list;
    }

    /**
     * Returns the encoded.
     * @return Encoded x509 certificate.
     */
    public final byte[] getEncoded() {
        if (rawData != null) {
            return rawData;
        }
        Object tmp = new Object[] { new GXAsn1ObjectIdentifier(signatureAlgorithm.getValue()) };
        Object[] list = new Object[] { getdata(), tmp, new GXBitString(signature, 0) };
        return GXAsn1Converter.toByteArray(list);
    }

    /**
     * Sign certificate.
     * 
     * @param kp
     *            Public and Private key.
     * @param hashAlgorithm
     *            Used signature algorithm.
     */
    public void sign(final KeyPair kp, final HashAlgorithm hashAlgorithm) {
        signatureAlgorithm = hashAlgorithm;
        publicKeyAlgorithm = hashAlgorithm;
        signatureParameters = null;
        byte[] data = GXAsn1Converter.toByteArray(getdata());
        try {
            signature = GXEcdsa.sign(kp.getPrivate(), GXEcdsa.signatureWidth(hashAlgorithm), data);
            rawData = null;
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    /**
     * Verify the original signed certificate bytes with the issuer public key.
     * This does not perform certificate path or validity checks.
     * @param issuer Public key of the issuer.
     * @return True when the DER signature is valid.
     */
    public boolean isCertified(final PublicKey issuer) {
        try {
            java.security.cert.X509Certificate cert = parseCertificate(getEncoded());
            return GXEcdsa.verify(issuer, GXEcdsa.signatureWidth(signatureAlgorithm),
                    cert.getTBSCertificate(), cert.getSignature());
        } catch (GeneralSecurityException ex) {
            return false;
        }
    }

    @Override
    public final String toString() {
        StringBuilder bb = new StringBuilder();
        if (extendedKeyUsage.contains(ExtendedKeyUsage.SERVER_AUTH)) {
            bb.append("Server certificate");
            bb.append("\n");
        } else if (extendedKeyUsage.contains(ExtendedKeyUsage.CLIENT_AUTH)) {
            bb.append("Client certificate");
            bb.append("\n");
        } else if (extendedKeyUsage.contains(ExtendedKeyUsage.SERVER_AUTH)
                && extendedKeyUsage.contains(ExtendedKeyUsage.CLIENT_AUTH)) {
            bb.append("TLS certificate");
            bb.append("\n");
        }
        bb.append("\n");
        bb.append("Version: ");
        bb.append(version.toString());
        bb.append("\n");
        bb.append("Serial Number: ");
        bb.append(serialNumber.toString());
        bb.append("\n");
        bb.append("Signature: ");
        if (signatureAlgorithm != null) {
            bb.append(signatureAlgorithm.toString());
            bb.append(", OID = ");
            bb.append(signatureAlgorithm.getValue());
        }
        bb.append("\n");
        bb.append("Issuer: ");
        bb.append(issuer);
        bb.append("\n");
        bb.append("Validity: [From: ");
        bb.append(validFrom.toString());
        bb.append(" To: ");
        bb.append(validTo.toString());
        bb.append("]\n");
        bb.append("Subject: ");
        bb.append(subject);
        bb.append("\n");
        bb.append("Public Key Algorythm: ");
        bb.append(publicKeyAlgorithm.toString());
        bb.append("\n");
        bb.append("Key: ");
        bb.append(publicKey.toString());
        bb.append("\n");
        if (subjectKeyIdentifier != null) {
            bb.append("X509v3 Subject Key Identifier:\n");
            bb.append(GXCommon.toHex(subjectKeyIdentifier));
            bb.append("\n");
        }
        if (authorityKeyIdentifier != null) {
            bb.append("X509v3 Authority Key Identifier:\n");
            bb.append(GXCommon.toHex(authorityKeyIdentifier));
            bb.append("\n");
        }
        bb.append("Signature Algorithm: ");
        if (signatureAlgorithm != null) {
            bb.append(signatureAlgorithm.toString());
        }
        bb.append("\n");
        bb.append(GXCommon.toHex(signature));
        bb.append("\n");
        return bb.toString();
    }

    /**
     * Returns the key usage.
     * @return Key usage.
     */
    public Set<KeyUsage> getKeyUsage() {
        return keyUsage;
    }

    /**
     * Sets the key usage.
     * @param value
     *            Key usage.
     */
    public void setKeyUsage(final Set<KeyUsage> value) {
        keyUsage = value;
    }

    /**
     * Returns the extended key usage.
     * @return Indicates that a certificate can be used as an TLS server or
     *         client certificate.
     */
    public Set<ExtendedKeyUsage> getExtendedKeyUsage() {
        return extendedKeyUsage;
    }

    /**
     * Sets the extended key usage.
     * @param value
     *            Indicates that a certificate can be used as an TLS server or
     *            client certificate.
     */
    public void setExtendedKeyUsage(final Set<ExtendedKeyUsage> value) {
        extendedKeyUsage = value;
    }

    /**
     * Returns the subject key identifier.
     * @return Identifies the public key being certified.
     */
    public byte[] getSubjectKeyIdentifier() {
        return subjectKeyIdentifier;
    }

    /**
     * Sets the subject key identifier.
     * @param value
     *            Identifies the public key being certified.
     */
    public void setSubjectKeyIdentifier(final byte[] value) {
        subjectKeyIdentifier = value;
    }

    /**
     * Returns the authority key identifier.
     * @return May be used either as a certificate or CRL extension.
     */
    public byte[] getAuthorityKeyIdentifier() {
        return authorityKeyIdentifier;
    }

    /**
     * Sets the authority key identifier.
     * @param value
     *            May be used either as a certificate or CRL extension.
     */
    public void setAuthorityKeyIdentifier(final byte[] value) {
        this.authorityKeyIdentifier = value;
    }

    /**
     * Checks whether the basic constraints flag is set.
     * @return Indicates if the subject may act as a CA.
     */
    public boolean isBasicConstraints() {
        return basicConstraints;
    }

    /**
     * Sets the basic constraints.
     * @param value
     *            Indicates if the subject may act as a CA.
     */
    public void setBasicConstraints(final boolean value) {
        basicConstraints = value;
    }

    /**
     * Load private key from the PEM file.
     * 
     * @param path
     *            File path.
     * @return Created GXPkcs8 object.
     * @throws IOException
     *             IO exception.
     */
    public static GXx509Certificate load(final Path path) throws IOException {
        String str = new String(Files.readAllBytes(path), StandardCharsets.US_ASCII);
        return GXx509Certificate.fromPem(str);
    }

    /**
     * Save private key to PEM file.
     * 
     * @param path
     *            File path.
     * @throws IOException
     *             IO exception.
     */
    public void save(final Path path) throws IOException {
        Files.write(path, toPem().getBytes(StandardCharsets.US_ASCII), StandardOpenOption.CREATE);
    }

    /**
     * To pem.
     * @return Public key in PEM format.
     */
    public String toPem() {
        StringBuilder sb = new StringBuilder();
        if (publicKey == null) {
            throw new IllegalArgumentException("Public or private key is not set.");
        }
        sb.append("-----BEGIN CERTIFICATE-----" + System.lineSeparator());
        sb.append(toDer());
        sb.append(System.lineSeparator() + "-----END CERTIFICATE-----" + System.lineSeparator());
        return sb.toString();
    }

    /**
     * To der.
     * @return Public key in DER format.
     */
    public String toDer() {
        return GXCommon.toBase64(getEncoded());
    }

    /**
     * Returns the encoded issuer name.
     * @return Raw Issuer in ASN1 format.
     */
    public byte[] getIssuerRaw() {
        return issuerRaw;
    }
}
