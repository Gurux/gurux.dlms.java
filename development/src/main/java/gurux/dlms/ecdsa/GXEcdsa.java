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

package gurux.dlms.ecdsa;

import java.math.BigInteger;
import java.security.*;
import java.security.interfaces.*;
import java.security.spec.ECFieldFp;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.util.Arrays;
import javax.crypto.KeyAgreement;

import gurux.dlms.asn.enums.Ecc;
import gurux.dlms.asn.enums.GXOid;
import gurux.dlms.asn.enums.HashAlgorithm;
import gurux.dlms.objects.enums.SecuritySuite;

/** Generates DLMS elliptic curve keys and performs ECDSA and ECDH through JCA. */
public final class GXEcdsa {
    /** Named domain parameters and point checks shared by signing, verification and ECDH. */
    private static final class Curve {
        /** Domain parameters for Security Suite 1. */
        static final Curve P256 = new Curve("secp256r1");
        /** Domain parameters for Security Suite 2. */
        static final Curve P384 = new Curve("secp384r1");
        /** Order of the base point. */
        final BigInteger n;
        /** Prime modulus of the coordinate field. */
        private final BigInteger p;
        /** Linear coefficient of the curve equation. */
        private final BigInteger a;
        /** Constant coefficient of the curve equation. */
        private final BigInteger b;
        /** JCA domain parameters for the selected named curve. */
        private final ECParameterSpec spec;

        /**
         * Load domain parameters for the selected curve.
         * @param name algorithm identifier
         */
        private Curve(String name) {
            try {
                AlgorithmParameters parameters = AlgorithmParameters.getInstance("EC");
                parameters.init(new ECGenParameterSpec(name));
                spec = parameters.getParameterSpec(ECParameterSpec.class);
                n = spec.getOrder();
                p = ((ECFieldFp) spec.getCurve().getField()).getP();
                a = spec.getCurve().getA();
                b = spec.getCurve().getB();
            } catch (GeneralSecurityException ex) {
                throw new IllegalStateException(ex);
            }
        }

        /**
         * Compare curve, generator, order and cofactor.
         * @param value encoded input value
         * @return true for the same EC domain
         */
        boolean matches(ECParameterSpec value) {
            return n.equals(value.getOrder()) && spec.getCurve().equals(value.getCurve())
                    && spec.getGenerator().equals(value.getGenerator()) && spec.getCofactor() == value.getCofactor();
        }

        /**
         * Check coordinate bounds and the curve equation.
         * @param key uncompressed EC point
         * @return true for an uncompressed point on this curve
         */
        private boolean onCurve(byte[] key) {
            if (key.length != 1 + p.bitLength() / 4 || key[0] != 4) {
                return false;
            }
            int w = key.length / 2;
            BigInteger x = unsigned(key, 1, w), y = unsigned(key, 1 + w, w);
            return x.compareTo(p) < 0 && y.compareTo(p) < 0
                    && y.multiply(y).mod(p).equals(x.pow(3).add(x.multiply(a)).add(b).mod(p));
        }
    }

    /**
     * Decode a nonnegative big-endian coordinate or scalar.
     * @param data input bytes for this operation
     * @param offset zero-based byte offset
     * @param width number of octets per integer
     * @return the unsigned integer
     */
    private static BigInteger unsigned(byte[] data, int offset, int width) {
        return new BigInteger(1, Arrays.copyOfRange(data, offset, offset + width));
    }

    /** Create a stateless DLMS elliptic curve helper. */
    public GXEcdsa() {}

