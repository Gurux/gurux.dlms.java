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

/** Defines how SCHC matches, compresses and reconstructs one IPv6, UDP or DLMS wrapper header field. Instances are mutable and are not thread safe. */
public class GXSchcFieldDescriptor {
    /** Creates an empty protocol structure. */
    public GXSchcFieldDescriptor() { }
    /** Gets or sets the IPv6, UDP or DLMS wrapper header field described by this rule entry. */
    private SchcFieldId fieldId = SchcFieldId.values()[0];
    /** Returns this value.
     * @return IPv6, UDP or DLMS wrapper header field described by this rule entry. */
    public SchcFieldId getFieldId() { return fieldId; }
    /** Sets this value.
     * @param value IPv6, UDP or DLMS wrapper header field described by this rule entry. */
    public void setFieldId(SchcFieldId value) { fieldId = value; }

    /** Gets or sets the header field length in bits. */
    private short fieldLength;
    /** Returns this value.
     * @return header field length in bits. */
    public short getFieldLength() { return fieldLength; }
    /** Sets this value.
     * @param value header field length in bits. */
    public void setFieldLength(short value) { fieldLength = value; }

    /** Gets or sets the occurrence position of the header field in the packet. */
    private short fieldPosition;
    /** Returns this value.
     * @return occurrence position of the header field in the packet. */
    public short getFieldPosition() { return fieldPosition; }
    /** Sets this value.
     * @param value occurrence position of the header field in the packet. */
    public void setFieldPosition(short value) { fieldPosition = value; }

    /** Gets or sets whether the descriptor applies to uplink, downlink or both directions. */
    private SchcDirection directionIndicator = SchcDirection.values()[0];
    /** Returns this value.
     * @return Gets or sets whether the descriptor applies to uplink, downlink or both directions. */
    public SchcDirection getDirectionIndicator() { return directionIndicator; }
    /** Sets this value.
     * @param value Gets or sets whether the descriptor applies to uplink, downlink or both directions. */
    public void setDirectionIndicator(SchcDirection value) { directionIndicator = value; }

    /** Gets or sets the comparison target, preserving its DLMS simple or complex CHOICE type. */
    private Object targetValue;
    /** Returns this value.
     * @return comparison target, preserving its DLMS simple or complex CHOICE type. */
    public Object getTargetValue() { return targetValue; }
    /** Sets this value.
     * @param value comparison target, preserving its DLMS simple or complex CHOICE type. */
    public void setTargetValue(Object value) { targetValue = value; }

    /** Gets or sets how the packet field is compared with the configured target. */
    private SchcMatchingOperator matchingOperator = SchcMatchingOperator.values()[0];
    /** Returns this value.
     * @return Gets or sets how the packet field is compared with the configured target. */
    public SchcMatchingOperator getMatchingOperator() { return matchingOperator; }
    /** Sets this value.
     * @param value Gets or sets how the packet field is compared with the configured target. */
    public void setMatchingOperator(SchcMatchingOperator value) { matchingOperator = value; }

    /** Gets or sets how the field is elided, transmitted or reconstructed by SCHC. */
    private SchcCompressionAction compressionDecompressionAction = SchcCompressionAction.values()[0];
    /** Returns this value.
     * @return Gets or sets how the field is elided, transmitted or reconstructed by SCHC. */
    public SchcCompressionAction getCompressionDecompressionAction() { return compressionDecompressionAction; }
    /** Sets this value.
     * @param value Gets or sets how the field is elided, transmitted or reconstructed by SCHC. */
    public void setCompressionDecompressionAction(SchcCompressionAction value) { compressionDecompressionAction = value; }
    /** Builds a typed AXDR structure.
     * @return Ordered structure fields. */
    GXStructure toStructure() {
        GXStructure result = new GXStructure();
        result.add(new GXEnum(fieldId.getValue()));
        result.add(new GXUInt8(fieldLength));
        result.add(new GXUInt8(fieldPosition));
        result.add(new GXEnum(directionIndicator.getValue()));
        result.add(targetValue);
        result.add(new GXEnum(matchingOperator.getValue()));
        result.add(new GXEnum(compressionDecompressionAction.getValue()));
        return result;
    }
    /** Decodes a COSEM structure.
     * @param value Decoded structure.
     * @return Populated model.
     * @throws IllegalArgumentException For malformed fields. */
    static GXSchcFieldDescriptor fromStructure(Object value) {
        List<?> fields = GXLpwanCodec.fields(value, 7);
        GXSchcFieldDescriptor result = new GXSchcFieldDescriptor();
        result.fieldId = SchcFieldId.forValue(GXLpwanCodec.uint8(fields.get(0)));
        result.fieldLength = GXLpwanCodec.uint8(fields.get(1));
        result.fieldPosition = GXLpwanCodec.uint8(fields.get(2));
        result.directionIndicator = SchcDirection.forValue(GXLpwanCodec.uint8(fields.get(3)));
        result.targetValue = fields.get(4);
        result.matchingOperator = SchcMatchingOperator.forValue(GXLpwanCodec.uint8(fields.get(5)));
        result.compressionDecompressionAction = SchcCompressionAction.forValue(GXLpwanCodec.uint8(fields.get(6)));
        return result;
    }
}
