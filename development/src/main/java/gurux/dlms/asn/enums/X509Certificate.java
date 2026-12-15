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
 * x509 Certificate.
 */
public enum X509Certificate {
    /**
     * Object identifier for unknown (2.5.29.1).
     */
    UNKNOWN(""),
    /** Object identifier for old authority key identifier (2.5.29.1). */
    OLD_AUTHORITY_KEY_IDENTIFIER("2.5.29.1"),
    /**
     * Object identifier for old primary key attributes (2.5.29.2).
     */
    OLD_PRIMARY_KEY_ATTRIBUTES("2.5.29.2"),
    /** Object identifier for certificate policies (2.5.29.3). */
    CERTIFICATE_POLICIES("2.5.29.3"),
    /**
     * Object identifier for primary key usage restriction (2.5.29.4).
     */
    PRIMARY_KEY_USAGE_RESTRICTION("2.5.29.4"),
    /**
     * Object identifier for subject directory attributes (2.5.29.9).
     */
    SUBJECT_DIRECTORY_ATTRIBUTES("2.5.29.9"),
    /**
     * Object identifier for subject key identifier (2.5.29.14).
     */
    SUBJECT_KEY_IDENTIFIER("2.5.29.14"),
    /** Object identifier for key usage (2.5.29.15). */
    KEY_USAGE("2.5.29.15"),
    /**
     * Object identifier for private key usage period (2.5.29.16).
     */
    PRIVATE_KEY_USAGE_PERIOD("2.5.29.16"),
    /**
     * Object identifier for subject alternative name (2.5.29.17).
     */
    SUBJECT_ALTERNATIVE_NAME("2.5.29.17"),
    /** Object identifier for issuer alternative name (2.5.29.18). */
    ISSUER_ALTERNATIVE_NAME("2.5.29.18"),
    /**
     * Object identifier for basic constraints (2.5.29.19).
     */
    BASIC_CONSTRAINTS("2.5.29.19"),
    /** Object identifier for crl number (2.5.29.20). */
    CRL_NUMBER("2.5.29.20"),
    /**
     * Object identifier for reason code (2.5.29.21).
     */
    REASON_CODE("2.5.29.21"),
    /** Object identifier for hold instruction code (2.5.29.23). */
    HOLD_INSTRUCTION_CODE("2.5.29.23"),
    /**
     * Object identifier for invalidity date (2.5.29.24).
     */
    INVALIDITY_DATE("2.5.29.24"),
    /** Object identifier for delta crl indicator (2.5.29.27). */
    DELTA_CRL_INDICATOR("2.5.29.27"),
    /**
     * Object identifier for issuing distribution point (2.5.29.28).
     */
    ISSUING_DISTRIBUTION_POINT("2.5.29.28"),
    /** Object identifier for certificate issuer (2.5.29.29). */
    CERTIFICATE_ISSUER("2.5.29.29"),
    /**
     * Object identifier for name constraints (2.5.29.30).
     */
    NAME_CONSTRAINTS("2.5.29.30"),
    /** Object identifier for crl distribution points (2.5.29.31). */
    CRL_DISTRIBUTION_POINTS("2.5.29.31"),
    /**
     * Object identifier for certificate policies 2 (2.5.29.32).
     */
    CERTIFICATE_POLICIES_2("2.5.29.32"),
    /** Object identifier for policy mappings (2.5.29.33). */
    POLICY_MAPPINGS("2.5.29.33"),
    /**
     * Object identifier for authority key identifier (2.5.29.35).
     */
    AUTHORITY_KEY_IDENTIFIER("2.5.29.35"),
    /** Object identifier for policy constraints (2.5.29.36). */
    POLICY_CONSTRAINTS("2.5.29.36"),
    /**
     * Object identifier for extended key usage (2.5.29.37).
     */
    EXTENDED_KEY_USAGE("2.5.29.37"),
    /** Object identifier for freshest crl (2.5.29.46). */
    FRESHEST_CRL("2.5.29.46");

    private String value;
    private static java.util.HashMap<String, X509Certificate> mappings;

    private static java.util.HashMap<String, X509Certificate> getMappings() {
        synchronized (X509Certificate.class) {
            if (mappings == null) {
                mappings = new java.util.HashMap<String, X509Certificate>();
            }
        }
        return mappings;
    }

    X509Certificate(final String mode) {
        value = mode;
        getMappings().put(new String(mode), this);
    }

    /**
     * Get string value for enum.
     * @return Encoded value.
     */
    public final String getValue() {
        return value;
    }

    /**
     * Convert string for enum value.
     * @param value Encoded value to look up.
     * @return Matching X.509 certificate constant.
     */
    public static X509Certificate forValue(final String value) {
        X509Certificate ret = getMappings().get(value);
        if (ret == null) {
            ret = X509Certificate.UNKNOWN;
        }
        return ret;
    }
}
