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

package gurux.dlms.enums;

import java.util.EnumSet;
import java.util.Set;

/** Independent protection requirements for data access requests and responses. */
public enum RequiredProtection {
    /** Authenticate requests. */
    AUTHENTICATED_REQUEST(4),
    /** Encrypt requests. */
    ENCRYPTED_REQUEST(8),
    /** Digitally sign requests. */
    DIGITALLY_SIGNED_REQUEST(16),
    /** Authenticate responses. */
    AUTHENTICATED_RESPONSE(32),
    /** Encrypt responses. */
    ENCRYPTED_RESPONSE(64),
    /** Digitally sign responses. */
    DIGITALLY_SIGNED_RESPONSE(128);

    /** Protocol flag mask. */
    private final int value;

    /**
     * Initializes a flag.
     *
     * @param mask Protocol flag mask.
     */
    RequiredProtection(final int mask) {
        value = mask;
    }

    /**
     * Gets the flag mask.
     *
     * @return Protocol flag mask.
     */
    public int getValue() {
        return value;
    }

    /**
     * Decodes independent protocol flags.
     *
     * @param value Combined flag mask.
     * @return Flags selected by the mask.
     */
    public static Set<RequiredProtection> forValue(final int value) {
        Set<RequiredProtection> ret = EnumSet.noneOf(RequiredProtection.class);
        for (RequiredProtection item : values()) {
            if ((value & item.value) != 0) {
                ret.add(item);
            }
        }
        return ret;
    }

    /**
     * Combines independent flags.
     *
     * @param values Flags to combine.
     * @return Combined protocol mask.
     */
    public static int toInteger(final Set<RequiredProtection> values) {
        int ret = 0;
        if (values != null) {
            for (RequiredProtection item : values) {
                ret |= item.value;
            }
        }
        return ret;
    }
}
