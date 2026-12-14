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

import java.util.Arrays;
import java.util.List;
import gurux.dlms.GXBitString;
import gurux.dlms.GXByteBuffer;
import gurux.dlms.GXDateTime;
import gurux.dlms.GXDLMSClient;
import gurux.dlms.GXStructure;
import gurux.dlms.GXUInt8;
import gurux.dlms.enums.DataType;
import gurux.dlms.internal.GXCommon;

/** Fourteen-field ZigBee active-device diagnostic record. Mutable and externally synchronized when shared. */
public class GXDLMSZigBeeActiveDevice {
    /** Creates an empty diagnostic record with protocol-sized address and status fields. */
    public GXDLMSZigBeeActiveDevice() {
    }
    /** Eight-octet device IEEE address. */
    private byte[] macAddress = new byte[8];

    /**
     * Gets eight-octet device IEEE address.
     * @return Eight-octet device IEEE address.
     */
    public final byte[] getMacAddress() {
        return macAddress;
    }

    /**
     * Sets eight-octet device IEEE address.
     * @param value Eight-octet device IEEE address.
     */
    public final void setMacAddress(final byte[] value) {
        macAddress = value;
    }

    /** Eight authorization and activity status bits. */
    private GXBitString status = new GXBitString("00000000");

    /**
     * Gets eight authorization and activity status bits.
     * @return Eight authorization and activity status bits.
     */
    public final GXBitString getStatus() {
        return status;
    }

    /**
     * Sets eight authorization and activity status bits.
     * @param value Eight authorization and activity status bits.
     */
    public final void setStatus(final GXBitString value) {
        status = value;
    }

    /** Max RSSI during the previous day. */
    private byte maxRssi;

    /**
     * Gets max RSSI during the previous day.
     * @return Max RSSI during the previous day.
     */
    public final byte getMaxRssi() {
        return maxRssi;
    }

    /**
     * Sets max RSSI during the previous day.
     * @param value Max RSSI during the previous day.
     */
    public final void setMaxRssi(final byte value) {
        maxRssi = value;
    }

    /** Average RSSI during the previous day. */
    private byte averageRssi;

    /**
     * Gets average RSSI during the previous day.
     * @return Average RSSI during the previous day.
     */
    public final byte getAverageRssi() {
        return averageRssi;
    }

    /**
     * Sets average RSSI during the previous day.
     * @param value Average RSSI during the previous day.
     */
    public final void setAverageRssi(final byte value) {
        averageRssi = value;
    }

    /** Min RSSI during the previous day. */
    private byte minRssi;

    /**
     * Gets min RSSI during the previous day.
     * @return Min RSSI during the previous day.
     */
    public final byte getMinRssi() {
        return minRssi;
    }

    /**
     * Sets min RSSI during the previous day.
     * @param value Min RSSI during the previous day.
     */
    public final void setMinRssi(final byte value) {
        minRssi = value;
    }

    /** Max link quality during the previous day. */
    private short maxLqi;

    /**
     * Gets max link quality during the previous day.
     * @return Max link quality during the previous day.
     */
    public final short getMaxLqi() {
        return maxLqi;
    }

    /**
     * Sets max link quality during the previous day.
     * @param value Max link quality during the previous day.
     */
    public final void setMaxLqi(final short value) {
        maxLqi = value;
    }

    /** Average link quality during the previous day. */
    private short averageLqi;

    /**
     * Gets average link quality during the previous day.
     * @return Average link quality during the previous day.
     */
    public final short getAverageLqi() {
        return averageLqi;
    }

    /**
     * Sets average link quality during the previous day.
     * @param value Average link quality during the previous day.
     */
    public final void setAverageLqi(final short value) {
        averageLqi = value;
    }

    /** Min link quality during the previous day. */
    private short minLqi;

    /**
     * Gets min link quality during the previous day.
     * @return Min link quality during the previous day.
     */
    public final short getMinLqi() {
        return minLqi;
    }

    /**
     * Sets min link quality during the previous day.
     * @param value Min link quality during the previous day.
     */
    public final void setMinLqi(final short value) {
        minLqi = value;
    }

    /** Date and time of the last device communication. */
    private GXDateTime lastCommunication = new GXDateTime(1, 1, 1, 0, 0, 0, 0);

    /**
     * Gets date and time of the last device communication.
     * @return Date and time of the last device communication.
     */
    public final GXDateTime getLastCommunication() {
        return lastCommunication;
    }

    /**
     * Sets date and time of the last device communication.
     * @param value Date and time of the last device communication.
     */
    public final void setLastCommunication(final GXDateTime value) {
        lastCommunication = value;
    }

    /** Number Of Hops reported by the device. */
    private short numberOfHops;

