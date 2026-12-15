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

package gurux.dlms.objects.italy.enums;

import java.util.EnumSet;
import java.util.Set;

/** Recurring holiday masks for the Italian tariff plan (UNI/TS 11291-11-2:2017, Table I.4). */
public enum WeeklyActivation {
    /** No holidays enabled. */
    NONE(0),
    /** January 1. */
    JANUARY_1(1 << 0),
    /** January 6. */
    JANUARY_6(1 << 1),
    /** Easter Monday. */
    EASTER_MONDAY(1 << 2),
    /** April 25. */
    APRIL_25(1 << 3),
    /** May 1. */
    MAY_1(1 << 4),
    /** June 2. */
    JUNE_2(1 << 5),
    /** August 15. */
    AUGUST_15(1 << 6),
    /** November 1. */
    NOVEMBER_1(1 << 7),
    /** December 8. */
    DECEMBER_8(1 << 8),
    /** December 25. */
    DECEMBER_25(1 << 9),
    /** December 26. */
    DECEMBER_26(1 << 10);

    private final int value;

    WeeklyActivation(final int mask) {
        value = mask;
    }

    /** @return Mask for this holiday in the 16-bit weekly activation field. */
    public int getValue() {
        return value;
    }

    /**
     * @param mask Weekly activation bits.
     * @return Enabled holidays, ignoring unassigned bits B11 through B15.
     */
    public static Set<WeeklyActivation> forValue(final int mask) {
        Set<WeeklyActivation> holidays = EnumSet.noneOf(WeeklyActivation.class);
        for (WeeklyActivation holiday : values()) {
            if ((mask & holiday.value) != 0) {
                holidays.add(holiday);
            }
        }
        return holidays;
    }

    /**
     * @param holidays Holidays to enable.
     * @return Combined weekly activation mask.
     */
    public static int toInteger(final Set<WeeklyActivation> holidays) {
        int mask = 0;
        for (WeeklyActivation holiday : holidays) {
            mask |= holiday.value;
        }
        return mask;
    }
}
