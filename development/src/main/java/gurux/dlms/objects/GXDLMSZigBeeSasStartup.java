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
import javax.xml.stream.XMLStreamException;
import gurux.dlms.GXDLMSSettings;
import gurux.dlms.ValueEventArgs;
import gurux.dlms.enums.DataType;
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.enums.ObjectType;
import gurux.dlms.internal.GXCommon;

/**
 * Configures ZigBee network identity, commissioning state, radio channels, and security keys.
 * Instances are mutable and must be externally synchronized when shared.
 * Array and collection accessors retain caller-owned references.
 */
public class GXDLMSZigBeeSasStartup extends GXDLMSObject implements IGXDLMSBase {
    /** Assigned local ZigBee device address. */
    private int shortAddress = 65535;

    /**
     * Gets assigned local ZigBee device address.
     * @return Assigned local ZigBee device address.
     */
    public final int getShortAddress() {
        return shortAddress;
    }

    /**
     * Sets assigned local ZigBee device address.
     * @param value Assigned local ZigBee device address.
     */
    public final void setShortAddress(final int value) {
        shortAddress = value;
    }

    /** Eight-octet extended network identifier. */
    private byte[] extendedPanId = new byte[8];

    /**
     * Gets eight-octet extended network identifier.
     * @return Eight-octet extended network identifier.
     */
    public final byte[] getExtendedPanId() {
        return extendedPanId;
    }

    /**
     * Sets eight-octet extended network identifier.
     * @param value Eight-octet extended network identifier.
     */
    public final void setExtendedPanId(final byte[] value) {
        extendedPanId = value;
    }

    /** Local 16-bit network identifier. */
    private int panId = 65535;

    /**
     * Gets local 16-bit network identifier.
     * @return Local 16-bit network identifier.
     */
    public final int getPanId() {
        return panId;
    }

    /**
     * Sets local 16-bit network identifier.
     * @param value Local 16-bit network identifier.
     */
    public final void setPanId(final int value) {
        panId = value;
    }

    /** Permitted radio channels as a bit mask. */
    private long channelMask = 0;

    /**
     * Gets permitted radio channels as a bit mask.
     * @return Permitted radio channels as a bit mask.
     */
    public final long getChannelMask() {
        return channelMask;
    }

    /**
     * Sets permitted radio channels as a bit mask.
     * @param value Permitted radio channels as a bit mask.
     */
    public final void setChannelMask(final long value) {
        channelMask = value;
    }

    /** ZigBee protocol version. */
    private short protocolVersion = 2;

    /**
     * Gets zigBee protocol version.
     * @return ZigBee protocol version.
     */
    public final short getProtocolVersion() {
        return protocolVersion;
    }

    /**
     * Sets zigBee protocol version.
     * @param value ZigBee protocol version.
     */
    public final void setProtocolVersion(final short value) {
        protocolVersion = value;
    }

    /** Stack profile: one for ZigBee, two for ZigBee PRO. */
    private short stackProfile = 2;

    /**
     * Gets stack profile: one for ZigBee, two for ZigBee PRO.
     * @return Stack profile: one for ZigBee, two for ZigBee PRO.
     */
    public final short getStackProfile() {
        return stackProfile;
    }

    /**
     * Sets stack profile: one for ZigBee, two for ZigBee PRO.
     * @param value Stack profile: one for ZigBee, two for ZigBee PRO.
     */
    public final void setStackProfile(final short value) {
        stackProfile = value;
    }

    /** Commissioning state: zero commissioned, two uncommissioned. */
    private short startUpControl = 2;

    /**
     * Gets commissioning state: zero commissioned, two uncommissioned.
     * @return Commissioning state: zero commissioned, two uncommissioned.
     */
    public final short getStartUpControl() {
        return startUpControl;
    }

    /**
     * Sets commissioning state: zero commissioned, two uncommissioned.
     * @param value Commissioning state: zero commissioned, two uncommissioned.
     */
    public final void setStartUpControl(final short value) {
        startUpControl = value;
    }

