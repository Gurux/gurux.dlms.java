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

/** Counts SCHC packets, fragments and acknowledgement frames for COSEM class 127. Instances are mutable and are not thread safe. */
public class GXDLMSSchcLpwanDiagnostic extends GXDLMSObject implements IGXDLMSBase {
    /** Gets or sets the number of nonfragmented SCHC packets transmitted by the device. */
    private long packetsTxCounter;
    /** Returns this value.
     * @return number of nonfragmented SCHC packets transmitted by the device. */
    public long getPacketsTxCounter() { return packetsTxCounter; }
    /** Sets this value.
     * @param value number of nonfragmented SCHC packets transmitted by the device. */
    public void setPacketsTxCounter(long value) { packetsTxCounter = value; }

    /** Gets or sets the number of nonfragmented SCHC packets received by the device. */
    private long packetsRxCounter;
    /** Returns this value.
     * @return number of nonfragmented SCHC packets received by the device. */
    public long getPacketsRxCounter() { return packetsRxCounter; }
    /** Sets this value.
     * @param value number of nonfragmented SCHC packets received by the device. */
    public void setPacketsRxCounter(long value) { packetsRxCounter = value; }

    /** Gets or sets the number of SCHC fragments transmitted by the device. */
    private long fragmentsTxCounter;
    /** Returns this value.
     * @return number of SCHC fragments transmitted by the device. */
    public long getFragmentsTxCounter() { return fragmentsTxCounter; }
    /** Sets this value.
     * @param value number of SCHC fragments transmitted by the device. */
    public void setFragmentsTxCounter(long value) { fragmentsTxCounter = value; }

    /** Gets or sets the number of SCHC fragments received by the device. */
    private long fragmentsRxCounter;
    /** Returns this value.
     * @return number of SCHC fragments received by the device. */
    public long getFragmentsRxCounter() { return fragmentsRxCounter; }
    /** Sets this value.
     * @param value number of SCHC fragments received by the device. */
    public void setFragmentsRxCounter(long value) { fragmentsRxCounter = value; }

    /** Gets or sets the number of SCHC acknowledgement frames transmitted by the device. */
    private long ackTxCounter;
    /** Returns this value.
     * @return number of SCHC acknowledgement frames transmitted by the device. */
    public long getAckTxCounter() { return ackTxCounter; }
    /** Sets this value.
     * @param value number of SCHC acknowledgement frames transmitted by the device. */
    public void setAckTxCounter(long value) { ackTxCounter = value; }

