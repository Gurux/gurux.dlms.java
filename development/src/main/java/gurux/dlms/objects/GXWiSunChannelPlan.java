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

import java.util.ArrayList;
import java.util.List;
import gurux.dlms.*;
import gurux.dlms.enums.*;
import gurux.dlms.internal.GXCommon;
import gurux.dlms.objects.enums.*;

/** Selects the regional PHY channel configuration using a regulatory domain and operating class. Instances are mutable and are not thread safe. */
public class GXWiSunChannelPlan {
    /** Creates an empty protocol structure. */
    public GXWiSunChannelPlan() { }
    /** Gets or sets the PHY regulatory domain selecting permitted bands, PHY modes and channel spacing. */
    private short regulatoryDomainIdentifier;
    /** Returns this value.
     * @return PHY regulatory domain selecting permitted bands, PHY modes and channel spacing. */
    public short getRegulatoryDomainIdentifier() { return regulatoryDomainIdentifier; }
    /** Sets this value.
     * @param value PHY regulatory domain selecting permitted bands, PHY modes and channel spacing. */
    public void setRegulatoryDomainIdentifier(short value) { regulatoryDomainIdentifier = value; }

    /** Gets or sets the operating class, whose meaning is local to the regulatory domain. */
    private short operatingClassDesignator;
    /** Returns this value.
     * @return operating class, whose meaning is local to the regulatory domain. */
    public short getOperatingClassDesignator() { return operatingClassDesignator; }
    /** Sets this value.
     * @param value operating class, whose meaning is local to the regulatory domain. */
    public void setOperatingClassDesignator(short value) { operatingClassDesignator = value; }
    /** Builds a typed AXDR structure.
     * @return Ordered structure fields. */
    GXStructure toStructure() {
        GXStructure result = new GXStructure();
        result.add(new GXUInt8(regulatoryDomainIdentifier));
        result.add(new GXUInt8(operatingClassDesignator));
        return result;
    }
    /** Decodes a COSEM structure.
     * @param value Decoded structure.
     * @return Populated model.
     * @throws IllegalArgumentException For malformed fields. */
    static GXWiSunChannelPlan fromStructure(Object value) {
        List<?> fields = GXLpwanCodec.fields(value, 2);
        GXWiSunChannelPlan result = new GXWiSunChannelPlan();
        result.regulatoryDomainIdentifier = GXLpwanCodec.uint8(fields.get(0));
        result.operatingClassDesignator = GXLpwanCodec.uint8(fields.get(1));
        return result;
    }
}
