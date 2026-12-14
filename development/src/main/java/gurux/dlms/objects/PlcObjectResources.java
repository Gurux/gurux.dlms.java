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

package gurux.dlms.objects;

import java.util.Locale;
import java.util.ResourceBundle;

/** Resolves localized PLC object labels using the current default locale. */
final class PlcObjectResources {
    /** Prevents instantiation of this resource helper. */
    private PlcObjectResources() {
    }

    /** Converts a decoded A-XDR sequence to a Java list.
     * @param value Decoded list or object array.
     * @return Sequence elements.
     * @throws ClassCastException If the value is not a sequence.
     */
    static java.util.List<?> asList(final Object value) {
        return value instanceof java.util.List<?> ? (java.util.List<?>) value
                : java.util.Arrays.asList((Object[]) value);
    }

    /** Resolves a complete localized label.
     * @param key Stable label resource key.
     * @return Localized label, falling back to the English base bundle.
     */
    static String get(final String key) {
        return ResourceBundle.getBundle("gurux.dlms.objects.PlcObjects", Locale.getDefault()).getString(key);
    }
}
