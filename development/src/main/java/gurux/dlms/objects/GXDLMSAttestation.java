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
import gurux.dlms.internal.GXCommon;
import gurux.dlms.objects.enums.*;

import java.security.*;
import java.util.*;

import javax.crypto.*;
import javax.xml.stream.XMLStreamException;

/** Certificate identities and evidence used to verify device authenticity. */
public class GXDLMSAttestation extends GXDLMSObject implements IGXDLMSBase {
    /** Initializes standard protocol defaults. */
    public GXDLMSAttestation() {
        this("0.0.43.3.0.255", 0);
    }

    /**
     * Initializes an object with a logical name.
     *
     * @param ln Six-component logical name.
     */
    public GXDLMSAttestation(final String ln) {
        this(ln, 0);
    }

    /**
     * Initializes an object with logical and short names.
     *
     * @param ln Six-component logical name.
     * @param sn Short-name address.
     */
    public GXDLMSAttestation(final String ln, final int sn) {
        super(ObjectType.ATTESTATION, ln, sn);
    }

    /** {@inheritDoc} */
    @Override
    public int getAttributeCount() {
        return 4;
    }

    /** {@inheritDoc} */
    @Override
    public int getMethodCount() {
        return 1;
    }

    /** {@inheritDoc} */
    @Override
    public int[] getAttributeIndexToRead(final boolean all) {
        List<Integer> values = new ArrayList<Integer>();
        for (int i = 1; i <= getAttributeCount(); ++i) {
            if (all
                    || (i == 1
                            ? getLogicalName() == null || getLogicalName().isEmpty()
                            : canRead(i))) {
                values.add(i);
            }
        }
        return GXDLMSObjectHelpers.toIntArray(values);
    }

    /** {@inheritDoc} */
    @Override
    public DataType getDataType(final int index) {
        switch (index) {
            case 1:
                return DataType.OCTET_STRING;
            case 2:
                return DataType.OCTET_STRING;
            case 3:
                return DataType.ARRAY;
            case 4:
                return DataType.OCTET_STRING;
            default:
                throw new IllegalArgumentException(message("invalidIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        return labels(
                "logicalName", "attestationToken", "certificates", "qualificationDeclaration");
    }

    /** {@inheritDoc} */
    @Override
    public String[] getMethodNames() {
        return labels("generateAttestationToken");
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {}

    /** CMS SignedData attestation token. */
    private byte[] attestationToken = new byte[0];

    /**
     * Gets cms signeddata attestation token.
     *
     * @return CMS SignedData attestation token.
     */
    public byte[] getAttestationToken() {
        return attestationToken;
    }

    /**
     * Sets cms signeddata attestation token.
     *
     * @param value CMS SignedData attestation token.
     */
    public void setAttestationToken(final byte[] value) {
        attestationToken = value;
    }

    /** Available certificate identities. */
    private List<GXDLMSAttestationCertificate> certificates =
            new ArrayList<GXDLMSAttestationCertificate>();

    /**
     * Gets available certificate identities.
     *
     * @return Available certificate identities.
     */
    public List<GXDLMSAttestationCertificate> getCertificates() {
        return certificates;
    }

    /**
     * Sets available certificate identities.
     *
     * @param value Available certificate identities.
     */
    public void setCertificates(final List<GXDLMSAttestationCertificate> value) {
        certificates = value;
    }

    /** CMS qualification declaration. */
    private byte[] qualificationDeclaration = new byte[0];

    /**
     * Gets cms qualification declaration.
     *
     * @return CMS qualification declaration.
     */
    public byte[] getQualificationDeclaration() {
        return qualificationDeclaration;
    }

    /**
     * Sets cms qualification declaration.
     *
     * @param value CMS qualification declaration.
     */
    public void setQualificationDeclaration(final byte[] value) {
        qualificationDeclaration = value;
    }

    /**
     * Requests a token bound to the verifier challenge.
     *
     * @param client Client encoding the request.
     * @param data Unique verifier challenge octets.
     * @return Encoded action request frames.
     * @throws InvalidKeyException Invalid security key.
     * @throws NoSuchAlgorithmException Unavailable security algorithm.
     * @throws NoSuchPaddingException Unavailable cipher padding.
     * @throws InvalidAlgorithmParameterException Invalid cipher parameters.
     * @throws IllegalBlockSizeException Invalid cipher block size.
     * @throws BadPaddingException Invalid cipher padding data.
     * @throws SignatureException Signature generation failed.
     */
    public byte[][] generateAttestationToken(final GXDLMSClient client, final byte[] data)
            throws InvalidKeyException,
                    NoSuchAlgorithmException,
                    NoSuchPaddingException,
                    InvalidAlgorithmParameterException,
                    IllegalBlockSizeException,
                    BadPaddingException,
                    SignatureException {
        return client.method(this, 1, data, DataType.OCTET_STRING);
    }

    /**
     * Builds the certificate array.
     *
     * @return Typed certificate array.
     */
    private GXArray certificateValues() {
        GXArray ret = new GXArray();
        if (certificates != null) {
            for (GXDLMSAttestationCertificate item : certificates) {
                ret.add(item.toStructure());
            }
        }
        return ret;
    }

    /**
     * Updates certificate identities.
     *
     * @param value Decoded certificate array.
     */
    private void decodeCertificates(final Object value) {
        certificates = new ArrayList<GXDLMSAttestationCertificate>();
        for (Object item : list(value)) {
            certificates.add(GXDLMSAttestationCertificate.fromStructure(item));
        }
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        return new Object[] {
            getLogicalName(), attestationToken, certificates, qualificationDeclaration
        };
    }

    /** {@inheritDoc} */
    @Override
    public Object getValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        switch (e.getIndex()) {
            case 1:
                return GXCommon.logicalNameToBytes(getLogicalName());
            case 2:
                return attestationToken;
            case 3:
                return encode(settings, DataType.ARRAY, certificateValues());
            case 4:
                return qualificationDeclaration;
            default:
                e.setError(ErrorCode.READ_WRITE_DENIED);
                return null;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void setValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        switch (e.getIndex()) {
            case 1:
                setLogicalName(GXCommon.toLogicalName(e.getValue()));
                break;
            case 2:
                attestationToken = (byte[]) e.getValue();
                break;
            case 3:
                decodeCertificates(e.getValue());
                break;
            case 4:
                qualificationDeclaration = (byte[]) e.getValue();
                break;
            default:
                e.setError(ErrorCode.READ_WRITE_DENIED);
                break;
        }
    }

    /** {@inheritDoc} */
    @Override
    public byte[] invoke(final GXDLMSSettings settings, final ValueEventArgs e) {
        e.setError(ErrorCode.READ_WRITE_DENIED);
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        attestationToken =
                GXCommon.hexToBytes(reader.readElementContentAsString("AttestationToken"));
        decodeCertificates(
                reader.readElementContentAsObject("Certificates", new GXArray(), null, 0));
        qualificationDeclaration =
                GXCommon.hexToBytes(reader.readElementContentAsString("QualificationDeclaration"));
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("AttestationToken", GXCommon.toHex(attestationToken, false));
        writer.writeElementObject("Certificates", certificateValues());
        writer.writeElementString(
                "QualificationDeclaration", GXCommon.toHex(qualificationDeclaration, false));
    }
}
