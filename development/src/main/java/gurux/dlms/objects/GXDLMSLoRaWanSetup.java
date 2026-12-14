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

/** Models LoRaWAN 1.0.3 joining, device class, regional settings and multicast receive sessions for COSEM class 128. Instances are mutable and are not thread safe. */
public class GXDLMSLoRaWanSetup extends GXDLMSObject implements IGXDLMSBase {
    /** Gets or sets the device receive-window class reported by the network implementation. */
    private LoRaWanClass deviceClass = LoRaWanClass.values()[0];
    /** Returns this value.
     * @return device receive-window class reported by the network implementation. */
    public LoRaWanClass getDeviceClass() { return deviceClass; }
    /** Sets this value.
     * @param value device receive-window class reported by the network implementation. */
    public void setDeviceClass(LoRaWanClass value) { deviceClass = value; }

    /** Gets or sets the current network joining state and prior-connection status. */
    private LoRaWanState state = LoRaWanState.values()[0];
    /** Returns this value.
     * @return current network joining state and prior-connection status. */
    public LoRaWanState getState() { return state; }
    /** Sets this value.
     * @param value current network joining state and prior-connection status. */
    public void setState(LoRaWanState value) { state = value; }

    /** Gets or sets the read-only device transmission capability in dBm as reported by the modem. */
    private byte maximumTransmitEirpSetting;
    /** Returns this value.
     * @return read-only device transmission capability in dBm as reported by the modem. */
    public byte getMaximumTransmitEirpSetting() { return maximumTransmitEirpSetting; }
    /** Sets this value.
     * @param value read-only device transmission capability in dBm as reported by the modem. */
    public void setMaximumTransmitEirpSetting(byte value) { maximumTransmitEirpSetting = value; }

    /** Gets or sets whether the network server may control device data rate and transmit power. */
    private boolean adaptiveDataRateMode;
    /** Returns this value.
     * @return Gets or sets whether the network server may control device data rate and transmit power. */
    public boolean isAdaptiveDataRateMode() { return adaptiveDataRateMode; }
    /** Sets this value.
     * @param value Gets or sets whether the network server may control device data rate and transmit power. */
    public void setAdaptiveDataRateMode(boolean value) { adaptiveDataRateMode = value; }

    /** Gets or sets the regulatory region selecting default radio channels, power and duty-cycle constraints. */
    private LoRaWanRegion regionalParameters = LoRaWanRegion.values()[0];
    /** Returns this value.
     * @return regulatory region selecting default radio channels, power and duty-cycle constraints. */
    public LoRaWanRegion getRegionalParameters() { return regionalParameters; }
    /** Sets this value.
     * @param value regulatory region selecting default radio channels, power and duty-cycle constraints. */
    public void setRegionalParameters(LoRaWanRegion value) { regionalParameters = value; }

    /** Gets or sets join request counts and elapsed times used to diagnose connection problems. */
    private GXLoRaWanDeviceOperation deviceOperation = new GXLoRaWanDeviceOperation();
    /** Returns this value.
     * @return Gets or sets join request counts and elapsed times used to diagnose connection problems. */
    public GXLoRaWanDeviceOperation getDeviceOperation() { return deviceOperation; }
    /** Sets this value.
     * @param value Gets or sets join request counts and elapsed times used to diagnose connection problems. */
    public void setDeviceOperation(GXLoRaWanDeviceOperation value) { deviceOperation = value; }

    /** Gets or sets the modem hardware, software, regional-parameter and protocol version identifiers. */
    private GXLoRaWanModemVersions modemVersions = new GXLoRaWanModemVersions();
    /** Returns this value.
     * @return modem hardware, software, regional-parameter and protocol version identifiers. */
    public GXLoRaWanModemVersions getModemVersions() { return modemVersions; }
    /** Sets this value.
     * @param value modem hardware, software, regional-parameter and protocol version identifiers. */
    public void setModemVersions(GXLoRaWanModemVersions value) { modemVersions = value; }

    /** Gets or sets the 32-bit network-assigned device address, which is zero while not joined. */
    private long deviceAddress;
    /** Returns this value.
     * @return 32-bit network-assigned device address, which is zero while not joined. */
    public long getDeviceAddress() { return deviceAddress; }
    /** Sets this value.
     * @param value 32-bit network-assigned device address, which is zero while not joined. */
    public void setDeviceAddress(long value) { deviceAddress = value; }

