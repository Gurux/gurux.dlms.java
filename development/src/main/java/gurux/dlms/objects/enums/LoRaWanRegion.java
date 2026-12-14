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

/** Selects regional radio regulations and default channel settings for LoRaWAN 1.0.3. */
public enum LoRaWanRegion {
    /** Selects the EU868 regional radio parameters. */
    EU868(0),
    /** Selects the US915 regional radio parameters. */
    US915(1),
    /** Selects the deprecated CN779 regional parameters. */
    CN779(2),
    /** Selects the EU433 regional radio parameters. */
    EU433(3),
    /** Selects the AU915 regional radio parameters. */
    AU915(4),
    /** Selects the CN470 regional radio parameters. */
    CN470(5),
    /** Selects the first AS923 regional channel plan. */
    AS923_1(6),
    /** Selects the second AS923 regional channel plan. */
    AS923_2(7),
    /** Selects the third AS923 regional channel plan. */
    AS923_3(8),
    /** Selects the KR920 regional radio parameters. */
    KR920(9),
    /** Selects the IN865 regional radio parameters. */
    IN865(10),
    /** Selects the RU864 regional radio parameters. */
    RU864(11);
    /** Numeric protocol value. */
    private final int value;
    /** Creates a protocol value.
     * @param value Numeric value. */
    LoRaWanRegion(int value) { this.value = value; }
    /** Returns the protocol value.
     * @return Numeric value. */
    public int getValue() { return value; }
    /** Resolves a protocol value.
     * @param value Numeric value.
     * @return Matching constant.
     * @throws IllegalArgumentException For an unknown value. */
    public static LoRaWanRegion forValue(int value) {
        for (LoRaWanRegion item : values()) { if (item.value == value) { return item; } }
        throw new IllegalArgumentException(Integer.toString(value));
    }
}
