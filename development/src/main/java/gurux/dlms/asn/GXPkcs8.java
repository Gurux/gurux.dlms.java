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

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.List;

import gurux.dlms.GXBitString;
import gurux.dlms.GXByteBuffer;
import gurux.dlms.GXDLMSCertificateException;
import gurux.dlms.asn.enums.GXOid;
import gurux.dlms.asn.enums.PkcsObjectIdentifier;
import gurux.dlms.asn.enums.PkcsType;
import gurux.dlms.asn.enums.X9ObjectIdentifier;
import gurux.dlms.internal.GXCommon;

/**
 * Pkcs8 certification request. Private key is saved using this format.
 * https://tools.ietf.org/html/rfc5208
 */
public class GXPkcs8 {

    /**
     * Loaded PKCS #8 certificate request as a raw data.
     */
    private byte[] rawData;

    /**
     * Private key version.
     */
    private CertificateVersion version;

    /**
     * Algorithm.
     */
    private GXOid algorithm;

    /**
     * Private key.
     */
    private PrivateKey privateKey;

    /**
     * Public key.
     */
    private PublicKey publicKey;

    /**
     * Constructor.
     */
    public GXPkcs8() {
        version = CertificateVersion.V1;
        algorithm = X9ObjectIdentifier.IdECPublicKey;
    }

    /**
     * Constructor.
     * @param keys Key pair to encode.
     */
    public GXPkcs8(final KeyPair keys) {
        this();
        privateKey = keys.getPrivate();
        publicKey = keys.getPublic();
    }

    /**
     * Constructor.
     * 
     * @param data
     *            Encoded bytes.
     */
    public GXPkcs8(final byte[] data) {
        init(data);
    }

    /**
     * Constructor.
     *
     * @throws NoSuchAlgorithmException if the requested algorithm is unavailable.
     * @throws InvalidKeySpecException if the key specification cannot be decoded.
     * @param priv Private key to encode.
     */
    public GXPkcs8(final PrivateKey priv) throws NoSuchAlgorithmException, InvalidKeySpecException {
        this();
        privateKey = priv;
        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(priv.getEncoded());
        KeyFactory kf = KeyFactory.getInstance("EC");
        publicKey = kf.generatePublic(keySpec);
    }

