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

/** Physical sensor output technologies. */
public enum SensorOutputType {
    /** Unspecified output. */
    NOT_SPECIFIED(0),
    /** Current from 4 to 20 mA. */
    CURRENT_4_TO_20_MILLIAMPERE(1),
    /** Current from 0 to 20 mA. */
    CURRENT_0_TO_20_MILLIAMPERE(2),
    /** Voltage from 0 to 5 V. */
    VOLTAGE_0_TO_5_VOLT(3),
    /** Voltage from 0 to 10 V. */
    VOLTAGE_0_TO_10_VOLT(4),
    /** Platinum thermometer with 100 ohm nominal resistance. */
    PT100(5),
    /** Platinum thermometer with 500 ohm nominal resistance. */
    PT500(6),
    /** Platinum thermometer with 1000 ohm nominal resistance. */
    PT1000(7),
    /** HART protocol. */
    HART(8),
    /** Manufacturer-defined output. */
    MANUFACTURER_SPECIFIC(128);

    /** Protocol value. */
    private final int value;

    /**
     * Initializes a protocol value.
     *
     * @param code Protocol value.
     */
    SensorOutputType(final int code) {
        value = code;
    }

    /**
     * Gets the protocol value.
     *
     * @return Protocol value.
     */
    public int getValue() {
        return value;
    }

    /**
     * Resolves a protocol value.
     *
     * @param value Protocol value.
     * @return Matching enumeration.
     * @throws IllegalArgumentException The code is not defined.
     */
    public static SensorOutputType forValue(final int value) {
        for (SensorOutputType item : values()) {
            if (item.value == value) {
                return item;
            }
        }
        throw new IllegalArgumentException(Integer.toString(value));
    }
}
