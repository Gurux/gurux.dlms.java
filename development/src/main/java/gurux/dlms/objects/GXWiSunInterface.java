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

/** Describes an RFC 1213 network interface and its inbound and outbound traffic counters. Instances are mutable and are not thread safe. */
public class GXWiSunInterface {
    /** Creates an empty protocol structure. */
    public GXWiSunInterface() { }
    /** Gets or sets the ASCII manufacturer, product and hardware-version description of the interface. */
    private byte[] description = new byte[0];
    /** Returns this value.
     * @return ASCII manufacturer, product and hardware-version description of the interface. */
    public byte[] getDescription() { return description; }
    /** Sets this value.
     * @param value ASCII manufacturer, product and hardware-version description of the interface. */
    public void setDescription(byte[] value) { description = value; }

    /** Gets or sets the interface EUI-64 address, or an empty octet string when no physical address exists. */
    private byte[] physicalAddress = new byte[0];
    /** Returns this value.
     * @return interface EUI-64 address, or an empty octet string when no physical address exists. */
    public byte[] getPhysicalAddress() { return physicalAddress; }
    /** Sets this value.
     * @param value interface EUI-64 address, or an empty octet string when no physical address exists. */
    public void setPhysicalAddress(byte[] value) { physicalAddress = value; }

    /** Gets or sets the received octet count, including framing characters. */
    private long inOctets;
    /** Returns this value.
     * @return received octet count, including framing characters. */
    public long getInOctets() { return inOctets; }
    /** Sets this value.
     * @param value received octet count, including framing characters. */
    public void setInOctets(long value) { inOctets = value; }

    /** Gets or sets the subnetwork-unicast packets delivered to the DLMS/COSEM application. */
    private long inUnicastPackets;
    /** Returns this value.
     * @return subnetwork-unicast packets delivered to the DLMS/COSEM application. */
    public long getInUnicastPackets() { return inUnicastPackets; }
    /** Sets this value.
     * @param value subnetwork-unicast packets delivered to the DLMS/COSEM application. */
    public void setInUnicastPackets(long value) { inUnicastPackets = value; }

    /** Gets or sets the broadcast and multicast packets delivered to a higher-layer protocol. */
    private long inNonUnicastPackets;
    /** Returns this value.
     * @return broadcast and multicast packets delivered to a higher-layer protocol. */
    public long getInNonUnicastPackets() { return inNonUnicastPackets; }
    /** Sets this value.
     * @param value broadcast and multicast packets delivered to a higher-layer protocol. */
    public void setInNonUnicastPackets(long value) { inNonUnicastPackets = value; }

    /** Gets or sets the inbound packet count rejected because of errors. */
    private long inErrors;
    /** Returns this value.
     * @return inbound packet count rejected because of errors. */
    public long getInErrors() { return inErrors; }
    /** Sets this value.
     * @param value inbound packet count rejected because of errors. */
    public void setInErrors(long value) { inErrors = value; }

    /** Gets or sets the packet count discarded because the network-layer protocol was unsupported. */
    private long inUnknownProtocols;
    /** Returns this value.
     * @return packet count discarded because the network-layer protocol was unsupported. */
    public long getInUnknownProtocols() { return inUnknownProtocols; }
    /** Sets this value.
     * @param value packet count discarded because the network-layer protocol was unsupported. */
    public void setInUnknownProtocols(long value) { inUnknownProtocols = value; }

    /** Gets or sets transmitted network-layer octets, including framing characters. */
    private long outOctets;
    /** Returns this value.
     * @return Gets or sets transmitted network-layer octets, including framing characters. */
    public long getOutOctets() { return outOctets; }
    /** Sets this value.
     * @param value Gets or sets transmitted network-layer octets, including framing characters. */
    public void setOutOctets(long value) { outOctets = value; }

