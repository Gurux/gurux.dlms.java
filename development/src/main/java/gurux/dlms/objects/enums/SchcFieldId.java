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

/** Identifies the IPv6, UDP or DLMS wrapper header field used in a SCHC descriptor. */
public enum SchcFieldId {
    /** Matches the IPv6 version field. */
    IPV6_VERSION(0),
    /** Matches the IPv6 differentiated-services field. */
    IPV6_DIFF_SERV(1),
    /** Matches the IPv6 flow label. */
    IPV6_FLOW_LABEL(2),
    /** Matches the IPv6 payload length. */
    IPV6_LENGTH(3),
    /** Matches the IPv6 next-header identifier. */
    IPV6_NEXT_HEADER(4),
    /** Matches the IPv6 hop limit. */
    IPV6_HOP_LIMIT(5),
    /** Matches the device IPv6 address prefix. */
    IPV6_DEVICE_PREFIX(6),
    /** Matches the device IPv6 interface identifier. */
    IPV6_DEVICE_IID(7),
    /** Matches the application IPv6 address prefix. */
    IPV6_APPLICATION_PREFIX(8),
    /** Matches the application IPv6 interface identifier. */
    IPV6_APPLICATION_IID(9),
    /** Matches the device UDP port. */
    UDP_DEVICE_PORT(10),
    /** Matches the application UDP port. */
    UDP_APPLICATION_PORT(11),
    /** Matches the UDP datagram length. */
    UDP_LENGTH(12),
    /** Matches the UDP checksum. */
    UDP_CHECKSUM(13),
    /** Matches the DLMS wrapper version. */
    WRAPPER_VERSION(14),
    /** Matches the wrapper source service access point. */
    WRAPPER_SSAP(15),
    /** Matches the wrapper client service access point. */
    WRAPPER_CSAP(16),
    /** Matches the DLMS wrapper payload length. */
    WRAPPER_LENGTH(17);
    /** Numeric protocol value. */
    private final int value;
    /** Creates a protocol value.
     * @param value Numeric value. */
    SchcFieldId(int value) { this.value = value; }
    /** Returns the protocol value.
     * @return Numeric value. */
    public int getValue() { return value; }
    /** Resolves a protocol value.
     * @param value Numeric value.
     * @return Matching constant.
     * @throws IllegalArgumentException For an unknown value. */
    public static SchcFieldId forValue(int value) {
        for (SchcFieldId item : values()) { if (item.value == value) { return item; } }
        throw new IllegalArgumentException(Integer.toString(value));
    }
}
