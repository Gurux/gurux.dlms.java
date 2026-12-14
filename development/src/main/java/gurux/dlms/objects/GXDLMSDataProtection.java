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
import gurux.dlms.internal.GXDataInfo;
import gurux.dlms.objects.enums.*;

import java.security.*;
import java.util.*;

import javax.crypto.*;
import javax.xml.stream.XMLStreamException;

/** Protection parameters for selected COSEM attributes exchanged as protected data. */
public class GXDLMSDataProtection extends GXDLMSObject implements IGXDLMSBase {
    /** Initializes standard protocol defaults. */
    public GXDLMSDataProtection() {
        this("0.0.43.2.0.255", 0);
    }

    /**
     * Initializes an object with a logical name.
     *
     * @param ln Six-component logical name.
     */
    public GXDLMSDataProtection(final String ln) {
        this(ln, 0);
    }

    /**
     * Initializes an object with logical and short names.
     *
     * @param ln Six-component logical name.
     * @param sn Short-name address.
     */
    public GXDLMSDataProtection(final String ln, final int sn) {
        super(ObjectType.DATA_PROTECTION, ln, sn);
    }

    /** {@inheritDoc} */
    @Override
    public int getAttributeCount() {
        return 6;
    }

    /** {@inheritDoc} */
    @Override
    public int getMethodCount() {
        return 3;
    }

