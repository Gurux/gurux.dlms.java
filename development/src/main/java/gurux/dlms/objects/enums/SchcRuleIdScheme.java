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

package gurux.dlms.objects.enums;

/** Selects fixed-size or variable-size SCHC rule identifiers on the wire. */
public enum SchcRuleIdScheme {
    /** Uses fixed-size rule identifiers on the wire. */
    FIXED_SIZE(0),
    /** Uses variable-size rule identifiers on the wire. */
    VARIABLE_SIZE(1);
    /** Numeric protocol value. */
    private final int value;
    /** Creates a protocol value.
     * @param value Numeric value. */
    SchcRuleIdScheme(int value) { this.value = value; }
    /** Returns the protocol value.
     * @return Numeric value. */
    public int getValue() { return value; }
    /** Resolves a protocol value.
     * @param value Numeric value.
     * @return Matching constant.
     * @throws IllegalArgumentException For an unknown value. */
    public static SchcRuleIdScheme forValue(int value) {
        for (SchcRuleIdScheme item : values()) { if (item.value == value) { return item; } }
        throw new IllegalArgumentException(Integer.toString(value));
    }
}
