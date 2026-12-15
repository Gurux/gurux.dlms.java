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
 * X9 object identifiers.
 */
public enum X9ObjectIdentifier implements GXOid {

    //
    // X9.62
    //
    // ansi-X9-62 OBJECT IDENTIFIER ::= { iso(1) member-body(2)
    // us(840) ansi-x962(10045) }
    //

    /**
     * IdFieldType.
     */
    IdFieldType("1.2.840.10045.1"),
    /**
     * PrimeField
     */
    PrimeField("1.2.840.10045.1"),
    /**
     * Object identifier for characteristic two field (1.2.840.10045.1.2).
     */
    CharacteristicTwoField("1.2.840.10045.1.2"),
    /**
     * Object identifier for gn basis (1.2.840.10045.1.2.3.1).
     */
    GNBasis("1.2.840.10045.1.2.3.1"),
    /**
     * Object identifier for tp basis (1.2.840.10045.1.2.3.2).
     */
    TPBasis("1.2.840.10045.1.2.3.2"),
    /**
     * Object identifier for pp basis (1.2.840.10045.1.2.3.3).
     */
    PPBasis("1.2.840.10045.1.2.3.3"),

    /**
     * Object identifier for ec dsa with sha1 (1.2.840.10045.4.1).
     */
    ECDsaWithSha1("1.2.840.10045.4.1"),

    /**
     * Object identifier for ID ec public key (1.2.840.10045.2.1).
     */
    IdECPublicKey("1.2.840.10045.2.1"),

    /**
     * Object identifier for ec dsa with sha2 (1.2.840.10045.4.3).
     */
    ECDsaWithSha2("1.2.840.10045.4.3"),

    /**
     * Object identifier for ec dsa with sha224 (1.2.840.10045.4.31).
     */
    ECDsaWithSha224("1.2.840.10045.4.31"),
    /**
     * Object identifier for ec dsa with sha256 (1.2.840.10045.4.32).
     */
    ECDsaWithSha256("1.2.840.10045.4.32"),
    /**
     * Object identifier for ec dsa with sha384 (1.2.840.10045.4.33).
     */
    ECDsaWithSha384("1.2.840.10045.4.33"),
    /**
     * Object identifier for ec dsa with sha512 (1.2.840.10045.4.34).
     */
    ECDsaWithSha512("1.2.840.10045.4.34"),

    /**
     * Object identifier for elliptic curve (1.2.840.10045.3).
     */
    EllipticCurve("1.2.840.10045.3"),

    /**
     * Two Curves
     */
    CTwoCurve("1.2.840.10045.3.0"),

    /**
     * Object identifier for c2 pnb163v1 (1.2.840.10045.3.0.1).
     */
    C2Pnb163v1("1.2.840.10045.3.0.1"),
    /**
     * Object identifier for c2 pnb163v2 (1.2.840.10045.3.0.2).
     */
    C2Pnb163v2("1.2.840.10045.3.0.2"),
    /**
     * Object identifier for c2 pnb163v3 (1.2.840.10045.3.0.3).
     */
    C2Pnb163v3("1.2.840.10045.3.0.3"),
    /**
     * Object identifier for c2 pnb176w1 (1.2.840.10045.3.0.4).
     */
    C2Pnb176w1("1.2.840.10045.3.0.4"),
    /**
     * Object identifier for c2 tnb191v1 (1.2.840.10045.3.0.5).
     */
    C2Tnb191v1("1.2.840.10045.3.0.5"),
    /**
     * Object identifier for c2 tnb191v2 (1.2.840.10045.3.0.6).
     */
    C2Tnb191v2("1.2.840.10045.3.0.6"),
    /**
     * Object identifier for c2 tnb191v3 (1.2.840.10045.3.0.7).
     */
    C2Tnb191v3("1.2.840.10045.3.0.7"),
    /**
     * Object identifier for c2 onb191v4 (1.2.840.10045.3.0.8).
     */
    C2Onb191v4("1.2.840.10045.3.0.8"),
    /**
     * Object identifier for c2 onb191v5 (1.2.840.10045.3.0.9).
     */
    C2Onb191v5("1.2.840.10045.3.0.9"),
    /**
     * Object identifier for c2 pnb208w1 (1.2.840.10045.3.0.10).
     */
    C2Pnb208w1("1.2.840.10045.3.0.10"),
    /**
     * Object identifier for c2 tnb239v1 (1.2.840.10045.3.0.11).
     */
    C2Tnb239v1("1.2.840.10045.3.0.11"),
    /**
     * Object identifier for c2 tnb239v2 (1.2.840.10045.3.0.12).
     */
    C2Tnb239v2("1.2.840.10045.3.0.12"),
    /**
     * Object identifier for c2 tnb239v3 (1.2.840.10045.3.0.13).
     */
    C2Tnb239v3("1.2.840.10045.3.0.13"),
    /**
     * Object identifier for c2 onb239v4 (1.2.840.10045.3.0.14).
     */
    C2Onb239v4("1.2.840.10045.3.0.14"),
    /**
     * Object identifier for c2 onb239v5 (1.2.840.10045.3.0.15).
     */
    C2Onb239v5("1.2.840.10045.3.0.15"),
    /**
     * Object identifier for c2 pnb272w1 (1.2.840.10045.3.0.16).
     */
    C2Pnb272w1("1.2.840.10045.3.0.16"),
    /**
     * Object identifier for c2 pnb304w1 (1.2.840.10045.3.0.17).
     */
    C2Pnb304w1("1.2.840.10045.3.0.17"),
    /**
     * Object identifier for c2 tnb359v1 (1.2.840.10045.3.0.18).
     */
    C2Tnb359v1("1.2.840.10045.3.0.18"),
    /**
     * Object identifier for c2 pnb368w1 (1.2.840.10045.3.0.19).
     */
    C2Pnb368w1("1.2.840.10045.3.0.19"),
    /**
     * Object identifier for c2 tnb431r1 (1.2.840.10045.3.0.20).
     */
    C2Tnb431r1("1.2.840.10045.3.0.20"),

