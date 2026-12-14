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
import gurux.dlms.GXByteBuffer;
import gurux.dlms.GXDLMSSettings;
import gurux.dlms.ValueEventArgs;
import gurux.dlms.enums.DataType;
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.enums.ObjectType;
import gurux.dlms.internal.GXCommon;

/** Configures IEC 61334-4-32 frame length and exposes unread LLC reply buffers.
 * Instances are mutable and require external synchronization when shared.
 */
public class GXDLMSIec61334432LlcSetup extends GXDLMSObject implements IGXDLMSBase {

    /** Maximum LLC frame length, in bytes. */
    private int maxFrameLength;

    /** Gets maximum LLC frame length, in bytes.
     * @return Maximum LLC frame length, in bytes.
     */
    public int getMaxFrameLength() {
        return maxFrameLength;
    }

    /** Sets maximum LLC frame length, in bytes.
     * @param value Maximum LLC frame length, in bytes.
     */
    public void setMaxFrameLength(final int value) {
        maxFrameLength = value;
    }

    /** L-SAP reply buffers containing unread reply data and their pending L-SDU lengths. */
    private GXDLMSLlcReplyStatus[] replyStatusList;

    /** Gets l-SAP reply buffers containing unread reply data and their pending L-SDU lengths.
     * @return L-SAP reply buffers containing unread reply data and their pending L-SDU lengths.
     */
    public GXDLMSLlcReplyStatus[] getReplyStatusList() {
        return replyStatusList;
    }

    /** Sets l-SAP reply buffers containing unread reply data and their pending L-SDU lengths.
     * @param value L-SAP reply buffers containing unread reply data and their pending L-SDU lengths.
     */
    public void setReplyStatusList(final GXDLMSLlcReplyStatus[] value) {
        replyStatusList = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSIec61334432LlcSetup() {
        this("0.0.26.5.0.255", 0);
    }

    /** Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSIec61334432LlcSetup(final String ln) {
        this(ln, 0);
    }

    /** Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSIec61334432LlcSetup(final String ln, final int sn) {
        super(ObjectType.IEC_61334_4_32_LLC_SETUP, ln, sn);
        setVersion(1);
        maxFrameLength = 134;
        replyStatusList = new GXDLMSLlcReplyStatus[0];
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        Object[] values = new Object[] { getLogicalName(), maxFrameLength, replyStatusList };
        return java.util.Arrays.copyOf(values, getAttributeCount());
    }

    /** Returns the highest supported COSEM version.
     * @return Highest supported object version.
     */
    public int getMaxSupportedVersion() {
        return 1;
    }

    /** {@inheritDoc} */
    @Override
    public int getAttributeCount() {
        return getVersion() == 0 ? 2 : 3;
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
        String[] names = new String[] { PlcObjectResources.get("LogicalName"), PlcObjectResources.get("MaxFrameLength"), PlcObjectResources.get("ReplyStatusList") };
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
            return DataType.UINT16;
        case 3:
            return DataType.ARRAY;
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
            return maxFrameLength;
        case 3:
            e.setByteArray(true);
            return encodeReplyStatusList(settings, replyStatusList);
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
            maxFrameLength = ((Number) e.getValue()).intValue();
            break;
        case 3:
            {
                List<GXDLMSLlcReplyStatus> entries = new ArrayList<GXDLMSLlcReplyStatus>();
                if (e.getValue() != null) {
                    for (Object value : PlcObjectResources.asList(e.getValue())) {
                        List<?> row = value instanceof List<?> ? (List<?>) value : java.util.Arrays.asList((Object[]) value);
                        if (row.size() != (2)) {
                            e.setError(ErrorCode.UNMATCHED_TYPE);
                            return;
                        }
                        GXDLMSLlcReplyStatus entry = new GXDLMSLlcReplyStatus();
                        entry.setLSapSelector(((Number) row.get(0)).shortValue());
                        entry.setLengthOfWaitingLSdu(((Number) row.get(1)).shortValue());
                        entries.add(entry);
                    }
                }
                replyStatusList = entries.toArray(new GXDLMSLlcReplyStatus[entries.size()]);
                break;
            }
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            break;
        }
    }

    /** Encodes ReplyStatusList as an A-XDR array of structures.
     * @param settings Protocol encoding settings.
     * @param entries Table entries; null encodes an empty array.
     * @return Complete A-XDR array including the type tag.
     */
    private byte[] encodeReplyStatusList(final GXDLMSSettings settings, final GXDLMSLlcReplyStatus[] entries) {
        GXByteBuffer data = new GXByteBuffer();
        data.setUInt8(DataType.ARRAY.getValue());
        GXCommon.setObjectCount(entries == null ? 0 : entries.length, data);
        if (entries != null) {
            for (GXDLMSLlcReplyStatus entry : entries) {
                data.setUInt8(DataType.STRUCTURE.getValue());
                GXCommon.setObjectCount(2, data);
                GXCommon.setData(settings, data, DataType.UINT8, entry.getLSapSelector());
                GXCommon.setData(settings, data, DataType.UINT8, entry.getLengthOfWaitingLSdu());
            }
        }
        return data.array();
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
        maxFrameLength = reader.readElementContentAsInt("MaxFrameLength");
        if (getVersion() > 0) {
            List<GXDLMSLlcReplyStatus> replyStatusListEntries = new ArrayList<GXDLMSLlcReplyStatus>();
            if (reader.isStartElement("ReplyStatusList", true)) {
                while (reader.isStartElement("Item", true)) {
                    GXDLMSLlcReplyStatus entry = new GXDLMSLlcReplyStatus();
                    entry.setLSapSelector((short) reader.readElementContentAsInt("LSapSelector"));
                    entry.setLengthOfWaitingLSdu((short) reader.readElementContentAsInt("LengthOfWaitingLSdu"));
                    replyStatusListEntries.add(entry);
                }
                reader.readEndElement("ReplyStatusList");
            }
            replyStatusList = replyStatusListEntries.toArray(new GXDLMSLlcReplyStatus[replyStatusListEntries.size()]);
        }
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("MaxFrameLength", maxFrameLength);
        if (getVersion() > 0) {
            writer.writeStartElement("ReplyStatusList");
            if (replyStatusList != null) {
                for (GXDLMSLlcReplyStatus entry : replyStatusList) {
                    writer.writeStartElement("Item");
                    writer.writeElementString("LSapSelector", entry.getLSapSelector());
                    writer.writeElementString("LengthOfWaitingLSdu", entry.getLengthOfWaitingLSdu());
                    writer.writeEndElement();
                }
            }
            writer.writeEndElement();
        }
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
    }

}
