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

/** Reports LoRaWAN 1.0.3 frame counters, MAC faults and recent downlink radio quality for COSEM class 129. Instances are mutable and are not thread safe. */
public class GXDLMSLoRaWanDiagnostic extends GXDLMSObject implements IGXDLMSBase {
    /** Gets or sets the vendor-defined fault-condition code reported by the modem. */
    private short internalErrorCode;
    /** Returns this value.
     * @return vendor-defined fault-condition code reported by the modem. */
    public short getInternalErrorCode() { return internalErrorCode; }
    /** Sets this value.
     * @param value vendor-defined fault-condition code reported by the modem. */
    public void setInternalErrorCode(short value) { internalErrorCode = value; }

    /** Gets or sets the number of unconfirmed frames sent by the device. */
    private long outFramesUnconfirmedCounter;
    /** Returns this value.
     * @return number of unconfirmed frames sent by the device. */
    public long getOutFramesUnconfirmedCounter() { return outFramesUnconfirmedCounter; }
    /** Sets this value.
     * @param value number of unconfirmed frames sent by the device. */
    public void setOutFramesUnconfirmedCounter(long value) { outFramesUnconfirmedCounter = value; }

    /** Gets or sets the number of confirmed frames sent by the device. */
    private long outFramesConfirmedCounter;
    /** Returns this value.
     * @return number of confirmed frames sent by the device. */
    public long getOutFramesConfirmedCounter() { return outFramesConfirmedCounter; }
    /** Sets this value.
     * @param value number of confirmed frames sent by the device. */
    public void setOutFramesConfirmedCounter(long value) { outFramesConfirmedCounter = value; }

    /** Gets or sets the number of unconfirmed frames received by the device. */
    private long inFramesUnconfirmedCounter;
    /** Returns this value.
     * @return number of unconfirmed frames received by the device. */
    public long getInFramesUnconfirmedCounter() { return inFramesUnconfirmedCounter; }
    /** Sets this value.
     * @param value number of unconfirmed frames received by the device. */
    public void setInFramesUnconfirmedCounter(long value) { inFramesUnconfirmedCounter = value; }

    /** Gets or sets the number of confirmed frames received by the device. */
    private long inFramesConfirmedCounter;
    /** Returns this value.
     * @return number of confirmed frames received by the device. */
    public long getInFramesConfirmedCounter() { return inFramesConfirmedCounter; }
    /** Sets this value.
     * @param value number of confirmed frames received by the device. */
    public void setInFramesConfirmedCounter(long value) { inFramesConfirmedCounter = value; }

    /** Gets or sets the number of MAC commands received from the network. */
    private long inMacCommandCounter;
    /** Returns this value.
     * @return number of MAC commands received from the network. */
    public long getInMacCommandCounter() { return inMacCommandCounter; }
    /** Sets this value.
     * @param value number of MAC commands received from the network. */
    public void setInMacCommandCounter(long value) { inMacCommandCounter = value; }

    /** Gets or sets the number of MAC answers sent with an error indication. */
    private long inMacAnswerErrorCounter;
    /** Returns this value.
     * @return number of MAC answers sent with an error indication. */
    public long getInMacAnswerErrorCounter() { return inMacAnswerErrorCounter; }
    /** Sets this value.
     * @param value number of MAC answers sent with an error indication. */
    public void setInMacAnswerErrorCounter(long value) { inMacAnswerErrorCounter = value; }

    /** Gets or sets the number of received MAC commands ignored by the device. */
    private long inMacIgnoredCounter;
    /** Returns this value.
     * @return number of received MAC commands ignored by the device. */
    public long getInMacIgnoredCounter() { return inMacIgnoredCounter; }
    /** Sets this value.
     * @param value number of received MAC commands ignored by the device. */
    public void setInMacIgnoredCounter(long value) { inMacIgnoredCounter = value; }

    /** Gets or sets the packet error rate in percent computed over the last five downlinks. */
    private byte packetErrorRate;
    /** Returns this value.
     * @return packet error rate in percent computed over the last five downlinks. */
    public byte getPacketErrorRate() { return packetErrorRate; }
    /** Sets this value.
     * @param value packet error rate in percent computed over the last five downlinks. */
    public void setPacketErrorRate(byte value) { packetErrorRate = value; }

    /** Gets or sets the mean received signal strength in dBm over the last five RX1 downlinks. */
    private byte meanRssiRx1;
    /** Returns this value.
     * @return mean received signal strength in dBm over the last five RX1 downlinks. */
    public byte getMeanRssiRx1() { return meanRssiRx1; }
    /** Sets this value.
     * @param value mean received signal strength in dBm over the last five RX1 downlinks. */
    public void setMeanRssiRx1(byte value) { meanRssiRx1 = value; }

    /** Gets or sets the mean signal-to-noise ratio in dB over the last five RX1 downlinks. */
    private byte meanSnrRx1;
    /** Returns this value.
     * @return mean signal-to-noise ratio in dB over the last five RX1 downlinks. */
    public byte getMeanSnrRx1() { return meanSnrRx1; }
    /** Sets this value.
     * @param value mean signal-to-noise ratio in dB over the last five RX1 downlinks. */
    public void setMeanSnrRx1(byte value) { meanSnrRx1 = value; }

