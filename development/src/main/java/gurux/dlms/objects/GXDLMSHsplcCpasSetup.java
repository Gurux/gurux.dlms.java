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

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.stream.XMLStreamException;
import gurux.dlms.GXDLMSSettings;
import gurux.dlms.ValueEventArgs;
import gurux.dlms.enums.DataType;
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.enums.ObjectType;
import gurux.dlms.internal.GXCommon;

/** Configures HS-PLC CPAS addresses and the sublayer EtherType.
 * Instances are mutable and require external synchronization when shared.
 */
public class GXDLMSHsplcCpasSetup extends GXDLMSObject implements IGXDLMSBase {

    /** Address assigned to this station at the CPAS sublayer. */
    private BigInteger cpasAddress = BigInteger.ZERO;

    /** Gets address assigned to this station at the CPAS sublayer.
     * @return Address assigned to this station at the CPAS sublayer.
     */
    public BigInteger getCpasAddress() {
        return cpasAddress;
    }

    /** Sets address assigned to this station at the CPAS sublayer.
     * @param value Address assigned to this station at the CPAS sublayer.
     */
    public void setCpasAddress(final BigInteger value) {
        cpasAddress = value;
    }

    /** EtherType identifying the CPAS sublayer protocol. */
    private int cpasEtherType;

    /** Gets etherType identifying the CPAS sublayer protocol.
     * @return EtherType identifying the CPAS sublayer protocol.
     */
    public int getCpasEtherType() {
        return cpasEtherType;
    }

    /** Sets etherType identifying the CPAS sublayer protocol.
     * @param value EtherType identifying the CPAS sublayer protocol.
     */
    public void setCpasEtherType(final int value) {
        cpasEtherType = value;
    }

    /** CPAS address of the destination master station. */
    private BigInteger masterStationCpasAddress = BigInteger.ZERO;

    /** Gets cPAS address of the destination master station.
     * @return CPAS address of the destination master station.
     */
    public BigInteger getMasterStationCpasAddress() {
        return masterStationCpasAddress;
    }

    /** Sets cPAS address of the destination master station.
     * @param value CPAS address of the destination master station.
     */
    public void setMasterStationCpasAddress(final BigInteger value) {
        masterStationCpasAddress = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSHsplcCpasSetup() {
        this("0.0.33.1.0.255", 0);
    }

    /** Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSHsplcCpasSetup(final String ln) {
        this(ln, 0);
    }

    /** Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSHsplcCpasSetup(final String ln, final int sn) {
        super(ObjectType.HSPLC_CPAS_SETUP, ln, sn);
        setVersion(0);
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        Object[] values = new Object[] { getLogicalName(), cpasAddress, cpasEtherType, masterStationCpasAddress };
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
        return 4;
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
        String[] names = new String[] { PlcObjectResources.get("LogicalName"), PlcObjectResources.get("CpasAddress"), PlcObjectResources.get("CpasEtherType"), PlcObjectResources.get("MasterStationCpasAddress") };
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
            return DataType.UINT64;
        case 3:
            return DataType.UINT16;
        case 4:
            return DataType.UINT64;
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
            return cpasAddress;
        case 3:
            return cpasEtherType;
        case 4:
            return masterStationCpasAddress;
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
            cpasAddress = new BigInteger(e.getValue().toString());
            break;
        case 3:
            cpasEtherType = ((Number) e.getValue()).intValue();
            break;
        case 4:
            masterStationCpasAddress = new BigInteger(e.getValue().toString());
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
        cpasAddress = new BigInteger(reader.readElementContentAsString("CpasAddress", "0"));
        cpasEtherType = reader.readElementContentAsInt("CpasEtherType");
        masterStationCpasAddress = new BigInteger(reader.readElementContentAsString("MasterStationCpasAddress", "0"));
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("CpasAddress", cpasAddress);
        writer.writeElementString("CpasEtherType", cpasEtherType);
        writer.writeElementString("MasterStationCpasAddress", masterStationCpasAddress);
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
    }

}
