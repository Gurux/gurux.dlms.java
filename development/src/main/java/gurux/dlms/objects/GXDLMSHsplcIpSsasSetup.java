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
import javax.xml.stream.XMLStreamException;
import gurux.dlms.GXDLMSSettings;
import gurux.dlms.ValueEventArgs;
import gurux.dlms.enums.DataType;
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.enums.ObjectType;
import gurux.dlms.internal.GXCommon;
import gurux.dlms.objects.enums.HsplcIpHeaderCompression;

/** Configures HS-PLC IP SSAS packet compression and the alive timer.
 * Instances are mutable and require external synchronization when shared.
 */
public class GXDLMSHsplcIpSsasSetup extends GXDLMSObject implements IGXDLMSBase {

    /** IP packet format and header compression algorithm used by the SSAS. */
    private HsplcIpHeaderCompression ipHeaderCompType = HsplcIpHeaderCompression.IPV4;

    /** Gets iP packet format and header compression algorithm used by the SSAS.
     * @return IP packet format and header compression algorithm used by the SSAS.
     */
    public HsplcIpHeaderCompression getIpHeaderCompType() {
        return ipHeaderCompType;
    }

    /** Sets iP packet format and header compression algorithm used by the SSAS.
     * @param value IP packet format and header compression algorithm used by the SSAS.
     */
    public void setIpHeaderCompType(final HsplcIpHeaderCompression value) {
        ipHeaderCompType = value;
    }

    /** IP SSAS alive time in seconds; zero disables expiry. */
    private int ipAliveTime;

    /** Gets iP SSAS alive time in seconds; zero disables expiry.
     * @return IP SSAS alive time in seconds; zero disables expiry.
     */
    public int getIpAliveTime() {
        return ipAliveTime;
    }

    /** Sets iP SSAS alive time in seconds; zero disables expiry.
     * @param value IP SSAS alive time in seconds; zero disables expiry.
     */
    public void setIpAliveTime(final int value) {
        ipAliveTime = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSHsplcIpSsasSetup() {
        this("0.0.33.2.0.255", 0);
    }

    /** Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSHsplcIpSsasSetup(final String ln) {
        this(ln, 0);
    }

    /** Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSHsplcIpSsasSetup(final String ln, final int sn) {
        super(ObjectType.HSPLC_IP_SSAS_SETUP, ln, sn);
        setVersion(0);
        ipAliveTime = 0;
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        Object[] values = new Object[] { getLogicalName(), ipHeaderCompType, ipAliveTime };
        return java.util.Arrays.copyOf(values, getAttributeCount());
    }

    /** Returns the highest supported COSEM version.
     * @return Highest supported object version.
     */
    public int getMaxSupportedVersion() {
        return 0;
    }

    /** {@inheritDoc} */
    @Override
    public int getAttributeCount() {
        return 3;
    }

    /** {@inheritDoc} */
    @Override
    public int getMethodCount() {
        return 0;
    }

    /** {@inheritDoc} */
    @Override
    public int[] getAttributeIndexToRead(final boolean all) {
        List<Integer> indexes = new ArrayList<Integer>();
        for (int index = 1; index <= getAttributeCount(); ++index) {
            if (all || (index == 1 ? getLogicalName() == null || getLogicalName().isEmpty() : canRead(index))) {
                indexes.add(index);
            }
        }
        return GXDLMSObjectHelpers.toIntArray(indexes);
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        String[] names = new String[] { PlcObjectResources.get("LogicalName"), PlcObjectResources.get("IpHeaderCompType"), PlcObjectResources.get("IpAliveTime") };
        return java.util.Arrays.copyOf(names, getAttributeCount());
    }

    /** {@inheritDoc} */
    @Override
    public String[] getMethodNames() {
        return getMethodCount() == 0 ? new String[0] : new String[] { PlcObjectResources.get("Reset") };
    }

    /** {@inheritDoc} */
    @Override
    public DataType getDataType(final int index) {
        if (index < 1 || index > getAttributeCount()) {
            throw new IllegalArgumentException(PlcObjectResources.get("InvalidIndex"));
        }
        switch (index) {
        case 1:
            return DataType.OCTET_STRING;
        case 2:
            return DataType.ENUM;
        case 3:
            return DataType.UINT16;
        default:
            throw new IllegalArgumentException(PlcObjectResources.get("InvalidIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public Object getValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > getAttributeCount()) {
            e.setError(ErrorCode.READ_WRITE_DENIED);
            return null;
        }
        switch (e.getIndex()) {
        case 1:
            return GXCommon.logicalNameToBytes(getLogicalName());
        case 2:
            return ipHeaderCompType.getValue();
        case 3:
            return ipAliveTime;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            return null;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void setValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > getAttributeCount()) {
            e.setError(ErrorCode.READ_WRITE_DENIED);
            return;
        }
        switch (e.getIndex()) {
        case 1:
            setLogicalName(GXCommon.toLogicalName(e.getValue()));
            break;
        case 2:
            ipHeaderCompType = HsplcIpHeaderCompression.forValue(((Number) e.getValue()).intValue());
            break;
        case 3:
            ipAliveTime = ((Number) e.getValue()).intValue();
            break;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            break;
        }
    }

    /** {@inheritDoc} */
    @Override
    public byte[] invoke(final GXDLMSSettings settings, final ValueEventArgs e) {
        e.setError(ErrorCode.READ_WRITE_DENIED);
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        ipHeaderCompType = HsplcIpHeaderCompression.forValue(reader.readElementContentAsInt("IpHeaderCompType"));
        ipAliveTime = reader.readElementContentAsInt("IpAliveTime");
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("IpHeaderCompType", ipHeaderCompType.getValue());
        writer.writeElementString("IpAliveTime", ipAliveTime);
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
    }

}
