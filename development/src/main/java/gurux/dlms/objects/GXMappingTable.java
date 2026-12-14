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

/** Status-word bit mappings to reference table entries. Mutable; externally synchronize shared instances. */
public class GXMappingTable {
    /** Creates an empty reference mapping. */
    public GXMappingTable() {
    }
    /** Identifier of the reference status table. */
    private short referenceTableId;

    /**
     * Gets identifier of the reference status table.
     * @return Identifier of the reference status table.
     */
    public final short getReferenceTableId() {
        return referenceTableId;
    }

    /**
     * Sets identifier of the reference status table.
     * @param value Identifier of the reference status table.
     */
    public final void setReferenceTableId(final short value) {
        referenceTableId = value;
    }

    /** Starting reference entry or explicit per-bit reference mapping. */
    private Object referenceTableMapping;

    /**
     * Gets starting reference entry or explicit per-bit reference mapping.
     * @return Starting reference entry or explicit per-bit reference mapping.
     */
    public final Object getReferenceTableMapping() {
        return referenceTableMapping;
    }

    /**
     * Sets starting reference entry or explicit per-bit reference mapping.
     * @param value Starting reference entry or explicit per-bit reference mapping.
     */
    public final void setReferenceTableMapping(final Object value) {
        referenceTableMapping = value;
    }

}
