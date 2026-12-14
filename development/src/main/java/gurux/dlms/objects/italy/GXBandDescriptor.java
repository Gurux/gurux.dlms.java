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

package gurux.dlms.objects.italy;


/** Season activation date and schedules for working days, Saturdays and holidays. Mutable instances and arrays require external synchronization when shared. */
public class GXBandDescriptor {
    /** Creates the default tariff record. */
    public GXBandDescriptor() {
    }
    /** Day of month at which the season becomes active. */
    private short dayOfMonth;

    /**
     * Gets day of month at which the season becomes active.
     * @return Day of month at which the season becomes active.
     */
    public final short getDayOfMonth() {
        return dayOfMonth;
    }

    /**
     * Sets day of month at which the season becomes active.
     * @param value Day of month at which the season becomes active.
     */
    public final void setDayOfMonth(final short value) {
        dayOfMonth = value;
    }

    /** Month at which the season becomes active. */
    private short month;

    /**
     * Gets month at which the season becomes active.
     * @return Month at which the season becomes active.
     */
    public final short getMonth() {
        return month;
    }

    /**
     * Sets month at which the season becomes active.
     * @param value Month at which the season becomes active.
     */
    public final void setMonth(final short value) {
        month = value;
    }

    /** Five tariff intervals for workingday days. */
    private GXDLMSInterval[] workingDayIntervals = createIntervals();

    /**
     * Gets five tariff intervals for workingday days.
     * @return Five tariff intervals for workingday days.
     */
    public final GXDLMSInterval[] getWorkingDayIntervals() {
        return workingDayIntervals;
    }

    /**
     * Sets five tariff intervals for workingday days.
     * @param value Five tariff intervals for workingday days.
     */
    public final void setWorkingDayIntervals(final GXDLMSInterval[] value) {
        workingDayIntervals = value;
    }

    /** Five tariff intervals for saturday days. */
    private GXDLMSInterval[] saturdayIntervals = createIntervals();

    /**
     * Gets five tariff intervals for saturday days.
     * @return Five tariff intervals for saturday days.
     */
    public final GXDLMSInterval[] getSaturdayIntervals() {
        return saturdayIntervals;
    }

    /**
     * Sets five tariff intervals for saturday days.
     * @param value Five tariff intervals for saturday days.
     */
    public final void setSaturdayIntervals(final GXDLMSInterval[] value) {
        saturdayIntervals = value;
    }

    /** Five tariff intervals for holiday days. */
    private GXDLMSInterval[] holidayIntervals = createIntervals();

    /**
     * Gets five tariff intervals for holiday days.
     * @return Five tariff intervals for holiday days.
     */
    public final GXDLMSInterval[] getHolidayIntervals() {
        return holidayIntervals;
    }

    /**
     * Sets five tariff intervals for holiday days.
     * @param value Five tariff intervals for holiday days.
     */
    public final void setHolidayIntervals(final GXDLMSInterval[] value) {
        holidayIntervals = value;
    }

    /**
     * Initializes the five normative interval entries.
     * @return Five distinct mutable interval records.
     */
    private static GXDLMSInterval[] createIntervals() {
        GXDLMSInterval[] values = new GXDLMSInterval[5];
        for (int index = 0; index < values.length; ++index) {
            values[index] = new GXDLMSInterval();
        }
        return values;
    }
}
