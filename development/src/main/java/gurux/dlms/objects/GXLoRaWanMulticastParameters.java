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

/** Configures a multicast group key, frame limits and scheduled class B or C receive session. Instances are mutable and are not thread safe. */
public class GXLoRaWanMulticastParameters {
    /** Creates an empty protocol structure. */
    public GXLoRaWanMulticastParameters() { }
    /** Gets or sets the multicast device address; zero denotes an unused group. */
    private long address;
    /** Returns this value.
     * @return multicast device address; zero denotes an unused group. */
    public long getAddress() { return address; }
    /** Sets this value.
     * @param value multicast device address; zero denotes an unused group. */
    public void setAddress(long value) { address = value; }

    /** Gets or sets the 128-bit multicast payload encryption key. */
    private byte[] key = new byte[0];
    /** Returns this value.
     * @return 128-bit multicast payload encryption key. */
    public byte[] getKey() { return key; }
    /** Sets this value.
     * @param value 128-bit multicast payload encryption key. */
    public void setKey(byte[] value) { key = value; }

    /** Gets or sets the lowest accepted multicast frame counter. */
    private long minimumFrameCounter;
    /** Returns this value.
     * @return lowest accepted multicast frame counter. */
    public long getMinimumFrameCounter() { return minimumFrameCounter; }
    /** Sets this value.
     * @param value lowest accepted multicast frame counter. */
    public void setMinimumFrameCounter(long value) { minimumFrameCounter = value; }

    /** Gets or sets the highest accepted multicast frame counter. */
    private long maximumFrameCounter;
    /** Returns this value.
     * @return highest accepted multicast frame counter. */
    public long getMaximumFrameCounter() { return maximumFrameCounter; }
    /** Sets this value.
     * @param value highest accepted multicast frame counter. */
    public void setMaximumFrameCounter(long value) { maximumFrameCounter = value; }

    /** Gets or sets the scheduled multicast session start date and time. */
    private GXDateTime startTime = new GXDateTime(1, 1, 1, 0, 0, 0, 0);
    /** Returns this value.
     * @return scheduled multicast session start date and time. */
    public GXDateTime getStartTime() { return startTime; }
    /** Sets this value.
     * @param value scheduled multicast session start date and time. */
    public void setStartTime(GXDateTime value) { startTime = value; }

    /** Gets or sets the maximum multicast session duration. */
    private int duration;
    /** Returns this value.
     * @return maximum multicast session duration. */
    public int getDuration() { return duration; }
    /** Sets this value.
     * @param value maximum multicast session duration. */
    public void setDuration(int value) { duration = value; }

    /** Gets or sets class B or class C reception during the multicast window. */
    private LoRaWanMulticastClass deviceClass = LoRaWanMulticastClass.values()[0];
    /** Returns this value.
     * @return Gets or sets class B or class C reception during the multicast window. */
    public LoRaWanMulticastClass getDeviceClass() { return deviceClass; }
    /** Sets this value.
     * @param value Gets or sets class B or class C reception during the multicast window. */
    public void setDeviceClass(LoRaWanMulticastClass value) { deviceClass = value; }

    /** Gets or sets the regional data-rate code used during the multicast receive session. */
    private short downlinkDataRate;
    /** Returns this value.
     * @return regional data-rate code used during the multicast receive session. */
    public short getDownlinkDataRate() { return downlinkDataRate; }
    /** Sets this value.
     * @param value regional data-rate code used during the multicast receive session. */
    public void setDownlinkDataRate(short value) { downlinkDataRate = value; }

    /** Gets or sets the multicast downlink frequency in hertz. */
    private long downlinkFrequency;
    /** Returns this value.
     * @return multicast downlink frequency in hertz. */
    public long getDownlinkFrequency() { return downlinkFrequency; }
    /** Sets this value.
     * @param value multicast downlink frequency in hertz. */
    public void setDownlinkFrequency(long value) { downlinkFrequency = value; }
    /** Builds a typed AXDR structure.
     * @return Ordered structure fields. */
    GXStructure toStructure() {
        GXStructure result = new GXStructure();
        result.add(new GXUInt32(address));
        result.add(key);
        result.add(new GXUInt32(minimumFrameCounter));
        result.add(new GXUInt32(maximumFrameCounter));
        result.add(startTime);
        result.add(new GXUInt16(duration));
        result.add(new GXEnum(deviceClass.getValue()));
        result.add(new GXUInt8(downlinkDataRate));
        result.add(new GXUInt32(downlinkFrequency));
        return result;
    }
    /** Decodes a COSEM structure.
     * @param value Decoded structure.
     * @return Populated model.
     * @throws IllegalArgumentException For malformed fields. */
    static GXLoRaWanMulticastParameters fromStructure(Object value) {
        List<?> fields = GXLpwanCodec.fields(value, 9);
        GXLoRaWanMulticastParameters result = new GXLoRaWanMulticastParameters();
        result.address = GXLpwanCodec.uint32(fields.get(0));
        result.key = GXLpwanCodec.octets(fields.get(1));
        result.minimumFrameCounter = GXLpwanCodec.uint32(fields.get(2));
        result.maximumFrameCounter = GXLpwanCodec.uint32(fields.get(3));
        result.startTime = GXLpwanCodec.dateTime(fields.get(4));
        result.duration = GXLpwanCodec.uint16(fields.get(5));
        result.deviceClass = LoRaWanMulticastClass.forValue(GXLpwanCodec.uint8(fields.get(6)));
        result.downlinkDataRate = GXLpwanCodec.uint8(fields.get(7));
        result.downlinkFrequency = GXLpwanCodec.uint32(fields.get(8));
        return result;
    }
}
