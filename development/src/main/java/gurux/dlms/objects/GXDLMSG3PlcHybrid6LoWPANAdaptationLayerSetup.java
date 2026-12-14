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
import javax.xml.stream.XMLStreamException;
import gurux.dlms.GXByteBuffer;
import gurux.dlms.GXDLMSSettings;
import gurux.dlms.ValueEventArgs;
import gurux.dlms.enums.DataType;
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.enums.ObjectType;
import gurux.dlms.internal.GXCommon;
import gurux.dlms.objects.enums.HybridPlcMediaType;

/** Configures hybrid RF route metrics and exposes version-dependent route and blacklist tables.
 * Instances are mutable and require external synchronization when shared.
 */
public class GXDLMSG3PlcHybrid6LoWPANAdaptationLayerSetup extends GXDLMSObject implements IGXDLMSBase {

    /** Hybrid routes, including the next-hop medium and version-dependent router indication. */
    private GXDLMSHybridRoutingTable[] adpRoutingTable;

    /** Gets hybrid routes, including the next-hop medium and version-dependent router indication.
     * @return Hybrid routes, including the next-hop medium and version-dependent router indication.
     */
    public GXDLMSHybridRoutingTable[] getAdpRoutingTable() {
        return adpRoutingTable;
    }

    /** Sets hybrid routes, including the next-hop medium and version-dependent router indication.
     * @param value Hybrid routes, including the next-hop medium and version-dependent router indication.
     */
    public void setAdpRoutingTable(final GXDLMSHybridRoutingTable[] value) {
        adpRoutingTable = value;
    }

    /** Blacklisted hybrid neighbours, their remaining valid times, and their communication media. */
    private GXDLMSHybridBlacklistEntry[] adpBlacklistTable;

    /** Gets blacklisted hybrid neighbours, their remaining valid times, and their communication media.
     * @return Blacklisted hybrid neighbours, their remaining valid times, and their communication media.
     */
    public GXDLMSHybridBlacklistEntry[] getAdpBlacklistTable() {
        return adpBlacklistTable;
    }

    /** Sets blacklisted hybrid neighbours, their remaining valid times, and their communication media.
     * @param value Blacklisted hybrid neighbours, their remaining valid times, and their communication media.
     */
    public void setAdpBlacklistTable(final GXDLMSHybridBlacklistEntry[] value) {
        adpBlacklistTable = value;
    }

    /** RF link quality below which a neighbour link is considered unreliable. */
    private short adpLowLqiValueRf;

    /** Gets rF link quality below which a neighbour link is considered unreliable.
     * @return RF link quality below which a neighbour link is considered unreliable.
     */
    public short getAdpLowLqiValueRf() {
        return adpLowLqiValueRf;
    }

    /** Sets rF link quality below which a neighbour link is considered unreliable.
     * @param value RF link quality below which a neighbour link is considered unreliable.
     */
    public void setAdpLowLqiValueRf(final short value) {
        adpLowLqiValueRf = value;
    }

    /** RF link quality above which a neighbour link is considered reliable. */
    private short adpHighLqiValueRf;

    /** Gets rF link quality above which a neighbour link is considered reliable.
     * @return RF link quality above which a neighbour link is considered reliable.
     */
    public short getAdpHighLqiValueRf() {
        return adpHighLqiValueRf;
    }

    /** Sets rF link quality above which a neighbour link is considered reliable.
     * @param value RF link quality above which a neighbour link is considered reliable.
     */
    public void setAdpHighLqiValueRf(final short value) {
        adpHighLqiValueRf = value;
    }

    /** RF routing metric weights for link quality, hops, route load, and duty cycle. */
    private GXDLMSHybridRoutingConfiguration[] adpRoutingConfigurationRf;

    /** Gets rF routing metric weights for link quality, hops, route load, and duty cycle.
     * @return RF routing metric weights for link quality, hops, route load, and duty cycle.
     */
    public GXDLMSHybridRoutingConfiguration[] getAdpRoutingConfigurationRf() {
        return adpRoutingConfigurationRf;
    }

    /** Sets rF routing metric weights for link quality, hops, route load, and duty cycle.
     * @param value RF routing metric weights for link quality, hops, route load, and duty cycle.
     */
    public void setAdpRoutingConfigurationRf(final GXDLMSHybridRoutingConfiguration[] value) {
        adpRoutingConfigurationRf = value;
    }

    /** Whether a failed transmission may be retried using the backup communication medium. */
    private boolean adpUseBackupMedia;

    /** Gets whether a failed transmission may be retried using the backup communication medium.
     * @return Whether a failed transmission may be retried using the backup communication medium.
     */
    public boolean isAdpUseBackupMedia() {
        return adpUseBackupMedia;
    }

