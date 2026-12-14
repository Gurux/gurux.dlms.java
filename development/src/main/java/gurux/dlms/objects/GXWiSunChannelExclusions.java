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

/** Describes permanent regional channel exclusions with a channel count and bit mask. Instances are mutable and are not thread safe. */
public class GXWiSunChannelExclusions {
    /** Creates an empty protocol structure. */
    public GXWiSunChannelExclusions() { }
    /** Gets or sets the total number of PHY channels represented by the regulatory exclusion mask. */
    private int numberOfChannels;
    /** Returns this value.
     * @return total number of PHY channels represented by the regulatory exclusion mask. */
    public int getNumberOfChannels() { return numberOfChannels; }
    /** Sets this value.
     * @param value total number of PHY channels represented by the regulatory exclusion mask. */
    public void setNumberOfChannels(int value) { numberOfChannels = value; }

    /** Gets or sets the mask of channels that must not be used, where the first bit represents channel zero. */
    private GXBitString excludedChannels = new GXBitString("");
    /** Returns this value.
     * @return mask of channels that must not be used, where the first bit represents channel zero. */
    public GXBitString getExcludedChannels() { return excludedChannels; }
    /** Sets this value.
     * @param value mask of channels that must not be used, where the first bit represents channel zero. */
    public void setExcludedChannels(GXBitString value) { excludedChannels = value; }
    /** Builds a typed AXDR structure.
     * @return Ordered structure fields. */
    GXStructure toStructure() {
        GXStructure result = new GXStructure();
        result.add(new GXUInt16(numberOfChannels));
        result.add(excludedChannels);
        return result;
    }
    /** Decodes a COSEM structure.
     * @param value Decoded structure.
     * @return Populated model.
     * @throws IllegalArgumentException For malformed fields. */
    static GXWiSunChannelExclusions fromStructure(Object value) {
        List<?> fields = GXLpwanCodec.fields(value, 2);
        GXWiSunChannelExclusions result = new GXWiSunChannelExclusions();
        result.numberOfChannels = GXLpwanCodec.uint16(fields.get(0));
        result.excludedChannels = GXLpwanCodec.bitString(fields.get(1));
        return result;
    }
}
