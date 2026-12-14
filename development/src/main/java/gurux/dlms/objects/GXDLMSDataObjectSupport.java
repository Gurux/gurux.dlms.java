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

import gurux.dlms.*;
import gurux.dlms.enums.*;
import gurux.dlms.internal.GXCommon;
import gurux.dlms.internal.GXDataInfo;
import gurux.dlms.objects.enums.*;

import java.security.*;
import java.util.*;

import javax.crypto.*;
import javax.xml.stream.XMLStreamException;

/** Internal typed-value and localized-label support for data interface classes. */
final class GXDLMSDataObjectSupport {
    /** Prevents construction. */
    private GXDLMSDataObjectSupport() {}

    /**
     * Looks up a label in the current locale.
     *
     * @param key Resource key.
     * @return Localized label, falling back to the English bundle.
     */
    static String message(final String key) {
        return ResourceBundle.getBundle("gurux.dlms.objects.DataObjects", Locale.getDefault())
                .getString(key);
    }

    /**
     * Looks up ordered attribute or method labels.
     *
     * @param keys Resource keys.
     * @return Localized labels.
     */
    static String[] labels(final String... keys) {
        String[] ret = new String[keys.length];
        for (int i = 0; i != keys.length; ++i) {
            ret[i] = message(keys[i]);
        }
        return ret;
    }

    /**
     * Requires a decoded array or structure.
     *
     * @param value Decoded value.
     * @return Decoded fields.
     * @throws IllegalArgumentException The value is not a collection.
     */
    static List<?> list(final Object value) {
        if (value == null) {
            return Collections.emptyList();
        }
        if (value instanceof List<?>) {
            return (List<?>) value;
        }
        if (value instanceof Object[]) {
            return Arrays.asList((Object[]) value);
        }
        throw new IllegalArgumentException(message("invalidCollection"));
    }

    /**
     * Converts a decoded numeric field.
     *
     * @param value Numeric field.
     * @return Integer representation.
     */
    static int number(final Object value) {
        return ((Number) value).intValue();
    }

    /**
     * Builds a typed structure preserving the supplied scalar wrappers.
     *
     * @param values Structure fields.
     * @return Typed structure.
     */
    static GXStructure structure(final Object... values) {
        GXStructure ret = new GXStructure();
        Collections.addAll(ret, values);
        return ret;
    }

    /**
     * Builds a typed array.
     *
     * @param values Array elements.
     * @return Typed array.
     */
    static GXArray array(final Object values) {
        GXArray ret = new GXArray();
        ret.addAll(list(values));
        return ret;
    }

    /**
     * Encodes a typed COSEM value.
     *
     * @param settings Protocol settings.
     * @param type Outer data type.
     * @param value Value to encode.
     * @return Complete AXDR representation.
     */
    static byte[] encode(final GXDLMSSettings settings, final DataType type, final Object value) {
        GXByteBuffer data = new GXByteBuffer();
        if (type == DataType.ARRAY || type == DataType.STRUCTURE) {
            data.setUInt8(type.getValue());
            List<?> fields = list(value);
            GXCommon.setObjectCount(fields.size(), data);
            for (Object field : fields) {
                data.set(encode(settings, GXDLMSConverter.getDLMSDataType(field), field));
            }
        } else if (type == DataType.UINT64 && value instanceof GXUInt64) {
            data.setUInt8(type.getValue());
            data.setUInt64(((GXUInt64) value).bigIntegerValue().longValue());
        } else {
            GXCommon.setData(settings, data, type, value);
        }
        return data.array();
    }

    /**
     * Decodes a complete saved AXDR value.
     *
     * @param value Hexadecimal AXDR data.
     * @return Decoded typed value.
     * @throws IllegalArgumentException Saved data is incomplete or has trailing octets.
     */
    static Object decode(final String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        GXByteBuffer data = new GXByteBuffer(GXCommon.hexToBytes(value));
        GXDataInfo info = new GXDataInfo();
        Object ret = GXCommon.getData(null, data, info);
        if (!info.isComplete() || data.available() != 0) {
            throw new IllegalArgumentException(message("invalidSavedValue"));
        }
        return ret;
    }

    /**
     * Stores a typed value without losing unsigned and enum alternatives.
     *
     * @param writer XML writer.
     * @param name Element name.
     * @param type DLMS type.
     * @param value Value to save.
     * @throws XMLStreamException XML output failed.
     */
    static void saveTyped(
            final GXXmlWriter writer, final String name, final DataType type, final Object value)
            throws XMLStreamException {
        writer.writeElementString(name, GXCommon.toHex(encode(null, type, value), false));
    }
}
