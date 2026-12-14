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

/** Counts receptions and successful or failed transmissions for an identified FAN interface. Instances are mutable and are not thread safe. */
public class GXWiSunTransmission {
    /** Creates an empty protocol structure. */
    public GXWiSunTransmission() { }
    /** Gets or sets the modified EUI-64 identifier of the adjacent FAN device or interface. */
    private byte[] neighbourId = new byte[0];
    /** Returns this value.
     * @return modified EUI-64 identifier of the adjacent FAN device or interface. */
    public byte[] getNeighbourId() { return neighbourId; }
    /** Sets this value.
     * @param value modified EUI-64 identifier of the adjacent FAN device or interface. */
    public void setNeighbourId(byte[] value) { neighbourId = value; }

    /** Gets or sets the total number of receptions from the identified interface. */
    private long numberOfReceptions;
    /** Returns this value.
     * @return total number of receptions from the identified interface. */
    public long getNumberOfReceptions() { return numberOfReceptions; }
    /** Sets this value.
     * @param value total number of receptions from the identified interface. */
    public void setNumberOfReceptions(long value) { numberOfReceptions = value; }

    /** Gets or sets transmissions successfully acknowledged by the identified interface. */
    private long numberOfSuccessfulTransmissions;
    /** Returns this value.
     * @return Gets or sets transmissions successfully acknowledged by the identified interface. */
    public long getNumberOfSuccessfulTransmissions() { return numberOfSuccessfulTransmissions; }
    /** Sets this value.
     * @param value Gets or sets transmissions successfully acknowledged by the identified interface. */
    public void setNumberOfSuccessfulTransmissions(long value) { numberOfSuccessfulTransmissions = value; }

    /** Gets or sets failed transmissions associated with the identified interface. */
    private long numberOfFailedTransmissions;
    /** Returns this value.
     * @return Gets or sets failed transmissions associated with the identified interface. */
    public long getNumberOfFailedTransmissions() { return numberOfFailedTransmissions; }
    /** Sets this value.
     * @param value Gets or sets failed transmissions associated with the identified interface. */
    public void setNumberOfFailedTransmissions(long value) { numberOfFailedTransmissions = value; }
    /** Builds a typed AXDR structure.
     * @return Ordered structure fields. */
    GXStructure toStructure() {
        GXStructure result = new GXStructure();
        result.add(neighbourId);
        result.add(new GXUInt32(numberOfReceptions));
        result.add(new GXUInt32(numberOfSuccessfulTransmissions));
        result.add(new GXUInt32(numberOfFailedTransmissions));
        return result;
    }
    /** Decodes a COSEM structure.
     * @param value Decoded structure.
     * @return Populated model.
     * @throws IllegalArgumentException For malformed fields. */
    static GXWiSunTransmission fromStructure(Object value) {
        List<?> fields = GXLpwanCodec.fields(value, 4);
        GXWiSunTransmission result = new GXWiSunTransmission();
        result.neighbourId = GXLpwanCodec.octets(fields.get(0));
        result.numberOfReceptions = GXLpwanCodec.uint32(fields.get(1));
        result.numberOfSuccessfulTransmissions = GXLpwanCodec.uint32(fields.get(2));
        result.numberOfFailedTransmissions = GXLpwanCodec.uint32(fields.get(3));
        return result;
    }
}
