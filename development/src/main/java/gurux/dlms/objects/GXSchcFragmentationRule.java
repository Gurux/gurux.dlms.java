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

/** Defines fragmentation header widths, checksum, reliability and timeouts for one SCHC rule. Instances are mutable and are not thread safe. */
public class GXSchcFragmentationRule {
    /** Creates an empty protocol structure. */
    public GXSchcFragmentationRule() { }
    /** Gets or sets the rule identifier selecting this compression or fragmentation context. */
    private short ruleId;
    /** Returns this value.
     * @return rule identifier selecting this compression or fragmentation context. */
    public short getRuleId() { return ruleId; }
    /** Sets this value.
     * @param value rule identifier selecting this compression or fragmentation context. */
    public void setRuleId(short value) { ruleId = value; }

    /** Gets or sets the number of bits in the fragmentation RuleID header field. */
    private short ruleIdLength;
    /** Returns this value.
     * @return number of bits in the fragmentation RuleID header field. */
    public short getRuleIdLength() { return ruleIdLength; }
    /** Sets this value.
     * @param value number of bits in the fragmentation RuleID header field. */
    public void setRuleIdLength(short value) { ruleIdLength = value; }

    /** Gets or sets the number of bits in the fragmentation DTag header field. */
    private short datagramTagLength;
    /** Returns this value.
     * @return number of bits in the fragmentation DTag header field. */
    public short getDatagramTagLength() { return datagramTagLength; }
    /** Sets this value.
     * @param value number of bits in the fragmentation DTag header field. */
    public void setDatagramTagLength(short value) { datagramTagLength = value; }

    /** Gets or sets the number of bits in the fragmentation W header field. */
    private short windowLength;
    /** Returns this value.
     * @return number of bits in the fragmentation W header field. */
    public short getWindowLength() { return windowLength; }
    /** Sets this value.
     * @param value number of bits in the fragmentation W header field. */
    public void setWindowLength(short value) { windowLength = value; }

    /** Gets or sets the number of bits in the fragmentation FCN header field. */
    private short fragmentCompressedNumberLength;
    /** Returns this value.
     * @return number of bits in the fragmentation FCN header field. */
    public short getFragmentCompressedNumberLength() { return fragmentCompressedNumberLength; }
    /** Sets this value.
     * @param value number of bits in the fragmentation FCN header field. */
    public void setFragmentCompressedNumberLength(short value) { fragmentCompressedNumberLength = value; }

    /** Gets or sets the reassembly check-sequence algorithm, including the specified CRC32 polynomial. */
    private SchcRcsAlgorithm rcsAlgorithm = SchcRcsAlgorithm.values()[0];
    /** Returns this value.
     * @return reassembly check-sequence algorithm, including the specified CRC32 polynomial. */
    public SchcRcsAlgorithm getRcsAlgorithm() { return rcsAlgorithm; }
    /** Sets this value.
     * @param value reassembly check-sequence algorithm, including the specified CRC32 polynomial. */
    public void setRcsAlgorithm(SchcRcsAlgorithm value) { rcsAlgorithm = value; }

    /** Gets or sets whether acknowledgements are absent, sent on error or always required. */
    private SchcReliabilityMode reliabilityMode = SchcReliabilityMode.values()[0];
    /** Returns this value.
     * @return Gets or sets whether acknowledgements are absent, sent on error or always required. */
    public SchcReliabilityMode getReliabilityMode() { return reliabilityMode; }
    /** Sets this value.
     * @param value Gets or sets whether acknowledgements are absent, sent on error or always required. */
    public void setReliabilityMode(SchcReliabilityMode value) { reliabilityMode = value; }

    /** Gets or sets the retransmission timeout in milliseconds. */
    private int retransmissionTimer;
    /** Returns this value.
     * @return retransmission timeout in milliseconds. */
    public int getRetransmissionTimer() { return retransmissionTimer; }
    /** Sets this value.
     * @param value retransmission timeout in milliseconds. */
    public void setRetransmissionTimer(int value) { retransmissionTimer = value; }

    /** Gets or sets the reassembly inactivity timeout in milliseconds. */
    private int inactivityTimer;
    /** Returns this value.
     * @return reassembly inactivity timeout in milliseconds. */
    public int getInactivityTimer() { return inactivityTimer; }
    /** Sets this value.
     * @param value reassembly inactivity timeout in milliseconds. */
    public void setInactivityTimer(int value) { inactivityTimer = value; }

    /** Gets or sets the maximum permitted number of acknowledgement requests. */
    private short maximumAckRequests;
    /** Returns this value.
     * @return maximum permitted number of acknowledgement requests. */
    public short getMaximumAckRequests() { return maximumAckRequests; }
    /** Sets this value.
     * @param value maximum permitted number of acknowledgement requests. */
    public void setMaximumAckRequests(short value) { maximumAckRequests = value; }
    /** Builds a typed AXDR structure.
     * @return Ordered structure fields. */
    GXStructure toStructure() {
        GXStructure result = new GXStructure();
        result.add(new GXUInt8(ruleId));
        result.add(new GXUInt8(ruleIdLength));
        result.add(new GXUInt8(datagramTagLength));
        result.add(new GXUInt8(windowLength));
        result.add(new GXUInt8(fragmentCompressedNumberLength));
        result.add(new GXEnum(rcsAlgorithm.getValue()));
        result.add(new GXEnum(reliabilityMode.getValue()));
        result.add(new GXUInt16(retransmissionTimer));
        result.add(new GXUInt16(inactivityTimer));
        result.add(new GXUInt8(maximumAckRequests));
        return result;
    }
    /** Decodes a COSEM structure.
     * @param value Decoded structure.
     * @return Populated model.
     * @throws IllegalArgumentException For malformed fields. */
    static GXSchcFragmentationRule fromStructure(Object value) {
        List<?> fields = GXLpwanCodec.fields(value, 10);
        GXSchcFragmentationRule result = new GXSchcFragmentationRule();
        result.ruleId = GXLpwanCodec.uint8(fields.get(0));
        result.ruleIdLength = GXLpwanCodec.uint8(fields.get(1));
        result.datagramTagLength = GXLpwanCodec.uint8(fields.get(2));
        result.windowLength = GXLpwanCodec.uint8(fields.get(3));
        result.fragmentCompressedNumberLength = GXLpwanCodec.uint8(fields.get(4));
        result.rcsAlgorithm = SchcRcsAlgorithm.forValue(GXLpwanCodec.uint8(fields.get(5)));
        result.reliabilityMode = SchcReliabilityMode.forValue(GXLpwanCodec.uint8(fields.get(6)));
        result.retransmissionTimer = GXLpwanCodec.uint16(fields.get(7));
        result.inactivityTimer = GXLpwanCodec.uint16(fields.get(8));
        result.maximumAckRequests = GXLpwanCodec.uint8(fields.get(9));
        return result;
    }
}
