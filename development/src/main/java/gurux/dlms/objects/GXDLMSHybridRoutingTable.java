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

/** Extends a G3 route with the selected transmission medium and intermediate-router status. */
public class GXDLMSHybridRoutingTable extends GXDLMSRoutingTable {

    /** Creates a mutable protocol table entry. */
    public GXDLMSHybridRoutingTable() {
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

    /** Whether this node acts as an intermediate router towards the destination. */
    private boolean router;

    /** Gets whether this node acts as an intermediate router towards the destination.
     * @return Whether this node acts as an intermediate router towards the destination.
     */
    public boolean isRouter() {
        return router;
    }

    /** Sets whether this node acts as an intermediate router towards the destination.
     * @param value Whether this node acts as an intermediate router towards the destination.
     */
    public void setRouter(final boolean value) {
        router = value;
    }
}
