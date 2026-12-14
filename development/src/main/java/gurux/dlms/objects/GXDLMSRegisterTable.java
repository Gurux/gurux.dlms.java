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

import static gurux.dlms.objects.GXDLMSDataObjectSupport.*;

import gurux.dlms.*;
import gurux.dlms.enums.*;
import gurux.dlms.internal.GXCommon;
import gurux.dlms.objects.enums.*;

import java.security.*;
import java.util.*;

import javax.crypto.*;
import javax.xml.stream.XMLStreamException;

/** Captures matching object attributes into a typed register table. */
public class GXDLMSRegisterTable extends GXDLMSObject implements IGXDLMSBase {
    /** Initializes standard protocol defaults. */
    public GXDLMSRegisterTable() {
        this(null, 0);
    }

    /**
     * Initializes an object with a logical name.
     *
     * @param ln Six-component logical name.
     */
    public GXDLMSRegisterTable(final String ln) {
        this(ln, 0);
    }

    /**
     * Initializes an object with logical and short names.
     *
     * @param ln Six-component logical name.
     * @param sn Short-name address.
     */
    public GXDLMSRegisterTable(final String ln, final int sn) {
        super(ObjectType.REGISTER_TABLE, ln, sn);
    }

    /** {@inheritDoc} */
    @Override
    public int getAttributeCount() {
        return 4;
    }

    /** {@inheritDoc} */
    @Override
    public int getMethodCount() {
        return 2;
    }

    /** {@inheritDoc} */
    @Override
    public int[] getAttributeIndexToRead(final boolean all) {
        List<Integer> values = new ArrayList<Integer>();
        if (all || getLogicalName() == null || getLogicalName().isEmpty()) {
            values.add(1);
        }
        if (all || (canRead(3) && !isRead(3))) {
            values.add(3);
        }
        if (all || (canRead(4) && !isRead(4))) {
            values.add(4);
        }
        if (all || canRead(2)) {
            values.add(2);
        }
        return GXDLMSObjectHelpers.toIntArray(values);
    }

