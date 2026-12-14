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

/** Sensor sealing methods. */
public enum SensorSealingMethod {
    /** No seal. */
    NONE(0),
    /** Physical seal. */
    MECHANICAL(1),
    /** Electronic contact seal. */
    ELECTRONIC(2),
    /** Software seal. */
    SOFTWARE(3);

    /** Protocol value. */
    private final int value;

    /**
     * Initializes a protocol value.
     *
     * @param code Protocol value.
     */
    SensorSealingMethod(final int code) {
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
    public static SensorSealingMethod forValue(final int value) {
        for (SensorSealingMethod item : values()) {
            if (item.value == value) {
                return item;
            }
        }
        throw new IllegalArgumentException(Integer.toString(value));
    }
}