    /** Gets or sets the vendor-defined code selecting the joining algorithm, timing and data rate. */
    private short joinStrategy;
    /** Returns this value.
     * @return vendor-defined code selecting the joining algorithm, timing and data rate. */
    public short getJoinStrategy() { return joinStrategy; }
    /** Sets this value.
     * @param value vendor-defined code selecting the joining algorithm, timing and data rate. */
    public void setJoinStrategy(short value) { joinStrategy = value; }

    /** Gets or sets up to four multicast groups and their scheduled receive windows. */
    private List<GXLoRaWanMulticastParameters> multicastParameters = new ArrayList<>();
    /** Returns this value.
     * @return Gets or sets up to four multicast groups and their scheduled receive windows. */
    public List<GXLoRaWanMulticastParameters> getMulticastParameters() { return multicastParameters; }
    /** Sets this value.
     * @param value Gets or sets up to four multicast groups and their scheduled receive windows. */
    public void setMulticastParameters(List<GXLoRaWanMulticastParameters> value) { multicastParameters = value; }
    /** Creates the standard logical-name instance. */
    public GXDLMSLoRaWanSetup() { this("0.0.25.14.0.255", 0); }
    /** Creates a logical-name instance.
     * @param ln Logical name. */
    public GXDLMSLoRaWanSetup(String ln) { this(ln, 0); }
    /** Creates an instance.
     * @param ln Logical name.
     * @param sn Short-name base address. */
    public GXDLMSLoRaWanSetup(String ln, int sn) { super(ObjectType.LORA_WAN_SETUP, ln, sn); }
    /** Builds the disconnectFromNetwork action request.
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
    public byte[][] disconnectFromNetwork(GXDLMSClient client) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException, SignatureException {
        return client.method(this, 1, 0, DataType.INT8);
    }
    /** Builds the changeClass action request.
     * @param client Encoding client.
     * @param value Requested protocol value.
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
    public byte[][] changeClass(GXDLMSClient client, LoRaWanClass value) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException, SignatureException {
        return client.method(this, 2, value.getValue(), DataType.ENUM);
    }
    /** Builds the changeRegion action request.
     * @param client Encoding client.
     * @param value Requested protocol value.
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
    public byte[][] changeRegion(GXDLMSClient client, LoRaWanRegion value) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException, SignatureException {
        return client.method(this, 3, value.getValue(), DataType.ENUM);
    }
    /** {@inheritDoc} */
    @Override public Object[] getValues() { return new Object[] { getLogicalName(), deviceClass, state, maximumTransmitEirpSetting, adaptiveDataRateMode, regionalParameters, deviceOperation, modemVersions, deviceAddress, joinStrategy, multicastParameters }; }
    /** {@inheritDoc} */
    @Override public int getAttributeCount() { return 11; }
    /** {@inheritDoc} */
    @Override public int getMethodCount() { return 3; }
    /** {@inheritDoc} */
    @Override public int[] getAttributeIndexToRead(boolean all) {
        List<Integer> result = new ArrayList<>();
        if (all || getLogicalName() == null || getLogicalName().isEmpty()) { result.add(1); }
        for (int index = 2; index <= 11; ++index) { if (all || canRead(index)) { result.add(index); } }
        return GXDLMSObjectHelpers.toIntArray(result);
    }
    /** {@inheritDoc} */
    @Override public String[] getNames() { return new String[] { WirelessObjects.text("LogicalName"), WirelessObjects.text("Class"), WirelessObjects.text("State"), WirelessObjects.text("MaximumTransmitEirpSetting"), WirelessObjects.text("AdaptiveDataRateMode"), WirelessObjects.text("RegionalParameters"), WirelessObjects.text("DeviceOperation"), WirelessObjects.text("ModemVersions"), WirelessObjects.text("DeviceAddress"), WirelessObjects.text("JoinStrategy"), WirelessObjects.text("MulticastParameters") }; }
    /** {@inheritDoc} */
    @Override public String[] getMethodNames() { return new String[] { WirelessObjects.text("DisconnectFromNetwork"), WirelessObjects.text("ChangeClass"), WirelessObjects.text("ChangeRegion") }; }
    /** {@inheritDoc} */
    @Override public DataType getDataType(int index) {
        switch (index) {
        case 1: return DataType.OCTET_STRING;
        case 2: return DataType.ENUM;
        case 3: return DataType.ENUM;
        case 4: return DataType.INT8;
        case 5: return DataType.BOOLEAN;
        case 6: return DataType.ENUM;
        case 7: return DataType.STRUCTURE;
        case 8: return DataType.STRUCTURE;
        case 9: return DataType.UINT32;
        case 10: return DataType.ENUM;
        case 11: return DataType.ARRAY;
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
        case 2: return new GXEnum(deviceClass.getValue());
        case 3: return new GXEnum(state.getValue());
        case 4: return maximumTransmitEirpSetting;
        case 5: return adaptiveDataRateMode;
        case 6: return new GXEnum(regionalParameters.getValue());
        case 7: return deviceOperation.toStructure();
        case 8: return modemVersions.toStructure();
        case 9: return new GXUInt32(deviceAddress);
        case 10: return new GXEnum(joinStrategy);
        case 11: return GXLpwanCodec.array(multicastParameters, item -> item.toStructure());
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public Object getValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 11) { e.setError(ErrorCode.READ_WRITE_DENIED); return null; }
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
        case 2: deviceClass = LoRaWanClass.forValue(GXLpwanCodec.uint8(value)); break;
        case 3: state = LoRaWanState.forValue(GXLpwanCodec.uint8(value)); break;
        case 4: maximumTransmitEirpSetting = GXLpwanCodec.int8(value); break;
        case 5: adaptiveDataRateMode = GXLpwanCodec.bool(value); break;
        case 6: regionalParameters = LoRaWanRegion.forValue(GXLpwanCodec.uint8(value)); break;
        case 7: deviceOperation = GXLoRaWanDeviceOperation.fromStructure(value); break;
        case 8: modemVersions = GXLoRaWanModemVersions.fromStructure(value); break;
        case 9: deviceAddress = GXLpwanCodec.uint32(value); break;
        case 10: joinStrategy = GXLpwanCodec.uint8(value); break;
        case 11: multicastParameters = GXLpwanCodec.list(value, item -> GXLoRaWanMulticastParameters.fromStructure(item)); break;
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public void setValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 11) { e.setError(ErrorCode.READ_WRITE_DENIED); return; }
        try { assign(e.getIndex(), e.getValue()); } catch (RuntimeException ex) { e.setError(ErrorCode.UNMATCHED_TYPE); }
    }
    /** {@inheritDoc} */
    @Override public byte[] invoke(GXDLMSSettings settings, ValueEventArgs e) {
        e.setError(ErrorCode.READ_WRITE_DENIED);
        return null;
    }
    /** {@inheritDoc} */
    @Override public void load(GXXmlReader reader) throws XMLStreamException {
        assign(2, reader.readElementContentAsObject("Class", null, null, 0));
        assign(3, reader.readElementContentAsObject("State", null, null, 0));
        assign(4, reader.readElementContentAsObject("MaximumTransmitEirpSetting", null, null, 0));
        assign(5, reader.readElementContentAsObject("AdaptiveDataRateMode", null, null, 0));
        assign(6, reader.readElementContentAsObject("RegionalParameters", null, null, 0));
        assign(7, reader.readElementContentAsObject("DeviceOperation", null, null, 0));
        assign(8, reader.readElementContentAsObject("ModemVersions", null, null, 0));
        assign(9, reader.readElementContentAsObject("DeviceAddress", null, null, 0));
        assign(10, reader.readElementContentAsObject("JoinStrategy", null, null, 0));
        assign(11, GXLpwanCodec.readChoiceXml(reader, "MulticastParameters"));
    }
    /** {@inheritDoc} */
    @Override public void save(GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementObject("Class", getNativeValue(2), getDataType(2), getDataType(2));
        writer.writeElementObject("State", getNativeValue(3), getDataType(3), getDataType(3));
        writer.writeElementObject("MaximumTransmitEirpSetting", getNativeValue(4), getDataType(4), getDataType(4));
        writer.writeElementObject("AdaptiveDataRateMode", getNativeValue(5), getDataType(5), getDataType(5));
        writer.writeElementObject("RegionalParameters", getNativeValue(6), getDataType(6), getDataType(6));
        writer.writeElementObject("DeviceOperation", getNativeValue(7), getDataType(7), getDataType(7));
        writer.writeElementObject("ModemVersions", getNativeValue(8), getDataType(8), getDataType(8));
        writer.writeElementObject("DeviceAddress", getNativeValue(9), getDataType(9), getDataType(9));
        writer.writeElementObject("JoinStrategy", getNativeValue(10), getDataType(10), getDataType(10));
        // Canonical AXDR preserves day-of-week and skipped date-time components.
        GXLpwanCodec.writeChoiceXml(writer, "MulticastParameters", getNativeValue(11));
    }
    /** {@inheritDoc} */
    @Override public void postLoad(GXXmlReader reader) { }
}