    /** {@inheritDoc} */
    @Override
    public int[] getAttributeIndexToRead(final boolean all) {
        List<Integer> values = new ArrayList<Integer>();
        if (all || getLogicalName() == null || getLogicalName().isEmpty()) {
            values.add(1);
        }
        if (all || canRead(2)) {
            values.add(2);
        }
        if (all || !isRead(3)) {
            values.add(3);
        }
        if (all || canRead(4)) {
            values.add(4);
        }
        if (all || !isRead(5)) {
            values.add(5);
        }
        if (all || !isRead(6)) {
            values.add(6);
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
                return DataType.OCTET_STRING;
            case 3:
                return DataType.ARRAY;
            case 4:
                return DataType.ARRAY;
            case 5:
                return DataType.ARRAY;
            case 6:
                return DataType.ENUM;
            default:
                throw new IllegalArgumentException(message("invalidIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        return labels(
                "logicalName",
                "buffer",
                "objectList",
                "getParameters",
                "setParameters",
                "requiredProtection");
    }

    /** {@inheritDoc} */
    @Override
    public String[] getMethodNames() {
        return labels("getProtectedAttributes", "setProtectedAttributes", "invokeProtectedMethod");
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {}

    /** Protected application data buffer. */
    private byte[] buffer;

    /**
     * Gets protected application data buffer.
     *
     * @return Protected application data buffer.
     */
    public byte[] getBuffer() {
        return buffer;
    }

    /**
     * Sets protected application data buffer.
     *
     * @param value Protected application data buffer.
     */
    public void setBuffer(final byte[] value) {
        buffer = value;
    }

    /** Protected object capture descriptors. */
    private List<Map.Entry<GXDLMSObject, GXDLMSCaptureObject>> objects =
            new ArrayList<Map.Entry<GXDLMSObject, GXDLMSCaptureObject>>();

    /**
     * Gets protected object capture descriptors.
     *
     * @return Protected object capture descriptors.
     */
    public List<Map.Entry<GXDLMSObject, GXDLMSCaptureObject>> getObjects() {
        return objects;
    }

    /**
     * Sets protected object capture descriptors.
     *
     * @param value Protected object capture descriptors.
     */
    public void setObjects(final List<Map.Entry<GXDLMSObject, GXDLMSCaptureObject>> value) {
        objects = value;
    }

    /** Protection parameters used for reads. */
    private List<GXDLMSDataProtectionParameter> getParameters =
            new ArrayList<GXDLMSDataProtectionParameter>();

    /**
     * Gets protection parameters used for reads.
     *
     * @return Protection parameters used for reads.
     */
    public List<GXDLMSDataProtectionParameter> getGetParameters() {
        return getParameters;
    }

    /**
     * Sets protection parameters used for reads.
     *
     * @param value Protection parameters used for reads.
     */
    public void setGetParameters(final List<GXDLMSDataProtectionParameter> value) {
        getParameters = value;
    }

    /** Protection parameters used for writes. */
    private List<GXDLMSDataProtectionParameter> setParameters =
            new ArrayList<GXDLMSDataProtectionParameter>();

    /**
     * Gets protection parameters used for writes.
     *
     * @return Protection parameters used for writes.
     */
    public List<GXDLMSDataProtectionParameter> getSetParameters() {
        return setParameters;
    }

    /**
     * Sets protection parameters used for writes.
     *
     * @param value Protection parameters used for writes.
     */
    public void setSetParameters(final List<GXDLMSDataProtectionParameter> value) {
        setParameters = value;
    }

    /** Protection required for requests and responses. */
    private Set<RequiredProtection> requiredProtection = EnumSet.noneOf(RequiredProtection.class);

    /**
     * Gets protection required for requests and responses.
     *
     * @return Protection required for requests and responses.
     */
    public Set<RequiredProtection> getRequiredProtection() {
        return requiredProtection;
    }

    /**
     * Sets protection required for requests and responses.
     *
     * @param value Protection required for requests and responses.
     */
    public void setRequiredProtection(final Set<RequiredProtection> value) {
        requiredProtection = value;
    }

    /**
     * Requests protected attributes; the reference implementation has no security operation.
     *
     * @param client Client encoding the request.
     * @param objects Objects whose attributes are protected.
     * @param parameters Protection parameters.
     * @return Encoded action request frames.
     * @throws UnsupportedOperationException Protected operations are not implemented.
     */
    public byte[][] getProtectedAttributes(
            final GXDLMSClient client,
            final List<GXDLMSObject> objects,
            final List<GXDLMSDataProtectionParameter> parameters) {
        throw new UnsupportedOperationException(message("unsupportedProtectedOperation"));
    }

    /**
     * Parses a protected response; the reference implementation has no security operation.
     *
     * @param data Received protected data.
     * @param objects Objects whose attributes are protected.
     * @param parameters Protection parameters.
     * @throws UnsupportedOperationException Protected operations are not implemented.
     */
    public void parseGetProtectedAttributes(
            final byte[] data,
            final List<GXDLMSObject> objects,
            final List<GXDLMSDataProtectionParameter> parameters) {
        throw new UnsupportedOperationException(message("unsupportedProtectedOperation"));
    }

    /**
     * Writes protected attributes; the reference implementation has no security operation.
     *
     * @param client Client encoding the request.
     * @param objects Objects whose attributes are protected.
     * @param parameters Protection parameters.
     * @param attributes Encoded attribute values.
     * @return Encoded action request frames.
     * @throws UnsupportedOperationException Protected operations are not implemented.
     */
    public byte[][] setProtectedAttributes(
            final GXDLMSClient client,
            final List<GXDLMSObject> objects,
            final List<GXDLMSDataProtectionParameter> parameters,
            final byte[] attributes) {
        throw new UnsupportedOperationException(message("unsupportedProtectedOperation"));
    }

    /**
     * Invokes a protected method; the reference implementation has no security operation.
     *
     * @param client Client encoding the request.
     * @param objects Objects whose methods are protected.
     * @param parameters Protection parameters.
     * @param attributes Encoded method arguments.
     * @return Encoded action request frames.
     * @throws UnsupportedOperationException Protected operations are not implemented.
     */
    public byte[][] invokeProtectedMethod(
            final GXDLMSClient client,
            final List<GXDLMSObject> objects,
            final List<GXDLMSDataProtectionParameter> parameters,
            final byte[] attributes) {
        throw new UnsupportedOperationException(message("unsupportedProtectedOperation"));
    }

    /**
     * Builds a typed array of security parameter structures.
     *
     * @param parameters Security parameter records.
     * @return Protection type and five-field options structures.
     */
    private static GXArray parameterValues(final List<GXDLMSDataProtectionParameter> parameters) {
        GXArray ret = new GXArray();
        if (parameters != null) {
            for (GXDLMSDataProtectionParameter p : parameters) {
                GXDLMSDataProtectionKey k = p.getKeyInfo();
                Object options;
                switch (k.getDataProtectionKeyType()) {
                    case IDENTIFIED:
                        options = new GXEnum(k.getIdentifiedKey().getKeyType().getValue());
                        break;
                    case WRAPPED:
                        options =
                                structure(
                                        new GXEnum(k.getWrappedKey().getKeyType().getValue()),
                                        octets(k.getWrappedKey().getKey()));
                        break;
                    case AGREED:
                        options =
                                structure(
                                        octets(k.getAgreedKey().getParameters()),
                                        octets(k.getAgreedKey().getData()));
                        break;
                    default:
                        throw new IllegalArgumentException(message("invalidProtectionKey"));
                }
                ret.add(
                        structure(
                                new GXEnum(p.getProtectionType().getValue()),
                                structure(
                                        octets(p.getTransactionId()),
                                        octets(p.getOriginatorSystemTitle()),
                                        octets(p.getRecipientSystemTitle()),
                                        octets(p.getOtherInformation()),
                                        structure(
                                                new GXEnum(k.getDataProtectionKeyType().getValue()),
                                                options))));
            }
        }
        return ret;
    }

    /**
     * Normalizes optional octet strings to an empty octet-string alternative.
     *
     * @param value Octet string or null.
     * @return Supplied octets or an empty array.
     */
    private static byte[] octets(final byte[] value) {
        return value == null ? new byte[0] : value;
    }

    /**
     * Parses security parameters, accepting the legacy identified-key wrapper.
     *
     * @param value Decoded protection parameter array.
     * @return Typed security parameters.
     */
    private static List<GXDLMSDataProtectionParameter> decodeParameters(final Object value) {
        List<GXDLMSDataProtectionParameter> ret = new ArrayList<GXDLMSDataProtectionParameter>();
        for (Object item : list(value)) {
            List<?> fields = list(item);
            List<?> options = list(fields.get(1));
            List<?> key = list(options.get(4));
            GXDLMSDataProtectionParameter p = new GXDLMSDataProtectionParameter();
            p.setProtectionType(ProtectionType.forValue(number(fields.get(0))));
            p.setTransactionId((byte[]) options.get(0));
            p.setOriginatorSystemTitle((byte[]) options.get(1));
            p.setRecipientSystemTitle((byte[]) options.get(2));
            p.setOtherInformation((byte[]) options.get(3));
            GXDLMSDataProtectionKey k = p.getKeyInfo();
            k.setDataProtectionKeyType(DataProtectionKeyType.forValue(number(key.get(0))));
            switch (k.getDataProtectionKeyType()) {
                case IDENTIFIED:
                    Object identified = key.get(1);
                    if (identified instanceof List<?> || identified instanceof Object[]) {
                        List<?> legacy = list(identified);
                        if (legacy.size() != 1) {
                            throw new IllegalArgumentException(message("invalidProtectionKey"));
                        }
                        identified = legacy.get(0);
                    }
                    k.getIdentifiedKey()
                            .setKeyType(
                                    DataProtectionIdentifiedKeyType.forValue(number(identified)));
                    break;
                case WRAPPED:
                    List<?> wrapped = list(key.get(1));
                    k.getWrappedKey()
                            .setKeyType(
                                    DataProtectionWrappedKeyType.forValue(number(wrapped.get(0))));
                    k.getWrappedKey().setKey((byte[]) wrapped.get(1));
                    break;
                case AGREED:
                    List<?> agreed = list(key.get(1));
                    k.getAgreedKey().setParameters((byte[]) agreed.get(0));
                    k.getAgreedKey().setData((byte[]) agreed.get(1));
                    break;
                default:
                    throw new IllegalArgumentException(message("invalidProtectionKey"));
            }
            ret.add(p);
        }
        return ret;
    }

    /**
     * Builds protected capture descriptors and their restriction CHOICE.
     *
     * @param settings Protocol settings used to encode restriction values.
     * @return Typed object descriptor array.
     */
    private GXArray objectValues(final GXDLMSSettings settings) {
        GXArray ret = new GXArray();
        if (objects != null) {
            for (Map.Entry<GXDLMSObject, GXDLMSCaptureObject> item : objects) {
                GXDLMSCaptureObject c = item.getValue();
                GXDLMSRestriction r = c.getRestriction();
                Object choice = null;
                switch (r.getType()) {
                    case DATE:
                        choice =
                                structure(
                                        dateOctets(settings, r.getFrom()),
                                        dateOctets(settings, r.getTo()));
                        break;
                    case ENTRY:
                        choice =
                                structure(
                                        new GXUInt32(((Number) r.getFrom()).longValue()),
                                        new GXUInt32(((Number) r.getTo()).longValue()));
                        break;
                    case NONE:
                        break;
                    default:
                        throw new IllegalArgumentException(message("invalidRestriction"));
                }
                ret.add(
                        structure(
                                new GXUInt16(item.getKey().getObjectType().getValue()),
                                GXCommon.logicalNameToBytes(item.getKey().getLogicalName()),
                                (byte) c.getAttributeIndex(),
                                new GXUInt16(c.getDataIndex()),
                                structure(new GXEnum(r.getType().getValue()), choice)));
            }
        }
        return ret;
    }

    /**
     * Converts a date restriction into its octet-string alternative.
     *
     * @param settings Protocol settings.
     * @param value Date or preencoded octets.
     * @return Date-time octets.
     */
    private static Object dateOctets(final GXDLMSSettings settings, final Object value) {
        if (value == null || value instanceof byte[]) {
            return value;
        }
        byte[] encoded = encode(settings, DataType.OCTET_STRING, value);
        GXByteBuffer data = new GXByteBuffer(encoded);
        GXDataInfo info = new GXDataInfo();
        return GXCommon.getData(settings, data, info);
    }

    /**
     * Resolves protected object descriptors.
     *
     * @param settings Protocol settings used to find existing objects.
     * @param value Decoded object descriptor array.
     */
    private void decodeObjects(final GXDLMSSettings settings, final Object value) {
        List<Map.Entry<GXDLMSObject, GXDLMSCaptureObject>> parsed =
                new ArrayList<Map.Entry<GXDLMSObject, GXDLMSCaptureObject>>();
        for (Object item : list(value)) {
            List<?> f = list(item);
            ObjectType type = ObjectType.forValue(number(f.get(0)));
            String ln = GXCommon.toLogicalName(f.get(1));
            GXDLMSObject obj = settings == null ? null : settings.getObjects().findByLN(type, ln);
            if (obj == null) {
                obj = GXDLMSClient.createObject(type);
                obj.setLogicalName(ln);
            }
            GXDLMSCaptureObject c = new GXDLMSCaptureObject(number(f.get(2)), number(f.get(3)));
            List<?> restriction = list(f.get(4));
            c.getRestriction().setType(RestrictionType.forValue(number(restriction.get(0))));
            if (c.getRestriction().getType() != RestrictionType.NONE
                    && restriction.get(1) != null) {
                List<?> range = list(restriction.get(1));
                Object from = range.get(0);
                Object to = range.get(1);
                if (c.getRestriction().getType() == RestrictionType.DATE) {
                    if (from instanceof byte[]) {
                        from =
                                GXDLMSClient.changeType(
                                        (byte[]) from,
                                        DataType.DATETIME,
                                        settings != null && settings.getUseUtc2NormalTime());
                    }
                    if (to instanceof byte[]) {
                        to =
                                GXDLMSClient.changeType(
                                        (byte[]) to,
                                        DataType.DATETIME,
                                        settings != null && settings.getUseUtc2NormalTime());
                    }
                }
                c.getRestriction().setFrom(from);
                c.getRestriction().setTo(to);
            }
            parsed.add(new GXSimpleEntry<GXDLMSObject, GXDLMSCaptureObject>(obj, c));
        }
        objects = parsed;
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        return new Object[] {
            getLogicalName(), buffer, objects, getParameters, setParameters, requiredProtection
        };
    }

    /** {@inheritDoc} */
    @Override
    public Object getValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        switch (e.getIndex()) {
            case 1:
                return GXCommon.logicalNameToBytes(getLogicalName());
            case 2:
                return buffer;
            case 3:
                return encode(settings, DataType.ARRAY, objectValues(settings));
            case 4:
                return encode(settings, DataType.ARRAY, parameterValues(getParameters));
            case 5:
                return encode(settings, DataType.ARRAY, parameterValues(setParameters));
            case 6:
                return RequiredProtection.toInteger(requiredProtection);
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
                buffer = (byte[]) e.getValue();
                break;
            case 3:
                decodeObjects(settings, e.getValue());
                break;
            case 4:
                getParameters = decodeParameters(e.getValue());
                break;
            case 5:
                setParameters = decodeParameters(e.getValue());
                break;
            case 6:
                requiredProtection = RequiredProtection.forValue(number(e.getValue()));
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

    /**
     * Loads persisted security parameter records.
     *
     * @param reader XML reader.
     * @param name Enclosing element name.
     * @return Security parameter records.
     * @throws XMLStreamException XML input failed.
     */
    private static List<GXDLMSDataProtectionParameter> loadParameters(
            final GXXmlReader reader, final String name) throws XMLStreamException {
        List<GXDLMSDataProtectionParameter> ret = new ArrayList<GXDLMSDataProtectionParameter>();
        if (reader.isStartElement(name, true)) {
            while (reader.isStartElement("Item", true)) {
                GXDLMSDataProtectionParameter p = new GXDLMSDataProtectionParameter();
                p.setProtectionType(
                        ProtectionType.forValue(reader.readElementContentAsInt("ProtectionType")));
                p.setTransactionId(
                        GXCommon.hexToBytes(reader.readElementContentAsString("TransactionId")));
                p.setOriginatorSystemTitle(
                        GXCommon.hexToBytes(
                                reader.readElementContentAsString("OriginatorSystemTitle")));
                p.setRecipientSystemTitle(
                        GXCommon.hexToBytes(
                                reader.readElementContentAsString("RecipientSystemTitle")));
                p.setOtherInformation(
                        GXCommon.hexToBytes(reader.readElementContentAsString("OtherInformation")));
                GXDLMSDataProtectionKey k = p.getKeyInfo();
                k.setDataProtectionKeyType(
                        DataProtectionKeyType.forValue(
                                reader.readElementContentAsInt("DataProtectionKeyType")));
                k.getIdentifiedKey()
                        .setKeyType(
                                DataProtectionIdentifiedKeyType.forValue(
                                        reader.readElementContentAsInt("IdentifiedKey")));
                k.getWrappedKey()
                        .setKeyType(
                                DataProtectionWrappedKeyType.forValue(
                                        reader.readElementContentAsInt("WrappedKeyType")));
                k.getWrappedKey()
                        .setKey(
                                GXCommon.hexToBytes(
                                        reader.readElementContentAsString("WrappedKey")));
                k.getAgreedKey()
                        .setParameters(
                                GXCommon.hexToBytes(
                                        reader.readElementContentAsString("WrappedKeyParameters")));
                k.getAgreedKey()
                        .setData(
                                GXCommon.hexToBytes(
                                        reader.readElementContentAsString("AgreedKeyData")));
                ret.add(p);
                reader.readEndElement("Item");
            }
            reader.readEndElement(name);
        }
        return ret;
    }

    /**
     * Saves persisted security parameter records.
     *
     * @param writer XML writer.
     * @param name Enclosing element name.
     * @param parameters Security parameter records.
     * @throws XMLStreamException XML output failed.
     */
    private static void saveParameters(
            final GXXmlWriter writer,
            final String name,
            final List<GXDLMSDataProtectionParameter> parameters)
            throws XMLStreamException {
        if (parameters != null) {
            writer.writeStartElement(name);
            for (GXDLMSDataProtectionParameter p : parameters) {
                writer.writeStartElement("Item");
                writer.writeElementString("ProtectionType", p.getProtectionType().getValue());
                writer.writeElementString(
                        "TransactionId", GXCommon.toHex(octets(p.getTransactionId()), false));
                writer.writeElementString(
                        "OriginatorSystemTitle",
                        GXCommon.toHex(octets(p.getOriginatorSystemTitle()), false));
                writer.writeElementString(
                        "RecipientSystemTitle",
                        GXCommon.toHex(octets(p.getRecipientSystemTitle()), false));
                writer.writeElementString(
                        "OtherInformation", GXCommon.toHex(octets(p.getOtherInformation()), false));
                GXDLMSDataProtectionKey k = p.getKeyInfo();
                writer.writeElementString(
                        "DataProtectionKeyType", k.getDataProtectionKeyType().getValue());
                writer.writeElementString(
                        "IdentifiedKey", k.getIdentifiedKey().getKeyType().getValue());
                writer.writeElementString(
                        "WrappedKeyType", k.getWrappedKey().getKeyType().getValue());
                writer.writeElementString(
                        "WrappedKey", GXCommon.toHex(octets(k.getWrappedKey().getKey()), false));
                writer.writeElementString(
                        "WrappedKeyParameters",
                        GXCommon.toHex(octets(k.getAgreedKey().getParameters()), false));
                writer.writeElementString(
                        "AgreedKeyData", GXCommon.toHex(octets(k.getAgreedKey().getData()), false));
                writer.writeEndElement();
            }
            writer.writeEndElement();
        }
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        buffer = GXCommon.hexToBytes(reader.readElementContentAsString("Buffer"));
        objects.clear();
        if (reader.isStartElement("Objects", true)) {
            while (reader.isStartElement("Item", true)) {
                ObjectType type = ObjectType.forValue(reader.readElementContentAsInt("ObjectType"));
                String ln = reader.readElementContentAsString("LN");
                int ai = reader.readElementContentAsInt("AI");
                int di = reader.readElementContentAsInt("DI");
                reader.readEndElement("Item");
                GXDLMSObject obj = reader.getObjects().findByLN(type, ln);
                if (obj == null) {
                    obj = GXDLMSClient.createObject(type);
                    obj.setLogicalName(ln);
                }
                objects.add(
                        new GXSimpleEntry<GXDLMSObject, GXDLMSCaptureObject>(
                                obj, new GXDLMSCaptureObject(ai, di)));
            }
            reader.readEndElement("Objects");
        }
        getParameters = loadParameters(reader, "GetParameters");
        setParameters = loadParameters(reader, "SetParameters");
        requiredProtection =
                RequiredProtection.forValue(
                        reader.readElementContentAsInt("RequiredProtection", 0));
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("Buffer", GXCommon.toHex(buffer, false));
        if (objects != null) {
            writer.writeStartElement("Objects");
            for (Map.Entry<GXDLMSObject, GXDLMSCaptureObject> item : objects) {
                writer.writeStartElement("Item");
                writer.writeElementString("ObjectType", item.getKey().getObjectType().getValue());
                writer.writeElementString("LN", item.getKey().getLogicalName());
                writer.writeElementString("AI", item.getValue().getAttributeIndex());
                writer.writeElementString("DI", item.getValue().getDataIndex());
                writer.writeEndElement();
            }
            writer.writeEndElement();
        }
        saveParameters(writer, "GetParameters", getParameters);
        saveParameters(writer, "SetParameters", setParameters);
        writer.writeElementString(
                "RequiredProtection", RequiredProtection.toInteger(requiredProtection));
    }
}
