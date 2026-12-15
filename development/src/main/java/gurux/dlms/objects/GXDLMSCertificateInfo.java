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

package gurux.dlms.objects;

import java.math.BigInteger;

import gurux.dlms.objects.enums.CertificateEntity;
import gurux.dlms.objects.enums.CertificateType;

/**
 * Describes a certificate by entity, type, serial number, issuer and subject.
 */
public class GXDLMSCertificateInfo {
    /**
     * Creates a {@code GXDLMSCertificateInfo} with default values.
     */
    public GXDLMSCertificateInfo() {
    }

    /**
     * Used certificate entity.
     */
    private CertificateEntity entity = CertificateEntity.SERVER;

    /**
     * Used certificate type.
     */
    private CertificateType type = CertificateType.DIGITAL_SIGNATURE;

    /**
     * Certificate serial number.
     */
    private BigInteger serialNumber;

    /**
     * Certificate issuer.
     */
    private String issuer;

    /**
     * Raw issuer in ASN1 format.
     */
    private byte[] issuerRaw;

    /**
     * Certificate subject.
     */
    private String subject;

    /**
     * Raw subject in ASN1 format.
     */
    private byte[] subjectRaw;

    /**
     * Certificate subject alt name.
     */
    private String subjectAltName;

    /**
     * Raw subject alt name in ASN1 format.
     */
    private byte[] subjectAltNameRaw;

    /**
     * Returns the entity.
     * @return Used certificate entity.
     */
    public final CertificateEntity getEntity() {
        return entity;
    }

    /**
     * Sets the entity.
     * @param value
     *            Used certificate entity.
     */
    public final void setEntity(final CertificateEntity value) {
        entity = value;
    }

    /**
     * Returns the type.
     * @return Used certificate type.
     */
    public final CertificateType getType() {
        return type;
    }

    /**
     * Sets the type.
     * @param value
     *            Used certificate type.
     */
    public final void setType(final CertificateType value) {
        type = value;
    }

    /**
     * Returns the serial number.
     * @return Certificate serial number.
     */
    public final BigInteger getSerialNumber() {
        return serialNumber;
    }

    /**
     * Sets the serial number.
     * @param value
     *            Certificate serial number.
     */
    public final void setSerialNumber(final BigInteger value) {
        serialNumber = value;
    }

    /**
     * Returns the issuer.
     * @return Certificate issuer.
     */
    public final String getIssuer() {
        return issuer;
    }

    /**
     * Sets the issuer.
     * @param value
     *            Certificate issuer.
     */
    public final void setIssuer(final String value) {
        issuer = value;
    }

    /**
     * Returns the subject.
     * @return Certificate subject.
     */
    public final String getSubject() {
        return subject;
    }

    /**
     * Sets the subject.
     * @param value
     *            Certificate subject.
     */
    public final void setSubject(final String value) {
        subject = value;
    }

    /**
     * Returns the subject alt name.
     * @return Certificate subject alt name.
     */
    public final String getSubjectAltName() {
        return subjectAltName;
    }

    /**
     * Sets the subject alt name.
     * @param value
     *            Certificate subject alt name.
     */
    public final void setSubjectAltName(final String value) {
        subjectAltName = value;
    }

    /**
     * Returns the encoded issuer name.
     * @return Raw Issuer in ASN1 format.
     */
    public byte[] getIssuerRaw() {
        return issuerRaw;
    }

    /**
     * Sets the encoded issuer name.
     * @param value
     *            Raw Issuer in ASN1 format.
     */
    public void setIssuerRaw(final byte[] value) {
        issuerRaw = value;
    }

    /**
     * Returns the encoded subject name.
     * @return Raw subject in ASN1 format.
     */
    public byte[] getSubjectRaw() {
        return subjectRaw;
    }

    /**
     * Sets the encoded subject name.
     * @param value
     *            Raw subject in ASN1 format.
     */
    public void setSubjectRaw(final byte[] value) {
        subjectRaw = value;
    }

    /**
     * Returns the subject alt name raw.
     * @return Raw subject alt name in ASN1 format.
     */
    public byte[] getSubjectAltNameRaw() {
        return subjectAltNameRaw;
    }

    /**
     * Sets the subject alt name raw.
     * @param value
     *            Raw subject alt name in ASN1 format.
     */
    public void setSubjectAltNameRaw(byte[] value) {
        subjectAltNameRaw = value;
    }
}