    /** Eight-octet trust center address. */
    private byte[] trustCenterAddress = new byte[8];

    /**
     * Gets eight-octet trust center address.
     * @return Eight-octet trust center address.
     */
    public final byte[] getTrustCenterAddress() {
        return trustCenterAddress;
    }

    /**
     * Sets eight-octet trust center address.
     * @param value Eight-octet trust center address.
     */
    public final void setTrustCenterAddress(final byte[] value) {
        trustCenterAddress = value;
    }

    /** Point-to-point APS link key. */
    private byte[] linkKey = new byte[16];

    /**
     * Gets point-to-point APS link key.
     * @return Point-to-point APS link key.
     */
    public final byte[] getLinkKey() {
        return linkKey;
    }

    /**
     * Sets point-to-point APS link key.
     * @param value Point-to-point APS link key.
     */
    public final void setLinkKey(final byte[] value) {
        linkKey = value;
    }

    /** Key securing network communications. */
    private byte[] networkKey = new byte[16];

    /**
     * Gets key securing network communications.
     * @return Key securing network communications.
     */
    public final byte[] getNetworkKey() {
        return networkKey;
    }

    /**
     * Sets key securing network communications.
     * @param value Key securing network communications.
     */
    public final void setNetworkKey(final byte[] value) {
        networkKey = value;
    }

    /** Whether a device may join without initial link-key protection. */
    private boolean useInsecureJoin = false;

    /**
     * Gets whether a device may join without initial link-key protection.
     * @return Whether a device may join without initial link-key protection.
     */
    public final boolean isUseInsecureJoin() {
        return useInsecureJoin;
    }