    /** Sets whether a failed transmission may be retried using the backup communication medium.
     * @param value Whether a failed transmission may be retried using the backup communication medium.
     */
    public void setAdpUseBackupMedia(final boolean value) {
        adpUseBackupMedia = value;
    }

    /** RF link quality below which a neighbour link is considered weak. */
    private short adpWeakLqiValueRf;

    /** Gets rF link quality below which a neighbour link is considered weak.
     * @return RF link quality below which a neighbour link is considered weak.
     */
    public short getAdpWeakLqiValueRf() {
        return adpWeakLqiValueRf;
    }

    /** Sets rF link quality below which a neighbour link is considered weak.
     * @param value RF link quality below which a neighbour link is considered weak.
     */
    public void setAdpWeakLqiValueRf(final short value) {
        adpWeakLqiValueRf = value;
    }

    /** Low RF LQI threshold used to schedule broadcasts and select redundancy neighbours. */
    private short adpTrickleLqiThresholdLowRf;

    /** Gets low RF LQI threshold used to schedule broadcasts and select redundancy neighbours.
     * @return Low RF LQI threshold used to schedule broadcasts and select redundancy neighbours.
     */
    public short getAdpTrickleLqiThresholdLowRf() {
        return adpTrickleLqiThresholdLowRf;
    }

    /** Sets low RF LQI threshold used to schedule broadcasts and select redundancy neighbours.
     * @param value Low RF LQI threshold used to schedule broadcasts and select redundancy neighbours.
     */
    public void setAdpTrickleLqiThresholdLowRf(final short value) {
        adpTrickleLqiThresholdLowRf = value;
    }

    /** RREQ retransmission delay for low-quality RF links, in milliseconds. */
    private int adpDelayLowLqiRf;

    /** Gets rREQ retransmission delay for low-quality RF links, in milliseconds.
     * @return RREQ retransmission delay for low-quality RF links, in milliseconds.
     */
    public int getAdpDelayLowLqiRf() {
        return adpDelayLowLqiRf;
    }

    /** Sets rREQ retransmission delay for low-quality RF links, in milliseconds.
     * @param value RREQ retransmission delay for low-quality RF links, in milliseconds.
     */
    public void setAdpDelayLowLqiRf(final int value) {
        adpDelayLowLqiRf = value;
    }

    /** RREQ retransmission delay for high-quality RF links, in milliseconds. */
    private int adpDelayHighLqiRf;

    /** Gets rREQ retransmission delay for high-quality RF links, in milliseconds.
     * @return RREQ retransmission delay for high-quality RF links, in milliseconds.
     */
    public int getAdpDelayHighLqiRf() {
        return adpDelayHighLqiRf;
    }

    /** Sets rREQ retransmission delay for high-quality RF links, in milliseconds.
     * @param value RREQ retransmission delay for high-quality RF links, in milliseconds.
     */
    public void setAdpDelayHighLqiRf(final int value) {
        adpDelayHighLqiRf = value;
    }

    /** RREQ retransmission jitter setting for low-quality RF links. */
    private short adpRreqJitterLowLqiRf;

    /** Gets rREQ retransmission jitter setting for low-quality RF links.
     * @return RREQ retransmission jitter setting for low-quality RF links.
     */
    public short getAdpRreqJitterLowLqiRf() {
        return adpRreqJitterLowLqiRf;
    }

    /** Sets rREQ retransmission jitter setting for low-quality RF links.
     * @param value RREQ retransmission jitter setting for low-quality RF links.
     */
    public void setAdpRreqJitterLowLqiRf(final short value) {
        adpRreqJitterLowLqiRf = value;
    }

    /** RREQ retransmission jitter setting for high-quality RF links. */
    private short adpRreqJitterHighLqiRf;

    /** Gets rREQ retransmission jitter setting for high-quality RF links.
     * @return RREQ retransmission jitter setting for high-quality RF links.
     */
    public short getAdpRreqJitterHighLqiRf() {
        return adpRreqJitterHighLqiRf;
    }

    /** Sets rREQ retransmission jitter setting for high-quality RF links.
     * @param value RREQ retransmission jitter setting for high-quality RF links.
     */
    public void setAdpRreqJitterHighLqiRf(final short value) {
        adpRreqJitterHighLqiRf = value;
    }

    /** RF cluster trickle interval, in milliseconds. */
    private int adpClusterTrickleIRf;

    /** Gets rF cluster trickle interval, in milliseconds.
     * @return RF cluster trickle interval, in milliseconds.
     */
    public int getAdpClusterTrickleIRf() {
        return adpClusterTrickleIRf;
    }

    /** Sets rF cluster trickle interval, in milliseconds.
     * @param value RF cluster trickle interval, in milliseconds.
     */
    public void setAdpClusterTrickleIRf(final int value) {
        adpClusterTrickleIRf = value;
    }

