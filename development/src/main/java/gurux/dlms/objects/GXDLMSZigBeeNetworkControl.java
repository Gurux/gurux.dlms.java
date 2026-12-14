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
import java.util.Arrays;
import gurux.dlms.GXArray;
import gurux.dlms.GXStructure;
import gurux.dlms.GXByteBuffer;
import gurux.dlms.GXDLMSClient;
import gurux.dlms.GXEnum;
import gurux.dlms.GXBitString;
/**
 * Controls ZigBee commissioning, device authorization and PAN maintenance.
 * Instances are mutable and must be externally synchronized when shared.
 * Array and collection accessors retain caller-owned references.
 */
public class GXDLMSZigBeeNetworkControl extends GXDLMSObject implements IGXDLMSBase {
    /** Whether new devices may join the network. */
    private boolean enableDisableJoining;

    /**
     * Gets whether new devices may join the network.
     * @return Whether new devices may join the network.
     */
    public final boolean isEnableDisableJoining() {
        return enableDisableJoining;
    }

    /**
     * Sets whether new devices may join the network.
     * @param value Whether new devices may join the network.
     */
    public final void setEnableDisableJoining(final boolean value) {
        enableDisableJoining = value;
    }

    /** Joining permission timeout in seconds. */
    private int joinTimeout = 60;

    /**
     * Gets joining permission timeout in seconds.
     * @return Joining permission timeout in seconds.
     */
    public final int getJoinTimeout() {
        return joinTimeout;
    }

    /**
     * Sets joining permission timeout in seconds.
     * @param value Joining permission timeout in seconds.
     */
    public final void setJoinTimeout(final int value) {
        joinTimeout = value;
    }

    /** Authorized active-device diagnostics. */
    private List<GXDLMSZigBeeActiveDevice> activeDevices = new ArrayList<GXDLMSZigBeeActiveDevice>();

    /**
     * Gets authorized active-device diagnostics.
     * @return Authorized active-device diagnostics.
     */
    public final List<GXDLMSZigBeeActiveDevice> getActiveDevices() {
        return activeDevices;
    }