    /**
     * Gets number Of Hops reported by the device.
     * @return Number Of Hops reported by the device.
     */
    public final short getNumberOfHops() {
        return numberOfHops;
    }

    /**
     * Sets number Of Hops reported by the device.
     * @param value Number Of Hops reported by the device.
     */
    public final void setNumberOfHops(final short value) {
        numberOfHops = value;
    }

    /** Transmission Failures reported by the device. */
    private short transmissionFailures;

    /**
     * Gets transmission Failures reported by the device.
     * @return Transmission Failures reported by the device.
     */
    public final short getTransmissionFailures() {
        return transmissionFailures;
    }

    /**
     * Sets transmission Failures reported by the device.
     * @param value Transmission Failures reported by the device.
     */
    public final void setTransmissionFailures(final short value) {
        transmissionFailures = value;
    }

    /** Transmission Successes reported by the device. */
    private short transmissionSuccesses;

    /**
     * Gets transmission Successes reported by the device.
     * @return Transmission Successes reported by the device.
     */
    public final short getTransmissionSuccesses() {
        return transmissionSuccesses;
    }

    /**
     * Sets transmission Successes reported by the device.
     * @param value Transmission Successes reported by the device.
     */
    public final void setTransmissionSuccesses(final short value) {
        transmissionSuccesses = value;
    }

    /** Application Version reported by the device. */
    private short applicationVersion;

    /**
     * Gets application Version reported by the device.
     * @return Application Version reported by the device.
     */
    public final short getApplicationVersion() {
        return applicationVersion;
    }

    /**
     * Sets application Version reported by the device.
     * @param value Application Version reported by the device.
     */
    public final void setApplicationVersion(final short value) {
        applicationVersion = value;
    }

    /** Stack Version reported by the device. */
    private short stackVersion;

    /**
     * Gets stack Version reported by the device.
     * @return Stack Version reported by the device.
     */
    public final short getStackVersion() {
        return stackVersion;
    }

    /**
     * Sets stack Version reported by the device.
     * @param value Stack Version reported by the device.
     */
    public final void setStackVersion(final short value) {
        stackVersion = value;
    }

    /**
     * Builds a typed structure preserving signed RSSI and unsigned link-quality fields.
     * @return COSEM active-device structure.
     */
    GXStructure toStructure() {
        GXByteBuffer date = new GXByteBuffer();
        GXCommon.setData(null, date, DataType.OCTET_STRING, lastCommunication);
        GXStructure result = new GXStructure();
        result.addAll(Arrays.asList(macAddress, status, maxRssi, averageRssi, minRssi, new GXUInt8(maxLqi), new GXUInt8(averageLqi), new GXUInt8(minLqi), Arrays.copyOfRange(date.array(), 2, date.size()), new GXUInt8(numberOfHops), new GXUInt8(transmissionFailures), new GXUInt8(transmissionSuccesses), new GXUInt8(applicationVersion), new GXUInt8(stackVersion)));
        return result;
    }

    /**
     * Decodes the fourteen-field active-device structure.
     * @param value Decoded COSEM structure.
     * @return Typed device diagnostics.
     * @throws IllegalArgumentException If the field count is invalid.
     */
    static GXDLMSZigBeeActiveDevice fromStructure(final Object value) {
        if (!(value instanceof List<?>) || ((List<?>) value).size() != 14) {
            throw new IllegalArgumentException(CoreObjectsMessages.get("InvalidDeviceStructure"));
        }
        List<?> fields = (List<?>) value;
        GXDLMSZigBeeActiveDevice device = new GXDLMSZigBeeActiveDevice();
        device.macAddress = (byte[]) fields.get(0);
        device.status = fields.get(1) instanceof GXBitString ? (GXBitString) fields.get(1) : new GXBitString(fields.get(1).toString());
        device.maxRssi = ((Number) fields.get(2)).byteValue();
        device.averageRssi = ((Number) fields.get(3)).byteValue();
        device.minRssi = ((Number) fields.get(4)).byteValue();
        device.maxLqi = ((Number) fields.get(5)).shortValue();
        device.averageLqi = ((Number) fields.get(6)).shortValue();
        device.minLqi = ((Number) fields.get(7)).shortValue();
        device.lastCommunication = (GXDateTime) GXDLMSClient.changeType((byte[]) fields.get(8), DataType.DATETIME, false);
        device.numberOfHops = ((Number) fields.get(9)).shortValue();
        device.transmissionFailures = ((Number) fields.get(10)).shortValue();
        device.transmissionSuccesses = ((Number) fields.get(11)).shortValue();
        device.applicationVersion = ((Number) fields.get(12)).shortValue();
        device.stackVersion = ((Number) fields.get(13)).shortValue();
        return device;
    }
}
