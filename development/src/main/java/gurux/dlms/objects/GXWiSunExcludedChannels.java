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

import java.util.List;
import gurux.dlms.GXBitString;
import gurux.dlms.GXStructure;

/** Mutually exclusive null, channel-range and bit-mask exclusion choices. Mutable and not thread safe. */
public class GXWiSunExcludedChannels {
    /** Individual excluded-channel mask. */
    private GXBitString mask;
    /** Excluded channel ranges. */
    private List<GXWiSunChannelRange> ranges;
    /** Creates the null-data choice. */
    public GXWiSunExcludedChannels() { }
    /** Gets the mask.
     * @return Mask or null. */
    public GXBitString getMask() { return mask; }
    /** Sets the mask.
     * @param value Mask or null. */
    public void setMask(GXBitString value) { mask = value; }
    /** Gets ranges.
     * @return Ranges or null. */
    public List<GXWiSunChannelRange> getRanges() { return ranges; }
    /** Sets ranges.
     * @param value Ranges or null. */
    public void setRanges(List<GXWiSunChannelRange> value) { ranges = value; }
    /** Builds the selected AXDR choice.
     * @return Selected native value.
     * @throws IllegalArgumentException For conflicting choices or excessive range counts. */
    Object toValue() {
        if (mask != null && ranges != null) { throw new IllegalArgumentException(WirelessObjects.text("ExclusiveChannels")); }
        if (mask != null) { return mask; }
        if (ranges == null) { return null; }
        if (ranges.size() > 127) { throw new IllegalArgumentException(WirelessObjects.text("TooManyRanges")); }
        GXStructure result = new GXStructure();
        result.add((byte) ranges.size());
        result.add(GXLpwanCodec.array(ranges, item -> item.toStructure()));
        return result;
    }
    /** Decodes an exclusion choice.
     * @param value Decoded choice.
     * @return Populated model.
     * @throws IllegalArgumentException For malformed fields. */
    static GXWiSunExcludedChannels fromValue(Object value) {
        GXWiSunExcludedChannels result = new GXWiSunExcludedChannels();
        if (value instanceof GXBitString || value instanceof String) { result.mask = GXLpwanCodec.bitString(value); }
        else if (value != null) {
            List<?> fields = GXLpwanCodec.fields(value, 2);
            result.ranges = GXLpwanCodec.list(fields.get(1), item -> GXWiSunChannelRange.fromStructure(item));
            if (GXLpwanCodec.int8(fields.get(0)) != result.ranges.size()) { throw new IllegalArgumentException(WirelessObjects.text("InvalidStructure")); }
        }
        return result;
    }
}
