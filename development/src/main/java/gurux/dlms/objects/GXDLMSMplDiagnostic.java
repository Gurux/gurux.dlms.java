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

/** Reports MPL proactive forwarding and data-message and control-message timer parameters for COSEM class 98. Instances are mutable and are not thread safe. */
public class GXDLMSMplDiagnostic extends GXDLMSObject implements IGXDLMSBase {
    /** Gets or sets the MPL PROACTIVE_FORWARDING flag defined by RFC 7774. */
    private boolean proactiveForwarding;
    /** Returns this value.
     * @return MPL PROACTIVE_FORWARDING flag defined by RFC 7774. */
    public boolean isProactiveForwarding() { return proactiveForwarding; }
    /** Sets this value.
     * @param value MPL PROACTIVE_FORWARDING flag defined by RFC 7774. */
    public void setProactiveForwarding(boolean value) { proactiveForwarding = value; }

    /** Gets or sets the reserved MPL field, transmitted as zero and ignored by receiving clients. */
    private short z;
    /** Returns this value.
     * @return reserved MPL field, transmitted as zero and ignored by receiving clients. */
    public short getZ() { return z; }
    /** Sets this value.
     * @param value reserved MPL field, transmitted as zero and ignored by receiving clients. */
    public void setZ(short value) { z = value; }

    /** Gets or sets the timer unit in milliseconds; zero and 255 are reserved. */
    private short timeUnit;
    /** Returns this value.
     * @return timer unit in milliseconds; zero and 255 are reserved. */
    public short getTimeUnit() { return timeUnit; }
    /** Sets this value.
     * @param value timer unit in milliseconds; zero and 255 are reserved. */
    public void setTimeUnit(short value) { timeUnit = value; }

    /** Gets or sets SEED_SET_ENTRY_LIFETIME divided by the configured timer unit. */
    private int seedEntryLifetime;
    /** Returns this value.
     * @return Gets or sets SEED_SET_ENTRY_LIFETIME divided by the configured timer unit. */
    public int getSeedEntryLifetime() { return seedEntryLifetime; }
    /** Sets this value.
     * @param value Gets or sets SEED_SET_ENTRY_LIFETIME divided by the configured timer unit. */
    public void setSeedEntryLifetime(int value) { seedEntryLifetime = value; }

    /** Gets or sets the redundancy constant for the MPL data-message Trickle timer. */
    private short dataMessageK;
    /** Returns this value.
     * @return redundancy constant for the MPL data-message Trickle timer. */
    public short getDataMessageK() { return dataMessageK; }
    /** Sets this value.
     * @param value redundancy constant for the MPL data-message Trickle timer. */
    public void setDataMessageK(short value) { dataMessageK = value; }

    /** Gets or sets the MPL data-message minimum interval divided by the configured timer unit. */
    private int dataMessageMinimumInterval;
    /** Returns this value.
     * @return MPL data-message minimum interval divided by the configured timer unit. */
    public int getDataMessageMinimumInterval() { return dataMessageMinimumInterval; }
    /** Sets this value.
     * @param value MPL data-message minimum interval divided by the configured timer unit. */
    public void setDataMessageMinimumInterval(int value) { dataMessageMinimumInterval = value; }

    /** Gets or sets the number of doublings of the MPL data-message minimum interval. */
    private short dataMessageMaximumInterval;
    /** Returns this value.
     * @return number of doublings of the MPL data-message minimum interval. */
    public short getDataMessageMaximumInterval() { return dataMessageMaximumInterval; }
    /** Sets this value.
     * @param value number of doublings of the MPL data-message minimum interval. */
    public void setDataMessageMaximumInterval(short value) { dataMessageMaximumInterval = value; }

    /** Gets or sets the maximum number of expirations of the MPL data-message timer. */
    private int dataMessageTimerExpirations;
    /** Returns this value.
     * @return maximum number of expirations of the MPL data-message timer. */
    public int getDataMessageTimerExpirations() { return dataMessageTimerExpirations; }
    /** Sets this value.
     * @param value maximum number of expirations of the MPL data-message timer. */
    public void setDataMessageTimerExpirations(int value) { dataMessageTimerExpirations = value; }

    /** Gets or sets the redundancy constant for the MPL control-message Trickle timer. */
    private short controlMessageK;
    /** Returns this value.
     * @return redundancy constant for the MPL control-message Trickle timer. */
    public short getControlMessageK() { return controlMessageK; }
    /** Sets this value.
     * @param value redundancy constant for the MPL control-message Trickle timer. */
    public void setControlMessageK(short value) { controlMessageK = value; }

    /** Gets or sets the MPL control-message minimum interval divided by the timer unit. */
    private int controlMessageMinimumInterval;
    /** Returns this value.
     * @return MPL control-message minimum interval divided by the timer unit. */
    public int getControlMessageMinimumInterval() { return controlMessageMinimumInterval; }
    /** Sets this value.
     * @param value MPL control-message minimum interval divided by the timer unit. */
    public void setControlMessageMinimumInterval(int value) { controlMessageMinimumInterval = value; }

