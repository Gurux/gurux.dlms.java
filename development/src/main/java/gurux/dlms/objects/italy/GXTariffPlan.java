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


/** Italian tariff default band, seasonal schedules and special days. Mutable instances and arrays require external synchronization when shared. */
public class GXTariffPlan {
    /** Creates the default tariff record. */
    public GXTariffPlan() {
    }
    /** Default tariff band when no interval matches. */
    private short defaultTariffBand;

    /**
     * Gets default tariff band when no interval matches.
     * @return Default tariff band when no interval matches.
     */
    public final short getDefaultTariffBand() {
        return defaultTariffBand;
    }

    /**
     * Sets default tariff band when no interval matches.
     * @param value Default tariff band when no interval matches.
     */
    public final void setDefaultTariffBand(final short value) {
        defaultTariffBand = value;
    }

    /** Winter season activation and intervals. */
    private GXBandDescriptor winterSeason = new GXBandDescriptor();

    /**
     * Gets winter season activation and intervals.
     * @return Winter season activation and intervals.
     */
    public final GXBandDescriptor getWinterSeason() {
        return winterSeason;
    }

    /**
     * Sets winter season activation and intervals.
     * @param value Winter season activation and intervals.
     */
    public final void setWinterSeason(final GXBandDescriptor value) {
        winterSeason = value;
    }

    /** Summer season activation and intervals. */
    private GXBandDescriptor summerSeason = new GXBandDescriptor();

    /**
     * Gets summer season activation and intervals.
     * @return Summer season activation and intervals.
     */
    public final GXBandDescriptor getSummerSeason() {
        return summerSeason;
    }

    /**
     * Sets summer season activation and intervals.
     * @param value Summer season activation and intervals.
     */
    public final void setSummerSeason(final GXBandDescriptor value) {
        summerSeason = value;
    }

    /** Seven-bit weekly activation pattern. */
    private String weeklyActivation = "0000000";

    /**
     * Gets seven-bit weekly activation pattern.
     * @return Seven-bit weekly activation pattern.
     */
    public final String getWeeklyActivation() {
        return weeklyActivation;
    }

    /**
     * Sets seven-bit weekly activation pattern.
     * @param value Seven-bit weekly activation pattern.
     */
    public final void setWeeklyActivation(final String value) {
        weeklyActivation = value;
    }

    /** Unsigned sixteen-bit special-day identifiers. */
    private int[] specialDays = new int[0];

    /**
     * Gets unsigned sixteen-bit special-day identifiers.
     * @return Unsigned sixteen-bit special-day identifiers.
     */
    public final int[] getSpecialDays() {
        return specialDays;
    }

    /**
     * Sets unsigned sixteen-bit special-day identifiers.
     * @param value Unsigned sixteen-bit special-day identifiers.
     */
    public final void setSpecialDays(final int[] value) {
        specialDays = value;
    }


}
