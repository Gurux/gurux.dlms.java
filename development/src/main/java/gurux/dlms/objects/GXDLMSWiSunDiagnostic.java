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

/** Reports Wi-SUN interface counters, one-hop neighbours and link transmission quality for COSEM class 96. Instances are mutable and are not thread safe. */
public class GXDLMSWiSunDiagnostic extends GXDLMSObject implements IGXDLMSBase {
    /** Gets or sets the printable ASCII description of the system hardware, operating system and networking software. */
    private byte[] systemDescription = new byte[0];
    /** Returns this value.
     * @return printable ASCII description of the system hardware, operating system and networking software. */
    public byte[] getSystemDescription() { return systemDescription; }
    /** Sets this value.
     * @param value printable ASCII description of the system hardware, operating system and networking software. */
    public void setSystemDescription(byte[] value) { systemDescription = value; }

    /** Gets or sets the number of physical-device interfaces represented by the interface table. */
    private byte interfaceNumber = 1;
    /** Returns this value.
     * @return number of physical-device interfaces represented by the interface table. */
    public byte getInterfaceNumber() { return interfaceNumber; }
    /** Sets this value.
     * @param value number of physical-device interfaces represented by the interface table. */
    public void setInterfaceNumber(byte value) { interfaceNumber = value; }

    /** Gets or sets the RFC 1213 network-interface descriptions, addresses and traffic counters. */
    private List<GXWiSunInterface> interfaceTable = new ArrayList<>();
    /** Returns this value.
     * @return RFC 1213 network-interface descriptions, addresses and traffic counters. */
    public List<GXWiSunInterface> getInterfaceTable() { return interfaceTable; }
    /** Sets this value.
     * @param value RFC 1213 network-interface descriptions, addresses and traffic counters. */
    public void setInterfaceTable(List<GXWiSunInterface> value) { interfaceTable = value; }

    /** Gets or sets one-hop neighbours, with the preferred parent first and secondary parents thereafter. */
    private List<GXWiSunNeighbour> neighbourTableInformation = new ArrayList<>();
    /** Returns this value.
     * @return Gets or sets one-hop neighbours, with the preferred parent first and secondary parents thereafter. */
    public List<GXWiSunNeighbour> getNeighbourTableInformation() { return neighbourTableInformation; }
    /** Sets this value.
     * @param value Gets or sets one-hop neighbours, with the preferred parent first and secondary parents thereafter. */
    public void setNeighbourTableInformation(List<GXWiSunNeighbour> value) { neighbourTableInformation = value; }