    /**
     * Constructor.
     * 
     * @param data
     *            Base64 string.
     * @deprecated use {@link fromPem} instead.
     */
    public GXPkcs8(final String data) {
        final String START = "PRIVATE KEY-----\n";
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
     * Create PKCS #8 from PEM string.
     * 
     * @param data
     *            PEM string.
     * @return PKCS #8 certificate.
     */
    public static GXPkcs8 fromPem(final String data) {
        final String START = "PRIVATE KEY-----\n";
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
     * Create PKCS #8 from DER Base64 encoded string.
     * 
     * @param data
     *            Base64 DER string.
     * @return PKCS #8 certificate.
     */
    public static GXPkcs8 fromDer(final String data) {
        GXPkcs8 cert = new GXPkcs8();
        cert.init(GXCommon.fromBase64(data));
        return cert;
    }

    /**
     * Parses the encoded key and initializes this instance.
     *
     * @param data DER-encoded PKCS #8 private key.
     * @throws IllegalArgumentException If the key encoding cannot be parsed.
     * @throws IllegalStateException If the key algorithm is unsupported.
     */
    private void init(final byte[] data) {
        rawData = data;
        GXAsn1Sequence seq = (GXAsn1Sequence) GXAsn1Converter.fromByteArray(data);
        if (seq.size() < 3) {
            throw new IllegalArgumentException("Wrong number of elements in sequence.");
        }
        if (!(seq.get(0) instanceof Byte)) {
            PkcsType type = GXAsn1Converter.getCertificateType(data, seq);
            switch (type) {
            case PKCS_10:
                throw new GXDLMSCertificateException(
                        "Invalid Certificate. This is PKCS 10 certification requests, not PKCS 8.");
            case x509_CERTIFICATE:
                throw new GXDLMSCertificateException("Invalid Certificate. This is PKCS x509 certificate, not PKCS 8.");
            default:
                throw new GXDLMSCertificateException("Invalid Certificate Version.");
            }
        }
        version = CertificateVersion.forValue(((Number) seq.get(0)).intValue());
        List<?> tmp = (List<?>) seq.get(1);
        algorithm = X9ObjectIdentifier.forValue(tmp.get(0).toString());
        if (algorithm == null) {
            algorithm = PkcsObjectIdentifier.forValue(tmp.get(0).toString());
        }
        // Create private and public keys.
        KeyFactory eckf;
        try {
            String name = algorithm.toString().toLowerCase();
            if (name.contains("rsa")) {
                eckf = KeyFactory.getInstance("RSA");
            } else if (name.endsWith("ecdsa")) {
                eckf = KeyFactory.getInstance("EC");
            } else if (name.contains("ec")) {
                eckf = KeyFactory.getInstance("EC");
            } else {
                throw new IllegalStateException("Unknown algorithm:" + algorithm.toString());
            }
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(
                    algorithm.toString().substring(0, 2) + "key factory not present in runtime");
        }
        try {
            PKCS8EncodedKeySpec ecpks = new PKCS8EncodedKeySpec(data);
            privateKey = eckf.generatePrivate(ecpks);
            tmp = (List<?>) seq.get(2);
            privateKey = GXAsn1Converter.getPrivateKey((byte[]) tmp.get(1));
            if (tmp.size() > 2) {
                tmp = (List<?>) tmp.get(2);
                GXByteBuffer tmp2 = new GXByteBuffer();
                tmp2.set(((GXBitString) tmp.get(0)).getValue());
                publicKey = GXAsn1Converter.getPublicKey(tmp2.subArray(1, tmp2.size() - 1));
            }
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    /**
     * Returns the version.
     * @return Certificate version.
     */
    public final CertificateVersion getVersion() {
        return version;
    }

    /**
     * Sets the version.
     * @param value
     *            Certificate version.
     */
    public final void setVersion(final CertificateVersion value) {
        version = value;
    }

    /**
     * Returns the algorithm.
     * @return Algorithm
     */
    public final GXOid getAlgorithm() {
        return algorithm;
    }

    /**
     * Sets the algorithm.
     * @param value
     *            Algorithm
     */
    public final void setAlgorithm(final GXOid value) {
        algorithm = value;
    }

    @Override
    public final String toString() {
        StringBuilder bb = new StringBuilder();
        bb.append("PKCS #8:");
        bb.append("\r\n");
        bb.append("Version: ");
        bb.append(version.toString());
        bb.append("\r\n");
        bb.append("Algorithm: ");
        if (algorithm != null) {
            bb.append(algorithm.toString());
        }
        bb.append("\r\n");
        return bb.toString();
    }

    /**
     * Returns the private key.
     * @return Private key.
     */
    public PrivateKey getPrivateKey() {
        return privateKey;
    }

    /**
     * Returns the public key.
     * @return Public key.
     */
    public PublicKey getPublicKey() {
        return publicKey;
    }

    /**
     * Loads a private key from a UTF-8 PEM file. Malformed UTF-8 is rejected.
     * 
     * @param path
     *            File path.
     * @return Created GXPkcs8 object.
     * @throws IOException
     *             IO exception.
     */
    public static GXPkcs8 load(final Path path) throws IOException {
        return GXPkcs8.fromPem(StandardCharsets.UTF_8.newDecoder()
                .decode(ByteBuffer.wrap(Files.readAllBytes(path))).toString());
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
        Files.write(path, toPem().getBytes(), StandardOpenOption.CREATE);
    }

    /**
     * To pem.
     * @return Private key in PEM format.
     */
    public String toPem() {
        StringBuilder sb = new StringBuilder();
        if (privateKey == null) {
            throw new IllegalArgumentException("Private key is not set.");
        }
        sb.append("-----BEGIN PRIVATE KEY-----");
        sb.append(System.lineSeparator());
        sb.append(toDer());
        sb.append(System.lineSeparator());
        sb.append("-----END PRIVATE KEY-----");
        sb.append(System.lineSeparator());
        return sb.toString();
    }

    /**
     * To der.
     * @return Private key in DER format.
     */
    public String toDer() {
        if (rawData != null) {
            return GXCommon.toBase64(rawData);
        }
        GXAsn1Sequence d = new GXAsn1Sequence();
        d.add((byte) version.getValue());
        GXAsn1Sequence d1 = new GXAsn1Sequence();
        d1.add(new GXAsn1ObjectIdentifier(algorithm.getValue()));
        d1.add(new GXAsn1ObjectIdentifier("1.2.840.10045.3.1.7"));
        d.add(d1);
        GXAsn1Sequence d2 = new GXAsn1Sequence();
        d2.add((byte) 1);
        d2.add(GXAsn1Converter.rawValue(privateKey));
        GXAsn1Context d3 = new GXAsn1Context();
        d3.setIndex(1);
        GXByteBuffer bb = new GXByteBuffer();
        bb.setUInt8(4);
        bb.set(GXAsn1Converter.rawValue(publicKey));
        d3.add(new GXBitString(bb.array(), 0));
        d2.add(d3);
        d.add(GXAsn1Converter.toByteArray(d2));
        return GXCommon.toBase64(GXAsn1Converter.toByteArray(d));
    }
}
