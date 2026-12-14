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

/** Selects how SCHC transmits or reconstructs a matched header field. */
public enum SchcCompressionAction {
    /** Elides the field and reconstructs it from the context. */
    NOT_SENT(0),
    /** Transmits the field value. */
    VALUE_SENT(1),
    /** Transmits the index in the target-value mapping. */
    MAPPING_SENT(2),
    /** Transmits the least-significant field bits. */
    LEAST_SIGNIFICANT_BITS(3),
    /** Recomputes the length during decompression. */
    COMPUTE_LENGTH(4),
    /** Recomputes the checksum during decompression. */
    COMPUTE_CHECKSUM(5),
    /** Reconstructs the device interface identifier. */
    DEVICE_IID(6),
    /** Reconstructs the application interface identifier. */
    APPLICATION_IID(7);
    /** Numeric protocol value. */
    private final int value;
    /** Creates a protocol value.
     * @param value Numeric value. */
    SchcCompressionAction(int value) { this.value = value; }
    /** Returns the protocol value.
     * @return Numeric value. */
    public int getValue() { return value; }
    /** Resolves a protocol value.
     * @param value Numeric value.
     * @return Matching constant.
     * @throws IllegalArgumentException For an unknown value. */
    public static SchcCompressionAction forValue(int value) {
        for (SchcCompressionAction item : values()) { if (item.value == value) { return item; } }
        throw new IllegalArgumentException(Integer.toString(value));
    }
}
