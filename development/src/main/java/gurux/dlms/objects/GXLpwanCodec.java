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

import java.util.List;
import java.util.ArrayList;
import java.util.function.Function;
import javax.xml.stream.XMLStreamException;
import gurux.dlms.*;
import gurux.dlms.enums.DataType;
import gurux.dlms.internal.GXCommon;
import gurux.dlms.internal.GXDataInfo;

/** Typed AXDR conversions for wireless COSEM objects. */
final class GXLpwanCodec {
    /** Prevents construction. */
    private GXLpwanCodec() { }
    /** Creates a localized malformed-value exception.
     * @return Exception. */
    private static IllegalArgumentException invalid() { return new IllegalArgumentException(WirelessObjects.text("InvalidStructure")); }
    /** Validates an integral number.
     * @param value Numeric value.
     * @param min Minimum.
     * @param max Maximum.
     * @return Integral value.
     * @throws IllegalArgumentException For invalid numbers. */
    private static long number(Object value, long min, long max) {
        if (!(value instanceof Number)) { throw invalid(); }
        Number n = (Number) value;
        long result = n.longValue();
        if (result < min || result > max || n.doubleValue() != (double) result) { throw invalid(); }
        return result;
    }
    /** Reads uint8.
     * @param value Value.
     * @return Unsigned number.
     * @throws IllegalArgumentException For invalid values. */
    static short uint8(Object value) { return (short) number(value, 0, 255); }
    /** Reads int8.
     * @param value Value.
     * @return Signed number.
     * @throws IllegalArgumentException For invalid values. */
    static byte int8(Object value) { return (byte) number(value, -128, 127); }
    /** Reads uint16.
     * @param value Value.
     * @return Unsigned number.
     * @throws IllegalArgumentException For invalid values. */
    static int uint16(Object value) { return (int) number(value, 0, 65535); }
    /** Reads int16.
     * @param value Value.
     * @return Signed number.
     * @throws IllegalArgumentException For invalid values. */
    static short int16(Object value) { return (short) number(value, -32768, 32767); }
    /** Reads uint32.
     * @param value Value.
     * @return Unsigned number.
     * @throws IllegalArgumentException For invalid values. */
    static long uint32(Object value) { return number(value, 0, 0xFFFFFFFFL); }
    /** Reads a Boolean value.
     * @param value Value.
     * @return Boolean.
     * @throws IllegalArgumentException For invalid values. */
    static boolean bool(Object value) { if (value instanceof Boolean) { return (Boolean) value; } return number(value, Long.MIN_VALUE, Long.MAX_VALUE) != 0; }
    /** Recognizes integer reset parameters.
     * @param value Action parameter.
     * @return True for an integral zero. */
    static boolean isResetParameter(Object value) {
        return (value instanceof Byte || value instanceof Short || value instanceof Integer || value instanceof GXUInt8 || value instanceof GXUInt16) && ((Number) value).longValue() == 0;
    }
    /** Restores octet strings including empty XML elements.
     * @param value Octet string or null for an empty XML element.
     * @return Octets.
     * @throws ClassCastException For other value types. */
    static byte[] octets(Object value) { return value == null ? new byte[0] : (byte[]) value; }
    /** Checks modem version alternatives and restores empty XML octet strings.
     * @param value Version, or null for an empty XML octet string.
     * @return Original version, or an empty octet string for null.
     * @throws IllegalArgumentException For unsupported alternatives. */
    static Object versionValue(Object value) { if (value == null) { return new byte[0]; } if (!(value instanceof byte[]) && !(value instanceof String)) { throw invalid(); } return value; }
    /** Checks structure size.
     * @param value Structure.
     * @param count Required fields.
     * @return Indexed fields.
     * @throws IllegalArgumentException For malformed values. */
    static List<?> fields(Object value, int count) { if (!(value instanceof List<?>) || ((List<?>) value).size() != count) { throw invalid(); } return (List<?>) value; }
    /** Encodes model items as an array.
     * @param <T> Model type.
     * @param items Models.
     * @param convert Converter.
     * @return Typed array. */
    static <T> GXArray array(Iterable<T> items, Function<T, Object> convert) {
        GXArray result = new GXArray();
        if (items != null) { for (T item : items) { result.add(convert.apply(item)); } }
        return result;
    }
    /** Decodes model array items.
     * @param <T> Model type.
     * @param value Decoded array.
     * @param convert Converter.
     * @return Models.
     * @throws IllegalArgumentException For malformed arrays. */
    static <T> List<T> list(Object value, Function<Object, T> convert) {
        if (!(value instanceof Iterable<?>)) { throw invalid(); }
        List<T> result = new ArrayList<>();
        for (Object item : (Iterable<?>) value) { result.add(convert.apply(item)); }
        return result;
    }
    /** Preserves bit-string length.
     * @param value Bits.
     * @return Bit string. */
    static GXBitString bitString(Object value) { return value instanceof GXBitString ? (GXBitString) value : new GXBitString((String) value); }
    /** Converts date-time octets.
     * @param value Date-time.
     * @return COSEM date-time. */
    static GXDateTime dateTime(Object value) { return value instanceof byte[] ? (GXDateTime) GXDLMSClient.changeType((byte[]) value, DataType.DATETIME, false) : (GXDateTime) value; }
    /** Encodes a complete AXDR value.
     * @param settings Optional settings.
     * @param type Wire type.
     * @param value Value.
     * @return Encoded bytes. */
    static byte[] encode(GXDLMSSettings settings, DataType type, Object value) {
        GXByteBuffer data = new GXByteBuffer();
        writeValue(settings, data, type, value);
        return data.array();
    }
    /** Writes nested typed values.
     * @param settings Optional settings.
     * @param data Destination.
     * @param type Wire type.
     * @param value Native value.
     * @throws IllegalArgumentException For malformed compact arrays. */
    private static void writeValue(GXDLMSSettings settings, GXByteBuffer data, DataType type, Object value) {
        if (value instanceof GXSchcTargetValue) { GXSchcTargetValue choice = (GXSchcTargetValue) value; type = choice.getType(); value = choice.getValue(); }
        if (type == DataType.COMPACT_ARRAY) {
            if (!(value instanceof byte[])) { throw invalid(); }
            byte[] encoded = (byte[]) value;
            if (encoded.length < 3 || encoded[0] != type.getValue()) { throw invalid(); }
            GXByteBuffer check = new GXByteBuffer(encoded);
            readValue(check);
            if (check.position() != check.size()) { throw invalid(); }
            data.set(encoded);
            return;
        }
        if (type == DataType.ARRAY || type == DataType.STRUCTURE) {
            if (!(value instanceof List<?>)) { throw invalid(); }
            List<?> fields = (List<?>) value;
            data.setUInt8(type.getValue());
            GXCommon.setObjectCount(fields.size(), data);
            for (Object item : fields) { writeValue(settings, data, item instanceof GXSchcTargetValue ? ((GXSchcTargetValue) item).getType() : GXDLMSConverter.getDLMSDataType(item), item); }
        } else {
            if (type == DataType.BITSTRING && value instanceof GXBitString) { value = value.toString(); }
            GXCommon.setData(settings, data, type, value);
        }
    }
    /** Saves arbitrary target CHOICE tags as canonical AXDR.
     * @param writer Destination.
     * @param name Element name.
     * @param value Array.
     * @throws XMLStreamException For XML errors. */
    static void writeChoiceXml(GXXmlWriter writer, String name, Object value) throws XMLStreamException { writer.writeElementString(name, GXCommon.toHex(encode(null, DataType.ARRAY, value), false)); }
    /** Reads canonical AXDR CHOICE tags.
     * @param reader Source.
     * @param name Element name.
     * @return Native value.
     * @throws XMLStreamException For XML errors.
     * @throws IllegalArgumentException For malformed AXDR. */
    static Object readChoiceXml(GXXmlReader reader, String name) throws XMLStreamException {
        if (reader.isStartElement(name, false) && reader.hasValueType()) {
            return reader.readElementContentAsObject(name, null, null, 0);
        }
        GXByteBuffer data = new GXByteBuffer(GXCommon.hexToBytes(reader.readElementContentAsString(name)));
        Object result = readValue(data);
        if (data.position() != data.size()) { throw invalid(); }
        return result;
    }
    /** Reads AXDR retaining explicit type alternatives.
     * @param data Encoded value.
     * @return Native value.
     * @throws IllegalArgumentException For incomplete values. */
    private static Object readValue(GXByteBuffer data) {
        int start = data.position();
        DataType type = DataType.forValue(data.getUInt8());
        if (type == DataType.ARRAY || type == DataType.STRUCTURE) {
            int count = GXCommon.getObjectCount(data);
            List<Object> result = type == DataType.ARRAY ? new GXArray() : new GXStructure();
            for (int pos = 0; pos < count; ++pos) { result.add(readValue(data)); }
            return result;
        }
        data.position(start);
        GXDataInfo info = new GXDataInfo();
        Object value = GXCommon.getData(null, data, info);
        if (!info.isComplete()) { throw invalid(); }
        if (type == DataType.STRING_UTF8 || type == DataType.BCD || type == DataType.COMPACT_ARRAY) {
            GXSchcTargetValue result = new GXSchcTargetValue();
            result.setType(type);
            result.setValue(type == DataType.COMPACT_ARRAY ? data.subArray(start, data.position() - start) : value);
            return result;
        }
        return value;
    }
}
