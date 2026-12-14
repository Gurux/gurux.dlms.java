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

/** Configures Wi-SUN discovery, routing, regional channels and joining state for COSEM class 95. Instances are mutable and are not thread safe. */
public class GXDLMSWiSunSetup extends GXDLMSObject implements IGXDLMSBase {
    /** Gets or sets the ASCII name of the Wi-SUN network to join, limited to 32 octets. */
    private byte[] networkName = new byte[0];
    /** Returns this value.
     * @return ASCII name of the Wi-SUN network to join, limited to 32 octets. */
    public byte[] getNetworkName() { return networkName; }
    /** Sets this value.
     * @param value ASCII name of the Wi-SUN network to join, limited to 32 octets. */
    public void setNetworkName(byte[] value) { networkName = value; }

    /** Gets or sets whether packets use layer 2 or layer 3 routing; layer 3 is the default. */
    private WiSunRoutingMethod routingMethod = WiSunRoutingMethod.LAYER3;
    /** Returns this value.
     * @return Gets or sets whether packets use layer 2 or layer 3 routing; layer 3 is the default. */
    public WiSunRoutingMethod getRoutingMethod() { return routingMethod; }
    /** Sets this value.
     * @param value Gets or sets whether packets use layer 2 or layer 3 routing; layer 3 is the default. */
    public void setRoutingMethod(WiSunRoutingMethod value) { routingMethod = value; }

    /** Gets or sets the PAN identifier learned from the border router; 65535 is reserved for broadcast. */
    private int panId;
    /** Returns this value.
     * @return PAN identifier learned from the border router; 65535 is reserved for broadcast. */
    public int getPanId() { return panId; }
    /** Sets this value.
     * @param value PAN identifier learned from the border router; 65535 is reserved for broadcast. */
    public void setPanId(int value) { panId = value; }

    /** Gets or sets the network discovery minimum timeout in seconds. */
    private short discoveryMinimumInterval;
    /** Returns this value.
     * @return network discovery minimum timeout in seconds. */
    public short getDiscoveryMinimumInterval() { return discoveryMinimumInterval; }
    /** Sets this value.
     * @param value network discovery minimum timeout in seconds. */
    public void setDiscoveryMinimumInterval(short value) { discoveryMinimumInterval = value; }

    /** Gets or sets the number of doublings of the discovery timeout, from 1 through 8. */
    private short discoveryMaximumInterval;
    /** Returns this value.
     * @return number of doublings of the discovery timeout, from 1 through 8. */
    public short getDiscoveryMaximumInterval() { return discoveryMaximumInterval; }
    /** Sets this value.
     * @param value number of doublings of the discovery timeout, from 1 through 8. */
    public void setDiscoveryMaximumInterval(short value) { discoveryMaximumInterval = value; }

    /** Gets or sets the minimum network broadcast timeout in seconds; the Wi-SUN default is 10. */
    private short dataMessageMinimumInterval = 10;
    /** Returns this value.
     * @return minimum network broadcast timeout in seconds; the Wi-SUN default is 10. */
    public short getDataMessageMinimumInterval() { return dataMessageMinimumInterval; }
    /** Sets this value.
     * @param value minimum network broadcast timeout in seconds; the Wi-SUN default is 10. */
    public void setDataMessageMinimumInterval(short value) { dataMessageMinimumInterval = value; }

    /** Gets or sets the number of doublings of the minimum broadcast timeout; the Wi-SUN default is 3. */
    private short dataMessageMaximumInterval = 3;
    /** Returns this value.
     * @return number of doublings of the minimum broadcast timeout; the Wi-SUN default is 3. */
    public short getDataMessageMaximumInterval() { return dataMessageMaximumInterval; }
    /** Sets this value.
     * @param value number of doublings of the minimum broadcast timeout; the Wi-SUN default is 3. */
    public void setDataMessageMaximumInterval(short value) { dataMessageMaximumInterval = value; }

    /** Gets or sets the exponent defining the RPL DIO minimum interval as two to this power in milliseconds. */
    private short defaultDioIntervalMinimum;
    /** Returns this value.
     * @return exponent defining the RPL DIO minimum interval as two to this power in milliseconds. */
    public short getDefaultDioIntervalMinimum() { return defaultDioIntervalMinimum; }
    /** Sets this value.
     * @param value exponent defining the RPL DIO minimum interval as two to this power in milliseconds. */
    public void setDefaultDioIntervalMinimum(short value) { defaultDioIntervalMinimum = value; }