    /** Gets or sets the per-interface reception and acknowledged transmission counters. */
    private List<GXWiSunTransmission> transmissionInformation = new ArrayList<>();
    /** Returns this value.
     * @return per-interface reception and acknowledged transmission counters. */
    public List<GXWiSunTransmission> getTransmissionInformation() { return transmissionInformation; }
    /** Sets this value.
     * @param value per-interface reception and acknowledged transmission counters. */
    public void setTransmissionInformation(List<GXWiSunTransmission> value) { transmissionInformation = value; }
    /** Creates the standard logical-name instance. */
    public GXDLMSWiSunDiagnostic() { this("0.0.34.1.0.255", 0); }
    /** Creates a logical-name instance.
     * @param ln Logical name. */
    public GXDLMSWiSunDiagnostic(String ln) { this(ln, 0); }
    /** Creates an instance.
     * @param ln Logical name.
     * @param sn Short-name base address. */
    public GXDLMSWiSunDiagnostic(String ln, int sn) { super(ObjectType.WI_SUN_DIAGNOSTIC, ln, sn); }
    /** Builds the reset action request.
     * @param client Encoding client.
     * @return Request frames.
     *
     * @throws InvalidKeyException If request security encoding fails.
     *
     * @throws NoSuchAlgorithmException If request security encoding fails.
     *
     * @throws NoSuchPaddingException If request security encoding fails.
     *
     * @throws InvalidAlgorithmParameterException If request security encoding fails.
     *
     * @throws IllegalBlockSizeException If request security encoding fails.
     *
     * @throws BadPaddingException If request security encoding fails.
     *
     * @throws SignatureException If request security encoding fails.
     */
    public byte[][] reset(GXDLMSClient client) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException, SignatureException {
        return client.method(this, 1, 0, DataType.INT8);
    }
    /** {@inheritDoc} */
    @Override public Object[] getValues() { return new Object[] { getLogicalName(), systemDescription, interfaceNumber, interfaceTable, neighbourTableInformation, transmissionInformation }; }
    /** {@inheritDoc} */
    @Override public int getAttributeCount() { return 6; }
    /** {@inheritDoc} */
    @Override public int getMethodCount() { return 1; }
    /** {@inheritDoc} */
    @Override public int[] getAttributeIndexToRead(boolean all) {
        List<Integer> result = new ArrayList<>();
        if (all || getLogicalName() == null || getLogicalName().isEmpty()) { result.add(1); }
        for (int index = 2; index <= 6; ++index) { if (all || canRead(index)) { result.add(index); } }
        return GXDLMSObjectHelpers.toIntArray(result);
    }
    /** {@inheritDoc} */
    @Override public String[] getNames() { return new String[] { WirelessObjects.text("LogicalName"), WirelessObjects.text("SystemDescription"), WirelessObjects.text("InterfaceNumber"), WirelessObjects.text("InterfaceTable"), WirelessObjects.text("NeighbourTableInformation"), WirelessObjects.text("TransmissionInformation") }; }
    /** {@inheritDoc} */
    @Override public String[] getMethodNames() { return new String[] { WirelessObjects.text("Reset") }; }
    /** {@inheritDoc} */
    @Override public DataType getDataType(int index) {
        switch (index) {
        case 1: return DataType.OCTET_STRING;
        case 2: return DataType.OCTET_STRING;
        case 3: return DataType.INT8;
        case 4: return DataType.ARRAY;
        case 5: return DataType.ARRAY;
        case 6: return DataType.ARRAY;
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
        case 2: return systemDescription;
        case 3: return interfaceNumber;
        case 4: return GXLpwanCodec.array(interfaceTable, item -> item.toStructure());
        case 5: return GXLpwanCodec.array(neighbourTableInformation, item -> item.toStructure());
        case 6: return GXLpwanCodec.array(transmissionInformation, item -> item.toStructure());
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public Object getValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 6) { e.setError(ErrorCode.READ_WRITE_DENIED); return null; }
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
        case 2: systemDescription = GXLpwanCodec.octets(value); break;
        case 3: interfaceNumber = GXLpwanCodec.int8(value); break;
        case 4: interfaceTable = GXLpwanCodec.list(value, item -> GXWiSunInterface.fromStructure(item)); break;
        case 5: neighbourTableInformation = GXLpwanCodec.list(value, item -> GXWiSunNeighbour.fromStructure(item)); break;
        case 6: transmissionInformation = GXLpwanCodec.list(value, item -> GXWiSunTransmission.fromStructure(item)); break;
        default: throw new IllegalArgumentException(WirelessObjects.text("InvalidAttributeIndex"));
        }
    }
    /** {@inheritDoc} */
    @Override public void setValue(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > 6) { e.setError(ErrorCode.READ_WRITE_DENIED); return; }
        try { assign(e.getIndex(), e.getValue()); } catch (RuntimeException ex) { e.setError(ErrorCode.UNMATCHED_TYPE); }
    }
    /** {@inheritDoc} */
    @Override public byte[] invoke(GXDLMSSettings settings, ValueEventArgs e) {
        if (e.getIndex() == 1 && GXLpwanCodec.isResetParameter(e.getParameters())) {
            systemDescription = new byte[0];
            interfaceNumber = 0;
            interfaceTable.clear();
        } else { e.setError(ErrorCode.READ_WRITE_DENIED); }
        return null;
    }
    /** {@inheritDoc} */
    @Override public void load(GXXmlReader reader) throws XMLStreamException {
        assign(2, reader.readElementContentAsObject("SystemDescription", null, null, 0));
        assign(3, reader.readElementContentAsObject("InterfaceNumber", null, null, 0));
        assign(4, reader.readElementContentAsObject("InterfaceTable", null, null, 0));
        assign(5, reader.readElementContentAsObject("NeighbourTableInformation", null, null, 0));
        assign(6, reader.readElementContentAsObject("TransmissionInformation", null, null, 0));
    }
    /** {@inheritDoc} */
    @Override public void save(GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementObject("SystemDescription", getNativeValue(2), getDataType(2), getDataType(2));
        writer.writeElementObject("InterfaceNumber", getNativeValue(3), getDataType(3), getDataType(3));
        writer.writeElementObject("InterfaceTable", getNativeValue(4), getDataType(4), getDataType(4));
        writer.writeElementObject("NeighbourTableInformation", getNativeValue(5), getDataType(5), getDataType(5));
        writer.writeElementObject("TransmissionInformation", getNativeValue(6), getDataType(6), getDataType(6));
    }
    /** {@inheritDoc} */
    @Override public void postLoad(GXXmlReader reader) { }
}
