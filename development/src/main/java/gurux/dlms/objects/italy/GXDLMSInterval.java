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

import gurux.dlms.objects.italy.enums.DefaultTariffBand;
/** Packed tariff interval with start hour, tariff band and activation flag. Mutable instances and arrays require external synchronization when shared. */
public class GXDLMSInterval {
    /** Creates the default tariff record. */
    public GXDLMSInterval() {
    }
    /** Starting hour from zero through 23. */
    private short startHour;

    /**
     * Gets starting hour from zero through 23.
     * @return Starting hour from zero through 23.
     */
    public final short getStartHour() {
        return startHour;
    }

    /**
     * Sets starting hour from zero through 23.
     * @param value Starting hour from zero through 23.
     */
    public final void setStartHour(final short value) {
        startHour = value;
    }

    /** Tariff band active during this interval. */
    private DefaultTariffBand intervalTariff = DefaultTariffBand.NONE;

    /**
     * Gets tariff band active during this interval.
     * @return Tariff band active during this interval.
     */
    public final DefaultTariffBand getIntervalTariff() {
        return intervalTariff;
    }

    /**
     * Sets tariff band active during this interval.
     * @param value Tariff band active during this interval.
     */
    public final void setIntervalTariff(final DefaultTariffBand value) {
        intervalTariff = value;
    }

    /** Whether this interval is enabled. */
    private boolean useInterval;

    /**
     * Gets whether this interval is enabled.
     * @return Whether this interval is enabled.
     */
    public final boolean isUseInterval() {
        return useInterval;
    }

    /**
     * Sets whether this interval is enabled.
     * @param value Whether this interval is enabled.
     */
    public final void setUseInterval(final boolean value) {
        useInterval = value;
    }


}