    /** RF cluster trickle redundancy constant. */
    private short adpClusterTrickleKRf;

    /** Gets rF cluster trickle redundancy constant.
     * @return RF cluster trickle redundancy constant.
     */
    public short getAdpClusterTrickleKRf() {
        return adpClusterTrickleKRf;
    }

    /** Sets rF cluster trickle redundancy constant.
     * @param value RF cluster trickle redundancy constant.
     */
    public void setAdpClusterTrickleKRf(final short value) {
        adpClusterTrickleKRf = value;
    }

    /** Minimum RF link quality required for membership in the same cluster. */
    private short adpClusterMinLqiRf;

    /** Gets minimum RF link quality required for membership in the same cluster.
     * @return Minimum RF link quality required for membership in the same cluster.
     */
    public short getAdpClusterMinLqiRf() {
        return adpClusterMinLqiRf;
    }

    /** Sets minimum RF link quality required for membership in the same cluster.
     * @param value Minimum RF link quality required for membership in the same cluster.
     */
    public void setAdpClusterMinLqiRf(final short value) {
        adpClusterMinLqiRf = value;
    }

    /** Whether last-gasp operation is enabled after loss of AC power. */
    private boolean adpLastGasp;

    /** Gets whether last-gasp operation is enabled after loss of AC power.
     * @return Whether last-gasp operation is enabled after loss of AC power.
     */
    public boolean isAdpLastGasp() {
        return adpLastGasp;
    }

    /** Sets whether last-gasp operation is enabled after loss of AC power.
     * @param value Whether last-gasp operation is enabled after loss of AC power.
     */
    public void setAdpLastGasp(final boolean value) {
        adpLastGasp = value;
    }

    /** Interval between neighbour probing operations, in minutes; zero disables probing. */
    private short adpProbingInterval;

    /** Gets interval between neighbour probing operations, in minutes; zero disables probing.
     * @return Interval between neighbour probing operations, in minutes; zero disables probing.
     */
    public short getAdpProbingInterval() {
        return adpProbingInterval;
    }

    /** Sets interval between neighbour probing operations, in minutes; zero disables probing.
     * @param value Interval between neighbour probing operations, in minutes; zero disables probing.
     */
    public void setAdpProbingInterval(final short value) {
        adpProbingInterval = value;
    }

    /** High RF LQI threshold used to increment the trickle counter. */
    private short adpTrickleLqiThresholdHighRf;

    /** Gets high RF LQI threshold used to increment the trickle counter.
     * @return High RF LQI threshold used to increment the trickle counter.
     */
    public short getAdpTrickleLqiThresholdHighRf() {
        return adpTrickleLqiThresholdHighRf;
    }

