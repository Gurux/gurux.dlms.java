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

/** Groups ordered SCHC field descriptors under a compression/decompression rule identifier. Instances are mutable and are not thread safe. */
public class GXSchcCompressionRule {
    /** Creates an empty protocol structure. */
    public GXSchcCompressionRule() { }
    /** Gets or sets the rule identifier selecting this compression or fragmentation context. */
    private short ruleId;
    /** Returns this value.
     * @return rule identifier selecting this compression or fragmentation context. */
    public short getRuleId() { return ruleId; }
    /** Sets this value.
     * @param value rule identifier selecting this compression or fragmentation context. */
    public void setRuleId(short value) { ruleId = value; }

    /** Gets or sets the ordered header field matching and reconstruction descriptors. */
    private List<GXSchcFieldDescriptor> fieldDescriptors = new ArrayList<>();
    /** Returns this value.
     * @return ordered header field matching and reconstruction descriptors. */
    public List<GXSchcFieldDescriptor> getFieldDescriptors() { return fieldDescriptors; }
    /** Sets this value.
     * @param value ordered header field matching and reconstruction descriptors. */
    public void setFieldDescriptors(List<GXSchcFieldDescriptor> value) { fieldDescriptors = value; }
    /** Builds a typed AXDR structure.
     * @return Ordered structure fields. */
    GXStructure toStructure() {
        GXStructure result = new GXStructure();
        result.add(new GXUInt8(ruleId));
        result.add(GXLpwanCodec.array(fieldDescriptors, item -> item.toStructure()));
        return result;
    }
    /** Decodes a COSEM structure.
     * @param value Decoded structure.
     * @return Populated model.
     * @throws IllegalArgumentException For malformed fields. */
    static GXSchcCompressionRule fromStructure(Object value) {
        List<?> fields = GXLpwanCodec.fields(value, 2);
        GXSchcCompressionRule result = new GXSchcCompressionRule();
        result.ruleId = GXLpwanCodec.uint8(fields.get(0));
        result.fieldDescriptors = GXLpwanCodec.list(fields.get(1), item -> GXSchcFieldDescriptor.fromStructure(item));
        return result;
    }
}
