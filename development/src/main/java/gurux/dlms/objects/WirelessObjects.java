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

/** Localized wireless object labels. */
final class WirelessObjects {
    /** Prevents construction. */
    private WirelessObjects() { }
    /** Gets a label in the current locale.
     * @param key Resource key.
     * @return Localized label. */
    static String text(String key) { return ResourceBundle.getBundle("gurux.dlms.objects.WirelessObjects", Locale.getDefault()).getString(key); }
}
