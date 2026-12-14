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
 * Configures maximum tunnel payloads, protocol addressing, and idle tunnel expiration.
 * Instances are mutable and must be externally synchronized when shared.
 * Array and collection accessors retain caller-owned references.
 */
public class GXDLMSZigBeeTunnelSetup extends GXDLMSObject implements IGXDLMSBase {
    /** Largest incoming tunnel payload in octets. */
    private int maximumIncomingTransferSize = 1500;

    /**
     * Gets largest incoming tunnel payload in octets.
     * @return Largest incoming tunnel payload in octets.
     */
    public final int getMaximumIncomingTransferSize() {
        return maximumIncomingTransferSize;
    }

    /**
     * Sets largest incoming tunnel payload in octets.
     * @param value Largest incoming tunnel payload in octets.
     */
    public final void setMaximumIncomingTransferSize(final int value) {
        maximumIncomingTransferSize = value;
    }

    /** Largest outgoing tunnel payload in octets. */
    private int maximumOutgoingTransferSize = 1500;

    /**
     * Gets largest outgoing tunnel payload in octets.
     * @return Largest outgoing tunnel payload in octets.
     */
    public final int getMaximumOutgoingTransferSize() {
        return maximumOutgoingTransferSize;
    }

    /**
     * Sets largest outgoing tunnel payload in octets.
     * @param value Largest outgoing tunnel payload in octets.
     */
    public final void setMaximumOutgoingTransferSize(final int value) {
        maximumOutgoingTransferSize = value;
    }

    /** Six-octet protocol address defined by the companion specification. */
    private byte[] protocolAddress = new byte[6];

    /**
     * Gets six-octet protocol address defined by the companion specification.
     * @return Six-octet protocol address defined by the companion specification.
     */
    public final byte[] getProtocolAddress() {
        return protocolAddress;
    }

    /**
     * Sets six-octet protocol address defined by the companion specification.
     * @param value Six-octet protocol address defined by the companion specification.
     */
    public final void setProtocolAddress(final byte[] value) {
        protocolAddress = value;
    }

    /** Seconds of inactivity before releasing the tunnel. */
    private int closeTunnelTimeout = 65535;

    /**
     * Gets seconds of inactivity before releasing the tunnel.
     * @return Seconds of inactivity before releasing the tunnel.
     */
    public final int getCloseTunnelTimeout() {
        return closeTunnelTimeout;
    }

    /**
     * Sets seconds of inactivity before releasing the tunnel.
     * @param value Seconds of inactivity before releasing the tunnel.
     */
    public final void setCloseTunnelTimeout(final int value) {
        closeTunnelTimeout = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSZigBeeTunnelSetup() {
        this("0.0.30.4.0.255", 0);
    }

    /**
     * Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSZigBeeTunnelSetup(final String ln) {
        this(ln, 0);
    }

    /**
     * Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSZigBeeTunnelSetup(final String ln, final int sn) {
        super(ObjectType.ZIG_BEE_TUNNEL_SETUP, ln, sn);
        setVersion(0);
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        return new Object[] { getLogicalName(), maximumIncomingTransferSize, maximumOutgoingTransferSize, protocolAddress, closeTunnelTimeout };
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
        return 5;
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
            return DataType.UINT16;
        case 4:
            return DataType.OCTET_STRING;
        case 5:
            return DataType.UINT16;
        default:
            throw new IllegalArgumentException(CoreObjectsMessages.get("InvalidAttributeIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        return new String[] { CoreObjectsMessages.get("LogicalName"), CoreObjectsMessages.get("MaximumIncomingTransferSize"), CoreObjectsMessages.get("MaximumOutgoingTransferSize"), CoreObjectsMessages.get("ProtocolAddress"), CoreObjectsMessages.get("CloseTunnelTimeout") };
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
            return maximumIncomingTransferSize;
        case 3:
            return maximumOutgoingTransferSize;
        case 4:
            return protocolAddress;
        case 5:
            return closeTunnelTimeout;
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
            maximumIncomingTransferSize = ((Number) e.getValue()).intValue();
            break;
        case 3:
            maximumOutgoingTransferSize = ((Number) e.getValue()).intValue();
            break;
        case 4:
            protocolAddress = (byte[]) e.getValue();
            break;
        case 5:
            closeTunnelTimeout = ((Number) e.getValue()).intValue();
            break;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            break;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        maximumIncomingTransferSize = reader.readElementContentAsInt("MaximumIncomingTransferSize");
        maximumOutgoingTransferSize = reader.readElementContentAsInt("MaximumOutgoingTransferSize");
        protocolAddress = GXCommon.hexToBytes(reader.readElementContentAsString("ProtocolAddress"));
        closeTunnelTimeout = reader.readElementContentAsInt("CloseTunnelTimeout");
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("MaximumIncomingTransferSize", maximumIncomingTransferSize);
        writer.writeElementString("MaximumOutgoingTransferSize", maximumOutgoingTransferSize);
        writer.writeElementString("ProtocolAddress", GXCommon.toHex(protocolAddress, false));
        writer.writeElementString("CloseTunnelTimeout", closeTunnelTimeout);
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
        // All attributes are self-contained.
    }

}
