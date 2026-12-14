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
import java.security.*;
import javax.crypto.*;
import javax.xml.stream.XMLStreamException;

/** Configures SCHC header compression and fragmentation for the referenced LPWAN transport, COSEM class 126. Instances are mutable and are not thread safe. */
public class GXDLMSSchcLpwanSetup extends GXDLMSObject implements IGXDLMSBase {
    /** Gets or sets the six-component logical name of the technology-specific LPWAN setup object. */
    private String lpwanReference = "0.0.0.0.0.0";
    /** Returns this value.
     * @return six-component logical name of the technology-specific LPWAN setup object. */
    public String getLpwanReference() { return lpwanReference; }
    /** Sets this value.
     * @param value six-component logical name of the technology-specific LPWAN setup object. */
    public void setLpwanReference(String value) { lpwanReference = value; }

    /** Gets or sets the SCHC static-context header compression and decompression rules. */
    private List<GXSchcCompressionRule> compressionDecompressionRules = new ArrayList<>();
    /** Returns this value.
     * @return SCHC static-context header compression and decompression rules. */
    public List<GXSchcCompressionRule> getCompressionDecompressionRules() { return compressionDecompressionRules; }
    /** Sets this value.
     * @param value SCHC static-context header compression and decompression rules. */
    public void setCompressionDecompressionRules(List<GXSchcCompressionRule> value) { compressionDecompressionRules = value; }

    /** Gets or sets the SCHC packet sizing, padding, window and reliability parameters. */
    private GXSchcFragmentationParameters fragmentationReassemblyParameters = new GXSchcFragmentationParameters();
    /** Returns this value.
     * @return SCHC packet sizing, padding, window and reliability parameters. */
    public GXSchcFragmentationParameters getFragmentationReassemblyParameters() { return fragmentationReassemblyParameters; }
    /** Sets this value.
     * @param value SCHC packet sizing, padding, window and reliability parameters. */
    public void setFragmentationReassemblyParameters(GXSchcFragmentationParameters value) { fragmentationReassemblyParameters = value; }
    /** Creates the standard logical-name instance. */
    public GXDLMSSchcLpwanSetup() { this("0.0.25.12.0.255", 0); }
    /** Creates a logical-name instance.
     * @param ln Logical name. */
    public GXDLMSSchcLpwanSetup(String ln) { this(ln, 0); }
    /** Creates an instance.
     * @param ln Logical name.
     * @param sn Short-name base address. */
    public GXDLMSSchcLpwanSetup(String ln, int sn) { super(ObjectType.SCHC_LPWAN_SETUP, ln, sn); }
    /** {@inheritDoc} */
    @Override public Object[] getValues() { return new Object[] { getLogicalName(), lpwanReference, compressionDecompressionRules, fragmentationReassemblyParameters }; }
    /** {@inheritDoc} */
    @Override public int getAttributeCount() { return 4; }
    /** {@inheritDoc} */
    @Override public int getMethodCount() { return 0; }
    /** {@inheritDoc} */
    @Override public int[] getAttributeIndexToRead(boolean all) {
        List<Integer> result = new ArrayList<>();
        if (all || getLogicalName() == null || getLogicalName().isEmpty()) { result.add(1); }
        for (int index = 2; index <= 4; ++index) { if (all || canRead(index)) { result.add(index); } }
        return GXDLMSObjectHelpers.toIntArray(result);
    }
    /** {@inheritDoc} */
    @Override public String[] getNames() { return new String[] { WirelessObjects.text("LogicalName"), WirelessObjects.text("LpwanReference"), WirelessObjects.text("CompressionDecompressionRules"), WirelessObjects.text("FragmentationReassemblyParameters") }; }
    /** {@inheritDoc} */
    @Override public String[] getMethodNames() { return new String[] {  }; }
    /** {@inheritDoc} */
    @Override public DataType getDataType(int index) {
        switch (index) {
        case 1: return DataType.OCTET_STRING;
        case 2: return DataType.OCTET_STRING;
        case 3: return DataType.ARRAY;
        case 4: return DataType.STRUCTURE;
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** Returns a typed AXDR attribute.
     * @param index Attribute index.
     * @return Native value.
     * @throws IllegalArgumentException If the index is invalid. */
    private Object getNativeValue(int index) {
        switch (index) {
        case 1: return GXCommon.logicalNameToBytes(getLogicalName());
        case 2: return GXCommon.logicalNameToBytes(lpwanReference);
        case 3: return GXLpwanCodec.array(compressionDecompressionRules, item -> item.toStructure());
        case 4: return fragmentationReassemblyParameters.toStructure();
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public Object getValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 4) { e.setError(ErrorCode.READ_WRITE_DENIED); return null; }
        Object value = getNativeValue(e.getIndex());
        DataType type = getDataType(e.getIndex());
        if (type == DataType.ARRAY || type == DataType.STRUCTURE) { e.setByteArray(true); return GXLpwanCodec.encode(settings, type, value); }
        return value;
    }
    /** Assigns a decoded attribute.
     * @param index Attribute index.
     * @param value Decoded value.
     * @throws IllegalArgumentException For invalid fields. */
    private void assign(int index, Object value) {
        switch (index) {
        case 1: setLogicalName(GXCommon.toLogicalName(value)); break;
        case 2: lpwanReference = GXCommon.toLogicalName(value); break;
        case 3: compressionDecompressionRules = GXLpwanCodec.list(value, item -> GXSchcCompressionRule.fromStructure(item)); break;
        case 4: fragmentationReassemblyParameters = GXSchcFragmentationParameters.fromStructure(value); break;
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public void setValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 4) { e.setError(ErrorCode.READ_WRITE_DENIED); return; }
        try { assign(e.getIndex(), e.getValue()); } catch (RuntimeException ex) { e.setError(ErrorCode.UNMATCHED_TYPE); }
    }
    /** {@inheritDoc} */
    @Override public byte[] invoke(GXDLMSSettings settings, ValueEventArgs e) {
        e.setError(ErrorCode.READ_WRITE_DENIED);
        return null;
    }
    /** {@inheritDoc} */
    @Override public void load(GXXmlReader reader) throws XMLStreamException {
        assign(2, reader.readElementContentAsObject("LpwanReference", null, null, 0));
        assign(3, GXLpwanCodec.readChoiceXml(reader, "CompressionDecompressionRules"));
        assign(4, reader.readElementContentAsObject("FragmentationReassemblyParameters", null, null, 0));
    }
    /** {@inheritDoc} */
    @Override public void save(GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementObject("LpwanReference", getNativeValue(2), getDataType(2), getDataType(2));
        GXLpwanCodec.writeChoiceXml(writer, "CompressionDecompressionRules", getNativeValue(3));
        writer.writeElementObject("FragmentationReassemblyParameters", getNativeValue(4), getDataType(4), getDataType(4));
    }
    /** {@inheritDoc} */
    @Override public void postLoad(GXXmlReader reader) { }
}
