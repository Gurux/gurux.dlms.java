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

package gurux.dlms.objects;

import static gurux.dlms.objects.GXDLMSDataObjectSupport.*;

import gurux.dlms.*;
import gurux.dlms.enums.*;
import gurux.dlms.objects.enums.*;

import java.security.*;
import java.util.*;

import javax.crypto.*;

/** Certificate role and ASN.1 encoded identity fields. */
public class GXDLMSAttestationCertificate {
    /** Initializes an empty certificate identity. */
    public GXDLMSAttestationCertificate() {}

    /** Certificate role code. */
    private int certificateEntity = 0;

    /**
     * Gets certificate role code.
     *
     * @return Certificate role code.
     */
    public int getCertificateEntity() {
        return certificateEntity;
    }

    /**
     * Sets certificate role code.
     *
     * @param value Certificate role code.
     */
    public void setCertificateEntity(final int value) {
        certificateEntity = value;
    }

    /** ASN.1 encoded serial number. */
    private byte[] serialNumber = new byte[0];

    /**
     * Gets asn.1 encoded serial number.
     *
     * @return ASN.1 encoded serial number.
     */
    public byte[] getSerialNumber() {
        return serialNumber;
    }

    /**
     * Sets asn.1 encoded serial number.
     *
     * @param value ASN.1 encoded serial number.
     */
    public void setSerialNumber(final byte[] value) {
        serialNumber = value;
    }

    /** ASN.1 encoded issuer. */
    private byte[] issuer = new byte[0];

    /**
     * Gets asn.1 encoded issuer.
     *
     * @return ASN.1 encoded issuer.
     */
    public byte[] getIssuer() {
        return issuer;
    }

    /**
     * Sets asn.1 encoded issuer.
     *
     * @param value ASN.1 encoded issuer.
     */
    public void setIssuer(final byte[] value) {
        issuer = value;
    }

    /** ASN.1 encoded subject. */
    private byte[] subject = new byte[0];

    /**
     * Gets asn.1 encoded subject.
     *
     * @return ASN.1 encoded subject.
     */
    public byte[] getSubject() {
        return subject;
    }

    /**
     * Sets asn.1 encoded subject.
     *
     * @param value ASN.1 encoded subject.
     */
    public void setSubject(final byte[] value) {
        subject = value;
    }

    /**
     * Builds the certificate wire structure.
     *
     * @return Four typed certificate fields.
     */
    GXStructure toStructure() {
        return structure(new GXEnum(certificateEntity), serialNumber, issuer, subject);
    }

    /**
     * Parses a certificate wire structure.
     *
     * @param value Four decoded certificate fields.
     * @return Certificate identity.
     */
    static GXDLMSAttestationCertificate fromStructure(final Object value) {
        List<?> fields = list(value);
        GXDLMSAttestationCertificate ret = new GXDLMSAttestationCertificate();
        ret.certificateEntity = number(fields.get(0));
        ret.serialNumber = (byte[]) fields.get(1);
        ret.issuer = (byte[]) fields.get(2);
        ret.subject = (byte[]) fields.get(3);
        return ret;
    }
}