    /** Gets or sets the number of SCHC acknowledgement frames received by the device. */
    private long ackRxCounter;
    /** Returns this value.
     * @return number of SCHC acknowledgement frames received by the device. */
    public long getAckRxCounter() { return ackRxCounter; }
    /** Sets this value.
     * @param value number of SCHC acknowledgement frames received by the device. */
    public void setAckRxCounter(long value) { ackRxCounter = value; }
    /** Creates the standard logical-name instance. */
    public GXDLMSSchcLpwanDiagnostic() { this("0.0.25.13.0.255", 0); }
    /** Creates a logical-name instance.
     * @param ln Logical name. */
    public GXDLMSSchcLpwanDiagnostic(String ln) { this(ln, 0); }
    /** Creates an instance.
     * @param ln Logical name.
     * @param sn Short-name base address. */
    public GXDLMSSchcLpwanDiagnostic(String ln, int sn) { super(ObjectType.SCHC_LPWAN_DIAGNOSTIC, ln, sn); }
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
    @Override public Object[] getValues() { return new Object[] { getLogicalName(), packetsTxCounter, packetsRxCounter, fragmentsTxCounter, fragmentsRxCounter, ackTxCounter, ackRxCounter }; }
    /** {@inheritDoc} */
    @Override public int getAttributeCount() { return 7; }
    /** {@inheritDoc} */
    @Override public int getMethodCount() { return 1; }
    /** {@inheritDoc} */
    @Override public int[] getAttributeIndexToRead(boolean all) {
        List<Integer> result = new ArrayList<>();
        if (all || getLogicalName() == null || getLogicalName().isEmpty()) { result.add(1); }
        for (int index = 2; index <= 7; ++index) { if (all || canRead(index)) { result.add(index); } }
        return GXDLMSObjectHelpers.toIntArray(result);
    }
    /** {@inheritDoc} */
    @Override public String[] getNames() { return new String[] { WirelessObjects.text("LogicalName"), WirelessObjects.text("PacketsTxCounter"), WirelessObjects.text("PacketsRxCounter"), WirelessObjects.text("FragmentsTxCounter"), WirelessObjects.text("FragmentsRxCounter"), WirelessObjects.text("AckTxCounter"), WirelessObjects.text("AckRxCounter") }; }
    /** {@inheritDoc} */
    @Override public String[] getMethodNames() { return new String[] { WirelessObjects.text("Reset") }; }
    /** {@inheritDoc} */
    @Override public DataType getDataType(int index) {
        switch (index) {
        case 1: return DataType.OCTET_STRING;
        case 2: return DataType.UINT32;
        case 3: return DataType.UINT32;
        case 4: return DataType.UINT32;
        case 5: return DataType.UINT32;
        case 6: return DataType.UINT32;
        case 7: return DataType.UINT32;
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
        case 2: return new GXUInt32(packetsTxCounter);
        case 3: return new GXUInt32(packetsRxCounter);
        case 4: return new GXUInt32(fragmentsTxCounter);
        case 5: return new GXUInt32(fragmentsRxCounter);
        case 6: return new GXUInt32(ackTxCounter);
        case 7: return new GXUInt32(ackRxCounter);
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public Object getValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 7) { e.setError(ErrorCode.READ_WRITE_DENIED); return null; }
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
        case 2: packetsTxCounter = GXLpwanCodec.uint32(value); break;
        case 3: packetsRxCounter = GXLpwanCodec.uint32(value); break;
        case 4: fragmentsTxCounter = GXLpwanCodec.uint32(value); break;
        case 5: fragmentsRxCounter = GXLpwanCodec.uint32(value); break;
        case 6: ackTxCounter = GXLpwanCodec.uint32(value); break;
        case 7: ackRxCounter = GXLpwanCodec.uint32(value); break;
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public void setValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 7) { e.setError(ErrorCode.READ_WRITE_DENIED); return; }
        try { assign(e.getIndex(), e.getValue()); } catch (RuntimeException ex) { e.setError(ErrorCode.UNMATCHED_TYPE); }
    }
    /** {@inheritDoc} */
    @Override public byte[] invoke(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() == 1 && GXLpwanCodec.isResetParameter(e.getParameters())) {
            packetsTxCounter = 0;
            packetsRxCounter = 0;
            fragmentsTxCounter = 0;
            fragmentsRxCounter = 0;
            ackTxCounter = 0;
            ackRxCounter = 0;
        } else { e.setError(ErrorCode.READ_WRITE_DENIED); }
        return null;
    }
    /** {@inheritDoc} */
    @Override public void load(GXXmlReader reader) throws XMLStreamException {
        assign(2, reader.readElementContentAsObject("PacketsTxCounter", null, null, 0));
        assign(3, reader.readElementContentAsObject("PacketsRxCounter", null, null, 0));
        assign(4, reader.readElementContentAsObject("FragmentsTxCounter", null, null, 0));
        assign(5, reader.readElementContentAsObject("FragmentsRxCounter", null, null, 0));
        assign(6, reader.readElementContentAsObject("AckTxCounter", null, null, 0));
        assign(7, reader.readElementContentAsObject("AckRxCounter", null, null, 0));
    }
    /** {@inheritDoc} */
    @Override public void save(GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementObject("PacketsTxCounter", getNativeValue(2), getDataType(2), getDataType(2));
        writer.writeElementObject("PacketsRxCounter", getNativeValue(3), getDataType(3), getDataType(3));
        writer.writeElementObject("FragmentsTxCounter", getNativeValue(4), getDataType(4), getDataType(4));
        writer.writeElementObject("FragmentsRxCounter", getNativeValue(5), getDataType(5), getDataType(5));
        writer.writeElementObject("AckTxCounter", getNativeValue(6), getDataType(6), getDataType(6));
        writer.writeElementObject("AckRxCounter", getNativeValue(7), getDataType(7), getDataType(7));
    }
    /** {@inheritDoc} */
    @Override public void postLoad(GXXmlReader reader) { }
}