    /**
     * Generate an independent key pair for the selected DLMS curve.
     * @param ecc DLMS curve identifier
     * @return a new public and private EC key pair
     * @throws NoSuchAlgorithmException if the algorithm is unavailable
     * @throws InvalidAlgorithmParameterException if the selected parameters are unsupported
     */
    public static KeyPair generateKeyPair(final Ecc ecc)
            throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        if (ecc != Ecc.P256 && ecc != Ecc.P384) {
            throw new InvalidAlgorithmParameterException("Invalid curve");
        }
        KeyPairGenerator generator = KeyPairGenerator.getInstance("EC");
        generator.initialize(new ECGenParameterSpec(ecc == Ecc.P256 ? "secp256r1" : "secp384r1"));
        return generator.generateKeyPair();
    }

    /**
     * Encode a nonnegative integer with leading zero padding.
     * @param value encoded input value
     * @param width number of octets per integer
     * @return exactly the requested number of big-endian bytes
     */
    private static byte[] fixed(BigInteger value, int width) {
        byte[] raw = value.toByteArray();
        if (value.signum() < 0 || value.bitLength() > width * 8) {
            throw new IllegalArgumentException("Invalid integer");
        }
        byte[] result = new byte[width];
        int n = Math.min(width, raw.length);
        System.arraycopy(raw, raw.length - n, result, width - n, n);
        return result;
    }

    /**
     * Recognize the full EC domain parameters of a DLMS key.
     * @param key EC key for this operation
     * @return the matching P-256 or P-384 profile
     * @throws InvalidKeyException if a key or curve is incompatible
     */
    private static Curve curve(java.security.interfaces.ECKey key) throws InvalidKeyException {
        if (key == null || key.getParams() == null) {
            throw new InvalidKeyException("Missing EC parameters");
        }
        if (Curve.P256.matches(key.getParams())) {
            return Curve.P256;
        }
        if (Curve.P384.matches(key.getParams())) {
            return Curve.P384;
        }
        throw new InvalidKeyException("Unsupported EC curve");
    }

    /**
     * Validate and serialize an EC public point.
     * @param key EC key for this operation
     * @return the uncompressed point with prefix 04
     * @throws InvalidKeyException if a key or curve is incompatible
     */
    static byte[] encoded(PublicKey key) throws InvalidKeyException {
        if (!(key instanceof ECPublicKey)) {
            throw new InvalidKeyException("Expected an EC point");
        }
        ECPublicKey pub = (ECPublicKey) key;
        int w = curve(pub).n.bitLength() / 8;
        byte[] raw = new byte[1 + 2 * w];
        raw[0] = 4;
        System.arraycopy(fixed(pub.getW().getAffineX(), w), 0, raw, 1, w);
        System.arraycopy(fixed(pub.getW().getAffineY(), w), 0, raw, 1 + w, w);
        if (!validate(raw)) {
            throw new InvalidKeyException("Invalid public point");
        }
        return raw;
    }

    /**
     * Perform ECDH without a key derivation function.
     * @param own local private agreement key
     * @param peer peer public agreement key
     * @return the shared secret for use by the DLMS key derivation function
     * @throws InvalidKeyException if a key or curve is incompatible
     */
    public static byte[] agreement(PrivateKey own, PublicKey peer) throws InvalidKeyException {
        if (!(own instanceof ECPrivateKey) || !(peer instanceof ECPublicKey)
                || curve((ECPrivateKey) own) != curve((ECPublicKey) peer)) {
            throw new InvalidKeyException("Curve mismatch");
        }
        encoded(peer);
        try {
            KeyAgreement engine = KeyAgreement.getInstance("ECDH");
            engine.init(own);
            engine.doPhase(peer, true);
            return engine.generateSecret();
        } catch (NoSuchAlgorithmException ex) {
            throw new InvalidKeyException(ex);
        }
    }


    /**
     * Select the component width for a DLMS security suite.
     * @param suite negotiated suite
     * @return bytes per ECDSA integer
     * @throws IllegalArgumentException if the suite does not support ECDSA
     */
    public static int signatureWidth(SecuritySuite suite) {
        if (suite == SecuritySuite.SUITE_1) {
            return 32;
        }
        if (suite == SecuritySuite.SUITE_2) {
            return 48;
        }
        throw new IllegalArgumentException("Invalid security suite.");
    }

    /**
     * Select the component width from a certificate signature identifier.
     * @param algorithm algorithm declared by the signer
     * @return bytes per ECDSA integer
     * @throws InvalidKeyException for unsupported signature algorithms
     */
    public static int signatureWidth(GXOid algorithm) throws InvalidKeyException {
        if (algorithm == HashAlgorithm.SHA_256_WITH_ECDSA) {
            return 32;
        }
        if (algorithm == HashAlgorithm.SHA_384_WITH_ECDSA) {
            return 48;
        }
        throw new InvalidKeyException("Unsupported signature algorithm");
    }

    /**
     * Check the uncompressed point encoding, coordinate bounds and curve equation.
     * @param key SEC1 encoded P-256 or P-384 key
     * @return true for a valid DLMS point
     */
    public static boolean validate(byte[] key) {
        return key != null && (key.length == 65 ? Curve.P256 : Curve.P384).onCurve(key);
    }

    /**
     * Check both fixed-width signature components against the group order.
     * @param raw concatenated, unsigned r and s
     * @return true if both values are in the interval from one through n minus one
     */
    private static boolean validScalars(byte[] raw) {
        if (raw == null || (raw.length != 64 && raw.length != 96)) {
            return false;
        }
        int width = raw.length / 2;
        BigInteger order = (width == 32 ? Curve.P256 : Curve.P384).n;
        BigInteger r = unsigned(raw, 0, width);
        BigInteger s = unsigned(raw, width, width);
        return r.signum() > 0 && s.signum() > 0 && r.compareTo(order) < 0 && s.compareTo(order) < 0;
    }

    /**
     * Encode a DLMS signature as two minimal positive ASN.1 INTEGER values.
     * @param raw 64 or 96 bytes containing r followed by s
     * @return the canonical DER sequence
     * @throws IllegalArgumentException for invalid lengths or scalar values
     */
    public static byte[] rawToDer(byte[] raw) {
        if (!validScalars(raw)) {
            throw new IllegalArgumentException("Invalid DLMS signature");
        }
        int width = raw.length / 2;
        byte[] a = unsigned(raw, 0, width).toByteArray();
        byte[] b = unsigned(raw, width, width).toByteArray();
        byte[] der = new byte[6 + a.length + b.length];
        der[0] = 48;
        der[1] = (byte) (der.length - 2);
        der[2] = 2;
        der[3] = (byte) a.length;
        System.arraycopy(a, 0, der, 4, a.length);
        der[4 + a.length] = 2;
        der[5 + a.length] = (byte) b.length;
        System.arraycopy(b, 0, der, 6 + a.length, b.length);
        return der;
    }

    /**
     * Decode canonical DER without accepting negative or redundantly padded integers.
     * @param der ECDSA signature sequence
     * @param width component length in bytes, 32 or 48
     * @return the two unsigned integers padded to the selected width
     * @throws IllegalArgumentException for malformed DER or invalid scalar values
     */
    public static byte[] derToRaw(byte[] der, int width) {
        if ((width != 32 && width != 48) || der == null || der.length < 8 || der.length > 8 + 2 * width
                || der[0] != 48 || der[1] != der.length - 2) {
            throw new IllegalArgumentException("Invalid ECDSA sequence");
        }
        int offset = 2;
        byte[] raw = new byte[width * 2];
        for (int i = 0; i < 2; ++i) {
            if (offset + 2 > der.length || der[offset++] != 2) {
                throw new IllegalArgumentException("Invalid DER integer");
            }
            int n = der[offset++] & 255;
            if (n == 0 || n > der.length - offset || der[offset] < 0) {
                throw new IllegalArgumentException("Invalid DER integer");
            }
            if (der[offset] == 0) {
                if (n < 2 || der[offset + 1] >= 0) {
                    throw new IllegalArgumentException("Invalid DER integer");
                }
                ++offset;
                --n;
            }
            if (n > width) {
                throw new IllegalArgumentException("Invalid DER integer");
            }
            System.arraycopy(der, offset, raw, (i + 1) * width - n, n);
            offset += n;
        }
        if (offset != der.length || !validScalars(raw)) {
            throw new IllegalArgumentException("Invalid ECDSA signature");
        }
        return raw;
    }

    /**
     * Create an engine only when the key belongs to the expected DLMS curve.
     * @param key EC signing or verification key
     * @param width expected component length in bytes
     * @return a fresh JCA signature engine
     * @throws InvalidKeyException if the key and expected profile differ
     * @throws SignatureException if the algorithm is unavailable
     */
    private static Signature engine(ECKey key, int width) throws InvalidKeyException, SignatureException {
        if ((width != 32 && width != 48) || curve(key).n.bitLength() != width * 8) {
            throw new InvalidKeyException("Signature curve mismatch");
        }
        try {
            return Signature.getInstance(width == 32 ? "SHA256withECDSA" : "SHA384withECDSA");
        } catch (NoSuchAlgorithmException ex) {
            throw new SignatureException(ex);
        }
    }

    /**
     * Sign the original message for a certificate or PKCS#10 request.
     * @param key private EC key
     * @param width expected component length in bytes
     * @param data message to hash and sign
     * @return a DER signature
     * @throws InvalidKeyException for an incompatible key
     * @throws SignatureException on signing failure
     */
    public static byte[] sign(PrivateKey key, int width, byte[] data) throws InvalidKeyException, SignatureException {
        if (!(key instanceof ECPrivateKey)) {
            throw new InvalidKeyException("Expected an EC private key");
        }
        Signature signer = engine((ECPrivateKey) key, width);
        signer.initSign(key);
        signer.update(data);
        return signer.sign();
    }

    /**
     * Sign DLMS protocol bytes without a DER envelope on the wire.
     * @param key private EC key
     * @param width expected component length in bytes
     * @param data message to hash and sign
     * @return fixed-width r followed by s
     * @throws InvalidKeyException for an incompatible key
     * @throws SignatureException on signing failure
     */
    public static byte[] signRaw(PrivateKey key, int width, byte[] data) throws InvalidKeyException, SignatureException {
        return derToRaw(sign(key, width, data), width);
    }

    /**
     * Verify a canonical DER signature over the original signed bytes.
     * @param key public EC key
     * @param width expected component length in bytes
     * @param data original signed message
     * @param der DER signature
     * @return false on malformed input, a mismatched curve or verification failure
     */
    public static boolean verify(PublicKey key, int width, byte[] data, byte[] der) {
        try {
            derToRaw(der, width);
            return verifyCanonical(key, width, data, der);
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    /**
     * Verify the fixed-width signature carried by DLMS messages.
     * @param key public EC key
     * @param width expected component length in bytes
     * @param data original signed message
     * @param raw concatenated r and s
     * @return true only for the selected curve and a matching signature
     */
    public static boolean verifyRaw(PublicKey key, int width, byte[] data, byte[] raw) {
        if (raw == null || raw.length != 2 * width) {
            return false;
        }
        try {
            return verifyCanonical(key, width, data, rawToDer(raw));
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    /**
     * Verify a checked signature with the JCA provider.
     * @param key peer key
     * @param width expected component length in bytes
     * @param data signed message
     * @param der canonical signature
     * @return true on successful verification
     */
    private static boolean verifyCanonical(PublicKey key, int width, byte[] data, byte[] der) {
        if (!(key instanceof ECPublicKey) || data == null) {
            return false;
        }
        try {
            encoded(key);
            Signature verifier = engine((ECPublicKey) key, width);
            verifier.initVerify(key);
            verifier.update(data);
            return verifier.verify(der);
        } catch (GeneralSecurityException | IllegalArgumentException ex) {
            return false;
        }
    }

    /**
     * Verify a fixed-width certificate signature with the encoded issuer point.
     * @param point uncompressed SEC1 issuer key
     * @param data original TBSCertificate bytes
     * @param raw concatenated r and s
     * @return true if the issuer key and signature are valid
     */
    public static boolean verifyRaw(byte[] point, byte[] data, byte[] raw) {
        if (!validate(point)) {
            return false;
        }
        int width = point.length / 2;
        ECPoint q = new ECPoint(unsigned(point, 1, width), unsigned(point, 1 + width, width));
        ECParameterSpec spec = (width == 32 ? Curve.P256 : Curve.P384).spec;
        try {
            PublicKey key = KeyFactory.getInstance("EC").generatePublic(new ECPublicKeySpec(q, spec));
            return verifyRaw(key, width, data, raw);
        } catch (GeneralSecurityException ex) {
            return false;
        }
    }
}
