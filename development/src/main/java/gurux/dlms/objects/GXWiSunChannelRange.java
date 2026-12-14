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

/** Identifies an inclusive contiguous range of channels excluded from hopping. Instances are mutable and are not thread safe. */
public class GXWiSunChannelRange {
    /** Creates an empty protocol structure. */
    public GXWiSunChannelRange() { }
    /** Gets or sets the first channel included in an excluded range. */
    private int startChannelNumber;
    /** Returns this value.
     * @return first channel included in an excluded range. */
    public int getStartChannelNumber() { return startChannelNumber; }
    /** Sets this value.
     * @param value first channel included in an excluded range. */
    public void setStartChannelNumber(int value) { startChannelNumber = value; }

    /** Gets or sets the last channel included in an excluded range. */
    private int endChannelNumber;
    /** Returns this value.
     * @return last channel included in an excluded range. */
    public int getEndChannelNumber() { return endChannelNumber; }
    /** Sets this value.
     * @param value last channel included in an excluded range. */
    public void setEndChannelNumber(int value) { endChannelNumber = value; }
    /** Builds a typed AXDR structure.
     * @return Ordered structure fields. */
    GXStructure toStructure() {
        GXStructure result = new GXStructure();
        result.add(new GXUInt16(startChannelNumber));
        result.add(new GXUInt16(endChannelNumber));
        return result;
    }
    /** Decodes a COSEM structure.
     * @param value Decoded structure.
     * @return Populated model.
     * @throws IllegalArgumentException For malformed fields. */
    static GXWiSunChannelRange fromStructure(Object value) {
        List<?> fields = GXLpwanCodec.fields(value, 2);
        GXWiSunChannelRange result = new GXWiSunChannelRange();
        result.startChannelNumber = GXLpwanCodec.uint16(fields.get(0));
        result.endChannelNumber = GXLpwanCodec.uint16(fields.get(1));
        return result;
    }
}
