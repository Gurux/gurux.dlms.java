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

/** Configures SCHC fragmentation packet sizing, padding, interleaving and per-rule reliability. Instances are mutable and are not thread safe. */
public class GXSchcFragmentationParameters {
    /** Creates an empty protocol structure. */
    public GXSchcFragmentationParameters() { }
    /** Gets or sets whether RuleIDs use a fixed-size or variable-size numbering scheme. */
    private SchcRuleIdScheme ruleIdScheme = SchcRuleIdScheme.values()[0];
    /** Returns this value.
     * @return Gets or sets whether RuleIDs use a fixed-size or variable-size numbering scheme. */
    public SchcRuleIdScheme getRuleIdScheme() { return ruleIdScheme; }
    /** Sets this value.
     * @param value Gets or sets whether RuleIDs use a fixed-size or variable-size numbering scheme. */
    public void setRuleIdScheme(SchcRuleIdScheme value) { ruleIdScheme = value; }

    /** Gets or sets the maximum reconstructed SCHC packet size in octets. */
    private int maximumPacketSize;
    /** Returns this value.
     * @return maximum reconstructed SCHC packet size in octets. */
    public int getMaximumPacketSize() { return maximumPacketSize; }
    /** Sets this value.
     * @param value maximum reconstructed SCHC packet size in octets. */
    public void setMaximumPacketSize(int value) { maximumPacketSize = value; }

    /** Gets or sets the layer 2 word size in bits used for padding. */
    private short paddingLayer2WordSize;
    /** Returns this value.
     * @return layer 2 word size in bits used for padding. */
    public short getPaddingLayer2WordSize() { return paddingLayer2WordSize; }
    /** Sets this value.
     * @param value layer 2 word size in bits used for padding. */
    public void setPaddingLayer2WordSize(short value) { paddingLayer2WordSize = value; }

    /** Gets or sets the padding bit value, either zero or one. */
    private short paddingBitsValue;
    /** Returns this value.
     * @return padding bit value, either zero or one. */
    public short getPaddingBitsValue() { return paddingBitsValue; }
    /** Sets this value.
     * @param value padding bit value, either zero or one. */
    public void setPaddingBitsValue(short value) { paddingBitsValue = value; }

    /** Gets or sets the additional delay after each transmission in milliseconds. */
    private int delayAfterTransmission;
    /** Returns this value.
     * @return additional delay after each transmission in milliseconds. */
    public int getDelayAfterTransmission() { return delayAfterTransmission; }
    /** Sets this value.
     * @param value additional delay after each transmission in milliseconds. */
    public void setDelayAfterTransmission(int value) { delayAfterTransmission = value; }

    /** Gets or sets whether interleaved transmission of fragmented packets is supported. */
    private boolean interleavedPacketTransmission;
    /** Returns this value.
     * @return Gets or sets whether interleaved transmission of fragmented packets is supported. */
    public boolean isInterleavedPacketTransmission() { return interleavedPacketTransmission; }
    /** Sets this value.
     * @param value Gets or sets whether interleaved transmission of fragmented packets is supported. */
    public void setInterleavedPacketTransmission(boolean value) { interleavedPacketTransmission = value; }

    /** Gets or sets the fragmentation window size for reliability modes using windows. */
    private short windowSize;
    /** Returns this value.
     * @return fragmentation window size for reliability modes using windows. */
    public short getWindowSize() { return windowSize; }
    /** Sets this value.
     * @param value fragmentation window size for reliability modes using windows. */
    public void setWindowSize(short value) { windowSize = value; }

    /** Gets or sets the per-rule fragmentation header lengths, reliability modes and timers. */
    private List<GXSchcFragmentationRule> ruleParameters = new ArrayList<>();
    /** Returns this value.
     * @return per-rule fragmentation header lengths, reliability modes and timers. */
    public List<GXSchcFragmentationRule> getRuleParameters() { return ruleParameters; }
    /** Sets this value.
     * @param value per-rule fragmentation header lengths, reliability modes and timers. */
    public void setRuleParameters(List<GXSchcFragmentationRule> value) { ruleParameters = value; }
    /** Builds a typed AXDR structure.
     * @return Ordered structure fields. */
    GXStructure toStructure() {
        GXStructure result = new GXStructure();
        result.add(new GXEnum(ruleIdScheme.getValue()));
        result.add(new GXUInt16(maximumPacketSize));
        result.add(new GXUInt8(paddingLayer2WordSize));
        result.add(new GXUInt8(paddingBitsValue));
        result.add(new GXUInt16(delayAfterTransmission));
        result.add(interleavedPacketTransmission);
        result.add(new GXUInt8(windowSize));
        result.add(GXLpwanCodec.array(ruleParameters, item -> item.toStructure()));
        return result;
    }
    /** Decodes a COSEM structure.
     * @param value Decoded structure.
     * @return Populated model.
     * @throws IllegalArgumentException For malformed fields. */
    static GXSchcFragmentationParameters fromStructure(Object value) {
        List<?> fields = GXLpwanCodec.fields(value, 8);
        GXSchcFragmentationParameters result = new GXSchcFragmentationParameters();
        result.ruleIdScheme = SchcRuleIdScheme.forValue(GXLpwanCodec.uint8(fields.get(0)));
        result.maximumPacketSize = GXLpwanCodec.uint16(fields.get(1));
        result.paddingLayer2WordSize = GXLpwanCodec.uint8(fields.get(2));
        result.paddingBitsValue = GXLpwanCodec.uint8(fields.get(3));
        result.delayAfterTransmission = GXLpwanCodec.uint16(fields.get(4));
        result.interleavedPacketTransmission = GXLpwanCodec.bool(fields.get(5));
        result.windowSize = GXLpwanCodec.uint8(fields.get(6));
        result.ruleParameters = GXLpwanCodec.list(fields.get(7), item -> GXSchcFragmentationRule.fromStructure(item));
        return result;
    }
}