    /** Gets or sets the number of doublings of the RPL DIO minimum interval, from 1 through 8. */
    private short defaultDioIntervalDoublings;
    /** Returns this value.
     * @return number of doublings of the RPL DIO minimum interval, from 1 through 8. */
    public short getDefaultDioIntervalDoublings() { return defaultDioIntervalDoublings; }
    /** Sets this value.
     * @param value number of doublings of the RPL DIO minimum interval, from 1 through 8. */
    public void setDefaultDioIntervalDoublings(short value) { defaultDioIntervalDoublings = value; }

    /** Gets or sets the regulatory domain and operating class selecting the regional PHY settings. */
    private GXWiSunChannelPlan channelPlan = new GXWiSunChannelPlan();
    /** Returns this value.
     * @return regulatory domain and operating class selecting the regional PHY settings. */
    public GXWiSunChannelPlan getChannelPlan() { return channelPlan; }
    /** Sets this value.
     * @param value regulatory domain and operating class selecting the regional PHY settings. */
    public void setChannelPlan(GXWiSunChannelPlan value) { channelPlan = value; }

    /** Gets or sets the fixed-channel or hopping algorithm used by the transmitting node. */
    private WiSunChannelFunction channelFunction = WiSunChannelFunction.values()[0];
    /** Returns this value.
     * @return fixed-channel or hopping algorithm used by the transmitting node. */
    public WiSunChannelFunction getChannelFunction() { return channelFunction; }
    /** Sets this value.
     * @param value fixed-channel or hopping algorithm used by the transmitting node. */
    public void setChannelFunction(WiSunChannelFunction value) { channelFunction = value; }

    /** Gets or sets the mutually exclusive null, range-list or bit-mask exclusions from the hopping sequence. */
    private GXWiSunExcludedChannels excludedChannels = new GXWiSunExcludedChannels();
    /** Returns this value.
     * @return mutually exclusive null, range-list or bit-mask exclusions from the hopping sequence. */
    public GXWiSunExcludedChannels getExcludedChannels() { return excludedChannels; }
    /** Sets this value.
     * @param value mutually exclusive null, range-list or bit-mask exclusions from the hopping sequence. */
    public void setExcludedChannels(GXWiSunExcludedChannels value) { excludedChannels = value; }

    /** Gets or sets the Wi-SUN join procedure state; applications exchange traffic only in the operational state. */
    private WiSunJoinState joinState = WiSunJoinState.values()[0];
    /** Returns this value.
     * @return Wi-SUN join procedure state; applications exchange traffic only in the operational state. */
    public WiSunJoinState getJoinState() { return joinState; }
    /** Sets this value.
     * @param value Wi-SUN join procedure state; applications exchange traffic only in the operational state. */
    public void setJoinState(WiSunJoinState value) { joinState = value; }

