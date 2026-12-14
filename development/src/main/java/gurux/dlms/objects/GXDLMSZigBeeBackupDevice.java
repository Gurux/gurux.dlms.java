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

/** Device identity and key hash for restoring a ZigBee PAN. Arrays retain caller-owned references. */
public class GXDLMSZigBeeBackupDevice {
    /** Creates an empty record with protocol-sized address and key hash. */
    public GXDLMSZigBeeBackupDevice() {
    }
    /** Eight-octet device IEEE address. */
    private byte[] macAddress = new byte[8];

    /**
     * Gets eight-octet device IEEE address.
     * @return Eight-octet device IEEE address.
     */
    public final byte[] getMacAddress() {
        return macAddress;
    }

    /**
     * Sets eight-octet device IEEE address.
     * @param value Eight-octet device IEEE address.
     */
    public final void setMacAddress(final byte[] value) {
        macAddress = value;
    }

    /** Sixteen-octet hashed trust-center link key. */
    private byte[] hashedTrustCenterLinkKey = new byte[16];

    /**
     * Gets sixteen-octet hashed trust-center link key.
     * @return Sixteen-octet hashed trust-center link key.
     */
    public final byte[] getHashedTrustCenterLinkKey() {
        return hashedTrustCenterLinkKey;
    }

    /**
     * Sets sixteen-octet hashed trust-center link key.
     * @param value Sixteen-octet hashed trust-center link key.
     */
    public final void setHashedTrustCenterLinkKey(final byte[] value) {
        hashedTrustCenterLinkKey = value;
    }

}
