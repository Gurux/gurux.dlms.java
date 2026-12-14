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

/** Describes one L-SAP with pending reply data and the length of its unread L-SDU. */
public class GXDLMSLlcReplyStatus {

    /** Creates a mutable protocol table entry. */
    public GXDLMSLlcReplyStatus() {
    }

    /** L-SAP selector whose reply buffer is not empty. */
    private short lSapSelector;

    /** Gets l-SAP selector whose reply buffer is not empty.
     * @return L-SAP selector whose reply buffer is not empty.
     */
    public short getLSapSelector() {
        return lSapSelector;
    }

    /** Sets l-SAP selector whose reply buffer is not empty.
     * @param value L-SAP selector whose reply buffer is not empty.
     */
    public void setLSapSelector(final short value) {
        lSapSelector = value;
    }

    /** Waiting L-SDU length, in subframes for the S-FSK profile. */
    private short lengthOfWaitingLSdu;

    /** Gets waiting L-SDU length, in subframes for the S-FSK profile.
     * @return Waiting L-SDU length, in subframes for the S-FSK profile.
     */
    public short getLengthOfWaitingLSdu() {
        return lengthOfWaitingLSdu;
    }

    /** Sets waiting L-SDU length, in subframes for the S-FSK profile.
     * @param value Waiting L-SDU length, in subframes for the S-FSK profile.
     */
    public void setLengthOfWaitingLSdu(final short value) {
        lengthOfWaitingLSdu = value;
    }
}