    /** Sets high RF LQI threshold used to increment the trickle counter.
     * @param value High RF LQI threshold used to increment the trickle counter.
     */
    public void setAdpTrickleLqiThresholdHighRf(final short value) {
        adpTrickleLqiThresholdHighRf = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSG3PlcHybrid6LoWPANAdaptationLayerSetup() {
        this("0.0.29.5.0.255", 0);
    }

    /** Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSG3PlcHybrid6LoWPANAdaptationLayerSetup(final String ln) {
        this(ln, 0);
    }

    /** Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSG3PlcHybrid6LoWPANAdaptationLayerSetup(final String ln, final int sn) {
        super(ObjectType.G3_PLC_HYBRID_6LO_WPAN_ADAPTATION_LAYER_SETUP, ln, sn);
        setVersion(1);
        adpRoutingTable = new GXDLMSHybridRoutingTable[0];
        adpBlacklistTable = new GXDLMSHybridBlacklistEntry[0];
        adpLowLqiValueRf = 75;
        adpHighLqiValueRf = 150;
        adpRoutingConfigurationRf = new GXDLMSHybridRoutingConfiguration[0];
        adpUseBackupMedia = true;
        adpWeakLqiValueRf = 85;
        adpTrickleLqiThresholdLowRf = 85;
        adpDelayLowLqiRf = 1500;
        adpDelayHighLqiRf = 300;
        adpRreqJitterLowLqiRf = 60;
        adpRreqJitterHighLqiRf = 180;
        adpClusterTrickleKRf = 3;
        adpClusterMinLqiRf = 90;
        adpProbingInterval = 0;
        adpTrickleLqiThresholdHighRf = 95;
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        Object[] values = new Object[] { getLogicalName(), adpRoutingTable, adpBlacklistTable, adpLowLqiValueRf, adpHighLqiValueRf, adpRoutingConfigurationRf, adpUseBackupMedia, adpWeakLqiValueRf, adpTrickleLqiThresholdLowRf, adpDelayLowLqiRf, adpDelayHighLqiRf, adpRreqJitterLowLqiRf, adpRreqJitterHighLqiRf, adpClusterTrickleIRf, adpClusterTrickleKRf, adpClusterMinLqiRf, adpLastGasp, adpProbingInterval, adpTrickleLqiThresholdHighRf };
        return java.util.Arrays.copyOf(values, getAttributeCount());
    }

    /** Returns the highest supported COSEM version.
     * @return Highest supported object version.
     */
    public int getMaxSupportedVersion() {
        return 1;
    }

    /** {@inheritDoc} */
    @Override
    public int getAttributeCount() {
        return getVersion() == 0 ? 7 : 19;
    }

    /** {@inheritDoc} */
    @Override
    public int getMethodCount() {
        return 0;
    }

    /** {@inheritDoc} */
    @Override
    public int[] getAttributeIndexToRead(final boolean all) {
        List<Integer> indexes = new ArrayList<Integer>();
        for (int index = 1; index <= getAttributeCount(); ++index) {
            if (all || (index == 1 ? getLogicalName() == null || getLogicalName().isEmpty() : canRead(index))) {
                indexes.add(index);
            }
        }
        return GXDLMSObjectHelpers.toIntArray(indexes);
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        String[] names = new String[] { PlcObjectResources.get("LogicalName"), PlcObjectResources.get("AdpRoutingTable"), PlcObjectResources.get("AdpBlacklistTable"), PlcObjectResources.get("AdpLowLqiValueRf"), PlcObjectResources.get("AdpHighLqiValueRf"), PlcObjectResources.get("AdpRoutingConfigurationRf"), PlcObjectResources.get("AdpUseBackupMedia"), PlcObjectResources.get("AdpWeakLqiValueRf"), PlcObjectResources.get("AdpTrickleLqiThresholdLowRf"), PlcObjectResources.get("AdpDelayLowLqiRf"), PlcObjectResources.get("AdpDelayHighLqiRf"), PlcObjectResources.get("AdpRreqJitterLowLqiRf"), PlcObjectResources.get("AdpRreqJitterHighLqiRf"), PlcObjectResources.get("AdpClusterTrickleIRf"), PlcObjectResources.get("AdpClusterTrickleKRf"), PlcObjectResources.get("AdpClusterMinLqiRf"), PlcObjectResources.get("AdpLastGasp"), PlcObjectResources.get("AdpProbingInterval"), PlcObjectResources.get("AdpTrickleLqiThresholdHighRf") };
        return java.util.Arrays.copyOf(names, getAttributeCount());
    }

    /** {@inheritDoc} */
    @Override
    public String[] getMethodNames() {
        return getMethodCount() == 0 ? new String[0] : new String[] { PlcObjectResources.get("Reset") };
    }

    /** {@inheritDoc} */
    @Override
    public DataType getDataType(final int index) {
        if (index < 1 || index > getAttributeCount()) {
            throw new IllegalArgumentException(PlcObjectResources.get("InvalidIndex"));
        }
        switch (index) {
        case 1:
            return DataType.OCTET_STRING;
        case 2:
            return DataType.ARRAY;
        case 3:
            return DataType.ARRAY;
        case 4:
            return DataType.UINT8;
        case 5:
            return DataType.UINT8;
        case 6:
            return DataType.ARRAY;
        case 7:
            return DataType.BOOLEAN;
        case 8:
            return DataType.UINT8;
        case 9:
            return DataType.UINT8;
        case 10:
            return DataType.UINT16;
        case 11:
            return DataType.UINT16;
        case 12:
            return DataType.UINT8;
        case 13:
            return DataType.UINT8;
        case 14:
            return DataType.UINT16;
        case 15:
            return DataType.UINT8;
        case 16:
            return DataType.UINT8;
        case 17:
            return DataType.BOOLEAN;
        case 18:
            return DataType.UINT8;
        case 19:
            return DataType.UINT8;
        default:
            throw new IllegalArgumentException(PlcObjectResources.get("InvalidIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public Object getValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > getAttributeCount()) {
            e.setError(ErrorCode.READ_WRITE_DENIED);
            return null;
        }
        switch (e.getIndex()) {
        case 1:
            return GXCommon.logicalNameToBytes(getLogicalName());
        case 2:
            e.setByteArray(true);
            return encodeAdpRoutingTable(settings, adpRoutingTable);
        case 3:
            e.setByteArray(true);
            return encodeAdpBlacklistTable(settings, adpBlacklistTable);
        case 4:
            return adpLowLqiValueRf;
        case 5:
            return adpHighLqiValueRf;
        case 6:
            e.setByteArray(true);
            return encodeAdpRoutingConfigurationRf(settings, adpRoutingConfigurationRf);
        case 7:
            return adpUseBackupMedia;
        case 8:
            return adpWeakLqiValueRf;
        case 9:
            return adpTrickleLqiThresholdLowRf;
        case 10:
            return adpDelayLowLqiRf;
        case 11:
            return adpDelayHighLqiRf;
        case 12:
            return adpRreqJitterLowLqiRf;
        case 13:
            return adpRreqJitterHighLqiRf;
        case 14:
            return adpClusterTrickleIRf;
        case 15:
            return adpClusterTrickleKRf;
        case 16:
            return adpClusterMinLqiRf;
        case 17:
            return adpLastGasp;
        case 18:
            return adpProbingInterval;
        case 19:
            return adpTrickleLqiThresholdHighRf;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            return null;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void setValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > getAttributeCount()) {
            e.setError(ErrorCode.READ_WRITE_DENIED);
            return;
        }
        switch (e.getIndex()) {
        case 1:
            setLogicalName(GXCommon.toLogicalName(e.getValue()));
            break;
        case 2:
            {
                List<GXDLMSHybridRoutingTable> entries = new ArrayList<GXDLMSHybridRoutingTable>();
                if (e.getValue() != null) {
                    for (Object value : PlcObjectResources.asList(e.getValue())) {
                        List<?> row = value instanceof List<?> ? (List<?>) value : java.util.Arrays.asList((Object[]) value);
                        if (row.size() != (getVersion() == 0 ? 7 : 8)) {
                            e.setError(ErrorCode.UNMATCHED_TYPE);
                            return;
                        }
                        GXDLMSHybridRoutingTable entry = new GXDLMSHybridRoutingTable();
                        entry.setDestinationAddress(((Number) row.get(0)).intValue());
                        entry.setNextHopAddress(((Number) row.get(1)).intValue());
                        entry.setRouteCost(((Number) row.get(2)).intValue());
                        entry.setHopCount(((Number) row.get(3)).shortValue());
                        entry.setWeakLinkCount(((Number) row.get(4)).shortValue());
                        entry.setValidTime(((Number) row.get(5)).intValue());
                        entry.setMediaType(HybridPlcMediaType.forValue(((Number) row.get(6)).intValue()));
                        if (getVersion() > 0) {
                            entry.setRouter((Boolean) row.get(7));
                        }
                        entries.add(entry);
                    }
                }
                adpRoutingTable = entries.toArray(new GXDLMSHybridRoutingTable[entries.size()]);
                break;
            }
        case 3:
            {
                List<GXDLMSHybridBlacklistEntry> entries = new ArrayList<GXDLMSHybridBlacklistEntry>();
                if (e.getValue() != null) {
                    for (Object value : (Iterable<?>) e.getValue()) {
                        List<?> row = value instanceof List<?> ? (List<?>) value : java.util.Arrays.asList((Object[]) value);
                        if (row.size() != (3)) {
                            e.setError(ErrorCode.UNMATCHED_TYPE);
                            return;
                        }
                        GXDLMSHybridBlacklistEntry entry = new GXDLMSHybridBlacklistEntry();
                        entry.setBlacklistedNeighbourAddress(((Number) row.get(0)).intValue());
                        entry.setValidTime(((Number) row.get(1)).intValue());
                        entry.setMediaType(HybridPlcMediaType.forValue(((Number) row.get(2)).intValue()));
                        entries.add(entry);
                    }
                }
                adpBlacklistTable = entries.toArray(new GXDLMSHybridBlacklistEntry[entries.size()]);
                break;
            }
        case 4:
            adpLowLqiValueRf = ((Number) e.getValue()).shortValue();
            break;
        case 5:
            adpHighLqiValueRf = ((Number) e.getValue()).shortValue();
            break;
        case 6:
            {
                List<GXDLMSHybridRoutingConfiguration> entries = new ArrayList<GXDLMSHybridRoutingConfiguration>();
                if (e.getValue() != null) {
                    for (Object value : (Iterable<?>) e.getValue()) {
                        List<?> row = value instanceof List<?> ? (List<?>) value : java.util.Arrays.asList((Object[]) value);
                        if (row.size() != (4)) {
                            e.setError(ErrorCode.UNMATCHED_TYPE);
                            return;
                        }
                        GXDLMSHybridRoutingConfiguration entry = new GXDLMSHybridRoutingConfiguration();
                        entry.setKq(((Number) row.get(0)).shortValue());
                        entry.setKh(((Number) row.get(1)).shortValue());
                        entry.setKrt(((Number) row.get(2)).shortValue());
                        entry.setKdc(((Number) row.get(3)).shortValue());
                        entries.add(entry);
                    }
                }
                adpRoutingConfigurationRf = entries.toArray(new GXDLMSHybridRoutingConfiguration[entries.size()]);
                break;
            }
        case 7:
            adpUseBackupMedia = (Boolean) e.getValue();
            break;
        case 8:
            adpWeakLqiValueRf = ((Number) e.getValue()).shortValue();
            break;
        case 9:
            adpTrickleLqiThresholdLowRf = ((Number) e.getValue()).shortValue();
            break;
        case 10:
            adpDelayLowLqiRf = ((Number) e.getValue()).intValue();
            break;
        case 11:
            adpDelayHighLqiRf = ((Number) e.getValue()).intValue();
            break;
        case 12:
            adpRreqJitterLowLqiRf = ((Number) e.getValue()).shortValue();
            break;
        case 13:
            adpRreqJitterHighLqiRf = ((Number) e.getValue()).shortValue();
            break;
        case 14:
            adpClusterTrickleIRf = ((Number) e.getValue()).intValue();
            break;
        case 15:
            adpClusterTrickleKRf = ((Number) e.getValue()).shortValue();
            break;
        case 16:
            adpClusterMinLqiRf = ((Number) e.getValue()).shortValue();
            break;
        case 17:
            adpLastGasp = (Boolean) e.getValue();
            break;
        case 18:
            adpProbingInterval = ((Number) e.getValue()).shortValue();
            break;
        case 19:
            adpTrickleLqiThresholdHighRf = ((Number) e.getValue()).shortValue();
            break;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            break;
        }
    }

    /** Encodes AdpRoutingTable as an A-XDR array of structures.
     * @param settings Protocol encoding settings.
     * @param entries Table entries; null encodes an empty array.
     * @return Complete A-XDR array including the type tag.
     */
    private byte[] encodeAdpRoutingTable(final GXDLMSSettings settings, final GXDLMSHybridRoutingTable[] entries) {
        GXByteBuffer data = new GXByteBuffer();
        data.setUInt8(DataType.ARRAY.getValue());
        GXCommon.setObjectCount(entries == null ? 0 : entries.length, data);
        if (entries != null) {
            for (GXDLMSHybridRoutingTable entry : entries) {
                data.setUInt8(DataType.STRUCTURE.getValue());
                GXCommon.setObjectCount(getVersion() == 0 ? 7 : 8, data);
                GXCommon.setData(settings, data, DataType.UINT16, entry.getDestinationAddress());
                GXCommon.setData(settings, data, DataType.UINT16, entry.getNextHopAddress());
                GXCommon.setData(settings, data, DataType.UINT16, entry.getRouteCost());
                GXCommon.setData(settings, data, DataType.UINT8, entry.getHopCount());
                GXCommon.setData(settings, data, DataType.UINT8, entry.getWeakLinkCount());
                GXCommon.setData(settings, data, DataType.UINT16, entry.getValidTime());
                GXCommon.setData(settings, data, DataType.ENUM, entry.getMediaType().getValue());
                if (getVersion() > 0) {
                    GXCommon.setData(settings, data, DataType.BOOLEAN, entry.isRouter());
                }
            }
        }
        return data.array();
    }

    /** Encodes AdpBlacklistTable as an A-XDR array of structures.
     * @param settings Protocol encoding settings.
     * @param entries Table entries; null encodes an empty array.
     * @return Complete A-XDR array including the type tag.
     */
    private byte[] encodeAdpBlacklistTable(final GXDLMSSettings settings, final GXDLMSHybridBlacklistEntry[] entries) {
        GXByteBuffer data = new GXByteBuffer();
        data.setUInt8(DataType.ARRAY.getValue());
        GXCommon.setObjectCount(entries == null ? 0 : entries.length, data);
        if (entries != null) {
            for (GXDLMSHybridBlacklistEntry entry : entries) {
                data.setUInt8(DataType.STRUCTURE.getValue());
                GXCommon.setObjectCount(3, data);
                GXCommon.setData(settings, data, DataType.UINT16, entry.getBlacklistedNeighbourAddress());
                GXCommon.setData(settings, data, DataType.UINT16, entry.getValidTime());
                GXCommon.setData(settings, data, DataType.ENUM, entry.getMediaType().getValue());
            }
        }
        return data.array();
    }

    /** Encodes AdpRoutingConfigurationRf as an A-XDR array of structures.
     * @param settings Protocol encoding settings.
     * @param entries Table entries; null encodes an empty array.
     * @return Complete A-XDR array including the type tag.
     */
    private byte[] encodeAdpRoutingConfigurationRf(final GXDLMSSettings settings, final GXDLMSHybridRoutingConfiguration[] entries) {
        GXByteBuffer data = new GXByteBuffer();
        data.setUInt8(DataType.ARRAY.getValue());
        GXCommon.setObjectCount(entries == null ? 0 : entries.length, data);
        if (entries != null) {
            for (GXDLMSHybridRoutingConfiguration entry : entries) {
                data.setUInt8(DataType.STRUCTURE.getValue());
                GXCommon.setObjectCount(4, data);
                GXCommon.setData(settings, data, DataType.UINT8, entry.getKq());
                GXCommon.setData(settings, data, DataType.UINT8, entry.getKh());
                GXCommon.setData(settings, data, DataType.UINT8, entry.getKrt());
                GXCommon.setData(settings, data, DataType.UINT8, entry.getKdc());
            }
        }
        return data.array();
    }

    /** {@inheritDoc} */
    @Override
    public byte[] invoke(final GXDLMSSettings settings, final ValueEventArgs e) {
        e.setError(ErrorCode.READ_WRITE_DENIED);
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        List<GXDLMSHybridRoutingTable> adpRoutingTableEntries = new ArrayList<GXDLMSHybridRoutingTable>();
        if (reader.isStartElement("AdpRoutingTable", true)) {
            while (reader.isStartElement("Item", true)) {
                GXDLMSHybridRoutingTable entry = new GXDLMSHybridRoutingTable();
                entry.setDestinationAddress(reader.readElementContentAsInt("DestinationAddress"));
                entry.setNextHopAddress(reader.readElementContentAsInt("NextHopAddress"));
                entry.setRouteCost(reader.readElementContentAsInt("RouteCost"));
                entry.setHopCount((short) reader.readElementContentAsInt("HopCount"));
                entry.setWeakLinkCount((short) reader.readElementContentAsInt("WeakLinkCount"));
                entry.setValidTime(reader.readElementContentAsInt("ValidTime"));
                entry.setMediaType(HybridPlcMediaType.forValue(reader.readElementContentAsInt("MediaType")));
                if (getVersion() > 0) {
                    entry.setRouter(reader.readElementContentAsInt("IsRouter") != 0);
                }
                adpRoutingTableEntries.add(entry);
            }
            reader.readEndElement("AdpRoutingTable");
        }
        adpRoutingTable = adpRoutingTableEntries.toArray(new GXDLMSHybridRoutingTable[adpRoutingTableEntries.size()]);
        List<GXDLMSHybridBlacklistEntry> adpBlacklistTableEntries = new ArrayList<GXDLMSHybridBlacklistEntry>();
        if (reader.isStartElement("AdpBlacklistTable", true)) {
            while (reader.isStartElement("Item", true)) {
                GXDLMSHybridBlacklistEntry entry = new GXDLMSHybridBlacklistEntry();
                entry.setBlacklistedNeighbourAddress(reader.readElementContentAsInt("BlacklistedNeighbourAddress"));
                entry.setValidTime(reader.readElementContentAsInt("ValidTime"));
                entry.setMediaType(HybridPlcMediaType.forValue(reader.readElementContentAsInt("MediaType")));
                adpBlacklistTableEntries.add(entry);
            }
            reader.readEndElement("AdpBlacklistTable");
        }
        adpBlacklistTable = adpBlacklistTableEntries.toArray(new GXDLMSHybridBlacklistEntry[adpBlacklistTableEntries.size()]);
        adpLowLqiValueRf = (short) reader.readElementContentAsInt("AdpLowLqiValueRf");
        adpHighLqiValueRf = (short) reader.readElementContentAsInt("AdpHighLqiValueRf");
        List<GXDLMSHybridRoutingConfiguration> adpRoutingConfigurationRfEntries = new ArrayList<GXDLMSHybridRoutingConfiguration>();
        if (reader.isStartElement("AdpRoutingConfigurationRf", true)) {
            while (reader.isStartElement("Item", true)) {
                GXDLMSHybridRoutingConfiguration entry = new GXDLMSHybridRoutingConfiguration();
                entry.setKq((short) reader.readElementContentAsInt("Kq"));
                entry.setKh((short) reader.readElementContentAsInt("Kh"));
                entry.setKrt((short) reader.readElementContentAsInt("Krt"));
                entry.setKdc((short) reader.readElementContentAsInt("Kdc"));
                adpRoutingConfigurationRfEntries.add(entry);
            }
            reader.readEndElement("AdpRoutingConfigurationRf");
        }
        adpRoutingConfigurationRf = adpRoutingConfigurationRfEntries.toArray(new GXDLMSHybridRoutingConfiguration[adpRoutingConfigurationRfEntries.size()]);
        adpUseBackupMedia = reader.readElementContentAsInt("AdpUseBackupMedia") != 0;
        if (getVersion() > 0) {
            adpWeakLqiValueRf = (short) reader.readElementContentAsInt("AdpWeakLqiValueRf");
        }
        if (getVersion() > 0) {
            adpTrickleLqiThresholdLowRf = (short) reader.readElementContentAsInt("AdpTrickleLqiThresholdLowRf");
        }
        if (getVersion() > 0) {
            adpDelayLowLqiRf = reader.readElementContentAsInt("AdpDelayLowLqiRf");
        }
        if (getVersion() > 0) {
            adpDelayHighLqiRf = reader.readElementContentAsInt("AdpDelayHighLqiRf");
        }
        if (getVersion() > 0) {
            adpRreqJitterLowLqiRf = (short) reader.readElementContentAsInt("AdpRreqJitterLowLqiRf");
        }
        if (getVersion() > 0) {
            adpRreqJitterHighLqiRf = (short) reader.readElementContentAsInt("AdpRreqJitterHighLqiRf");
        }
        if (getVersion() > 0) {
            adpClusterTrickleIRf = reader.readElementContentAsInt("AdpClusterTrickleIRf");
        }
        if (getVersion() > 0) {
            adpClusterTrickleKRf = (short) reader.readElementContentAsInt("AdpClusterTrickleKRf");
        }
        if (getVersion() > 0) {
            adpClusterMinLqiRf = (short) reader.readElementContentAsInt("AdpClusterMinLqiRf");
        }
        if (getVersion() > 0) {
            adpLastGasp = reader.readElementContentAsInt("AdpLastGasp") != 0;
        }
        if (getVersion() > 0) {
            adpProbingInterval = (short) reader.readElementContentAsInt("AdpProbingInterval");
        }
        if (getVersion() > 0) {
            adpTrickleLqiThresholdHighRf = (short) reader.readElementContentAsInt("AdpTrickleLqiThresholdHighRf");
        }
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeStartElement("AdpRoutingTable");
        if (adpRoutingTable != null) {
            for (GXDLMSHybridRoutingTable entry : adpRoutingTable) {
                writer.writeStartElement("Item");
                writer.writeElementString("DestinationAddress", entry.getDestinationAddress());
                writer.writeElementString("NextHopAddress", entry.getNextHopAddress());
                writer.writeElementString("RouteCost", entry.getRouteCost());
                writer.writeElementString("HopCount", entry.getHopCount());
                writer.writeElementString("WeakLinkCount", entry.getWeakLinkCount());
                writer.writeElementString("ValidTime", entry.getValidTime());
                writer.writeElementString("MediaType", entry.getMediaType().getValue());
                if (getVersion() > 0) {
                    writer.writeElementString("IsRouter", entry.isRouter());
                }
                writer.writeEndElement();
            }
        }
        writer.writeEndElement();
        writer.writeStartElement("AdpBlacklistTable");
        if (adpBlacklistTable != null) {
            for (GXDLMSHybridBlacklistEntry entry : adpBlacklistTable) {
                writer.writeStartElement("Item");
                writer.writeElementString("BlacklistedNeighbourAddress", entry.getBlacklistedNeighbourAddress());
                writer.writeElementString("ValidTime", entry.getValidTime());
                writer.writeElementString("MediaType", entry.getMediaType().getValue());
                writer.writeEndElement();
            }
        }
        writer.writeEndElement();
        writer.writeElementString("AdpLowLqiValueRf", adpLowLqiValueRf);
        writer.writeElementString("AdpHighLqiValueRf", adpHighLqiValueRf);
        writer.writeStartElement("AdpRoutingConfigurationRf");
        if (adpRoutingConfigurationRf != null) {
            for (GXDLMSHybridRoutingConfiguration entry : adpRoutingConfigurationRf) {
                writer.writeStartElement("Item");
                writer.writeElementString("Kq", entry.getKq());
                writer.writeElementString("Kh", entry.getKh());
                writer.writeElementString("Krt", entry.getKrt());
                writer.writeElementString("Kdc", entry.getKdc());
                writer.writeEndElement();
            }
        }
        writer.writeEndElement();
        writer.writeElementString("AdpUseBackupMedia", adpUseBackupMedia);
        if (getVersion() > 0) {
            writer.writeElementString("AdpWeakLqiValueRf", adpWeakLqiValueRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("AdpTrickleLqiThresholdLowRf", adpTrickleLqiThresholdLowRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("AdpDelayLowLqiRf", adpDelayLowLqiRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("AdpDelayHighLqiRf", adpDelayHighLqiRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("AdpRreqJitterLowLqiRf", adpRreqJitterLowLqiRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("AdpRreqJitterHighLqiRf", adpRreqJitterHighLqiRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("AdpClusterTrickleIRf", adpClusterTrickleIRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("AdpClusterTrickleKRf", adpClusterTrickleKRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("AdpClusterMinLqiRf", adpClusterMinLqiRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("AdpLastGasp", adpLastGasp);
        }
        if (getVersion() > 0) {
            writer.writeElementString("AdpProbingInterval", adpProbingInterval);
        }
        if (getVersion() > 0) {
            writer.writeElementString("AdpTrickleLqiThresholdHighRf", adpTrickleLqiThresholdHighRf);
        }
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
    }

}
