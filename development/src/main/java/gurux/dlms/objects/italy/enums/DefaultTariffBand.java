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

/** Tariff band selected by an Italian tariff interval. */
public enum DefaultTariffBand {
    /** No active tariff band. */
    NONE,
    /** Tariff band one. */
    TARIFF_BAND_1,
    /** Tariff band two. */
    TARIFF_BAND_2,
    /** Tariff band three. */
    TARIFF_BAND_3;

    /**
     * Gets the packed two-bit band code.
     * @return Band code from zero through three.
     */
    public int getValue() {
        return ordinal();
    }

    /**
     * Resolves the packed band code.
     * @param value Band code from zero through three.
     * @return Matching tariff band.
     * @throws IllegalArgumentException If the band code is invalid.
     */
    public static DefaultTariffBand forValue(final int value) {
        if (value < 0 || value >= values().length) {
            throw new IllegalArgumentException("DefaultTariffBand: " + value);
        }
        return values()[value];
    }
}
