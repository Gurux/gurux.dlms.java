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

import static gurux.dlms.objects.GXDLMSDataObjectSupport.*;

import gurux.dlms.*;
import gurux.dlms.enums.*;
import gurux.dlms.objects.enums.*;

import java.security.*;
import java.util.*;

import javax.crypto.*;

/** Origin and companion-profile cause of a waveform capture trigger. */
public class GXDLMSMeasurementTriggerSource {
    /** Initializes a remote trigger. */
    public GXDLMSMeasurementTriggerSource() {}

    /** Capture trigger origin. */
    private MeasurementTriggerOrigin origin = MeasurementTriggerOrigin.REMOTE;

    /**
     * Gets capture trigger origin.
     *
     * @return Capture trigger origin.
     */
    public MeasurementTriggerOrigin getOrigin() {
        return origin;
    }

    /**
     * Sets capture trigger origin.
     *
     * @param value Capture trigger origin.
     */
    public void setOrigin(final MeasurementTriggerOrigin value) {
        origin = value;
    }

    /** Companion-profile event code; remote invocation uses zero. */
    private int cause = 0;

    /**
     * Gets companion-profile event code; remote invocation uses zero.
     *
     * @return Companion-profile event code; remote invocation uses zero.
     */
    public int getCause() {
        return cause;
    }

    /**
     * Sets companion-profile event code; remote invocation uses zero.
     *
     * @param value Companion-profile event code; remote invocation uses zero.
     */
    public void setCause(final int value) {
        cause = value;
    }
}
