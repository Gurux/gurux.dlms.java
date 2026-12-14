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

/** Identifies the IP SSAS header compression algorithm. */
public enum HsplcIpHeaderCompression {
    /** Ipv4 protocol value. */
    IPV4(0),
    /** Ipv6 protocol value. */
    IPV6(1),
    /** Van Jacobson protocol value. */
    VAN_JACOBSON(2),
    /** Ip Header protocol value. */
    IP_HEADER(3),
    /** Rohc protocol value. */
    ROHC(4);

    /** Numeric COSEM representation. */
    private final int value;

    /** Creates a protocol value.
     * @param code Numeric COSEM representation.
     */
    HsplcIpHeaderCompression(final int code) {
        value = code;
    }

    /** Returns the protocol representation.
     * @return Numeric COSEM value.
     */
    public int getValue() {
        return value;
    }

    /** Resolves a protocol representation.
     * @param code Numeric COSEM value.
     * @return Matching enumeration value.
     * @throws IllegalArgumentException If the value is undefined.
     */
    public static HsplcIpHeaderCompression forValue(final int code) {
        for (HsplcIpHeaderCompression item : values()) {
            if (item.value == code) {
                return item;
            }
        }
        throw new IllegalArgumentException(Integer.toString(code));
    }
}
