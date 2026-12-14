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
import gurux.dlms.GXDLMSTranslator;
import gurux.dlms.ValueEventArgs;
import gurux.dlms.enums.DataType;
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.enums.ObjectType;
import gurux.dlms.internal.GXCommon;

/** Identifies an ISO/IEC 14908 device, its subnet, domain, firmware, and physical communication module.
 * Instances are mutable and require external synchronization when shared.
 */
public class GXDLMSIsoIec14908Identification extends GXDLMSObject implements IGXDLMSBase {

    /** Node identifier within the configured subnet, in the range 1 to 127. */
    private short nodeId;

    /** Gets node identifier within the configured subnet, in the range 1 to 127.
     * @return Node identifier within the configured subnet, in the range 1 to 127.
     */
    public short getNodeId() {
        return nodeId;
    }

    /** Sets node identifier within the configured subnet, in the range 1 to 127.
     * @param value Node identifier within the configured subnet, in the range 1 to 127.
     */
    public void setNodeId(final short value) {
        nodeId = value;
    }

    /** Subnet identifier within the configured domain, in the range 1 to 255. */
    private short subnetId;

    /** Gets subnet identifier within the configured domain, in the range 1 to 255.
     * @return Subnet identifier within the configured domain, in the range 1 to 255.
     */
    public short getSubnetId() {
        return subnetId;
    }

    /** Sets subnet identifier within the configured domain, in the range 1 to 255.
     * @param value Subnet identifier within the configured domain, in the range 1 to 255.
     */
    public void setSubnetId(final short value) {
        subnetId = value;
    }

    /** Three-byte network identifier. */
    private byte[] domainId;

    /** Gets three-byte network identifier.
     * @return Three-byte network identifier.
     */
    public byte[] getDomainId() {
        return domainId;
    }

    /** Sets three-byte network identifier.
     * @param value Three-byte network identifier.
     */
    public void setDomainId(final byte[] value) {
        domainId = value;
    }

    /** Eight-byte firmware functionality and version identifier. */
    private byte[] programId;

    /** Gets eight-byte firmware functionality and version identifier.
     * @return Eight-byte firmware functionality and version identifier.
     */
    public byte[] getProgramId() {
        return programId;
    }

    /** Sets eight-byte firmware functionality and version identifier.
     * @param value Eight-byte firmware functionality and version identifier.
     */
    public void setProgramId(final byte[] value) {
        programId = value;
    }

    /** Manufacturing-assigned 48-bit communication module identifier. */
    private byte[] uniqueNodeId;

    /** Gets manufacturing-assigned 48-bit communication module identifier.
     * @return Manufacturing-assigned 48-bit communication module identifier.
     */
    public byte[] getUniqueNodeId() {
        return uniqueNodeId;
    }

    /** Sets manufacturing-assigned 48-bit communication module identifier.
     * @param value Manufacturing-assigned 48-bit communication module identifier.
     */
    public void setUniqueNodeId(final byte[] value) {
        uniqueNodeId = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSIsoIec14908Identification() {
        this("0.0.32.0.0.255", 0);
    }

    /** Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSIsoIec14908Identification(final String ln) {
        this(ln, 0);
    }

    /** Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSIsoIec14908Identification(final String ln, final int sn) {
        super(ObjectType.ISO_IEC_14908_IDENTIFICATION, ln, sn);
        setVersion(0);
        nodeId = 1;
        subnetId = 1;
        domainId = new byte[3];
        programId = new byte[8];
        uniqueNodeId = new byte[6];
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        Object[] values = new Object[] { getLogicalName(), nodeId, subnetId, domainId, programId, uniqueNodeId };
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
        return 6;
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
        String[] names = new String[] { PlcObjectResources.get("LogicalName"), PlcObjectResources.get("NodeId"), PlcObjectResources.get("SubnetId"), PlcObjectResources.get("DomainId"), PlcObjectResources.get("ProgramId"), PlcObjectResources.get("UniqueNodeId") };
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
            return DataType.UINT8;
        case 3:
            return DataType.UINT8;
        case 4:
            return DataType.OCTET_STRING;
        case 5:
            return DataType.OCTET_STRING;
        case 6:
            return DataType.OCTET_STRING;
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
            return nodeId;
        case 3:
            return subnetId;
        case 4:
            return domainId;
        case 5:
            return programId;
        case 6:
            return uniqueNodeId;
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
            nodeId = ((Number) e.getValue()).shortValue();
            break;
        case 3:
            subnetId = ((Number) e.getValue()).shortValue();
            break;
        case 4:
            domainId = (byte[]) e.getValue();
            break;
        case 5:
            programId = (byte[]) e.getValue();
            break;
        case 6:
            uniqueNodeId = (byte[]) e.getValue();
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
        nodeId = (short) reader.readElementContentAsInt("NodeId");
        subnetId = (short) reader.readElementContentAsInt("SubnetId");
        domainId = GXDLMSTranslator.hexToBytes(reader.readElementContentAsString("DomainId"));
        programId = GXDLMSTranslator.hexToBytes(reader.readElementContentAsString("ProgramId"));
        uniqueNodeId = GXDLMSTranslator.hexToBytes(reader.readElementContentAsString("UniqueNodeId"));
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("NodeId", nodeId);
        writer.writeElementString("SubnetId", subnetId);
        writer.writeElementString("DomainId", GXDLMSTranslator.toHex(domainId));
        writer.writeElementString("ProgramId", GXDLMSTranslator.toHex(programId));
        writer.writeElementString("UniqueNodeId", GXDLMSTranslator.toHex(uniqueNodeId));
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
    }

}
