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

import java.util.ResourceBundle;

/** Resolves core COSEM labels using the current default locale and English fallback. */
final class CoreObjectsMessages {
    /** Prevents construction of this resource utility. */
    private CoreObjectsMessages() {
    }

    /**
     * Resolves a localized label.
     * @param key Protocol attribute or method label key.
     * @return Localized label, falling back to the English base bundle.
     */
    static String get(final String key) {
        return ResourceBundle.getBundle("gurux.dlms.objects.CoreObjects").getString(key);
    }
}