    /** Gets or sets higher-layer unicast transmission requests, including discarded or unsent packets. */
    private long outUnicastPackets;
    /** Returns this value.
     * @return Gets or sets higher-layer unicast transmission requests, including discarded or unsent packets. */
    public long getOutUnicastPackets() { return outUnicastPackets; }
    /** Sets this value.
     * @param value Gets or sets higher-layer unicast transmission requests, including discarded or unsent packets. */
    public void setOutUnicastPackets(long value) { outUnicastPackets = value; }

    /** Gets or sets higher-layer broadcast and multicast transmission requests, including unsent packets. */
    private long outNonUnicastPackets;
    /** Returns this value.
     * @return Gets or sets higher-layer broadcast and multicast transmission requests, including unsent packets. */
    public long getOutNonUnicastPackets() { return outNonUnicastPackets; }
    /** Sets this value.
     * @param value Gets or sets higher-layer broadcast and multicast transmission requests, including unsent packets. */
    public void setOutNonUnicastPackets(long value) { outNonUnicastPackets = value; }

    /** Gets or sets outbound packets that could not be transmitted because of errors. */
    private long outErrors;
    /** Returns this value.
     * @return Gets or sets outbound packets that could not be transmitted because of errors. */
    public long getOutErrors() { return outErrors; }
    /** Sets this value.
     * @param value Gets or sets outbound packets that could not be transmitted because of errors. */
    public void setOutErrors(long value) { outErrors = value; }

    /** Gets or sets the number of packets waiting in the network-layer output queue. */
    private long outQueueLength;
    /** Returns this value.
     * @return number of packets waiting in the network-layer output queue. */
    public long getOutQueueLength() { return outQueueLength; }
    /** Sets this value.
     * @param value number of packets waiting in the network-layer output queue. */
    public void setOutQueueLength(long value) { outQueueLength = value; }
    /** Builds a typed AXDR structure.
     * @return Ordered structure fields. */
    GXStructure toStructure() {
        GXStructure result = new GXStructure();
        result.add(description);
        result.add(physicalAddress);
        result.add(new GXUInt32(inOctets));
        result.add(new GXUInt32(inUnicastPackets));
        result.add(new GXUInt32(inNonUnicastPackets));
        result.add(new GXUInt32(inErrors));
        result.add(new GXUInt32(inUnknownProtocols));
        result.add(new GXUInt32(outOctets));
        result.add(new GXUInt32(outUnicastPackets));
        result.add(new GXUInt32(outNonUnicastPackets));
        result.add(new GXUInt32(outErrors));
        result.add(new GXUInt32(outQueueLength));
        return result;
    }
    /** Decodes a COSEM structure.
     * @param value Decoded structure.
     * @return Populated model.
     * @throws IllegalArgumentException For malformed fields. */
    static GXWiSunInterface fromStructure(Object value) {
        List<?> fields = GXLpwanCodec.fields(value, 12);
        GXWiSunInterface result = new GXWiSunInterface();
        result.description = GXLpwanCodec.octets(fields.get(0));
        result.physicalAddress = GXLpwanCodec.octets(fields.get(1));
        result.inOctets = GXLpwanCodec.uint32(fields.get(2));
        result.inUnicastPackets = GXLpwanCodec.uint32(fields.get(3));
        result.inNonUnicastPackets = GXLpwanCodec.uint32(fields.get(4));
        result.inErrors = GXLpwanCodec.uint32(fields.get(5));
        result.inUnknownProtocols = GXLpwanCodec.uint32(fields.get(6));
        result.outOctets = GXLpwanCodec.uint32(fields.get(7));
        result.outUnicastPackets = GXLpwanCodec.uint32(fields.get(8));
        result.outNonUnicastPackets = GXLpwanCodec.uint32(fields.get(9));
        result.outErrors = GXLpwanCodec.uint32(fields.get(10));
        result.outQueueLength = GXLpwanCodec.uint32(fields.get(11));
        return result;
    }
}