    /** {@inheritDoc} */
    @Override
    public DataType getDataType(final int index) {
        switch (index) {
            case 1:
                return DataType.OCTET_STRING;
            case 2:
                return DataType.ARRAY;
            case 3:
                return DataType.STRUCTURE;
            case 4:
                return DataType.STRUCTURE;
            default:
                throw new IllegalArgumentException(message("invalidIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        return labels("logicalName", "tableCellValues", "tableCellDefinition", "scalerUnit");
    }

    /** {@inheritDoc} */
    @Override
    public String[] getMethodNames() {
        return labels("reset", "capture");
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {}

    /** Captured typed table cells. */
    private GXArray tableCellValues = new GXArray();

    /**
     * Gets captured typed table cells.
     *
     * @return Captured typed table cells.
     */
    public GXArray getTableCellValues() {
        return tableCellValues;
    }

    /**
     * Sets captured typed table cells.
     *
     * @param value Captured typed table cells.
     */
    public void setTableCellValues(final GXArray value) {
        tableCellValues = value;
    }

    /** Common source attribute and group E cell identifiers. */
    private GXDLMSRegisterTableDefinition tableCellDefinition = new GXDLMSRegisterTableDefinition();

    /**
     * Gets common source attribute and group e cell identifiers.
     *
     * @return Common source attribute and group E cell identifiers.
     */
    public GXDLMSRegisterTableDefinition getTableCellDefinition() {
        return tableCellDefinition;
    }

    /**
     * Sets common source attribute and group e cell identifiers.
     *
     * @param value Common source attribute and group E cell identifiers.
     */
    public void setTableCellDefinition(final GXDLMSRegisterTableDefinition value) {
        tableCellDefinition = value;
    }

    /** Engineering unit of captured values. */
    private Unit unit = Unit.NONE;

    /**
     * Gets engineering unit of captured values.
     *
     * @return Engineering unit of captured values.
     */
    public Unit getUnit() {
        return unit;
    }

    /**
     * Sets engineering unit of captured values.
     *
     * @param value Engineering unit of captured values.
     */
    public void setUnit(final Unit value) {
        unit = value;
    }

    /** Decimal scaling exponent. */
    private byte scaler;

    /**
     * Gets the measurement multiplier.
     *
     * @return Power-of-ten multiplier.
     */
    public double getScaler() {
        return Math.pow(10, scaler);
    }

    /**
     * Sets the measurement multiplier.
     *
     * @param value Positive power of ten representable by a signed-byte exponent.
     * @throws IllegalArgumentException The multiplier is invalid.
     */
    public void setScaler(final double value) {
        double exp = Math.log10(value);
        if (Double.isNaN(exp)
                || Double.isInfinite(exp)
                || exp < -128
                || exp > 127
                || Math.abs(exp - Math.rint(exp)) > 1e-10) {
            throw new IllegalArgumentException(message("invalidScaler"));
        }
        scaler = (byte) Math.round(exp);
    }

    /** Clears captured values while retaining their definition and scaling. */
    public void reset() {
        tableCellValues = new GXArray();
    }

    /**
     * Builds a remote reset request.
     *
     * @param client Client encoding the request.
     * @return Encoded action request frames.
     * @throws InvalidKeyException Invalid security key.
     * @throws NoSuchAlgorithmException Unavailable security algorithm.
     * @throws NoSuchPaddingException Unavailable cipher padding.
     * @throws InvalidAlgorithmParameterException Invalid cipher parameters.
     * @throws IllegalBlockSizeException Invalid cipher block size.
     * @throws BadPaddingException Invalid cipher padding data.
     * @throws SignatureException Signature generation failed.
     */
    public byte[][] reset(final GXDLMSClient client)
            throws InvalidKeyException,
                    NoSuchAlgorithmException,
                    NoSuchPaddingException,
                    InvalidAlgorithmParameterException,
                    IllegalBlockSizeException,
                    BadPaddingException,
                    SignatureException {
        return client.method(this, 1, (byte) 0, DataType.INT8);
    }

    /**
     * Builds a remote table capture request.
     *
     * @param client Client encoding the request.
     * @return Encoded action request frames.
     * @throws InvalidKeyException Invalid security key.
     * @throws NoSuchAlgorithmException Unavailable security algorithm.
     * @throws NoSuchPaddingException Unavailable cipher padding.
     * @throws InvalidAlgorithmParameterException Invalid cipher parameters.
     * @throws IllegalBlockSizeException Invalid cipher block size.
     * @throws BadPaddingException Invalid cipher padding data.
     * @throws SignatureException Signature generation failed.
     */
    public byte[][] capture(final GXDLMSClient client)
            throws InvalidKeyException,
                    NoSuchAlgorithmException,
                    NoSuchPaddingException,
                    InvalidAlgorithmParameterException,
                    IllegalBlockSizeException,
                    BadPaddingException,
                    SignatureException {
        return client.method(this, 2, (byte) 0, DataType.INT8);
    }

    /**
     * Captures local source attributes with legacy server read callbacks.
     *
     * @param server Server supplying source objects and read callbacks.
     * @throws Exception A source object, attribute or callback failed.
     */
    public void capture(final GXDLMSServer server) throws Exception {
        if (server == null) {
            throw new IllegalArgumentException(message("serverRequired"));
        }
        ErrorCode error = captureValues(server.getSettings(), server);
        if (error != ErrorCode.OK) {
            throw new GXDLMSException(error.getValue());
        }
    }

    /**
     * Captures local source attributes with server read callbacks.
     *
     * @param server Server supplying source objects and read callbacks.
     * @throws Exception A source object, attribute or callback failed.
     */
    public void capture(final GXDLMSServer2 server) throws Exception {
        if (server == null) {
            throw new IllegalArgumentException(message("serverRequired"));
        }
        ErrorCode error = captureValues(server.getSettings(), server);
        if (error != ErrorCode.OK) {
            throw new GXDLMSException(error.getValue());
        }
    }

    /**
     * Builds the table definition structure.
     *
     * @return Typed class, name, cell identifiers and attribute index.
     */
    private GXStructure definitionValues() {
        tableCellDefinition.validate();
        GXArray groups = new GXArray();
        for (byte group : tableCellDefinition.getGroupEValues()) {
            groups.add(new GXUInt8((short) (group & 255)));
        }
        return structure(
                new GXUInt16(tableCellDefinition.getClassId().getValue()),
                GXCommon.logicalNameToBytes(tableCellDefinition.getLogicalName()),
                groups,
                (byte) tableCellDefinition.getAttributeIndex());
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        return new Object[] {
            getLogicalName(), tableCellValues, tableCellDefinition, new Object[] {getScaler(), unit}
        };
    }

    /** {@inheritDoc} */
    @Override
    public Object getValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        switch (e.getIndex()) {
            case 1:
                return GXCommon.logicalNameToBytes(getLogicalName());
            case 2:
                e.setByteArray(true);
                return encode(
                        settings,
                        DataType.ARRAY,
                        tableCellValues == null ? new GXArray() : tableCellValues);
            case 3:
                e.setByteArray(true);
                return encode(settings, DataType.STRUCTURE, definitionValues());
            case 4:
                e.setByteArray(true);
                return encode(
                        settings,
                        DataType.STRUCTURE,
                        structure(scaler, new GXEnum(unit.getValue())));
            default:
                e.setError(ErrorCode.READ_WRITE_DENIED);
                return null;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void setValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        Object value = e.getValue();
        switch (e.getIndex()) {
            case 1:
                setLogicalName(GXCommon.toLogicalName(value));
                break;
            case 2:
                tableCellValues = array(value);
                break;
            case 3:
                List<?> fields = list(value);
                if (fields.size() != 4) {
                    throw new IllegalArgumentException(message("invalidDefinition"));
                }
                List<?> groups = list(fields.get(2));
                byte[] cells = new byte[groups.size()];
                for (int i = 0; i != cells.length; ++i) {
                    int group = number(groups.get(i));
                    if (group < 0 || group > 255) {
                        throw new IllegalArgumentException(message("invalidDefinition"));
                    }
                    cells[i] = (byte) group;
                }
                GXDLMSRegisterTableDefinition parsed = new GXDLMSRegisterTableDefinition();
                parsed.setClassId(ObjectType.forValue(number(fields.get(0))));
                parsed.setLogicalName(GXCommon.toLogicalName(fields.get(1)));
                parsed.setGroupEValues(cells);
                parsed.setAttributeIndex(number(fields.get(3)));
                parsed.validate();
                tableCellDefinition = parsed;
                reset();
                break;
            case 4:
                List<?> su = list(value);
                if (su.size() != 2 || number(su.get(0)) < -128 || number(su.get(0)) > 127) {
                    throw new IllegalArgumentException(message("invalidScaler"));
                }
                Unit parsedUnit = Unit.forValue(number(su.get(1)));
                scaler = ((Number) su.get(0)).byteValue();
                unit = parsedUnit;
                break;
            default:
                e.setError(ErrorCode.READ_WRITE_DENIED);
                break;
        }
    }

    /**
     * Captures every cell before replacing the previous snapshot.
     *
     * @param settings Protocol settings and source objects.
     * @param server Server callbacks, or null without callbacks.
     * @return Access error, or OK after a complete snapshot.
     * @throws Exception A read callback or source serialization failed.
     */
    private ErrorCode captureValues(final GXDLMSSettings settings, final Object server)
            throws Exception {
        if (settings == null) {
            return ErrorCode.UNAVAILABLE_OBJECT;
        }
        tableCellDefinition.validate();
        byte[] ln = GXCommon.logicalNameToBytes(tableCellDefinition.getLogicalName());
        GXArray values = new GXArray();
        for (byte group : tableCellDefinition.getGroupEValues()) {
            ln[4] = group;
            GXDLMSObject target =
                    settings.getObjects()
                            .findByLN(tableCellDefinition.getClassId(), GXCommon.toLogicalName(ln));
            if (!(target instanceof IGXDLMSBase) || target == this) {
                return ErrorCode.UNDEFINED_OBJECT;
            }
            int index = tableCellDefinition.getAttributeIndex();
            IGXDLMSBase api = (IGXDLMSBase) target;
            if (index > api.getAttributeCount()) {
                return ErrorCode.READ_WRITE_DENIED;
            }
            if (index == 0) {
                GXStructure attributes = new GXStructure();
                for (int pos = 1; pos <= api.getAttributeCount(); ++pos) {
                    if (!target.canRead(pos)) {
                        return ErrorCode.READ_WRITE_DENIED;
                    }
                    attributes.add(
                            GXDLMSRegisterTableCaptureSupport.readCell(
                                    settings, server, target, pos));
                }
                values.add(attributes);
            } else {
                if (!target.canRead(index)) {
                    return ErrorCode.READ_WRITE_DENIED;
                }
                values.add(
                        GXDLMSRegisterTableCaptureSupport.readCell(
                                settings, server, target, index));
            }
        }
        tableCellValues = values;
        return ErrorCode.OK;
    }

    /** {@inheritDoc} */
    @Override
    public byte[] invoke(final GXDLMSSettings settings, final ValueEventArgs e) {
        if (e.getIndex() == 1) {
            reset();
        } else if (e.getIndex() == 2) {
            try {
                e.setError(captureValues(settings, e.getServer()));
            } catch (GXDLMSException ex) {
                e.setError(ErrorCode.forValue(ex.getErrorCode()));
            } catch (Exception ex) {
                e.setError(ErrorCode.HARDWARE_FAULT);
            }
        } else {
            e.setError(ErrorCode.READ_WRITE_DENIED);
        }
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        unit = Unit.forValue(reader.readElementContentAsInt("Unit"));
        setScaler(reader.readElementContentAsDouble("Scaler", 1));
        tableCellValues = array(decode(reader.readElementContentAsString("TableCellValues")));
        if (reader.isStartElement("TableCellDefinition", true)) {
            GXDLMSRegisterTableDefinition def = new GXDLMSRegisterTableDefinition();
            def.setClassId(ObjectType.forValue(reader.readElementContentAsInt("ClassId")));
            def.setLogicalName(reader.readElementContentAsString("LogicalName"));
            List<?> groups = list(reader.readElementContentAsObject("GroupEValues", null, null, 0));
            byte[] cells = new byte[groups.size()];
            for (int i = 0; i != cells.length; ++i) {
                cells[i] = ((Number) groups.get(i)).byteValue();
            }
            def.setGroupEValues(cells);
            def.setAttributeIndex(reader.readElementContentAsInt("AttributeIndex", 2));
            reader.readEndElement("TableCellDefinition");
            def.validate();
            tableCellDefinition = def;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("Unit", unit.getValue());
        writer.writeElementString("Scaler", getScaler(), 1);
        saveTyped(
                writer,
                "TableCellValues",
                DataType.ARRAY,
                tableCellValues == null ? new GXArray() : tableCellValues);
        tableCellDefinition.validate();
        writer.writeStartElement("TableCellDefinition");
        writer.writeElementString("ClassId", tableCellDefinition.getClassId().getValue());
        writer.writeElementString("LogicalName", tableCellDefinition.getLogicalName());
        GXArray groups = new GXArray();
        for (byte group : tableCellDefinition.getGroupEValues()) {
            groups.add(new GXUInt8((short) (group & 255)));
        }
        writer.writeElementObject("GroupEValues", groups, DataType.ARRAY, DataType.ARRAY);
        writer.writeElementString(
                "AttributeIndex", Integer.toString(tableCellDefinition.getAttributeIndex()));
        writer.writeEndElement();
    }
}
