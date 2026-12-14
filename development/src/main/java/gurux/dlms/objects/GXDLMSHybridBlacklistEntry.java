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

import gurux.dlms.objects.enums.HybridPlcMediaType;

/** Identifies a temporarily blacklisted neighbour separately for each transmission medium. */
public class GXDLMSHybridBlacklistEntry {

    /** Creates a mutable protocol table entry. */
    public GXDLMSHybridBlacklistEntry() {
    }

    /** 16-bit address of the blacklisted neighbour. */
    private int blacklistedNeighbourAddress;

    /** Gets 16-bit address of the blacklisted neighbour.
     * @return 16-bit address of the blacklisted neighbour.
     */
    public int getBlacklistedNeighbourAddress() {
        return blacklistedNeighbourAddress;
    }

    /** Sets 16-bit address of the blacklisted neighbour.
     * @param value 16-bit address of the blacklisted neighbour.
     */
    public void setBlacklistedNeighbourAddress(final int value) {
        blacklistedNeighbourAddress = value;
    }

    /** Remaining validity of the entry, in minutes. */
    private int validTime;

    /** Gets remaining validity of the entry, in minutes.
     * @return Remaining validity of the entry, in minutes.
     */
    public int getValidTime() {
        return validTime;
    }

    /** Sets remaining validity of the entry, in minutes.
     * @param value Remaining validity of the entry, in minutes.
     */
    public void setValidTime(final int value) {
        validTime = value;
    }

    /** Communication medium used when transmitting to the next hop or blacklisted neighbour. */
    private HybridPlcMediaType mediaType = HybridPlcMediaType.PLC;

    /** Gets communication medium used when transmitting to the next hop or blacklisted neighbour.
     * @return Communication medium used when transmitting to the next hop or blacklisted neighbour.
     */
    public HybridPlcMediaType getMediaType() {
        return mediaType;
    }

    /** Sets communication medium used when transmitting to the next hop or blacklisted neighbour.
     * @param value Communication medium used when transmitting to the next hop or blacklisted neighbour.
     */
    public void setMediaType(final HybridPlcMediaType value) {
        mediaType = value;
    }
}
