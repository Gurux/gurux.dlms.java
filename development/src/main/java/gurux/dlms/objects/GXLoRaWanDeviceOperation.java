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

/** Counts modem joining attempts and measures elapsed time since the last request and acceptance. Instances are mutable and are not thread safe. */
public class GXLoRaWanDeviceOperation {
    /** Creates an empty protocol structure. */
    public GXLoRaWanDeviceOperation() { }
    /** Gets or sets the number of join requests initiated since the last reset. */
    private int totalJoinRequestCounter;
    /** Returns this value.
     * @return number of join requests initiated since the last reset. */
    public int getTotalJoinRequestCounter() { return totalJoinRequestCounter; }
    /** Sets this value.
     * @param value number of join requests initiated since the last reset. */
    public void setTotalJoinRequestCounter(int value) { totalJoinRequestCounter = value; }

    /** Gets or sets seconds elapsed since the device last initiated joining. */
    private int timeSinceLastJoinRequest;
    /** Returns this value.
     * @return Gets or sets seconds elapsed since the device last initiated joining. */
    public int getTimeSinceLastJoinRequest() { return timeSinceLastJoinRequest; }
    /** Sets this value.
     * @param value Gets or sets seconds elapsed since the device last initiated joining. */
    public void setTimeSinceLastJoinRequest(int value) { timeSinceLastJoinRequest = value; }

    /** Gets or sets seconds elapsed since the device last connected to the network. */
    private int timeSinceLastJoinAccept;
    /** Returns this value.
     * @return Gets or sets seconds elapsed since the device last connected to the network. */
    public int getTimeSinceLastJoinAccept() { return timeSinceLastJoinAccept; }
    /** Sets this value.
     * @param value Gets or sets seconds elapsed since the device last connected to the network. */
    public void setTimeSinceLastJoinAccept(int value) { timeSinceLastJoinAccept = value; }
    /** Builds a typed AXDR structure.
     * @return Ordered structure fields. */
    GXStructure toStructure() {
        GXStructure result = new GXStructure();
        result.add(new GXUInt16(totalJoinRequestCounter));
        result.add(new GXUInt16(timeSinceLastJoinRequest));
        result.add(new GXUInt16(timeSinceLastJoinAccept));
        return result;
    }
    /** Decodes a COSEM structure.
     * @param value Decoded structure.
     * @return Populated model.
     * @throws IllegalArgumentException For malformed fields. */
    static GXLoRaWanDeviceOperation fromStructure(Object value) {
        List<?> fields = GXLpwanCodec.fields(value, 3);
        GXLoRaWanDeviceOperation result = new GXLoRaWanDeviceOperation();
        result.totalJoinRequestCounter = GXLpwanCodec.uint16(fields.get(0));
        result.timeSinceLastJoinRequest = GXLpwanCodec.uint16(fields.get(1));
        result.timeSinceLastJoinAccept = GXLpwanCodec.uint16(fields.get(2));
        return result;
    }
}
