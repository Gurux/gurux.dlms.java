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

import java.util.ArrayList;
import java.util.List;
import gurux.dlms.*;
import gurux.dlms.enums.*;
import gurux.dlms.internal.GXCommon;
import gurux.dlms.objects.enums.*;
import java.security.*;
import javax.crypto.*;
import javax.xml.stream.XMLStreamException;

/** Reports RPL topology version, node rank, root identity and routing mode for COSEM class 97. Instances are mutable and are not thread safe. */
public class GXDLMSRplDiagnostic extends GXDLMSObject implements IGXDLMSBase {
    /** Gets or sets the RPL instance identifier: 0 through 127 are global and 128 through 191 are local. */
    private short rplInstanceId = 191;
    /** Returns this value.
     * @return RPL instance identifier: 0 through 127 are global and 128 through 191 are local. */
    public short getRplInstanceId() { return rplInstanceId; }
    /** Sets this value.
     * @param value RPL instance identifier: 0 through 127 are global and 128 through 191 are local. */
    public void setRplInstanceId(short value) { rplInstanceId = value; }

    /** Gets or sets the eight-bit topology version number issued by the DODAG root. */
    private short dodagVersionNumber;
    /** Returns this value.
     * @return eight-bit topology version number issued by the DODAG root. */
    public short getDodagVersionNumber() { return dodagVersionNumber; }
    /** Sets this value.
     * @param value eight-bit topology version number issued by the DODAG root. */
    public void setDodagVersionNumber(short value) { dodagVersionNumber = value; }

    /** Gets or sets the signed COSEM long value reporting the node rank in its DODAG. */
    private short dodagRank;
    /** Returns this value.
     * @return signed COSEM long value reporting the node rank in its DODAG. */
    public short getDodagRank() { return dodagRank; }
    /** Sets this value.
     * @param value signed COSEM long value reporting the node rank in its DODAG. */
    public void setDodagRank(short value) { dodagRank = value; }

    /** Gets or sets whether the advertised DODAG satisfies the application-defined routing goal. */
    private boolean grounded;
    /** Returns this value.
     * @return Gets or sets whether the advertised DODAG satisfies the application-defined routing goal. */
    public boolean isGrounded() { return grounded; }
    /** Sets this value.
     * @param value Gets or sets whether the advertised DODAG satisfies the application-defined routing goal. */
    public void setGrounded(boolean value) { grounded = value; }

    /** Gets or sets the downward-route storage and multicast support provisioned by the RPL root. */
    private RplModeOfOperation modeOfOperation = RplModeOfOperation.values()[0];
    /** Returns this value.
     * @return downward-route storage and multicast support provisioned by the RPL root. */
    public RplModeOfOperation getModeOfOperation() { return modeOfOperation; }
    /** Sets this value.
     * @param value downward-route storage and multicast support provisioned by the RPL root. */
    public void setModeOfOperation(RplModeOfOperation value) { modeOfOperation = value; }

    /** Gets or sets the root preference from zero, least preferred, through seven, most preferred. */
    private short dodagPreference;
    /** Returns this value.
     * @return root preference from zero, least preferred, through seven, most preferred. */
    public short getDodagPreference() { return dodagPreference; }
    /** Sets this value.
     * @param value root preference from zero, least preferred, through seven, most preferred. */
    public void setDodagPreference(short value) { dodagPreference = value; }

    /** Gets or sets the eight-bit DTSN used to maintain downward routes. */
    private short dodagDestinationAdvertisementTriggerSequenceNumber;
    /** Returns this value.
     * @return eight-bit DTSN used to maintain downward routes. */
    public short getDodagDestinationAdvertisementTriggerSequenceNumber() { return dodagDestinationAdvertisementTriggerSequenceNumber; }
    /** Sets this value.
     * @param value eight-bit DTSN used to maintain downward routes. */
    public void setDodagDestinationAdvertisementTriggerSequenceNumber(short value) { dodagDestinationAdvertisementTriggerSequenceNumber = value; }