    /** Gets or sets the number of doublings of the MPL control-message minimum interval. */
    private short controlMessageMaximumInterval;
    /** Returns this value.
     * @return number of doublings of the MPL control-message minimum interval. */
    public short getControlMessageMaximumInterval() { return controlMessageMaximumInterval; }
    /** Sets this value.
     * @param value number of doublings of the MPL control-message minimum interval. */
    public void setControlMessageMaximumInterval(short value) { controlMessageMaximumInterval = value; }

    /** Gets or sets the maximum number of expirations of the MPL control-message timer. */
    private int controlMessageTimerExpirations;
    /** Returns this value.
     * @return maximum number of expirations of the MPL control-message timer. */
    public int getControlMessageTimerExpirations() { return controlMessageTimerExpirations; }
    /** Sets this value.
     * @param value maximum number of expirations of the MPL control-message timer. */
    public void setControlMessageTimerExpirations(int value) { controlMessageTimerExpirations = value; }
    /** Creates the standard logical-name instance. */
    public GXDLMSMplDiagnostic() { this("0.0.34.3.0.255", 0); }
    /** Creates a logical-name instance.
     * @param ln Logical name. */
    public GXDLMSMplDiagnostic(String ln) { this(ln, 0); }
    /** Creates an instance.
     * @param ln Logical name.
     * @param sn Short-name base address. */
    public GXDLMSMplDiagnostic(String ln, int sn) { super(ObjectType.MPL_DIAGNOSTIC, ln, sn); }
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
    @Override public Object[] getValues() { return new Object[] { getLogicalName(), proactiveForwarding, z, timeUnit, seedEntryLifetime, dataMessageK, dataMessageMinimumInterval, dataMessageMaximumInterval, dataMessageTimerExpirations, controlMessageK, controlMessageMinimumInterval, controlMessageMaximumInterval, controlMessageTimerExpirations }; }
    /** {@inheritDoc} */
    @Override public int getAttributeCount() { return 13; }
    /** {@inheritDoc} */
    @Override public int getMethodCount() { return 1; }
    /** {@inheritDoc} */
    @Override public int[] getAttributeIndexToRead(boolean all) {
        List<Integer> result = new ArrayList<>();
        if (all || getLogicalName() == null || getLogicalName().isEmpty()) { result.add(1); }
        for (int index = 2; index <= 13; ++index) { if (all || canRead(index)) { result.add(index); } }
        return GXDLMSObjectHelpers.toIntArray(result);
    }
    /** {@inheritDoc} */
    @Override public String[] getNames() { return new String[] { WirelessObjects.text("LogicalName"), WirelessObjects.text("ProactiveForwarding"), WirelessObjects.text("Z"), WirelessObjects.text("TimeUnit"), WirelessObjects.text("SeedEntryLifetime"), WirelessObjects.text("DataMessageK"), WirelessObjects.text("DataMessageMinimumInterval"), WirelessObjects.text("DataMessageMaximumInterval"), WirelessObjects.text("DataMessageTimerExpirations"), WirelessObjects.text("ControlMessageK"), WirelessObjects.text("ControlMessageMinimumInterval"), WirelessObjects.text("ControlMessageMaximumInterval"), WirelessObjects.text("ControlMessageTimerExpirations") }; }
    /** {@inheritDoc} */
    @Override public String[] getMethodNames() { return new String[] { WirelessObjects.text("Reset") }; }
    /** {@inheritDoc} */
    @Override public DataType getDataType(int index) {
        switch (index) {
        case 1: return DataType.OCTET_STRING;
        case 2: return DataType.BOOLEAN;
        case 3: return DataType.UINT8;
        case 4: return DataType.UINT8;
        case 5: return DataType.UINT16;
        case 6: return DataType.UINT8;
        case 7: return DataType.UINT16;
        case 8: return DataType.UINT8;
        case 9: return DataType.UINT16;
        case 10: return DataType.UINT8;
        case 11: return DataType.UINT16;
        case 12: return DataType.UINT8;
        case 13: return DataType.UINT16;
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
        case 2: return proactiveForwarding;
        case 3: return new GXUInt8(z);
        case 4: return new GXUInt8(timeUnit);
        case 5: return new GXUInt16(seedEntryLifetime);
        case 6: return new GXUInt8(dataMessageK);
        case 7: return new GXUInt16(dataMessageMinimumInterval);
        case 8: return new GXUInt8(dataMessageMaximumInterval);
        case 9: return new GXUInt16(dataMessageTimerExpirations);
        case 10: return new GXUInt8(controlMessageK);
        case 11: return new GXUInt16(controlMessageMinimumInterval);
        case 12: return new GXUInt8(controlMessageMaximumInterval);
        case 13: return new GXUInt16(controlMessageTimerExpirations);
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public Object getValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 13) { e.setError(ErrorCode.READ_WRITE_DENIED); return null; }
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
        case 2: proactiveForwarding = GXLpwanCodec.bool(value); break;
        case 3: z = GXLpwanCodec.uint8(value); break;
        case 4: timeUnit = GXLpwanCodec.uint8(value); break;
        case 5: seedEntryLifetime = GXLpwanCodec.uint16(value); break;
        case 6: dataMessageK = GXLpwanCodec.uint8(value); break;
        case 7: dataMessageMinimumInterval = GXLpwanCodec.uint16(value); break;
        case 8: dataMessageMaximumInterval = GXLpwanCodec.uint8(value); break;
        case 9: dataMessageTimerExpirations = GXLpwanCodec.uint16(value); break;
        case 10: controlMessageK = GXLpwanCodec.uint8(value); break;
        case 11: controlMessageMinimumInterval = GXLpwanCodec.uint16(value); break;
        case 12: controlMessageMaximumInterval = GXLpwanCodec.uint8(value); break;
        case 13: controlMessageTimerExpirations = GXLpwanCodec.uint16(value); break;
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public void setValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 13) { e.setError(ErrorCode.READ_WRITE_DENIED); return; }
        try { assign(e.getIndex(), e.getValue()); } catch (RuntimeException ex) { e.setError(ErrorCode.UNMATCHED_TYPE); }
    }
    /** {@inheritDoc} */
    @Override public byte[] invoke(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() == 1 && GXLpwanCodec.isResetParameter(e.getParameters())) {
            proactiveForwarding = false;
            z = 0;
            timeUnit = 0;
            seedEntryLifetime = 0;
            dataMessageK = 0;
            dataMessageMinimumInterval = 0;
            dataMessageMaximumInterval = 0;
            dataMessageTimerExpirations = 0;
            controlMessageK = 0;
            controlMessageMinimumInterval = 0;
            controlMessageMaximumInterval = 0;
            controlMessageTimerExpirations = 0;
        } else { e.setError(ErrorCode.READ_WRITE_DENIED); }
        return null;
    }
    /** {@inheritDoc} */
    @Override public void load(GXXmlReader reader) throws XMLStreamException {
        assign(2, reader.readElementContentAsObject("ProactiveForwarding", null, null, 0));
        assign(3, reader.readElementContentAsObject("Z", null, null, 0));
        assign(4, reader.readElementContentAsObject("TimeUnit", null, null, 0));
        assign(5, reader.readElementContentAsObject("SeedEntryLifetime", null, null, 0));
        assign(6, reader.readElementContentAsObject("DataMessageK", null, null, 0));
        assign(7, reader.readElementContentAsObject("DataMessageMinimumInterval", null, null, 0));
        assign(8, reader.readElementContentAsObject("DataMessageMaximumInterval", null, null, 0));
        assign(9, reader.readElementContentAsObject("DataMessageTimerExpirations", null, null, 0));
        assign(10, reader.readElementContentAsObject("ControlMessageK", null, null, 0));
        assign(11, reader.readElementContentAsObject("ControlMessageMinimumInterval", null, null, 0));
        assign(12, reader.readElementContentAsObject("ControlMessageMaximumInterval", null, null, 0));
        assign(13, reader.readElementContentAsObject("ControlMessageTimerExpirations", null, null, 0));
    }
    /** {@inheritDoc} */
    @Override public void save(GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementObject("ProactiveForwarding", getNativeValue(2), getDataType(2), getDataType(2));
        writer.writeElementObject("Z", getNativeValue(3), getDataType(3), getDataType(3));
        writer.writeElementObject("TimeUnit", getNativeValue(4), getDataType(4), getDataType(4));
        writer.writeElementObject("SeedEntryLifetime", getNativeValue(5), getDataType(5), getDataType(5));
        writer.writeElementObject("DataMessageK", getNativeValue(6), getDataType(6), getDataType(6));
        writer.writeElementObject("DataMessageMinimumInterval", getNativeValue(7), getDataType(7), getDataType(7));
        writer.writeElementObject("DataMessageMaximumInterval", getNativeValue(8), getDataType(8), getDataType(8));
        writer.writeElementObject("DataMessageTimerExpirations", getNativeValue(9), getDataType(9), getDataType(9));
        writer.writeElementObject("ControlMessageK", getNativeValue(10), getDataType(10), getDataType(10));
        writer.writeElementObject("ControlMessageMinimumInterval", getNativeValue(11), getDataType(11), getDataType(11));
        writer.writeElementObject("ControlMessageMaximumInterval", getNativeValue(12), getDataType(12), getDataType(12));
        writer.writeElementObject("ControlMessageTimerExpirations", getNativeValue(13), getDataType(13), getDataType(13));
    }
    /** {@inheritDoc} */
    @Override public void postLoad(GXXmlReader reader) { }
}
