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
 * Hash algorithms.
 */
public enum HashAlgorithm implements GXOid {

    /**
     * SHA1 RSA.
     */
    SHA1_RSA("1.2.840.113549.1.1.5"),
    /**
     * Object identifier for md5 RSA (1.2.840.113549.1.1.4).
     */
    MD5_RSA("1.2.840.113549.1.1.4"),
    /**
     * Object identifier for sha1 dsa (1.2.840.10040.4.3).
     */
    SHA1_DSA("1.2.840.10040.4.3"),
    /**
     * Object identifier for sha1 RSA 1 (1.3.14.3.2.29).
     */
    SHA1_RSA_1("1.3.14.3.2.29"),
    /**
     * Object identifier for SHA RSA (1.3.14.3.2.15).
     */
    SHA_RSA("1.3.14.3.2.15"),
    /**
     * Object identifier for md5 RSA 1 (1.3.14.3.2.3).
     */
    MD5_RSA_1("1.3.14.3.2.3"),
    /**
     * Object identifier for md2 RSA 1 (1.2.840.113549.1.1.2).
     */
    MD2_RSA_1("1.2.840.113549.1.1.2"),

    /**
     * Object identifier for md4 RSA (1.2.840.113549.1.1.3).
     */
    MD4_RSA("1.2.840.113549.1.1.3"),

    /**
     * Object identifier for md4 RSA 1 (1.3.14.3.2.2).
     */
    MD4_RSA_1("1.3.14.3.2.2"),

    /**
     * Object identifier for md4 RSA 2 (1.3.14.3.2.4).
     */
    MD4_RSA_2("1.3.14.3.2.4"),

    /**
     * Object identifier for md2 RSA (1.3.14.7.2.3.1).
     */
    MD2_RSA("1.3.14.7.2.3.1"),

    /**
     * Object identifier for sha1 dsa 1 (1.3.14.3.2.13).
     */
    SHA1_DSA_1("1.3.14.3.2.13"),
    /**
     * Object identifier for dsa sha1 (1.3.14.3.2.27).
     */
    DSA_SHA1("1.3.14.3.2.27"),

    /**
     * Object identifier for mosaic updated sig (2.16.840.1.101.2.1.1.19).
     */
    MOSAIC_UPDATED_SIG("2.16.840.1.101.2.1.1.19"),
    /**
     * Object identifier for sha1 no sign (1.3.14.3.2.26).
     */
    SHA1_NO_SIGN("1.3.14.3.2.26"),
    /**
     * Object identifier for md5 no sign (1.2.840.113549.2.5).
     */
    MD5_NO_SIGN("1.2.840.113549.2.5"),
    /**
     * Object identifier for SHA 256 no sign (2.16.840.1.101.3.4.2.1).
     */
    SHA_256_NO_SIGN("2.16.840.1.101.3.4.2.1"),
    /**
     * Object identifier for SHA 384 no sign (2.16.840.1.101.3.4.2.2).
     */
    SHA_384_NO_SIGN("2.16.840.1.101.3.4.2.2"),
    /**
     * Object identifier for SHA 512 no sign (2.16.840.1.101.3.4.2.3).
     */
    SHA_512_NO_SIGN("2.16.840.1.101.3.4.2.3"),
    /**
     * Object identifier for SHA 256 RSA (1.2.840.113549.1.1.11).
     */
    SHA_256_RSA("1.2.840.113549.1.1.11"),
    /**
     * Object identifier for SHA 384 RSA (1.2.840.113549.1.1.12).
     */
    SHA_384_RSA("1.2.840.113549.1.1.12"),
    /**
     * Object identifier for SHA 512 RSA (1.2.840.113549.1.1.13).
     */
    SHA_512_RSA("1.2.840.113549.1.1.13"),
    /**
     * Object identifier for RSA ssa pss (1.2.840.113549.1.1.10).
     */
    RSA_SSA_PSS("1.2.840.113549.1.1.10"),

    /**
     * Object identifier for SHA 1 with ecdsa (1.2.840.10045.4.1).
     */
    SHA_1_WITH_ECDSA("1.2.840.10045.4.1"),

    /**
     * Object identifier for SHA 256 with ecdsa (1.2.840.10045.4.3.2).
     */
    SHA_256_WITH_ECDSA("1.2.840.10045.4.3.2"),
    /**
     * Object identifier for SHA 384 with ecdsa (1.2.840.10045.4.3.3).
     */
    SHA_384_WITH_ECDSA("1.2.840.10045.4.3.3"),
    /**
     * Object identifier for SHA 512 with ecdsa (1.2.840.10045.4.3.4).
     */
    SHA_512_WITH_ECDSA("1.2.840.10045.4.3.4"),
    /**
     * Object identifier for specified ecdsa (1.2.840.10045.4.3).
     */
    SPECIFIED_ECDSA("1.2.840.10045.4.3");

    private String value;
    private static java.util.HashMap<String, HashAlgorithm> mappings;

    private static java.util.HashMap<String, HashAlgorithm> getMappings() {
        synchronized (HashAlgorithm.class) {
            if (mappings == null) {
                mappings = new java.util.HashMap<String, HashAlgorithm>();
            }
        }
        return mappings;
    }

    HashAlgorithm(final String mode) {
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
     * @return Matching hash algorithm constant.
     */
    public static HashAlgorithm forValue(final String value) {
        return getMappings().get(value);
    }
}