    /**
     * Sets authorized active-device diagnostics.
     * @param value Authorized active-device diagnostics.
     */
    public final void setActiveDevices(final List<GXDLMSZigBeeActiveDevice> value) {
        activeDevices = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSZigBeeNetworkControl() {
        this("0.0.30.3.0.255", 0);
    }

    /**
     * Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSZigBeeNetworkControl(final String ln) {
        this(ln, 0);
    }

    /**
     * Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSZigBeeNetworkControl(final String ln, final int sn) {
        super(ObjectType.ZIG_BEE_NETWORK_CONTROL, ln, sn);
        setVersion(0);
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        return new Object[] { getLogicalName(), enableDisableJoining, joinTimeout, activeDevices };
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
        return 11;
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
            return DataType.BOOLEAN;
        case 3:
            return DataType.UINT16;
        case 4:
            return DataType.ARRAY;
        default:
            throw new IllegalArgumentException(CoreObjectsMessages.get("InvalidAttributeIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        return new String[] { CoreObjectsMessages.get("LogicalName"), CoreObjectsMessages.get("EnableDisableJoining"), CoreObjectsMessages.get("JoinTimeout"), CoreObjectsMessages.get("ActiveDevices") };
    }

    /** {@inheritDoc} */
    @Override
    public String[] getMethodNames() {
        return new String[] { CoreObjectsMessages.get("RegisterDevice"), CoreObjectsMessages.get("UnregisterDevice"), CoreObjectsMessages.get("UnregisterAllDevices"), CoreObjectsMessages.get("BackupPan"), CoreObjectsMessages.get("RestorePan"), CoreObjectsMessages.get("IdentifyDevice"), CoreObjectsMessages.get("RemoveMirror"), CoreObjectsMessages.get("UpdateNetworkKey"), CoreObjectsMessages.get("UpdateLinkKey"), CoreObjectsMessages.get("CreatePan"), CoreObjectsMessages.get("RemovePan") };
    }

    /** {@inheritDoc} */
    @Override
    public Object getValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        switch (e.getIndex()) {
        case 1:
            return GXCommon.logicalNameToBytes(getLogicalName());
        case 2:
            return enableDisableJoining;
        case 3:
            return joinTimeout;
        case 4:
            return encodeDevices(settings);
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
            enableDisableJoining = (Boolean) e.getValue();
            break;
        case 3:
            joinTimeout = ((Number) e.getValue()).intValue();
            break;
        case 4:
            decodeDevices(e.getValue());
            break;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            break;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        enableDisableJoining = reader.readElementContentAsInt("EnableDisableJoining") != 0;
        joinTimeout = reader.readElementContentAsInt("JoinTimeout");
        decodeDevices(reader.readElementContentAsObject("ActiveDevices", new GXArray(), null, 0));
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("EnableDisableJoining", enableDisableJoining);
        writer.writeElementString("JoinTimeout", joinTimeout);
        writer.writeElementObject("ActiveDevices", deviceValues());
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
        // All attributes are self-contained.
    }

    /**
     * Authorizes a device using a link key or installation code.
     * @param client Client encoding the action request.
     * @param ieeeAddress Eight-octet IEEE address.
     * @param keyType Zero for a link key, one for an installation code.
     * @param key Link key or installation code.
     * @param deviceType COSEM ZigBee device classification.
     * @return Encoded action request frames.
     * @throws java.security.InvalidKeyException If request signing or encryption fails.
     * @throws java.security.NoSuchAlgorithmException If request signing or encryption fails.
     * @throws javax.crypto.NoSuchPaddingException If request signing or encryption fails.
     * @throws java.security.InvalidAlgorithmParameterException If request signing or encryption fails.
     * @throws javax.crypto.IllegalBlockSizeException If request signing or encryption fails.
     * @throws javax.crypto.BadPaddingException If request signing or encryption fails.
     * @throws java.security.SignatureException If request signing or encryption fails.
     */
    public byte[][] registerDevice(final GXDLMSClient client, final byte[] ieeeAddress, final short keyType, final byte[] key, final short deviceType)
            throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.InvalidAlgorithmParameterException, javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException, java.security.SignatureException {
        return client.method(this, 1, encodeStructure(ieeeAddress, new GXEnum(keyType), key, new GXEnum(deviceType)), DataType.STRUCTURE);
    }

    /**
     * Requests the addressed device to leave the PAN.
     * @param client Client encoding the action request.
     * @param data Eight-octet IEEE device address.
     * @return Encoded action request frames.
     * @throws java.security.InvalidKeyException If request signing or encryption fails.
     * @throws java.security.NoSuchAlgorithmException If request signing or encryption fails.
     * @throws javax.crypto.NoSuchPaddingException If request signing or encryption fails.
     * @throws java.security.InvalidAlgorithmParameterException If request signing or encryption fails.
     * @throws javax.crypto.IllegalBlockSizeException If request signing or encryption fails.
     * @throws javax.crypto.BadPaddingException If request signing or encryption fails.
     * @throws java.security.SignatureException If request signing or encryption fails.
     */
    public byte[][] unregisterDevice(final GXDLMSClient client, final byte[] data)
            throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.InvalidAlgorithmParameterException, javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException, java.security.SignatureException {
        return client.method(this, 2, data, DataType.OCTET_STRING);
    }

    /**
     * Requests an on-site indication from the addressed device.
     * @param client Client encoding the action request.
     * @param data Eight-octet IEEE device address.
     * @return Encoded action request frames.
     * @throws java.security.InvalidKeyException If request signing or encryption fails.
     * @throws java.security.NoSuchAlgorithmException If request signing or encryption fails.
     * @throws javax.crypto.NoSuchPaddingException If request signing or encryption fails.
     * @throws java.security.InvalidAlgorithmParameterException If request signing or encryption fails.
     * @throws javax.crypto.IllegalBlockSizeException If request signing or encryption fails.
     * @throws javax.crypto.BadPaddingException If request signing or encryption fails.
     * @throws java.security.SignatureException If request signing or encryption fails.
     */
    public byte[][] identifyDevice(final GXDLMSClient client, final byte[] data)
            throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.InvalidAlgorithmParameterException, javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException, java.security.SignatureException {
        return client.method(this, 6, data, DataType.OCTET_STRING);
    }

    /**
     * Requests propagation of a new link key to the addressed device.
     * @param client Client encoding the action request.
     * @param data Eight-octet IEEE device address.
     * @return Encoded action request frames.
     * @throws java.security.InvalidKeyException If request signing or encryption fails.
     * @throws java.security.NoSuchAlgorithmException If request signing or encryption fails.
     * @throws javax.crypto.NoSuchPaddingException If request signing or encryption fails.
     * @throws java.security.InvalidAlgorithmParameterException If request signing or encryption fails.
     * @throws javax.crypto.IllegalBlockSizeException If request signing or encryption fails.
     * @throws javax.crypto.BadPaddingException If request signing or encryption fails.
     * @throws java.security.SignatureException If request signing or encryption fails.
     */
    public byte[][] updateLinkKey(final GXDLMSClient client, final byte[] data)
            throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.InvalidAlgorithmParameterException, javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException, java.security.SignatureException {
        return client.method(this, 9, data, DataType.OCTET_STRING);
    }

    /**
     * Requests all authorized devices to leave the PAN.
     * @param client Client encoding the action request.

     * @return Encoded action request frames.
     * @throws java.security.InvalidKeyException If request signing or encryption fails.
     * @throws java.security.NoSuchAlgorithmException If request signing or encryption fails.
     * @throws javax.crypto.NoSuchPaddingException If request signing or encryption fails.
     * @throws java.security.InvalidAlgorithmParameterException If request signing or encryption fails.
     * @throws javax.crypto.IllegalBlockSizeException If request signing or encryption fails.
     * @throws javax.crypto.BadPaddingException If request signing or encryption fails.
     * @throws java.security.SignatureException If request signing or encryption fails.
     */
    public byte[][] unregisterAllDevices(final GXDLMSClient client)
            throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.InvalidAlgorithmParameterException, javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException, java.security.SignatureException {
        return client.method(this, 3, 0, DataType.INT8);
    }

    /**
     * Requests a backup of the PAN identity and authorized keys.
     * @param client Client encoding the action request.

     * @return Encoded action request frames.
     * @throws java.security.InvalidKeyException If request signing or encryption fails.
     * @throws java.security.NoSuchAlgorithmException If request signing or encryption fails.
     * @throws javax.crypto.NoSuchPaddingException If request signing or encryption fails.
     * @throws java.security.InvalidAlgorithmParameterException If request signing or encryption fails.
     * @throws javax.crypto.IllegalBlockSizeException If request signing or encryption fails.
     * @throws javax.crypto.BadPaddingException If request signing or encryption fails.
     * @throws java.security.SignatureException If request signing or encryption fails.
     */
    public byte[][] backupPan(final GXDLMSClient client)
            throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.InvalidAlgorithmParameterException, javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException, java.security.SignatureException {
        return client.method(this, 4, 0, DataType.INT8);
    }

    /**
     * Requests propagation of a new PAN network key.
     * @param client Client encoding the action request.

     * @return Encoded action request frames.
     * @throws java.security.InvalidKeyException If request signing or encryption fails.
     * @throws java.security.NoSuchAlgorithmException If request signing or encryption fails.
     * @throws javax.crypto.NoSuchPaddingException If request signing or encryption fails.
     * @throws java.security.InvalidAlgorithmParameterException If request signing or encryption fails.
     * @throws javax.crypto.IllegalBlockSizeException If request signing or encryption fails.
     * @throws javax.crypto.BadPaddingException If request signing or encryption fails.
     * @throws java.security.SignatureException If request signing or encryption fails.
     */
    public byte[][] updateNetworkKey(final GXDLMSClient client)
            throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.InvalidAlgorithmParameterException, javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException, java.security.SignatureException {
        return client.method(this, 8, 0, DataType.INT8);
    }

    /**
     * Creates a PAN using the associated SAS startup configuration.
     * @param client Client encoding the action request.

     * @return Encoded action request frames.
     * @throws java.security.InvalidKeyException If request signing or encryption fails.
     * @throws java.security.NoSuchAlgorithmException If request signing or encryption fails.
     * @throws javax.crypto.NoSuchPaddingException If request signing or encryption fails.
     * @throws java.security.InvalidAlgorithmParameterException If request signing or encryption fails.
     * @throws javax.crypto.IllegalBlockSizeException If request signing or encryption fails.
     * @throws javax.crypto.BadPaddingException If request signing or encryption fails.
     * @throws java.security.SignatureException If request signing or encryption fails.
     */
    public byte[][] createPan(final GXDLMSClient client)
            throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.InvalidAlgorithmParameterException, javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException, java.security.SignatureException {
        return client.method(this, 10, 0, DataType.INT8);
    }

    /**
     * Destroys the PAN and its associated settings.
     * @param client Client encoding the action request.

     * @return Encoded action request frames.
     * @throws java.security.InvalidKeyException If request signing or encryption fails.
     * @throws java.security.NoSuchAlgorithmException If request signing or encryption fails.
     * @throws javax.crypto.NoSuchPaddingException If request signing or encryption fails.
     * @throws java.security.InvalidAlgorithmParameterException If request signing or encryption fails.
     * @throws javax.crypto.IllegalBlockSizeException If request signing or encryption fails.
     * @throws javax.crypto.BadPaddingException If request signing or encryption fails.
     * @throws java.security.SignatureException If request signing or encryption fails.
     */
    public byte[][] removePan(final GXDLMSClient client)
            throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.InvalidAlgorithmParameterException, javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException, java.security.SignatureException {
        return client.method(this, 11, 0, DataType.INT8);
    }

    /**
     * Removes a device mirror using companion-specific controls.
     * @param client Client encoding the action request.
     * @param macAddress Eight-octet mirrored device address.
     * @param mirrorControl Companion-specific removal controls.
     * @return Encoded action request frames.
     * @throws java.security.InvalidKeyException If request signing or encryption fails.
     * @throws java.security.NoSuchAlgorithmException If request signing or encryption fails.
     * @throws javax.crypto.NoSuchPaddingException If request signing or encryption fails.
     * @throws java.security.InvalidAlgorithmParameterException If request signing or encryption fails.
     * @throws javax.crypto.IllegalBlockSizeException If request signing or encryption fails.
     * @throws javax.crypto.BadPaddingException If request signing or encryption fails.
     * @throws java.security.SignatureException If request signing or encryption fails.
     */
    public byte[][] removeMirror(final GXDLMSClient client, final byte[] macAddress, final GXBitString mirrorControl)
            throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.InvalidAlgorithmParameterException, javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException, java.security.SignatureException {
        return client.method(this, 7, encodeStructure(macAddress, mirrorControl), DataType.STRUCTURE);
    }

    /**
     * Restores the PAN from its identifier and backed-up device key hashes.
     * @param client Client encoding the action request.
     * @param extendedPanId Eight-octet PAN identifier.
     * @param devices Devices and their hashed trust-center keys.
     * @return Encoded action request frames.
     * @throws java.security.InvalidKeyException If request signing or encryption fails.
     * @throws java.security.NoSuchAlgorithmException If request signing or encryption fails.
     * @throws javax.crypto.NoSuchPaddingException If request signing or encryption fails.
     * @throws java.security.InvalidAlgorithmParameterException If request signing or encryption fails.
     * @throws javax.crypto.IllegalBlockSizeException If request signing or encryption fails.
     * @throws javax.crypto.BadPaddingException If request signing or encryption fails.
     * @throws java.security.SignatureException If request signing or encryption fails.
     */
    public byte[][] restorePan(final GXDLMSClient client, final byte[] extendedPanId, final Iterable<GXDLMSZigBeeBackupDevice> devices)
            throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.InvalidAlgorithmParameterException, javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException, java.security.SignatureException {
        return client.method(this, 5, encodeStructure(extendedPanId, backupValues(devices)), DataType.STRUCTURE);
    }

    /**
     * Builds typed active-device wire values.
     * @return Active-device array.
     */
    private GXArray deviceValues() {
        GXArray result = new GXArray();
        if (activeDevices != null) {
            for (GXDLMSZigBeeActiveDevice device : activeDevices) {
                result.add(device.toStructure());
            }
        }
        return result;
    }

    /**
     * Encodes active-device diagnostics.
     * @param settings Current serialization settings.
     * @return AXDR array including its tag.
     */
    private byte[] encodeDevices(final GXDLMSSettings settings) {
        GXByteBuffer data = new GXByteBuffer();
        GXCommon.setData(settings, data, DataType.ARRAY, deviceValues());
        return data.array();
    }

    /**
     * Applies decoded active-device diagnostics.
     * @param value Decoded COSEM array, or null for an empty list.
     */
    private void decodeDevices(final Object value) {
        List<GXDLMSZigBeeActiveDevice> devices = new ArrayList<GXDLMSZigBeeActiveDevice>();
        if (value != null) {
            for (Object item : (Iterable<?>) value) {
                devices.add(GXDLMSZigBeeActiveDevice.fromStructure(item));
            }
        }
        activeDevices = devices;
    }

    /**
     * Encodes an action structure with explicit field types.
     * @param fields Structure fields in protocol order.
     * @return AXDR structure including its tag.
     */
    private static byte[] encodeStructure(final Object... fields) {
        GXStructure value = new GXStructure();
        value.addAll(Arrays.asList(fields));
        GXByteBuffer data = new GXByteBuffer();
        GXCommon.setData(null, data, DataType.STRUCTURE, value);
        return data.array();
    }

    /**
     * Builds the device key-hash array for PAN restoration.
     * @param devices Backed-up device records.
     * @return COSEM array of address and key-hash structures.
     */
    private static GXArray backupValues(final Iterable<GXDLMSZigBeeBackupDevice> devices) {
        GXArray result = new GXArray();
        for (GXDLMSZigBeeBackupDevice device : devices) {
            GXStructure fields = new GXStructure();
            fields.add(device.getMacAddress());
            fields.add(device.getHashedTrustCenterLinkKey());
            result.add(fields);
        }
        return result;
    }

}
