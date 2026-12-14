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

/** Weights the four RF contributions used when calculating hybrid routing costs. */
public class GXDLMSHybridRoutingConfiguration {

    /** Creates a mutable protocol table entry. */
    public GXDLMSHybridRoutingConfiguration() {
    }

    /** LQI contribution weight for RF route cost. */
    private short kq = 10;

    /** Gets lQI contribution weight for RF route cost.
     * @return LQI contribution weight for RF route cost.
     */
    public short getKq() {
        return kq;
    }

    /** Sets lQI contribution weight for RF route cost.
     * @param value LQI contribution weight for RF route cost.
     */
    public void setKq(final short value) {
        kq = value;
    }

    /** Hop contribution weight for RF route cost. */
    private short kh = 4;

    /** Gets hop contribution weight for RF route cost.
     * @return Hop contribution weight for RF route cost.
     */
    public short getKh() {
        return kh;
    }

    /** Sets hop contribution weight for RF route cost.
     * @param value Hop contribution weight for RF route cost.
     */
    public void setKh(final short value) {
        kh = value;
    }

    /** Active-route contribution weight for RF route cost. */
    private short krt;

    /** Gets active-route contribution weight for RF route cost.
     * @return Active-route contribution weight for RF route cost.
     */
    public short getKrt() {
        return krt;
    }

    /** Sets active-route contribution weight for RF route cost.
     * @param value Active-route contribution weight for RF route cost.
     */
    public void setKrt(final short value) {
        krt = value;
    }

    /** Duty-cycle contribution weight for RF route cost. */
    private short kdc = 10;

    /** Gets duty-cycle contribution weight for RF route cost.
     * @return Duty-cycle contribution weight for RF route cost.
     */
    public short getKdc() {
        return kdc;
    }

    /** Sets duty-cycle contribution weight for RF route cost.
     * @param value Duty-cycle contribution weight for RF route cost.
     */
    public void setKdc(final short value) {
        kdc = value;
    }
}
