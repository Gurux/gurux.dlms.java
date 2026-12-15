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
import gurux.dlms.GXByteBuffer;
import gurux.dlms.GXDLMSConverter;
/**
 * Maps status-word bits to reference status table entries.
 * Instances are mutable and must be externally synchronized when shared.
 * Array and collection accessors retain caller-owned references.
 */
public class GXDLMSStatusMapping extends GXDLMSObject implements IGXDLMSBase {
    /** Status bits in the configured attribute data type. */
    private Object statusWord;

    /**
     * Gets status bits in the configured attribute data type.
     * @return Status bits in the configured attribute data type.
     */
    public final Object getStatusWord() {
        return statusWord;
    }

    /**
     * Sets status bits in the configured attribute data type.
     * @param value Status bits in the configured attribute data type.
     */
    public final void setStatusWord(final Object value) {
        statusWord = value;
    }

    /** Reference status table and bit mapping. */
    private GXMappingTable mappingTable = new GXMappingTable();

    /**
     * Gets reference status table and bit mapping.
     * @return Reference status table and bit mapping.
     */
    public final GXMappingTable getMappingTable() {
        return mappingTable;
    }

    /**
     * Sets reference status table and bit mapping.
     * @param value Reference status table and bit mapping.
     */
    public final void setMappingTable(final GXMappingTable value) {
        mappingTable = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSStatusMapping() {
        this("0.0.96.5.0.255", 0);
    }

    /**
     * Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSStatusMapping(final String ln) {
        this(ln, 0);
    }

    /**
     * Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSStatusMapping(final String ln, final int sn) {
        super(ObjectType.STATUS_MAPPING, ln, sn);
        setVersion(0);
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        return new Object[] { getLogicalName(), statusWord, mappingTable };
    }

    /** {@inheritDoc} */
    @Override
    public int[] getAttributeIndexToRead(final boolean all) {
        List<Integer> attributes = new ArrayList<Integer>();
        for (int index = 1; index <= getAttributeCount(); ++index) {
            if (all || (index == 1 ? getLogicalName() == null || getLogicalName().isEmpty() : canRead(index))) {
                attributes.add(index);
            }
        }
        return GXDLMSObjectHelpers.toIntArray(attributes);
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

    /**
     * {@inheritDoc}
     * @throws IllegalArgumentException If the attribute index is invalid.
     */
    @Override
    public DataType getDataType(final int index) {
        switch (index) {
        case 1:
            return DataType.OCTET_STRING;
        case 2:
            DataType type = super.getDataType(index);
            if (type == DataType.NONE && statusWord != null) {
                type = GXDLMSConverter.getDLMSDataType(statusWord);
                if (type == DataType.STRING) {
                    type = DataType.NONE;
                }
            }
            return type;
        case 3:
            return DataType.STRUCTURE;
        default:
            throw new IllegalArgumentException(CoreObjectsMessages.get("InvalidAttributeIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public DataType getUIDataType(final int index) {
        return index == 1 ? DataType.NONE : getDataType(index);
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        return new String[] { CoreObjectsMessages.get("LogicalName"), CoreObjectsMessages.get("StatusWord"), CoreObjectsMessages.get("MappingTable") };
    }

    /** {@inheritDoc} */
    @Override
    public String[] getMethodNames() {
        return new String[] {  };
    }

    /** {@inheritDoc} */
    @Override
    public Object getValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        switch (e.getIndex()) {
        case 1:
            return GXCommon.logicalNameToBytes(getLogicalName());
        case 2:
            return statusWord;
        case 3:
            return encodeMapping(settings);
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            return null;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void setValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        switch (e.getIndex()) {
        case 1:
            setLogicalName(GXCommon.toLogicalName(e.getValue()));
            break;
        case 2:
            statusWord = e.getValue();
            break;
        case 3:
            decodeMapping(e);
            break;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            break;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        statusWord = reader.readElementContentAsObject("StatusWord", null, this, 2);
        mappingTable.setReferenceTableId((short) reader.readElementContentAsInt("TableId"));
        mappingTable.setReferenceTableMapping(reader.readElementContentAsObject("RefefenceTableMapping", null, null, 0));
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementObject("StatusWord", statusWord, getDataType(2), getUIDataType(2));
        writer.writeElementString("TableId", mappingTable.getReferenceTableId());
        writer.writeElementObject("RefefenceTableMapping", mappingTable.getReferenceTableMapping());
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
        // All attributes are self-contained.
    }

    /**
     * Encodes the two-field mapping structure.
     * @param settings Current DLMS serialization settings.
     * @return AXDR structure including its tag.
     */
    private byte[] encodeMapping(final GXDLMSSettings settings) {
        GXByteBuffer data = new GXByteBuffer();
        data.setUInt8(DataType.STRUCTURE.getValue());
        data.setUInt8(2);
        GXCommon.setData(settings, data, DataType.UINT8, mappingTable.getReferenceTableId());
        Object mapping = mappingTable.getReferenceTableMapping();
        GXCommon.setData(settings, data, GXDLMSConverter.getDLMSDataType(mapping), mapping);
        return data.array();
    }

    /**
     * Applies a decoded mapping structure, rejecting invalid field counts.
     * @param e Attribute event carrying a two-field decoded structure.
     */
    private void decodeMapping(final ValueEventArgs e) {
        if (!(e.getValue() instanceof List<?>) || ((List<?>) e.getValue()).size() != 2) {
            e.setError(ErrorCode.READ_WRITE_DENIED);
            return;
        }
        List<?> fields = (List<?>) e.getValue();
        mappingTable.setReferenceTableId(((Number) fields.get(0)).shortValue());
        mappingTable.setReferenceTableMapping(fields.get(1));
    }

}
