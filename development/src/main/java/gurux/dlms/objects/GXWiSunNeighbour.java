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

/** Describes a one-hop FAN neighbour and the quality of the route through that neighbour. Instances are mutable and are not thread safe. */
public class GXWiSunNeighbour {
    /** Creates an empty protocol structure. */
    public GXWiSunNeighbour() { }
    /** Gets or sets the modified EUI-64 identifier of the adjacent FAN device or interface. */
    private byte[] neighbourId = new byte[0];
    /** Returns this value.
     * @return modified EUI-64 identifier of the adjacent FAN device or interface. */
    public byte[] getNeighbourId() { return neighbourId; }
    /** Sets this value.
     * @param value modified EUI-64 identifier of the adjacent FAN device or interface. */
    public void setNeighbourId(byte[] value) { neighbourId = value; }

    /** Gets or sets whether the adjacent device is a parent, child, sibling or undetermined neighbour. */
    private WiSunNeighbourType neighbourType = WiSunNeighbourType.values()[0];
    /** Returns this value.
     * @return Gets or sets whether the adjacent device is a parent, child, sibling or undetermined neighbour. */
    public WiSunNeighbourType getNeighbourType() { return neighbourType; }
    /** Sets this value.
     * @param value Gets or sets whether the adjacent device is a parent, child, sibling or undetermined neighbour. */
    public void setNeighbourType(WiSunNeighbourType value) { neighbourType = value; }

    /** Gets or sets the distance-related rank; smaller values indicate proximity to the DODAG root. */
    private short deviceRank;
    /** Returns this value.
     * @return distance-related rank; smaller values indicate proximity to the DODAG root. */
    public short getDeviceRank() { return deviceRank; }
    /** Sets this value.
     * @param value distance-related rank; smaller values indicate proximity to the DODAG root. */
    public void setDeviceRank(short value) { deviceRank = value; }

    /** Gets or sets the unsigned signal-strength measure reported for this neighbour. */
    private int rssi;
    /** Returns this value.
     * @return unsigned signal-strength measure reported for this neighbour. */
    public int getRssi() { return rssi; }
    /** Sets this value.
     * @param value unsigned signal-strength measure reported for this neighbour. */
    public void setRssi(int value) { rssi = value; }

    /** Gets or sets expected transmissions via the parent; one is perfect and 0xFFFFFFFF represents infinity. */
    private long etxToParent;
    /** Returns this value.
     * @return Gets or sets expected transmissions via the parent; one is perfect and 0xFFFFFFFF represents infinity. */
    public long getEtxToParent() { return etxToParent; }
    /** Sets this value.
     * @param value Gets or sets expected transmissions via the parent; one is perfect and 0xFFFFFFFF represents infinity. */
    public void setEtxToParent(long value) { etxToParent = value; }
    /** Builds a typed AXDR structure.
     * @return Ordered structure fields. */
    GXStructure toStructure() {
        GXStructure result = new GXStructure();
        result.add(neighbourId);
        result.add(new GXEnum(neighbourType.getValue()));
        result.add(new GXUInt8(deviceRank));
        result.add(new GXUInt16(rssi));
        result.add(new GXUInt32(etxToParent));
        return result;
    }
    /** Decodes a COSEM structure.
     * @param value Decoded structure.
     * @return Populated model.
     * @throws IllegalArgumentException For malformed fields. */
    static GXWiSunNeighbour fromStructure(Object value) {
        List<?> fields = GXLpwanCodec.fields(value, 5);
        GXWiSunNeighbour result = new GXWiSunNeighbour();
        result.neighbourId = GXLpwanCodec.octets(fields.get(0));
        result.neighbourType = WiSunNeighbourType.forValue(GXLpwanCodec.uint8(fields.get(1)));
        result.deviceRank = GXLpwanCodec.uint8(fields.get(2));
        result.rssi = GXLpwanCodec.uint16(fields.get(3));
        result.etxToParent = GXLpwanCodec.uint32(fields.get(4));
        return result;
    }
}
