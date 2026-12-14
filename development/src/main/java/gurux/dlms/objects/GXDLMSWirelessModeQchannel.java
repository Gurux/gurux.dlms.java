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
import gurux.dlms.objects.enums.AddressState;
/**
 * Configures wireless mode Q device and group addressing.
 * Instances are mutable and must be externally synchronized when shared.
 * Array and collection accessors retain caller-owned references.
 */
public class GXDLMSWirelessModeQchannel extends GXDLMSObject implements IGXDLMSBase {
    /** Whether an address has been assigned since power-up. */
    private AddressState addressState = AddressState.NONE;

    /**
     * Gets whether an address has been assigned since power-up.
     * @return Whether an address has been assigned since power-up.
     */
    public final AddressState getAddressState() {
        return addressState;
    }

    /**
     * Sets whether an address has been assigned since power-up.
     * @param value Whether an address has been assigned since power-up.
     */
    public final void setAddressState(final AddressState value) {
        addressState = value;
    }

    /** Current assigned network device address. */
    private byte[] deviceAddress = new byte[0];

    /**
     * Gets current assigned network device address.
     * @return Current assigned network device address.
     */
    public final byte[] getDeviceAddress() {
        return deviceAddress;
    }

    /**
     * Sets current assigned network device address.
     * @param value Current assigned network device address.
     */
    public final void setDeviceAddress(final byte[] value) {
        deviceAddress = value;
    }

    /** Group address mask for short-form addressing. */
    private byte[] addressMask = new byte[0];

    /**
     * Gets group address mask for short-form addressing.
     * @return Group address mask for short-form addressing.
     */
    public final byte[] getAddressMask() {
        return addressMask;
    }

    /**
     * Sets group address mask for short-form addressing.
     * @param value Group address mask for short-form addressing.
     */
    public final void setAddressMask(final byte[] value) {
        addressMask = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSWirelessModeQchannel() {
        this(null, 0);
    }

    /**
     * Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSWirelessModeQchannel(final String ln) {
        this(ln, 0);
    }

    /**
     * Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSWirelessModeQchannel(final String ln, final int sn) {
        super(ObjectType.WIRELESS_MODE_Q_CHANNEL, ln, sn);
        setVersion(1);
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        return new Object[] { getLogicalName(), addressState, deviceAddress, addressMask };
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
        return 4;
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
            return DataType.ENUM;
        case 3:
            return DataType.OCTET_STRING;
        case 4:
            return DataType.OCTET_STRING;
        default:
            throw new IllegalArgumentException(CoreObjectsMessages.get("InvalidAttributeIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        return new String[] { CoreObjectsMessages.get("LogicalName"), CoreObjectsMessages.get("AddressState"), CoreObjectsMessages.get("DeviceAddress"), CoreObjectsMessages.get("AddressMask") };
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
            return addressState.getValue();
        case 3:
            return deviceAddress;
        case 4:
            return addressMask;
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
            addressState = AddressState.forValue(((Number) e.getValue()).intValue());
            break;
        case 3:
            deviceAddress = (byte[]) e.getValue();
            break;
        case 4:
            addressMask = (byte[]) e.getValue();
            break;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            break;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        addressState = AddressState.forValue(reader.readElementContentAsInt("AddressState"));
        deviceAddress = GXCommon.hexToBytes(reader.readElementContentAsString("DeviceAddress"));
        addressMask = GXCommon.hexToBytes(reader.readElementContentAsString("AddressMask"));
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("AddressState", addressState.getValue());
        writer.writeElementString("DeviceAddress", GXCommon.toHex(deviceAddress, false));
        writer.writeElementString("AddressMask", GXCommon.toHex(addressMask, false));
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
        // All attributes are self-contained.
    }

}