    /** Gets or sets the permanent country-specific channel restrictions for the configured channel plan. */
    private GXWiSunChannelExclusions regulatoryChannelExclusions = new GXWiSunChannelExclusions();
    /** Returns this value.
     * @return permanent country-specific channel restrictions for the configured channel plan. */
    public GXWiSunChannelExclusions getRegulatoryChannelExclusions() { return regulatoryChannelExclusions; }
    /** Sets this value.
     * @param value permanent country-specific channel restrictions for the configured channel plan. */
    public void setRegulatoryChannelExclusions(GXWiSunChannelExclusions value) { regulatoryChannelExclusions = value; }
    /** Creates the standard logical-name instance. */
    public GXDLMSWiSunSetup() { this("0.0.34.0.0.255", 0); }
    /** Creates a logical-name instance.
     * @param ln Logical name. */
    public GXDLMSWiSunSetup(String ln) { this(ln, 0); }
    /** Creates an instance.
     * @param ln Logical name.
     * @param sn Short-name base address. */
    public GXDLMSWiSunSetup(String ln, int sn) { super(ObjectType.WI_SUN_SETUP, ln, sn); }
    /** Builds the resetJoinState action request.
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
    public byte[][] resetJoinState(GXDLMSClient client) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException, SignatureException {
        return client.method(this, 1, 0, DataType.INT8);
    }
    /** {@inheritDoc} */
    @Override public Object[] getValues() { return new Object[] { getLogicalName(), networkName, routingMethod, panId, discoveryMinimumInterval, discoveryMaximumInterval, dataMessageMinimumInterval, dataMessageMaximumInterval, defaultDioIntervalMinimum, defaultDioIntervalDoublings, channelPlan, channelFunction, excludedChannels, joinState, regulatoryChannelExclusions }; }
    /** {@inheritDoc} */
    @Override public int getAttributeCount() { return 15; }
    /** {@inheritDoc} */
    @Override public int getMethodCount() { return 1; }
    /** {@inheritDoc} */
    @Override public int[] getAttributeIndexToRead(boolean all) {
        List<Integer> result = new ArrayList<>();
        if (all || getLogicalName() == null || getLogicalName().isEmpty()) { result.add(1); }
        for (int index = 2; index <= 15; ++index) { if (all || canRead(index)) { result.add(index); } }
        return GXDLMSObjectHelpers.toIntArray(result);
    }
    /** {@inheritDoc} */
    @Override public String[] getNames() { return new String[] { WirelessObjects.text("LogicalName"), WirelessObjects.text("NetworkName"), WirelessObjects.text("RoutingMethod"), WirelessObjects.text("PanId"), WirelessObjects.text("DiscoveryMinimumInterval"), WirelessObjects.text("DiscoveryMaximumInterval"), WirelessObjects.text("DataMessageMinimumInterval"), WirelessObjects.text("DataMessageMaximumInterval"), WirelessObjects.text("DefaultDioIntervalMinimum"), WirelessObjects.text("DefaultDioIntervalDoublings"), WirelessObjects.text("ChannelPlan"), WirelessObjects.text("ChannelFunction"), WirelessObjects.text("ExcludedChannels"), WirelessObjects.text("JoinState"), WirelessObjects.text("RegulatoryChannelExclusions") }; }
    /** {@inheritDoc} */
    @Override public String[] getMethodNames() { return new String[] { WirelessObjects.text("ResetJoinState") }; }
    /** {@inheritDoc} */
    @Override public DataType getDataType(int index) {
        switch (index) {
        case 1: return DataType.OCTET_STRING;
        case 2: return DataType.OCTET_STRING;
        case 3: return DataType.ENUM;
        case 4: return DataType.UINT16;
        case 5: return DataType.UINT8;
        case 6: return DataType.UINT8;
        case 7: return DataType.UINT8;
        case 8: return DataType.UINT8;
        case 9: return DataType.UINT8;
        case 10: return DataType.UINT8;
        case 11: return DataType.STRUCTURE;
        case 12: return DataType.ENUM;
        case 13: return GXDLMSConverter.getDLMSDataType(excludedChannels.toValue());
        case 14: return DataType.ENUM;
        case 15: return DataType.STRUCTURE;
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
        case 2: return networkName;
        case 3: return new GXEnum(routingMethod.getValue());
        case 4: return new GXUInt16(panId);
        case 5: return new GXUInt8(discoveryMinimumInterval);
        case 6: return new GXUInt8(discoveryMaximumInterval);
        case 7: return new GXUInt8(dataMessageMinimumInterval);
        case 8: return new GXUInt8(dataMessageMaximumInterval);
        case 9: return new GXUInt8(defaultDioIntervalMinimum);
        case 10: return new GXUInt8(defaultDioIntervalDoublings);
        case 11: return channelPlan.toStructure();
        case 12: return new GXEnum(channelFunction.getValue());
        case 13: return excludedChannels.toValue();
        case 14: return new GXEnum(joinState.getValue());
        case 15: return regulatoryChannelExclusions.toStructure();
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public Object getValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 15) { e.setError(ErrorCode.READ_WRITE_DENIED); return null; }
        Object value = getNativeValue(e.getIndex());
        DataType type = getDataType(e.getIndex());
        if (type == DataType.ARRAY || type == DataType.STRUCTURE || e.getIndex() == 13) { e.setByteArray(true); return GXLpwanCodec.encode(settings, type, value); }
        return value;
    }
    /** Assigns a decoded attribute.
     * @param index Attribute index.
     * @param value Decoded value.
     * @throws IllegalArgumentException For invalid fields. */
    private void assign(int index, Object value) {
        switch (index) {
        case 1: setLogicalName(GXCommon.toLogicalName(value)); break;
        case 2: networkName = GXLpwanCodec.octets(value); break;
        case 3: routingMethod = WiSunRoutingMethod.forValue(GXLpwanCodec.uint8(value)); break;
        case 4: panId = GXLpwanCodec.uint16(value); break;
        case 5: discoveryMinimumInterval = GXLpwanCodec.uint8(value); break;
        case 6: discoveryMaximumInterval = GXLpwanCodec.uint8(value); break;
        case 7: dataMessageMinimumInterval = GXLpwanCodec.uint8(value); break;
        case 8: dataMessageMaximumInterval = GXLpwanCodec.uint8(value); break;
        case 9: defaultDioIntervalMinimum = GXLpwanCodec.uint8(value); break;
        case 10: defaultDioIntervalDoublings = GXLpwanCodec.uint8(value); break;
        case 11: channelPlan = GXWiSunChannelPlan.fromStructure(value); break;
        case 12: channelFunction = WiSunChannelFunction.forValue(GXLpwanCodec.uint8(value)); break;
        case 13: excludedChannels = GXWiSunExcludedChannels.fromValue(value); break;
        case 14: joinState = WiSunJoinState.forValue(GXLpwanCodec.uint8(value)); break;
        case 15: regulatoryChannelExclusions = GXWiSunChannelExclusions.fromStructure(value); break;
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public void setValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 15) { e.setError(ErrorCode.READ_WRITE_DENIED); return; }
        try { assign(e.getIndex(), e.getValue()); } catch (RuntimeException ex) { e.setError(ErrorCode.UNMATCHED_TYPE); }
    }
    /** {@inheritDoc} */
    @Override public byte[] invoke(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() == 1 && GXLpwanCodec.isResetParameter(e.getParameters())) {
            joinState = WiSunJoinState.INITIALIZATION;
        } else { e.setError(ErrorCode.READ_WRITE_DENIED); }
        return null;
    }
    /** {@inheritDoc} */
    @Override public void load(GXXmlReader reader) throws XMLStreamException {
        assign(2, reader.readElementContentAsObject("NetworkName", null, null, 0));
        assign(3, reader.readElementContentAsObject("RoutingMethod", null, null, 0));
        assign(4, reader.readElementContentAsObject("PanId", null, null, 0));
        assign(5, reader.readElementContentAsObject("DiscoveryMinimumInterval", null, null, 0));
        assign(6, reader.readElementContentAsObject("DiscoveryMaximumInterval", null, null, 0));
        assign(7, reader.readElementContentAsObject("DataMessageMinimumInterval", null, null, 0));
        assign(8, reader.readElementContentAsObject("DataMessageMaximumInterval", null, null, 0));
        assign(9, reader.readElementContentAsObject("DefaultDioIntervalMinimum", null, null, 0));
        assign(10, reader.readElementContentAsObject("DefaultDioIntervalDoublings", null, null, 0));
        assign(11, reader.readElementContentAsObject("ChannelPlan", null, null, 0));
        assign(12, reader.readElementContentAsObject("ChannelFunction", null, null, 0));
        assign(13, reader.readElementContentAsObject("ExcludedChannels", null, null, 0));
        assign(14, reader.readElementContentAsObject("JoinState", null, null, 0));
        assign(15, reader.readElementContentAsObject("RegulatoryChannelExclusions", null, null, 0));
    }
    /** {@inheritDoc} */
    @Override public void save(GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementObject("NetworkName", getNativeValue(2), getDataType(2), getDataType(2));
        writer.writeElementObject("RoutingMethod", getNativeValue(3), getDataType(3), getDataType(3));
        writer.writeElementObject("PanId", getNativeValue(4), getDataType(4), getDataType(4));
        writer.writeElementObject("DiscoveryMinimumInterval", getNativeValue(5), getDataType(5), getDataType(5));
        writer.writeElementObject("DiscoveryMaximumInterval", getNativeValue(6), getDataType(6), getDataType(6));
        writer.writeElementObject("DataMessageMinimumInterval", getNativeValue(7), getDataType(7), getDataType(7));
        writer.writeElementObject("DataMessageMaximumInterval", getNativeValue(8), getDataType(8), getDataType(8));
        writer.writeElementObject("DefaultDioIntervalMinimum", getNativeValue(9), getDataType(9), getDataType(9));
        writer.writeElementObject("DefaultDioIntervalDoublings", getNativeValue(10), getDataType(10), getDataType(10));
        writer.writeElementObject("ChannelPlan", getNativeValue(11), getDataType(11), getDataType(11));
        writer.writeElementObject("ChannelFunction", getNativeValue(12), getDataType(12), getDataType(12));
        writer.writeElementObject("ExcludedChannels", getNativeValue(13), getDataType(13), getDataType(13));
        writer.writeElementObject("JoinState", getNativeValue(14), getDataType(14), getDataType(14));
        writer.writeElementObject("RegulatoryChannelExclusions", getNativeValue(15), getDataType(15), getDataType(15));
    }
    /** {@inheritDoc} */
    @Override public void postLoad(GXXmlReader reader) { }
}