    /** Gets or sets the mean received signal strength in dBm over the last five RX2 downlinks. */
    private byte meanRssiRx2;
    /** Returns this value.
     * @return mean received signal strength in dBm over the last five RX2 downlinks. */
    public byte getMeanRssiRx2() { return meanRssiRx2; }
    /** Sets this value.
     * @param value mean received signal strength in dBm over the last five RX2 downlinks. */
    public void setMeanRssiRx2(byte value) { meanRssiRx2 = value; }

    /** Gets or sets the mean signal-to-noise ratio in dB over the last five RX2 downlinks. */
    private byte meanSnrRx2;
    /** Returns this value.
     * @return mean signal-to-noise ratio in dB over the last five RX2 downlinks. */
    public byte getMeanSnrRx2() { return meanSnrRx2; }
    /** Sets this value.
     * @param value mean signal-to-noise ratio in dB over the last five RX2 downlinks. */
    public void setMeanSnrRx2(byte value) { meanSnrRx2 = value; }
    /** Creates the standard logical-name instance. */
    public GXDLMSLoRaWanDiagnostic() { this("0.0.25.15.0.255", 0); }
    /** Creates a logical-name instance.
     * @param ln Logical name. */
    public GXDLMSLoRaWanDiagnostic(String ln) { this(ln, 0); }
    /** Creates an instance.
     * @param ln Logical name.
     * @param sn Short-name base address. */
    public GXDLMSLoRaWanDiagnostic(String ln, int sn) { super(ObjectType.LORA_WAN_DIAGNOSTIC, ln, sn); }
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
    @Override public Object[] getValues() { return new Object[] { getLogicalName(), internalErrorCode, outFramesUnconfirmedCounter, outFramesConfirmedCounter, inFramesUnconfirmedCounter, inFramesConfirmedCounter, inMacCommandCounter, inMacAnswerErrorCounter, inMacIgnoredCounter, packetErrorRate, meanRssiRx1, meanSnrRx1, meanRssiRx2, meanSnrRx2 }; }
    /** {@inheritDoc} */
    @Override public int getAttributeCount() { return 14; }
    /** {@inheritDoc} */
    @Override public int getMethodCount() { return 1; }
    /** {@inheritDoc} */
    @Override public int[] getAttributeIndexToRead(boolean all) {
        List<Integer> result = new ArrayList<>();
        if (all || getLogicalName() == null || getLogicalName().isEmpty()) { result.add(1); }
        for (int index = 2; index <= 14; ++index) { if (all || canRead(index)) { result.add(index); } }
        return GXDLMSObjectHelpers.toIntArray(result);
    }
    /** {@inheritDoc} */
    @Override public String[] getNames() { return new String[] { WirelessObjects.text("LogicalName"), WirelessObjects.text("InternalErrorCode"), WirelessObjects.text("OutFramesUnconfirmedCounter"), WirelessObjects.text("OutFramesConfirmedCounter"), WirelessObjects.text("InFramesUnconfirmedCounter"), WirelessObjects.text("InFramesConfirmedCounter"), WirelessObjects.text("InMacCommandCounter"), WirelessObjects.text("InMacAnswerErrorCounter"), WirelessObjects.text("InMacIgnoredCounter"), WirelessObjects.text("PacketErrorRate"), WirelessObjects.text("MeanRssiRx1"), WirelessObjects.text("MeanSnrRx1"), WirelessObjects.text("MeanRssiRx2"), WirelessObjects.text("MeanSnrRx2") }; }
    /** {@inheritDoc} */
    @Override public String[] getMethodNames() { return new String[] { WirelessObjects.text("Reset") }; }
    /** {@inheritDoc} */
    @Override public DataType getDataType(int index) {
        switch (index) {
        case 1: return DataType.OCTET_STRING;
        case 2: return DataType.ENUM;
        case 3: return DataType.UINT32;
        case 4: return DataType.UINT32;
        case 5: return DataType.UINT32;
        case 6: return DataType.UINT32;
        case 7: return DataType.UINT32;
        case 8: return DataType.UINT32;
        case 9: return DataType.UINT32;
        case 10: return DataType.INT8;
        case 11: return DataType.INT8;
        case 12: return DataType.INT8;
        case 13: return DataType.INT8;
        case 14: return DataType.INT8;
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
        case 2: return new GXEnum(internalErrorCode);
        case 3: return new GXUInt32(outFramesUnconfirmedCounter);
        case 4: return new GXUInt32(outFramesConfirmedCounter);
        case 5: return new GXUInt32(inFramesUnconfirmedCounter);
        case 6: return new GXUInt32(inFramesConfirmedCounter);
        case 7: return new GXUInt32(inMacCommandCounter);
        case 8: return new GXUInt32(inMacAnswerErrorCounter);
        case 9: return new GXUInt32(inMacIgnoredCounter);
        case 10: return packetErrorRate;
        case 11: return meanRssiRx1;
        case 12: return meanSnrRx1;
        case 13: return meanRssiRx2;
        case 14: return meanSnrRx2;
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public Object getValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 14) { e.setError(ErrorCode.READ_WRITE_DENIED); return null; }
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
        case 2: internalErrorCode = GXLpwanCodec.uint8(value); break;
        case 3: outFramesUnconfirmedCounter = GXLpwanCodec.uint32(value); break;
        case 4: outFramesConfirmedCounter = GXLpwanCodec.uint32(value); break;
        case 5: inFramesUnconfirmedCounter = GXLpwanCodec.uint32(value); break;
        case 6: inFramesConfirmedCounter = GXLpwanCodec.uint32(value); break;
        case 7: inMacCommandCounter = GXLpwanCodec.uint32(value); break;
        case 8: inMacAnswerErrorCounter = GXLpwanCodec.uint32(value); break;
        case 9: inMacIgnoredCounter = GXLpwanCodec.uint32(value); break;
        case 10: packetErrorRate = GXLpwanCodec.int8(value); break;
        case 11: meanRssiRx1 = GXLpwanCodec.int8(value); break;
        case 12: meanSnrRx1 = GXLpwanCodec.int8(value); break;
        case 13: meanRssiRx2 = GXLpwanCodec.int8(value); break;
        case 14: meanSnrRx2 = GXLpwanCodec.int8(value); break;
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public void setValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 14) { e.setError(ErrorCode.READ_WRITE_DENIED); return; }
        try { assign(e.getIndex(), e.getValue()); } catch (RuntimeException ex) { e.setError(ErrorCode.UNMATCHED_TYPE); }
    }
    /** {@inheritDoc} */
    @Override public byte[] invoke(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() == 1 && GXLpwanCodec.isResetParameter(e.getParameters())) {
            outFramesUnconfirmedCounter = 0;
            outFramesConfirmedCounter = 0;
            inFramesUnconfirmedCounter = 0;
            inFramesConfirmedCounter = 0;
            inMacCommandCounter = 0;
            inMacAnswerErrorCounter = 0;
            inMacIgnoredCounter = 0;
        } else { e.setError(ErrorCode.READ_WRITE_DENIED); }
        return null;
    }
    /** {@inheritDoc} */
    @Override public void load(GXXmlReader reader) throws XMLStreamException {
        assign(2, reader.readElementContentAsObject("InternalErrorCode", null, null, 0));
        assign(3, reader.readElementContentAsObject("OutFramesUnconfirmedCounter", null, null, 0));
        assign(4, reader.readElementContentAsObject("OutFramesConfirmedCounter", null, null, 0));
        assign(5, reader.readElementContentAsObject("InFramesUnconfirmedCounter", null, null, 0));
        assign(6, reader.readElementContentAsObject("InFramesConfirmedCounter", null, null, 0));
        assign(7, reader.readElementContentAsObject("InMacCommandCounter", null, null, 0));
        assign(8, reader.readElementContentAsObject("InMacAnswerErrorCounter", null, null, 0));
        assign(9, reader.readElementContentAsObject("InMacIgnoredCounter", null, null, 0));
        assign(10, reader.readElementContentAsObject("PacketErrorRate", null, null, 0));
        assign(11, reader.readElementContentAsObject("MeanRssiRx1", null, null, 0));
        assign(12, reader.readElementContentAsObject("MeanSnrRx1", null, null, 0));
        assign(13, reader.readElementContentAsObject("MeanRssiRx2", null, null, 0));
        assign(14, reader.readElementContentAsObject("MeanSnrRx2", null, null, 0));
    }
    /** {@inheritDoc} */
    @Override public void save(GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementObject("InternalErrorCode", getNativeValue(2), getDataType(2), getDataType(2));
        writer.writeElementObject("OutFramesUnconfirmedCounter", getNativeValue(3), getDataType(3), getDataType(3));
        writer.writeElementObject("OutFramesConfirmedCounter", getNativeValue(4), getDataType(4), getDataType(4));
        writer.writeElementObject("InFramesUnconfirmedCounter", getNativeValue(5), getDataType(5), getDataType(5));
        writer.writeElementObject("InFramesConfirmedCounter", getNativeValue(6), getDataType(6), getDataType(6));
        writer.writeElementObject("InMacCommandCounter", getNativeValue(7), getDataType(7), getDataType(7));
        writer.writeElementObject("InMacAnswerErrorCounter", getNativeValue(8), getDataType(8), getDataType(8));
        writer.writeElementObject("InMacIgnoredCounter", getNativeValue(9), getDataType(9), getDataType(9));
        writer.writeElementObject("PacketErrorRate", getNativeValue(10), getDataType(10), getDataType(10));
        writer.writeElementObject("MeanRssiRx1", getNativeValue(11), getDataType(11), getDataType(11));
        writer.writeElementObject("MeanSnrRx1", getNativeValue(12), getDataType(12), getDataType(12));
        writer.writeElementObject("MeanRssiRx2", getNativeValue(13), getDataType(13), getDataType(13));
        writer.writeElementObject("MeanSnrRx2", getNativeValue(14), getDataType(14), getDataType(14));
    }
    /** {@inheritDoc} */
    @Override public void postLoad(GXXmlReader reader) { }
}