    /** Gets or sets the sixteen-octet routable IPv6 address uniquely identifying the DODAG root. */
    private byte[] dodagId = new byte[0];
    /** Returns this value.
     * @return sixteen-octet routable IPv6 address uniquely identifying the DODAG root. */
    public byte[] getDodagId() { return dodagId; }
    /** Sets this value.
     * @param value sixteen-octet routable IPv6 address uniquely identifying the DODAG root. */
    public void setDodagId(byte[] value) { dodagId = value; }
    /** Creates the standard logical-name instance. */
    public GXDLMSRplDiagnostic() { this("0.0.34.2.0.255", 0); }
    /** Creates a logical-name instance.
     * @param ln Logical name. */
    public GXDLMSRplDiagnostic(String ln) { this(ln, 0); }
    /** Creates an instance.
     * @param ln Logical name.
     * @param sn Short-name base address. */
    public GXDLMSRplDiagnostic(String ln, int sn) { super(ObjectType.RPL_DIAGNOSTIC, ln, sn); }
    /** Builds the reset action request.
     * @param client Encoding client.
     * @return Request frames.
     *
     * @throws InvalidKeyException If request security encoding fails.
     *
     * @throws NoSuchAlgorithmException If request security encoding fails.
     *
     * @throws NoSuchPaddingException If request security encoding fails.
     *
     * @throws InvalidAlgorithmParameterException If request security encoding fails.
     *
     * @throws IllegalBlockSizeException If request security encoding fails.
     *
     * @throws BadPaddingException If request security encoding fails.
     *
     * @throws SignatureException If request security encoding fails.
     */
    public byte[][] reset(GXDLMSClient client) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException, SignatureException {
        return client.method(this, 1, 0, DataType.INT8);
    }
    /** {@inheritDoc} */
    @Override public Object[] getValues() { return new Object[] { getLogicalName(), rplInstanceId, dodagVersionNumber, dodagRank, grounded, modeOfOperation, dodagPreference, dodagDestinationAdvertisementTriggerSequenceNumber, dodagId }; }
    /** {@inheritDoc} */
    @Override public int getAttributeCount() { return 9; }
    /** {@inheritDoc} */
    @Override public int getMethodCount() { return 1; }
    /** {@inheritDoc} */
    @Override public int[] getAttributeIndexToRead(boolean all) {
        List<Integer> result = new ArrayList<>();
        if (all || getLogicalName() == null || getLogicalName().isEmpty()) { result.add(1); }
        for (int index = 2; index <= 9; ++index) { if (all || canRead(index)) { result.add(index); } }
        return GXDLMSObjectHelpers.toIntArray(result);
    }
    /** {@inheritDoc} */
    @Override public String[] getNames() { return new String[] { WirelessObjects.text("LogicalName"), WirelessObjects.text("RplInstanceId"), WirelessObjects.text("DodagVersionNumber"), WirelessObjects.text("DodagRank"), WirelessObjects.text("Grounded"), WirelessObjects.text("ModeOfOperation"), WirelessObjects.text("DodagPreference"), WirelessObjects.text("DodagDestinationAdvertisementTriggerSequenceNumber"), WirelessObjects.text("DodagId") }; }
    /** {@inheritDoc} */
    @Override public String[] getMethodNames() { return new String[] { WirelessObjects.text("Reset") }; }
    /** {@inheritDoc} */
    @Override public DataType getDataType(int index) {
        switch (index) {
        case 1: return DataType.OCTET_STRING;
        case 2: return DataType.UINT8;
        case 3: return DataType.UINT8;
        case 4: return DataType.INT16;
        case 5: return DataType.BOOLEAN;
        case 6: return DataType.ENUM;
        case 7: return DataType.UINT8;
        case 8: return DataType.UINT8;
        case 9: return DataType.OCTET_STRING;
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** Returns a typed AXDR attribute.
     * @param index Attribute index.
     * @return Native value.
     * @throws IllegalArgumentException If the index is invalid. */
    private Object getNativeValue(int index) {
        switch (index) {
        case 1: return GXCommon.logicalNameToBytes(getLogicalName());
        case 2: return new GXUInt8(rplInstanceId);
        case 3: return new GXUInt8(dodagVersionNumber);
        case 4: return dodagRank;
        case 5: return grounded;
        case 6: return new GXEnum(modeOfOperation.getValue());
        case 7: return new GXUInt8(dodagPreference);
        case 8: return new GXUInt8(dodagDestinationAdvertisementTriggerSequenceNumber);
        case 9: return dodagId;
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public Object getValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 9) { e.setError(ErrorCode.READ_WRITE_DENIED); return null; }
        Object value = getNativeValue(e.getIndex());
        DataType type = getDataType(e.getIndex());
        if (type == DataType.ARRAY || type == DataType.STRUCTURE) { e.setByteArray(true); return GXLpwanCodec.encode(settings, type, value); }
        return value;
    }
    /** Assigns a decoded attribute.
     * @param index Attribute index.
     * @param value Decoded value.
     * @throws IllegalArgumentException For invalid fields. */
    private void assign(int index, Object value) {
        switch (index) {
        case 1: setLogicalName(GXCommon.toLogicalName(value)); break;
        case 2: rplInstanceId = GXLpwanCodec.uint8(value); break;
        case 3: dodagVersionNumber = GXLpwanCodec.uint8(value); break;
        case 4: dodagRank = GXLpwanCodec.int16(value); break;
        case 5: grounded = GXLpwanCodec.bool(value); break;
        case 6: modeOfOperation = RplModeOfOperation.forValue(GXLpwanCodec.uint8(value)); break;
        case 7: dodagPreference = GXLpwanCodec.uint8(value); break;
        case 8: dodagDestinationAdvertisementTriggerSequenceNumber = GXLpwanCodec.uint8(value); break;
        case 9: dodagId = GXLpwanCodec.octets(value); break;
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public void setValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 9) { e.setError(ErrorCode.READ_WRITE_DENIED); return; }
        try { assign(e.getIndex(), e.getValue()); } catch (RuntimeException ex) { e.setError(ErrorCode.UNMATCHED_TYPE); }
    }
    /** {@inheritDoc} */
    @Override public byte[] invoke(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() == 1 && GXLpwanCodec.isResetParameter(e.getParameters())) {
            rplInstanceId = 191;
            dodagVersionNumber = 0;
            dodagRank = 0;
            grounded = false;
            modeOfOperation = RplModeOfOperation.values()[0];
            dodagPreference = 0;
            dodagDestinationAdvertisementTriggerSequenceNumber = 0;
            dodagId = new byte[0];
        } else { e.setError(ErrorCode.READ_WRITE_DENIED); }
        return null;
    }
    /** {@inheritDoc} */
    @Override public void load(GXXmlReader reader) throws XMLStreamException {
        assign(2, reader.readElementContentAsObject("RplInstanceId", null, null, 0));
        assign(3, reader.readElementContentAsObject("DodagVersionNumber", null, null, 0));
        assign(4, reader.readElementContentAsObject("DodagRank", null, null, 0));
        assign(5, reader.readElementContentAsObject("Grounded", null, null, 0));
        assign(6, reader.readElementContentAsObject("ModeOfOperation", null, null, 0));
        assign(7, reader.readElementContentAsObject("DodagPreference", null, null, 0));
        assign(8, reader.readElementContentAsObject("DodagDestinationAdvertisementTriggerSequenceNumber", null, null, 0));
        assign(9, reader.readElementContentAsObject("DodagId", null, null, 0));
    }
    /** {@inheritDoc} */
    @Override public void save(GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementObject("RplInstanceId", getNativeValue(2), getDataType(2), getDataType(2));
        writer.writeElementObject("DodagVersionNumber", getNativeValue(3), getDataType(3), getDataType(3));
        writer.writeElementObject("DodagRank", getNativeValue(4), getDataType(4), getDataType(4));
        writer.writeElementObject("Grounded", getNativeValue(5), getDataType(5), getDataType(5));
        writer.writeElementObject("ModeOfOperation", getNativeValue(6), getDataType(6), getDataType(6));
        writer.writeElementObject("DodagPreference", getNativeValue(7), getDataType(7), getDataType(7));
        writer.writeElementObject("DodagDestinationAdvertisementTriggerSequenceNumber", getNativeValue(8), getDataType(8), getDataType(8));
        writer.writeElementObject("DodagId", getNativeValue(9), getDataType(9), getDataType(9));
    }
    /** {@inheritDoc} */
    @Override public void postLoad(GXXmlReader reader) { }
}