    /**
     * Prime
     */
    PrimeCurve("1.2.840.10045.3.1"),
    /**
     * Object identifier for prime192v1 (1.2.840.10045.3.1.1).
     */
    Prime192v1("1.2.840.10045.3.1.1"),
    /**
     * Object identifier for prime192v2 (1.2.840.10045.3.1.2).
     */
    Prime192v2("1.2.840.10045.3.1.2"),
    /** Object identifier for prime192v3 (1.2.840.10045.3.1.3). */
    Prime192v3("1.2.840.10045.3.1.3"),
    /**
     * Object identifier for prime239v1 (1.2.840.10045.3.1.4).
     */
    Prime239v1("1.2.840.10045.3.1.4"),
    /** Object identifier for prime239v2 (1.2.840.10045.3.1.5). */
    Prime239v2("1.2.840.10045.3.1.5"),
    /**
     * Object identifier for prime239v3 (1.2.840.10045.3.1.6).
     */
    Prime239v3("1.2.840.10045.3.1.6"),
    /** Object identifier for prime256v1 (1.2.840.10045.3.1.7). */
    Prime256v1("1.2.840.10045.3.1.7"),

    //
    // DSA
    //
    // dsapublicnumber OBJECT IDENTIFIER ::= { iso(1) member-body(2)
    // us(840) ansi-x957(10040) number-type(4) 1 }
    /**
     * Object identifier for ID dsa (1.2.840.10040.4.1).
     */
    IdDsa("1.2.840.10040.4.1"),

    /**
     * id-dsa-with-sha1 OBJECT IDENTIFIER ::= { iso(1) member-body(2) us(840)
     * x9-57 (10040) x9cm(4) 3 }
     */
    /**
     * Object identifier for ID dsa with sha1 (1.2.840.10040.4.3).
     */
    IdDsaWithSha1("1.2.840.10040.4.3"),

    /**
     * X9.63
     */
    /**
     * Object identifier for x9x63 scheme (1.3.133.16.840.63.0).
     */
    X9x63Scheme("1.3.133.16.840.63.0"),

    /**
     * Object identifier for dh single pass std dh sha1 KDF scheme (1.3.133.16.840.63.0.2).
     */
    DHSinglePassStdDHSha1KdfScheme("1.3.133.16.840.63.0.2"),
    /**
     * Object identifier for dh single pass cofactor dh sha1 KDF scheme (1.3.133.16.840.63.0.3).
     */
    DHSinglePassCofactorDHSha1KdfScheme("1.3.133.16.840.63.0.3"),
    /**
     * Object identifier for mqv single pass sha1 KDF scheme (1.3.133.16.840.63.0.16).
     */
    MqvSinglePassSha1KdfScheme("1.3.133.16.840.63.0.16"),

    /**
     * X9.42
     */
    ansi_x9_42("1.2.840.10046"),

    //
    // Diffie-Hellman
    //
    // dhpublicnumber OBJECT IDENTIFIER ::= { iso(1) member-body(2)
    // us(840) ansi-x942(10046) number-type(2) 1 }
    //
    /**
     * Object identifier for dh public number (1.2.840.10046.2.1).
     */
    DHPublicNumber("1.2.840.10046.2.1"),

    /**
     * Object identifier for x9x42 schemes (1.2.840.10046.2.3).
     */
    X9x42Schemes("1.2.840.10046.2.3"),

    /**
     * Object identifier for dh static (1.2.840.10046.2.3.1).
     */
    DHStatic("1.2.840.10046.2.3.1"),
    /**
     * Object identifier for dh ephem (1.2.840.10046.2.3.2).
     */
    DHEphem("1.2.840.10046.2.3.2"),
    /**
     * Object identifier for dh one flow (1.2.840.10046.2.3.3).
     */
    DHOneFlow("1.2.840.10046.2.3.3"),
    /**
     * Object identifier for dh hybrid1 (1.2.840.10046.2.3.4).
     */
    DHHybrid1("1.2.840.10046.2.3.4"),
    /** Object identifier for dh hybrid2 (1.2.840.10046.2.3.5). */
    DHHybrid2("1.2.840.10046.2.3.5"),
    /**
     * Object identifier for dh hybrid one flow (1.2.840.10046.2.3.6).
     */
    DHHybridOneFlow("1.2.840.10046.2.3.6"),
    /**
     * Object identifier for mqv2 (1.2.840.10046.2.3.7).
     */
    Mqv2("1.2.840.10046.2.3.7"),
    /**
     * Object identifier for mqv1 (1.2.840.10046.2.3.8).
     */
    Mqv1("1.2.840.10046.2.3.8");

    private String value;
    private static java.util.HashMap<String, X9ObjectIdentifier> mappings;

    private static java.util.HashMap<String, X9ObjectIdentifier> getMappings() {
        synchronized (X9ObjectIdentifier.class) {
            if (mappings == null) {
                mappings = new java.util.HashMap<String, X9ObjectIdentifier>();
            }
        }
        return mappings;
    }

    X9ObjectIdentifier(final String mode) {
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
     * @return Matching x9 object identifier constant.
     */
    public static X9ObjectIdentifier forValue(final String value) {
        return getMappings().get(value);
    }
}
