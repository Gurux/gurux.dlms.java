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

/** Specifies a SCHC target CHOICE whose wire type cannot be inferred from its Java value. Instances are mutable and are not thread safe. */
public class GXSchcTargetValue {
    /** Creates an empty protocol structure. */
    public GXSchcTargetValue() { }
    /** Gets or sets the explicit DLMS CHOICE alternative used to encode the target. */
    private DataType type = DataType.NONE;
    /** Returns this value.
     * @return explicit DLMS CHOICE alternative used to encode the target. */
    public DataType getType() { return type; }
    /** Sets this value.
     * @param value explicit DLMS CHOICE alternative used to encode the target. */
    public void setType(DataType value) { type = value; }

    /** Gets or sets the target content; compact arrays contain their complete encoded AXDR bytes including the type tag. */
    private Object value;
    /** Returns this value.
     * @return target content; compact arrays contain their complete encoded AXDR bytes including the type tag. */
    public Object getValue() { return value; }
    /** Sets this value.
     * @param value target content; compact arrays contain their complete encoded AXDR bytes including the type tag. */
    public void setValue(Object value) { this.value = value; }
}
