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

/** Preserves the independently selected octet-string or visible-string representation of each modem version. Instances are mutable and are not thread safe. */
public class GXLoRaWanModemVersions {
    /** Creates an empty protocol structure. */
    public GXLoRaWanModemVersions() { }
    /** Gets or sets the modem hardware identifier as an octet string or visible string. */
    private Object hardwareVersion = new byte[0];
    /** Returns this value.
     * @return modem hardware identifier as an octet string or visible string. */
    public Object getHardwareVersion() { return hardwareVersion; }
    /** Sets this value.
     * @param value modem hardware identifier as an octet string or visible string. */
    public void setHardwareVersion(Object value) { hardwareVersion = value; }

    /** Gets or sets the modem software identifier as an octet string or visible string. */
    private Object softwareVersion = new byte[0];
    /** Returns this value.
     * @return modem software identifier as an octet string or visible string. */
    public Object getSoftwareVersion() { return softwareVersion; }
    /** Sets this value.
     * @param value modem software identifier as an octet string or visible string. */
    public void setSoftwareVersion(Object value) { softwareVersion = value; }

    /** Gets or sets the regional-parameter specification version as an octet string or visible string. */
    private Object regionalParametersVersion = new byte[0];
    /** Returns this value.
     * @return regional-parameter specification version as an octet string or visible string. */
    public Object getRegionalParametersVersion() { return regionalParametersVersion; }
    /** Sets this value.
     * @param value regional-parameter specification version as an octet string or visible string. */
    public void setRegionalParametersVersion(Object value) { regionalParametersVersion = value; }

    /** Gets or sets the modem protocol specification version as an octet string or visible string. */
    private Object protocolVersion = new byte[0];
    /** Returns this value.
     * @return modem protocol specification version as an octet string or visible string. */
    public Object getProtocolVersion() { return protocolVersion; }
    /** Sets this value.
     * @param value modem protocol specification version as an octet string or visible string. */
    public void setProtocolVersion(Object value) { protocolVersion = value; }
    /** Builds a typed AXDR structure.
     * @return Ordered structure fields. */
    GXStructure toStructure() {
        GXStructure result = new GXStructure();
        result.add(GXLpwanCodec.versionValue(hardwareVersion));
        result.add(GXLpwanCodec.versionValue(softwareVersion));
        result.add(GXLpwanCodec.versionValue(regionalParametersVersion));
        result.add(GXLpwanCodec.versionValue(protocolVersion));
        return result;
    }
    /** Decodes a COSEM structure.
     * @param value Decoded structure.
     * @return Populated model.
     * @throws IllegalArgumentException For malformed fields. */
    static GXLoRaWanModemVersions fromStructure(Object value) {
        List<?> fields = GXLpwanCodec.fields(value, 4);
        GXLoRaWanModemVersions result = new GXLoRaWanModemVersions();
        result.hardwareVersion = GXLpwanCodec.versionValue(fields.get(0));
        result.softwareVersion = GXLpwanCodec.versionValue(fields.get(1));
        result.regionalParametersVersion = GXLpwanCodec.versionValue(fields.get(2));
        result.protocolVersion = GXLpwanCodec.versionValue(fields.get(3));
        return result;
    }
}