    /**
     * Sets whether a device may join without initial link-key protection.
     * @param value Whether a device may join without initial link-key protection.
     */
    public final void setUseInsecureJoin(final boolean value) {
        useInsecureJoin = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSZigBeeSasStartup() {
        this("0.0.30.0.0.255", 0);
    }

    /**
     * Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSZigBeeSasStartup(final String ln) {
        this(ln, 0);
    }

    /**
     * Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSZigBeeSasStartup(final String ln, final int sn) {
        super(ObjectType.ZIG_BEE_SAS_STARTUP, ln, sn);
        setVersion(0);
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        return new Object[] { getLogicalName(), shortAddress, extendedPanId, panId, channelMask, protocolVersion, stackProfile, startUpControl, trustCenterAddress, linkKey, networkKey, useInsecureJoin };
    }

    /** {@inheritDoc} */
    @Override
    public int[] getAttributeIndexToRead(final boolean all) {
        List<Integer> attributes = new ArrayList<Integer>();
        for (int index = 1; index <= getAttributeCount(); ++index) {
            if (all || (index == 1 ? getLogicalName() == null || getLogicalName().isEmpty() : canRead(index))) {
                attributes.add(index);
            }
        }
        return GXDLMSObjectHelpers.toIntArray(attributes);
    }

    /** {@inheritDoc} */
    @Override
    public int getAttributeCount() {
        return 12;
    }

    /** {@inheritDoc} */
    @Override
    public int getMethodCount() {
        return 0;
    }

    /**
     * {@inheritDoc}
     * @throws IllegalArgumentException If the attribute index is invalid.
     */
    @Override
    public DataType getDataType(final int index) {
        switch (index) {
        case 1:
            return DataType.OCTET_STRING;
        case 2:
            return DataType.UINT16;
        case 3:
            return DataType.OCTET_STRING;
        case 4:
            return DataType.UINT16;
        case 5:
            return DataType.UINT32;
        case 6:
            return DataType.UINT8;
        case 7:
            return DataType.ENUM;
        case 8:
            return DataType.UINT8;
        case 9:
            return DataType.OCTET_STRING;
        case 10:
            return DataType.OCTET_STRING;
        case 11:
            return DataType.OCTET_STRING;
        case 12:
            return DataType.BOOLEAN;
        default:
            throw new IllegalArgumentException(CoreObjectsMessages.get("InvalidAttributeIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        return new String[] { CoreObjectsMessages.get("LogicalName"), CoreObjectsMessages.get("ShortAddress"), CoreObjectsMessages.get("ExtendedPanId"), CoreObjectsMessages.get("PanId"), CoreObjectsMessages.get("ChannelMask"), CoreObjectsMessages.get("ProtocolVersion"), CoreObjectsMessages.get("StackProfile"), CoreObjectsMessages.get("StartUpControl"), CoreObjectsMessages.get("TrustCenterAddress"), CoreObjectsMessages.get("LinkKey"), CoreObjectsMessages.get("NetworkKey"), CoreObjectsMessages.get("UseInsecureJoin") };
    }

    /** {@inheritDoc} */
    @Override
    public String[] getMethodNames() {
        return new String[] {  };
    }

    /** {@inheritDoc} */
    @Override
    public Object getValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        switch (e.getIndex()) {
        case 1:
            return GXCommon.logicalNameToBytes(getLogicalName());
        case 2:
            return shortAddress;
        case 3:
            return extendedPanId;
        case 4:
            return panId;
        case 5:
            return channelMask;
        case 6:
            return protocolVersion;
        case 7:
            return stackProfile;
        case 8:
            return startUpControl;
        case 9:
            return trustCenterAddress;
        case 10:
            return linkKey;
        case 11:
            return networkKey;
        case 12:
            return useInsecureJoin;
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
            shortAddress = ((Number) e.getValue()).intValue();
            break;
        case 3:
            extendedPanId = (byte[]) e.getValue();
            break;
        case 4:
            panId = ((Number) e.getValue()).intValue();
            break;
        case 5:
            channelMask = ((Number) e.getValue()).longValue();
            break;
        case 6:
            protocolVersion = ((Number) e.getValue()).shortValue();
            break;
        case 7:
            stackProfile = ((Number) e.getValue()).shortValue();
            break;
        case 8:
            startUpControl = ((Number) e.getValue()).shortValue();
            break;
        case 9:
            trustCenterAddress = (byte[]) e.getValue();
            break;
        case 10:
            linkKey = (byte[]) e.getValue();
            break;
        case 11:
            networkKey = (byte[]) e.getValue();
            break;
        case 12:
            useInsecureJoin = (Boolean) e.getValue();
            break;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            break;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        shortAddress = reader.readElementContentAsInt("ShortAddress");
        extendedPanId = GXCommon.hexToBytes(reader.readElementContentAsString("ExtendedPanId"));
        panId = reader.readElementContentAsInt("PanId");
        channelMask = reader.readElementContentAsLong("ChannelMask");
        protocolVersion = (short) reader.readElementContentAsInt("ProtocolVersion");
        stackProfile = (short) reader.readElementContentAsInt("StackProfile");
        startUpControl = (short) reader.readElementContentAsInt("StartUpControl");
        trustCenterAddress = GXCommon.hexToBytes(reader.readElementContentAsString("TrustCenterAddress"));
        linkKey = GXCommon.hexToBytes(reader.readElementContentAsString("LinkKey"));
        networkKey = GXCommon.hexToBytes(reader.readElementContentAsString("NetworkKey"));
        useInsecureJoin = reader.readElementContentAsInt("UseInsecureJoin") != 0;
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("ShortAddress", shortAddress);
        writer.writeElementString("ExtendedPanId", GXCommon.toHex(extendedPanId, false));
        writer.writeElementString("PanId", panId);
        writer.writeElementString("ChannelMask", channelMask);
        writer.writeElementString("ProtocolVersion", protocolVersion);
        writer.writeElementString("StackProfile", stackProfile);
        writer.writeElementString("StartUpControl", startUpControl);
        writer.writeElementString("TrustCenterAddress", GXCommon.toHex(trustCenterAddress, false));
        writer.writeElementString("LinkKey", GXCommon.toHex(linkKey, false));
        writer.writeElementString("NetworkKey", GXCommon.toHex(networkKey, false));
        writer.writeElementString("UseInsecureJoin", useInsecureJoin);
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
        // All attributes are self-contained.
    }

}
