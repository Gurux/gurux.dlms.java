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

/** Selects RPL downward-route storage and multicast support advertised by the DODAG root. */
public enum RplModeOfOperation {
    /** Maintains no downward RPL routes. */
    NO_DOWNWARD_ROUTES(0),
    /** Uses non-storing downward routing. */
    NON_STORING(1),
    /** Stores downward routes without multicast support. */
    STORING_WITHOUT_MULTICAST(2),
    /** Stores downward routes with multicast support. */
    STORING_WITH_MULTICAST(3);
    /** Numeric protocol value. */
    private final int value;
    /** Creates a protocol value.
     * @param value Numeric value. */
    RplModeOfOperation(int value) { this.value = value; }
    /** Returns the protocol value.
     * @return Numeric value. */
    public int getValue() { return value; }
    /** Resolves a protocol value.
     * @param value Numeric value.
     * @return Matching constant.
     * @throws IllegalArgumentException For an unknown value. */
    public static RplModeOfOperation forValue(int value) {
        for (RplModeOfOperation item : values()) { if (item.value == value) { return item; } }
        throw new IllegalArgumentException(Integer.toString(value));
    }
}
