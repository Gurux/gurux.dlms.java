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
import gurux.dlms.GXBitString;
import gurux.dlms.GXByteBuffer;
import gurux.dlms.GXDLMSClient;
import gurux.dlms.GXDLMSSettings;
import gurux.dlms.ValueEventArgs;
import gurux.dlms.enums.DataType;
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.enums.ObjectType;
import gurux.dlms.internal.GXCommon;

/** Configures the G3 hybrid RF MAC and exposes typed, version-dependent RF neighbour information.
 * Instances are mutable and require external synchronization when shared.
 */
public class GXDLMSG3PlcHybridRfMacSetup extends GXDLMSObject implements IGXDLMSBase {

    /** Maximum RF CSMA backoff exponent; this must exceed the minimum exponent. */
    private short macMaxBeRf;

    /** Gets maximum RF CSMA backoff exponent; this must exceed the minimum exponent.
     * @return Maximum RF CSMA backoff exponent; this must exceed the minimum exponent.
     */
    public short getMacMaxBeRf() {
        return macMaxBeRf;
    }

    /** Sets maximum RF CSMA backoff exponent; this must exceed the minimum exponent.
     * @param value Maximum RF CSMA backoff exponent; this must exceed the minimum exponent.
     */
    public void setMacMaxBeRf(final short value) {
        macMaxBeRf = value;
    }

    /** Maximum number of RF channel-access backoff attempts. */
    private short macMaxCsmaBackoffsRf;

    /** Gets maximum number of RF channel-access backoff attempts.
     * @return Maximum number of RF channel-access backoff attempts.
     */
    public short getMacMaxCsmaBackoffsRf() {
        return macMaxCsmaBackoffsRf;
    }

    /** Sets maximum number of RF channel-access backoff attempts.
     * @param value Maximum number of RF channel-access backoff attempts.
     */
    public void setMacMaxCsmaBackoffsRf(final short value) {
        macMaxCsmaBackoffsRf = value;
    }

    /** Maximum number of RF frame retransmissions. */
    private short macMaxFrameRetriesRf;

    /** Gets maximum number of RF frame retransmissions.
     * @return Maximum number of RF frame retransmissions.
     */
    public short getMacMaxFrameRetriesRf() {
        return macMaxFrameRetriesRf;
    }

    /** Sets maximum number of RF frame retransmissions.
     * @param value Maximum number of RF frame retransmissions.
     */
    public void setMacMaxFrameRetriesRf(final short value) {
        macMaxFrameRetriesRf = value;
    }

    /** Minimum RF CSMA backoff exponent. */
    private short macMinBeRf;

    /** Gets minimum RF CSMA backoff exponent.
     * @return Minimum RF CSMA backoff exponent.
     */
    public short getMacMinBeRf() {
        return macMinBeRf;
    }

    /** Sets minimum RF CSMA backoff exponent.
     * @param value Minimum RF CSMA backoff exponent.
     */
    public void setMacMinBeRf(final short value) {
        macMinBeRf = value;
    }

    /** Outgoing RF MAC frame counter used for frame ciphering. */
    private long macFrameCounterRf;

    /** Gets outgoing RF MAC frame counter used for frame ciphering.
     * @return Outgoing RF MAC frame counter used for frame ciphering.
     */
    public long getMacFrameCounterRf() {
        return macFrameCounterRf;
    }

    /** Sets outgoing RF MAC frame counter used for frame ciphering.
     * @param value Outgoing RF MAC frame counter used for frame ciphering.
     */
    public void setMacFrameCounterRf(final long value) {
        macFrameCounterRf = value;
    }

    /** Retention time in seconds for RF source-address and sequence-number duplicate detection. */
    private short macDuplicateDetectionTtlRf;

    /** Gets retention time in seconds for RF source-address and sequence-number duplicate detection.
     * @return Retention time in seconds for RF source-address and sequence-number duplicate detection.
     */
    public short getMacDuplicateDetectionTtlRf() {
        return macDuplicateDetectionTtlRf;
    }

    /** Sets retention time in seconds for RF source-address and sequence-number duplicate detection.
     * @param value Retention time in seconds for RF source-address and sequence-number duplicate detection.
     */
    public void setMacDuplicateDetectionTtlRf(final short value) {
        macDuplicateDetectionTtlRf = value;
    }

    /** RF personal operating space entries for neighbouring devices. */
    private GXDLMSHybridRfPosEntry[] macPosTableRf;

    /** Gets rF personal operating space entries for neighbouring devices.
     * @return RF personal operating space entries for neighbouring devices.
     */
    public GXDLMSHybridRfPosEntry[] getMacPosTableRf() {
        return macPosTableRf;
    }

    /** Sets rF personal operating space entries for neighbouring devices.
     * @param value RF personal operating space entries for neighbouring devices.
     */
    public void setMacPosTableRf(final GXDLMSHybridRfPosEntry[] value) {
        macPosTableRf = value;
    }

    /** IEEE 802.15.4 RF operating mode identifier. */
    private short macOperatingModeRf;

    /** Gets iEEE 802.15.4 RF operating mode identifier.
     * @return IEEE 802.15.4 RF operating mode identifier.
     */
    public short getMacOperatingModeRf() {
        return macOperatingModeRf;
    }

    /** Sets iEEE 802.15.4 RF operating mode identifier.
     * @param value IEEE 802.15.4 RF operating mode identifier.
     */
    public void setMacOperatingModeRf(final short value) {
        macOperatingModeRf = value;
    }

    /** RF channel number used for scanning and data transmission. */
    private int macChannelNumberRf;

    /** Gets rF channel number used for scanning and data transmission.
     * @return RF channel number used for scanning and data transmission.
     */
    public int getMacChannelNumberRf() {
        return macChannelNumberRf;
    }

    /** Sets rF channel number used for scanning and data transmission.
     * @param value RF channel number used for scanning and data transmission.
     */
    public void setMacChannelNumberRf(final int value) {
        macChannelNumberRf = value;
    }

    /** Percentage of the permitted RF transmission time used in the current measurement window. */
    private short macDutyCycleUsageRf;

    /** Gets percentage of the permitted RF transmission time used in the current measurement window.
     * @return Percentage of the permitted RF transmission time used in the current measurement window.
     */
    public short getMacDutyCycleUsageRf() {
        return macDutyCycleUsageRf;
    }

    /** Sets percentage of the permitted RF transmission time used in the current measurement window.
     * @param value Percentage of the permitted RF transmission time used in the current measurement window.
     */
    public void setMacDutyCycleUsageRf(final short value) {
        macDutyCycleUsageRf = value;
    }

    /** Sliding-window RF duty-cycle measurement period, in seconds. */
    private int macDutyCyclePeriodRf;

    /** Gets sliding-window RF duty-cycle measurement period, in seconds.
     * @return Sliding-window RF duty-cycle measurement period, in seconds.
     */
    public int getMacDutyCyclePeriodRf() {
        return macDutyCyclePeriodRf;
    }

    /** Sets sliding-window RF duty-cycle measurement period, in seconds.
     * @param value Sliding-window RF duty-cycle measurement period, in seconds.
     */
    public void setMacDutyCyclePeriodRf(final int value) {
        macDutyCyclePeriodRf = value;
    }

    /** Permitted RF transmission time within the measurement period, in seconds. */
    private int macDutyCycleLimitRf;

    /** Gets permitted RF transmission time within the measurement period, in seconds.
     * @return Permitted RF transmission time within the measurement period, in seconds.
     */
    public int getMacDutyCycleLimitRf() {
        return macDutyCycleLimitRf;
    }

    /** Sets permitted RF transmission time within the measurement period, in seconds.
     * @param value Permitted RF transmission time within the measurement period, in seconds.
     */
    public void setMacDutyCycleLimitRf(final int value) {
        macDutyCycleLimitRf = value;
    }

    /** RF duty-cycle percentage at which transmissions are stopped. */
    private short macDutyCycleThresholdRf;

    /** Gets rF duty-cycle percentage at which transmissions are stopped.
     * @return RF duty-cycle percentage at which transmissions are stopped.
     */
    public short getMacDutyCycleThresholdRf() {
        return macDutyCycleThresholdRf;
    }

    /** Sets rF duty-cycle percentage at which transmissions are stopped.
     * @param value RF duty-cycle percentage at which transmissions are stopped.
     */
    public void setMacDutyCycleThresholdRf(final short value) {
        macDutyCycleThresholdRf = value;
    }

    /** Whether RF physical-layer transmission and reception are disabled. */
    private boolean macDisablePhyRf;

    /** Gets whether RF physical-layer transmission and reception are disabled.
     * @return Whether RF physical-layer transmission and reception are disabled.
     */
    public boolean isMacDisablePhyRf() {
        return macDisablePhyRf;
    }

    /** Sets whether RF physical-layer transmission and reception are disabled.
     * @param value Whether RF physical-layer transmission and reception are disabled.
     */
    public void setMacDisablePhyRf(final boolean value) {
        macDisablePhyRf = value;
    }

    /** IEEE 802.15.4 frequency-band enumeration value. */
    private short macFrequencyBandRf;

    /** Gets iEEE 802.15.4 frequency-band enumeration value.
     * @return IEEE 802.15.4 frequency-band enumeration value.
     */
    public short getMacFrequencyBandRf() {
        return macFrequencyBandRf;
    }

    /** Sets iEEE 802.15.4 frequency-band enumeration value.
     * @param value IEEE 802.15.4 frequency-band enumeration value.
     */
    public void setMacFrequencyBandRf(final short value) {
        macFrequencyBandRf = value;
    }

    /** Attenuation in decibels applied to all RF transmissions. */
    private short macTransmitAttenRf;

    /** Gets attenuation in decibels applied to all RF transmissions.
     * @return Attenuation in decibels applied to all RF transmissions.
     */
    public short getMacTransmitAttenRf() {
        return macTransmitAttenRf;
    }

    /** Sets attenuation in decibels applied to all RF transmissions.
     * @param value Attenuation in decibels applied to all RF transmissions.
     */
    public void setMacTransmitAttenRf(final short value) {
        macTransmitAttenRf = value;
    }

    /** Maximum RF transmit-power adjustment in decibels per adaptation step. */
    private short macAdaptivePowerStepRf;

    /** Gets maximum RF transmit-power adjustment in decibels per adaptation step.
     * @return Maximum RF transmit-power adjustment in decibels per adaptation step.
     */
    public short getMacAdaptivePowerStepRf() {
        return macAdaptivePowerStepRf;
    }

    /** Sets maximum RF transmit-power adjustment in decibels per adaptation step.
     * @param value Maximum RF transmit-power adjustment in decibels per adaptation step.
     */
    public void setMacAdaptivePowerStepRf(final short value) {
        macAdaptivePowerStepRf = value;
    }

    /** Reverse LQI threshold above which RF transmit power is reduced; 255 disables the threshold. */
    private short macAdaptivePowerHighBoundRf;

    /** Gets reverse LQI threshold above which RF transmit power is reduced; 255 disables the threshold.
     * @return Reverse LQI threshold above which RF transmit power is reduced; 255 disables the threshold.
     */
    public short getMacAdaptivePowerHighBoundRf() {
        return macAdaptivePowerHighBoundRf;
    }

    /** Sets reverse LQI threshold above which RF transmit power is reduced; 255 disables the threshold.
     * @param value Reverse LQI threshold above which RF transmit power is reduced; 255 disables the threshold.
     */
    public void setMacAdaptivePowerHighBoundRf(final short value) {
        macAdaptivePowerHighBoundRf = value;
    }

    /** Reverse LQI threshold below which RF transmit power is increased; zero disables the threshold. */
    private short macAdaptivePowerLowBoundRf;

    /** Gets reverse LQI threshold below which RF transmit power is increased; zero disables the threshold.
     * @return Reverse LQI threshold below which RF transmit power is increased; zero disables the threshold.
     */
    public short getMacAdaptivePowerLowBoundRf() {
        return macAdaptivePowerLowBoundRf;
    }

    /** Sets reverse LQI threshold below which RF transmit power is increased; zero disables the threshold.
     * @param value Reverse LQI threshold below which RF transmit power is increased; zero disables the threshold.
     */
    public void setMacAdaptivePowerLowBoundRf(final short value) {
        macAdaptivePowerLowBoundRf = value;
    }

    /** Number of recently refreshed RF neighbours above the low trickle LQI threshold. */
    private int macPosRecentEntriesRf;

    /** Gets number of recently refreshed RF neighbours above the low trickle LQI threshold.
     * @return Number of recently refreshed RF neighbours above the low trickle LQI threshold.
     */
    public int getMacPosRecentEntriesRf() {
        return macPosRecentEntriesRf;
    }

    /** Sets number of recently refreshed RF neighbours above the low trickle LQI threshold.
     * @param value Number of recently refreshed RF neighbours above the low trickle LQI threshold.
     */
    public void setMacPosRecentEntriesRf(final int value) {
        macPosRecentEntriesRf = value;
    }

    /** Frequency-hopping control flag as specified by the G3 hybrid RF MAC PIB. */
    private boolean macHoppingEnabledRf;

    /** Gets frequency-hopping control flag as specified by the G3 hybrid RF MAC PIB.
     * @return Frequency-hopping control flag as specified by the G3 hybrid RF MAC PIB.
     */
    public boolean isMacHoppingEnabledRf() {
        return macHoppingEnabledRf;
    }

    /** Sets frequency-hopping control flag as specified by the G3 hybrid RF MAC PIB.
     * @param value Frequency-hopping control flag as specified by the G3 hybrid RF MAC PIB.
     */
    public void setMacHoppingEnabledRf(final boolean value) {
        macHoppingEnabledRf = value;
    }

    /** Time in milliseconds between the start of consecutive RF broadcast slots. */
    private int macBroadcastIntervalDurationRf;

    /** Gets time in milliseconds between the start of consecutive RF broadcast slots.
     * @return Time in milliseconds between the start of consecutive RF broadcast slots.
     */
    public int getMacBroadcastIntervalDurationRf() {
        return macBroadcastIntervalDurationRf;
    }

    /** Sets time in milliseconds between the start of consecutive RF broadcast slots.
     * @param value Time in milliseconds between the start of consecutive RF broadcast slots.
     */
    public void setMacBroadcastIntervalDurationRf(final int value) {
        macBroadcastIntervalDurationRf = value;
    }

    /** Duration of an RF broadcast slot, in milliseconds. */
    private short macBroadcastSlotDurationRf;

    /** Gets duration of an RF broadcast slot, in milliseconds.
     * @return Duration of an RF broadcast slot, in milliseconds.
     */
    public short getMacBroadcastSlotDurationRf() {
        return macBroadcastSlotDurationRf;
    }

    /** Sets duration of an RF broadcast slot, in milliseconds.
     * @param value Duration of an RF broadcast slot, in milliseconds.
     */
    public void setMacBroadcastSlotDurationRf(final short value) {
        macBroadcastSlotDurationRf = value;
    }

    /** Duration of an RF unicast slot, in milliseconds. */
    private short macUnicastSlotDurationRf;

    /** Gets duration of an RF unicast slot, in milliseconds.
     * @return Duration of an RF unicast slot, in milliseconds.
     */
    public short getMacUnicastSlotDurationRf() {
        return macUnicastSlotDurationRf;
    }

    /** Sets duration of an RF unicast slot, in milliseconds.
     * @param value Duration of an RF unicast slot, in milliseconds.
     */
    public void setMacUnicastSlotDurationRf(final short value) {
        macUnicastSlotDurationRf = value;
    }

    /** 129-bit channel availability map, with one bit for each numbered RF channel. */
    private String macExtendedBitmapRf;

    /** Gets 129-bit channel availability map, with one bit for each numbered RF channel.
     * @return 129-bit channel availability map, with one bit for each numbered RF channel.
     */
    public String getMacExtendedBitmapRf() {
        return macExtendedBitmapRf;
    }

    /** Sets 129-bit channel availability map, with one bit for each numbered RF channel.
     * @param value 129-bit channel availability map, with one bit for each numbered RF channel.
     */
    public void setMacExtendedBitmapRf(final String value) {
        macExtendedBitmapRf = value;
    }

    /** RF beacon randomization window, in milliseconds. */
    private int macBeaconRandomizationWindowLengthRf;

    /** Gets rF beacon randomization window, in milliseconds.
     * @return RF beacon randomization window, in milliseconds.
     */
    public int getMacBeaconRandomizationWindowLengthRf() {
        return macBeaconRandomizationWindowLengthRf;
    }

    /** Sets rF beacon randomization window, in milliseconds.
     * @param value RF beacon randomization window, in milliseconds.
     */
    public void setMacBeaconRandomizationWindowLengthRf(final int value) {
        macBeaconRandomizationWindowLengthRf = value;
    }

    /** Additional RF channel listening time after beacon randomization, in milliseconds. */
    private short macAdditionalChannelScanTimeRf;

    /** Gets additional RF channel listening time after beacon randomization, in milliseconds.
     * @return Additional RF channel listening time after beacon randomization, in milliseconds.
     */
    public short getMacAdditionalChannelScanTimeRf() {
        return macAdditionalChannelScanTimeRf;
    }

    /** Sets additional RF channel listening time after beacon randomization, in milliseconds.
     * @param value Additional RF channel listening time after beacon randomization, in milliseconds.
     */
    public void setMacAdditionalChannelScanTimeRf(final short value) {
        macAdditionalChannelScanTimeRf = value;
    }

    /** Maximum number of retries following a clear-channel-assessment failure. */
    private short macMaxCcaAttemptsRetriesRf;

    /** Gets maximum number of retries following a clear-channel-assessment failure.
     * @return Maximum number of retries following a clear-channel-assessment failure.
     */
    public short getMacMaxCcaAttemptsRetriesRf() {
        return macMaxCcaAttemptsRetriesRf;
    }

    /** Sets maximum number of retries following a clear-channel-assessment failure.
     * @param value Maximum number of retries following a clear-channel-assessment failure.
     */
    public void setMacMaxCcaAttemptsRetriesRf(final short value) {
        macMaxCcaAttemptsRetriesRf = value;
    }

    /** Minimum interval between transmissions on the same RF channel, in milliseconds. */
    private int macMinInterTxIntervalRf;

    /** Gets minimum interval between transmissions on the same RF channel, in milliseconds.
     * @return Minimum interval between transmissions on the same RF channel, in milliseconds.
     */
    public int getMacMinInterTxIntervalRf() {
        return macMinInterTxIntervalRf;
    }

    /** Sets minimum interval between transmissions on the same RF channel, in milliseconds.
     * @param value Minimum interval between transmissions on the same RF channel, in milliseconds.
     */
    public void setMacMinInterTxIntervalRf(final int value) {
        macMinInterTxIntervalRf = value;
    }

    /** Initial RF frame retransmission delay, in milliseconds. */
    private int macInitialRetryTimeRf;

    /** Gets initial RF frame retransmission delay, in milliseconds.
     * @return Initial RF frame retransmission delay, in milliseconds.
     */
    public int getMacInitialRetryTimeRf() {
        return macInitialRetryTimeRf;
    }

    /** Sets initial RF frame retransmission delay, in milliseconds.
     * @param value Initial RF frame retransmission delay, in milliseconds.
     */
    public void setMacInitialRetryTimeRf(final int value) {
        macInitialRetryTimeRf = value;
    }

    /** Maximum RF frame retransmission delay, in milliseconds. */
    private int macMaximumRetryTimeRf;

    /** Gets maximum RF frame retransmission delay, in milliseconds.
     * @return Maximum RF frame retransmission delay, in milliseconds.
     */
    public int getMacMaximumRetryTimeRf() {
        return macMaximumRetryTimeRf;
    }

    /** Sets maximum RF frame retransmission delay, in milliseconds.
     * @param value Maximum RF frame retransmission delay, in milliseconds.
     */
    public void setMacMaximumRetryTimeRf(final int value) {
        macMaximumRetryTimeRf = value;
    }

    /** Maximum absolute local clock drift in parts per million; 255 means unspecified. */
    private short macMaxClockDriftRf;

    /** Gets maximum absolute local clock drift in parts per million; 255 means unspecified.
     * @return Maximum absolute local clock drift in parts per million; 255 means unspecified.
     */
    public short getMacMaxClockDriftRf() {
        return macMaxClockDriftRf;
    }

    /** Sets maximum absolute local clock drift in parts per million; 255 means unspecified.
     * @param value Maximum absolute local clock drift in parts per million; 255 means unspecified.
     */
    public void setMacMaxClockDriftRf(final short value) {
        macMaxClockDriftRf = value;
    }

    /** Short address used to calculate the device frequency-hopping unicast channel. */
    private int macFhUnicastScheduleAddressRf;

    /** Gets short address used to calculate the device frequency-hopping unicast channel.
     * @return Short address used to calculate the device frequency-hopping unicast channel.
     */
    public int getMacFhUnicastScheduleAddressRf() {
        return macFhUnicastScheduleAddressRf;
    }

    /** Sets short address used to calculate the device frequency-hopping unicast channel.
     * @param value Short address used to calculate the device frequency-hopping unicast channel.
     */
    public void setMacFhUnicastScheduleAddressRf(final int value) {
        macFhUnicastScheduleAddressRf = value;
    }

    /** Current frequency-hopping unicast slot number. */
    private int macFhUnicastSlotNumberRf;

    /** Gets current frequency-hopping unicast slot number.
     * @return Current frequency-hopping unicast slot number.
     */
    public int getMacFhUnicastSlotNumberRf() {
        return macFhUnicastSlotNumberRf;
    }

    /** Sets current frequency-hopping unicast slot number.
     * @param value Current frequency-hopping unicast slot number.
     */
    public void setMacFhUnicastSlotNumberRf(final int value) {
        macFhUnicastSlotNumberRf = value;
    }

    /** Offset from the start of the current unicast slot, in milliseconds. */
    private short macFhUnicastOffsetRf;

    /** Gets offset from the start of the current unicast slot, in milliseconds.
     * @return Offset from the start of the current unicast slot, in milliseconds.
     */
    public short getMacFhUnicastOffsetRf() {
        return macFhUnicastOffsetRf;
    }

    /** Sets offset from the start of the current unicast slot, in milliseconds.
     * @param value Offset from the start of the current unicast slot, in milliseconds.
     */
    public void setMacFhUnicastOffsetRf(final short value) {
        macFhUnicastOffsetRf = value;
    }

    /** Minimum guard time used by the RF frequency-hopping mechanism, in milliseconds. */
    private short macMinGuardTimeRf;

    /** Gets minimum guard time used by the RF frequency-hopping mechanism, in milliseconds.
     * @return Minimum guard time used by the RF frequency-hopping mechanism, in milliseconds.
     */
    public short getMacMinGuardTimeRf() {
        return macMinGuardTimeRf;
    }

    /** Sets minimum guard time used by the RF frequency-hopping mechanism, in milliseconds.
     * @param value Minimum guard time used by the RF frequency-hopping mechanism, in milliseconds.
     */
    public void setMacMinGuardTimeRf(final short value) {
        macMinGuardTimeRf = value;
    }

    /** Maximum number of broadcast intervals to wait during RF broadcast resynchronization. */
    private short macMaxBcastResyncWaitUnitRf;

    /** Gets maximum number of broadcast intervals to wait during RF broadcast resynchronization.
     * @return Maximum number of broadcast intervals to wait during RF broadcast resynchronization.
     */
    public short getMacMaxBcastResyncWaitUnitRf() {
        return macMaxBcastResyncWaitUnitRf;
    }

    /** Sets maximum number of broadcast intervals to wait during RF broadcast resynchronization.
     * @param value Maximum number of broadcast intervals to wait during RF broadcast resynchronization.
     */
    public void setMacMaxBcastResyncWaitUnitRf(final short value) {
        macMaxBcastResyncWaitUnitRf = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSG3PlcHybridRfMacSetup() {
        this("0.0.29.4.0.255", 0);
    }

    /** Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSG3PlcHybridRfMacSetup(final String ln) {
        this(ln, 0);
    }

    /** Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSG3PlcHybridRfMacSetup(final String ln, final int sn) {
        super(ObjectType.G3_PLC_HYBRID_RF_MAC_SETUP, ln, sn);
        setVersion(1);
        macMaxBeRf = 8;
        macMaxCsmaBackoffsRf = 4;
        macMaxFrameRetriesRf = 3;
        macMinBeRf = 3;
        macFrameCounterRf = 0;
        macDuplicateDetectionTtlRf = 3;
        macPosTableRf = new GXDLMSHybridRfPosEntry[0];
        macOperatingModeRf = 1;
        macChannelNumberRf = 29;
        macDutyCycleUsageRf = 0;
        macDutyCyclePeriodRf = 3600;
        macDutyCycleLimitRf = 90;
        macDutyCycleThresholdRf = 90;
        macFrequencyBandRf = 4;
        macTransmitAttenRf = 0;
        macAdaptivePowerStepRf = 3;
        macAdaptivePowerHighBoundRf = 104;
        macAdaptivePowerLowBoundRf = 0;
        macBroadcastIntervalDurationRf = 400;
        macBroadcastSlotDurationRf = 100;
        macUnicastSlotDurationRf = 100;
        macExtendedBitmapRf = "111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111";
        macBeaconRandomizationWindowLengthRf = 12000;
        macAdditionalChannelScanTimeRf = 50;
        macMaxCcaAttemptsRetriesRf = 15;
        macMinInterTxIntervalRf = 0;
        macInitialRetryTimeRf = 50;
        macMaximumRetryTimeRf = 1000;
        macMaxClockDriftRf = 20;
        macFhUnicastScheduleAddressRf = 65535;
        macMinGuardTimeRf = 2;
        macMaxBcastResyncWaitUnitRf = 5;
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        Object[] values = new Object[] { getLogicalName(), macMaxBeRf, macMaxCsmaBackoffsRf, macMaxFrameRetriesRf, macMinBeRf, macFrameCounterRf, macDuplicateDetectionTtlRf, macPosTableRf, macOperatingModeRf, macChannelNumberRf, macDutyCycleUsageRf, macDutyCyclePeriodRf, macDutyCycleLimitRf, macDutyCycleThresholdRf, macDisablePhyRf, macFrequencyBandRf, macTransmitAttenRf, macAdaptivePowerStepRf, macAdaptivePowerHighBoundRf, macAdaptivePowerLowBoundRf, macPosRecentEntriesRf, macHoppingEnabledRf, macBroadcastIntervalDurationRf, macBroadcastSlotDurationRf, macUnicastSlotDurationRf, macExtendedBitmapRf, macBeaconRandomizationWindowLengthRf, macAdditionalChannelScanTimeRf, macMaxCcaAttemptsRetriesRf, macMinInterTxIntervalRf, macInitialRetryTimeRf, macMaximumRetryTimeRf, macMaxClockDriftRf, macFhUnicastScheduleAddressRf, macFhUnicastSlotNumberRf, macFhUnicastOffsetRf, macMinGuardTimeRf, macMaxBcastResyncWaitUnitRf };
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
        return getVersion() == 0 ? 15 : 38;
    }

    /** {@inheritDoc} */
    @Override
    public int getMethodCount() {
        return 1;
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
        String[] names = new String[] { PlcObjectResources.get("LogicalName"), PlcObjectResources.get("MacMaxBeRf"), PlcObjectResources.get("MacMaxCsmaBackoffsRf"), PlcObjectResources.get("MacMaxFrameRetriesRf"), PlcObjectResources.get("MacMinBeRf"), PlcObjectResources.get("MacFrameCounterRf"), PlcObjectResources.get("MacDuplicateDetectionTtlRf"), PlcObjectResources.get("MacPosTableRf"), PlcObjectResources.get("MacOperatingModeRf"), PlcObjectResources.get("MacChannelNumberRf"), PlcObjectResources.get("MacDutyCycleUsageRf"), PlcObjectResources.get("MacDutyCyclePeriodRf"), PlcObjectResources.get("MacDutyCycleLimitRf"), PlcObjectResources.get("MacDutyCycleThresholdRf"), PlcObjectResources.get("MacDisablePhyRf"), PlcObjectResources.get("MacFrequencyBandRf"), PlcObjectResources.get("MacTransmitAttenRf"), PlcObjectResources.get("MacAdaptivePowerStepRf"), PlcObjectResources.get("MacAdaptivePowerHighBoundRf"), PlcObjectResources.get("MacAdaptivePowerLowBoundRf"), PlcObjectResources.get("MacPosRecentEntriesRf"), PlcObjectResources.get("MacHoppingEnabledRf"), PlcObjectResources.get("MacBroadcastIntervalDurationRf"), PlcObjectResources.get("MacBroadcastSlotDurationRf"), PlcObjectResources.get("MacUnicastSlotDurationRf"), PlcObjectResources.get("MacExtendedBitmapRf"), PlcObjectResources.get("MacBeaconRandomizationWindowLengthRf"), PlcObjectResources.get("MacAdditionalChannelScanTimeRf"), PlcObjectResources.get("MacMaxCcaAttemptsRetriesRf"), PlcObjectResources.get("MacMinInterTxIntervalRf"), PlcObjectResources.get("MacInitialRetryTimeRf"), PlcObjectResources.get("MacMaximumRetryTimeRf"), PlcObjectResources.get("MacMaxClockDriftRf"), PlcObjectResources.get("MacFhUnicastScheduleAddressRf"), PlcObjectResources.get("MacFhUnicastSlotNumberRf"), PlcObjectResources.get("MacFhUnicastOffsetRf"), PlcObjectResources.get("MacMinGuardTimeRf"), PlcObjectResources.get("MacMaxBcastResyncWaitUnitRf") };
        return java.util.Arrays.copyOf(names, getAttributeCount());
    }

    /** {@inheritDoc} */
    @Override
    public String[] getMethodNames() {
        return getMethodCount() == 0 ? new String[0] : new String[] { PlcObjectResources.get("GetPosTableEntry") };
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
            return DataType.UINT8;
        case 3:
            return DataType.UINT8;
        case 4:
            return DataType.UINT8;
        case 5:
            return DataType.UINT8;
        case 6:
            return DataType.UINT32;
        case 8:
            return DataType.ARRAY;
        case 9:
            return DataType.UINT8;
        case 10:
            return DataType.UINT16;
        case 11:
            return DataType.UINT8;
        case 12:
            return DataType.UINT16;
        case 13:
            return DataType.UINT16;
        case 14:
            return DataType.UINT8;
        case 15:
            return DataType.BOOLEAN;
        case 16:
            return DataType.ENUM;
        case 17:
            return DataType.UINT8;
        case 18:
            return DataType.UINT8;
        case 19:
            return DataType.UINT8;
        case 20:
            return DataType.UINT8;
        case 21:
            return DataType.UINT16;
        case 22:
            return DataType.BOOLEAN;
        case 23:
            return DataType.UINT16;
        case 24:
            return DataType.UINT8;
        case 25:
            return DataType.UINT8;
        case 26:
            return DataType.BITSTRING;
        case 27:
            return DataType.UINT16;
        case 28:
            return DataType.UINT8;
        case 29:
            return DataType.UINT8;
        case 30:
            return DataType.UINT16;
        case 31:
            return DataType.UINT16;
        case 32:
            return DataType.UINT16;
        case 33:
            return DataType.UINT8;
        case 34:
            return DataType.UINT16;
        case 35:
            return DataType.UINT16;
        case 36:
            return DataType.UINT8;
        case 37:
            return DataType.UINT8;
        case 38:
            return DataType.UINT8;
        case 7:
            return getVersion() == 0 ? DataType.BITSTRING : DataType.UINT8;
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
            return macMaxBeRf;
        case 3:
            return macMaxCsmaBackoffsRf;
        case 4:
            return macMaxFrameRetriesRf;
        case 5:
            return macMinBeRf;
        case 6:
            return macFrameCounterRf;
        case 7:
            return getVersion() == 0 ? new GXBitString(macDuplicateDetectionTtlRf, 8) : macDuplicateDetectionTtlRf;
        case 8:
            e.setByteArray(true);
            return encodeMacPosTableRf(settings, macPosTableRf);
        case 9:
            return macOperatingModeRf;
        case 10:
            return macChannelNumberRf;
        case 11:
            return macDutyCycleUsageRf;
        case 12:
            return macDutyCyclePeriodRf;
        case 13:
            return macDutyCycleLimitRf;
        case 14:
            return macDutyCycleThresholdRf;
        case 15:
            return macDisablePhyRf;
        case 16:
            return macFrequencyBandRf;
        case 17:
            return macTransmitAttenRf;
        case 18:
            return macAdaptivePowerStepRf;
        case 19:
            return macAdaptivePowerHighBoundRf;
        case 20:
            return macAdaptivePowerLowBoundRf;
        case 21:
            return macPosRecentEntriesRf;
        case 22:
            return macHoppingEnabledRf;
        case 23:
            return macBroadcastIntervalDurationRf;
        case 24:
            return macBroadcastSlotDurationRf;
        case 25:
            return macUnicastSlotDurationRf;
        case 26:
            return macExtendedBitmapRf;
        case 27:
            return macBeaconRandomizationWindowLengthRf;
        case 28:
            return macAdditionalChannelScanTimeRf;
        case 29:
            return macMaxCcaAttemptsRetriesRf;
        case 30:
            return macMinInterTxIntervalRf;
        case 31:
            return macInitialRetryTimeRf;
        case 32:
            return macMaximumRetryTimeRf;
        case 33:
            return macMaxClockDriftRf;
        case 34:
            return macFhUnicastScheduleAddressRf;
        case 35:
            return macFhUnicastSlotNumberRf;
        case 36:
            return macFhUnicastOffsetRf;
        case 37:
            return macMinGuardTimeRf;
        case 38:
            return macMaxBcastResyncWaitUnitRf;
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
            macMaxBeRf = ((Number) e.getValue()).shortValue();
            break;
        case 3:
            macMaxCsmaBackoffsRf = ((Number) e.getValue()).shortValue();
            break;
        case 4:
            macMaxFrameRetriesRf = ((Number) e.getValue()).shortValue();
            break;
        case 5:
            macMinBeRf = ((Number) e.getValue()).shortValue();
            break;
        case 6:
            macFrameCounterRf = ((Number) e.getValue()).longValue();
            break;
        case 7:
            macDuplicateDetectionTtlRf = e.getValue() instanceof GXBitString ? (short) ((GXBitString) e.getValue()).toInteger() : ((Number) e.getValue()).shortValue();
            break;
        case 8:
            {
                List<GXDLMSHybridRfPosEntry> entries = new ArrayList<GXDLMSHybridRfPosEntry>();
                if (e.getValue() != null) {
                    for (Object value : PlcObjectResources.asList(e.getValue())) {
                        List<?> row = value instanceof List<?> ? (List<?>) value : java.util.Arrays.asList((Object[]) value);
                        if (row.size() != (getVersion() == 0 ? 7 : 12)) {
                            e.setError(ErrorCode.UNMATCHED_TYPE);
                            return;
                        }
                        GXDLMSHybridRfPosEntry entry = new GXDLMSHybridRfPosEntry();
                        entry.setShortAddress(((Number) row.get(0)).intValue());
                        entry.setForwardLqi(((Number) row.get(1)).shortValue());
                        entry.setReverseLqi(((Number) row.get(2)).shortValue());
                        entry.setDutyCycle(((Number) row.get(3)).shortValue());
                        entry.setForwardTxPowerOffset(((Number) row.get(4)).shortValue());
                        entry.setReverseTxPowerOffset(((Number) row.get(5)).shortValue());
                        entry.setPosValidTime(((Number) row.get(6)).shortValue());
                        if (getVersion() > 0) {
                            entry.setSlotNumber(((Number) row.get(7)).intValue());
                        }
                        if (getVersion() > 0) {
                            entry.setOffset(((Number) row.get(8)).shortValue());
                        }
                        if (getVersion() > 0) {
                            entry.setClockDrift(((Number) row.get(9)).shortValue());
                        }
                        if (getVersion() > 0) {
                            entry.setTimingAccuracy(((Number) row.get(10)).shortValue());
                        }
                        if (getVersion() > 0) {
                            entry.setReverseLqiValidTime(((Number) row.get(11)).shortValue());
                        }
                        entries.add(entry);
                    }
                }
                macPosTableRf = entries.toArray(new GXDLMSHybridRfPosEntry[entries.size()]);
                break;
            }
        case 9:
            macOperatingModeRf = ((Number) e.getValue()).shortValue();
            break;
        case 10:
            macChannelNumberRf = ((Number) e.getValue()).intValue();
            break;
        case 11:
            macDutyCycleUsageRf = ((Number) e.getValue()).shortValue();
            break;
        case 12:
            macDutyCyclePeriodRf = ((Number) e.getValue()).intValue();
            break;
        case 13:
            macDutyCycleLimitRf = ((Number) e.getValue()).intValue();
            break;
        case 14:
            macDutyCycleThresholdRf = ((Number) e.getValue()).shortValue();
            break;
        case 15:
            macDisablePhyRf = (Boolean) e.getValue();
            break;
        case 16:
            macFrequencyBandRf = ((Number) e.getValue()).shortValue();
            break;
        case 17:
            macTransmitAttenRf = ((Number) e.getValue()).shortValue();
            break;
        case 18:
            macAdaptivePowerStepRf = ((Number) e.getValue()).shortValue();
            break;
        case 19:
            macAdaptivePowerHighBoundRf = ((Number) e.getValue()).shortValue();
            break;
        case 20:
            macAdaptivePowerLowBoundRf = ((Number) e.getValue()).shortValue();
            break;
        case 21:
            macPosRecentEntriesRf = ((Number) e.getValue()).intValue();
            break;
        case 22:
            macHoppingEnabledRf = (Boolean) e.getValue();
            break;
        case 23:
            macBroadcastIntervalDurationRf = ((Number) e.getValue()).intValue();
            break;
        case 24:
            macBroadcastSlotDurationRf = ((Number) e.getValue()).shortValue();
            break;
        case 25:
            macUnicastSlotDurationRf = ((Number) e.getValue()).shortValue();
            break;
        case 26:
            macExtendedBitmapRf = e.getValue().toString();
            break;
        case 27:
            macBeaconRandomizationWindowLengthRf = ((Number) e.getValue()).intValue();
            break;
        case 28:
            macAdditionalChannelScanTimeRf = ((Number) e.getValue()).shortValue();
            break;
        case 29:
            macMaxCcaAttemptsRetriesRf = ((Number) e.getValue()).shortValue();
            break;
        case 30:
            macMinInterTxIntervalRf = ((Number) e.getValue()).intValue();
            break;
        case 31:
            macInitialRetryTimeRf = ((Number) e.getValue()).intValue();
            break;
        case 32:
            macMaximumRetryTimeRf = ((Number) e.getValue()).intValue();
            break;
        case 33:
            macMaxClockDriftRf = ((Number) e.getValue()).shortValue();
            break;
        case 34:
            macFhUnicastScheduleAddressRf = ((Number) e.getValue()).intValue();
            break;
        case 35:
            macFhUnicastSlotNumberRf = ((Number) e.getValue()).intValue();
            break;
        case 36:
            macFhUnicastOffsetRf = ((Number) e.getValue()).shortValue();
            break;
        case 37:
            macMinGuardTimeRf = ((Number) e.getValue()).shortValue();
            break;
        case 38:
            macMaxBcastResyncWaitUnitRf = ((Number) e.getValue()).shortValue();
            break;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            break;
        }
    }

    /** Encodes MacPosTableRf as an A-XDR array of structures.
     * @param settings Protocol encoding settings.
     * @param entries Table entries; null encodes an empty array.
     * @return Complete A-XDR array including the type tag.
     */
    private byte[] encodeMacPosTableRf(final GXDLMSSettings settings, final GXDLMSHybridRfPosEntry[] entries) {
        GXByteBuffer data = new GXByteBuffer();
        data.setUInt8(DataType.ARRAY.getValue());
        GXCommon.setObjectCount(entries == null ? 0 : entries.length, data);
        if (entries != null) {
            for (GXDLMSHybridRfPosEntry entry : entries) {
                data.setUInt8(DataType.STRUCTURE.getValue());
                GXCommon.setObjectCount(getVersion() == 0 ? 7 : 12, data);
                GXCommon.setData(settings, data, DataType.UINT16, entry.getShortAddress());
                GXCommon.setData(settings, data, DataType.UINT8, entry.getForwardLqi());
                GXCommon.setData(settings, data, DataType.UINT8, entry.getReverseLqi());
                GXCommon.setData(settings, data, DataType.UINT8, entry.getDutyCycle());
                GXCommon.setData(settings, data, DataType.UINT8, entry.getForwardTxPowerOffset());
                GXCommon.setData(settings, data, DataType.UINT8, entry.getReverseTxPowerOffset());
                GXCommon.setData(settings, data, DataType.UINT8, entry.getPosValidTime());
                if (getVersion() > 0) {
                    GXCommon.setData(settings, data, DataType.UINT16, entry.getSlotNumber());
                }
                if (getVersion() > 0) {
                    GXCommon.setData(settings, data, DataType.UINT8, entry.getOffset());
                }
                if (getVersion() > 0) {
                    GXCommon.setData(settings, data, DataType.UINT8, entry.getClockDrift());
                }
                if (getVersion() > 0) {
                    GXCommon.setData(settings, data, DataType.UINT8, entry.getTimingAccuracy());
                }
                if (getVersion() > 0) {
                    GXCommon.setData(settings, data, DataType.UINT8, entry.getReverseLqiValidTime());
                }
            }
        }
        return data.array();
    }

    /** Builds the POS entry lookup action request.
     * @param client Client that builds the request frames.
     * @param shortAddress Neighbour MAC short address.
     * @return Encoded action request frames.
     * @throws java.security.InvalidKeyException If a security key is invalid.
     * @throws java.security.NoSuchAlgorithmException If a security algorithm is unavailable.
     * @throws javax.crypto.NoSuchPaddingException If the padding algorithm is unavailable.
     * @throws java.security.InvalidAlgorithmParameterException If security parameters are invalid.
     * @throws javax.crypto.IllegalBlockSizeException If a cipher block is invalid.
     * @throws javax.crypto.BadPaddingException If cipher padding is invalid.
     * @throws java.security.SignatureException If signing fails.
     */
    public byte[][] getPosTableEntry(final GXDLMSClient client, final int shortAddress)
            throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException,
            javax.crypto.NoSuchPaddingException, java.security.InvalidAlgorithmParameterException,
            javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException, java.security.SignatureException {
        return client.method(this, 1, shortAddress, DataType.UINT16);
    }

    /** {@inheritDoc} */
    @Override
    public byte[] invoke(final GXDLMSSettings settings, final ValueEventArgs e) {
        if (e.getIndex() != 1 || getMethodCount() == 0) {
            e.setError(ErrorCode.READ_WRITE_DENIED);
            return null;
        }
        if (!(e.getParameters() instanceof Number)) {
            e.setError(ErrorCode.UNMATCHED_TYPE);
            return null;
        }
        int address = ((Number) e.getParameters()).intValue();
        List<GXDLMSHybridRfPosEntry> matches = new ArrayList<GXDLMSHybridRfPosEntry>();
        if (macPosTableRf != null) {
            for (GXDLMSHybridRfPosEntry entry : macPosTableRf) {
                if (entry.getShortAddress() == address) {
                    matches.add(entry);
                }
            }
        }
        return encodeMacPosTableRf(settings, matches.toArray(new GXDLMSHybridRfPosEntry[matches.size()]));
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        macMaxBeRf = (short) reader.readElementContentAsInt("MacMaxBeRf");
        macMaxCsmaBackoffsRf = (short) reader.readElementContentAsInt("MacMaxCsmaBackoffsRf");
        macMaxFrameRetriesRf = (short) reader.readElementContentAsInt("MacMaxFrameRetriesRf");
        macMinBeRf = (short) reader.readElementContentAsInt("MacMinBeRf");
        macFrameCounterRf = reader.readElementContentAsULong("MacFrameCounterRf");
        macDuplicateDetectionTtlRf = (short) reader.readElementContentAsInt("MacDuplicateDetectionTtlRf");
        List<GXDLMSHybridRfPosEntry> macPosTableRfEntries = new ArrayList<GXDLMSHybridRfPosEntry>();
        if (reader.isStartElement("MacPosTableRf", true)) {
            while (reader.isStartElement("Item", true)) {
                GXDLMSHybridRfPosEntry entry = new GXDLMSHybridRfPosEntry();
                entry.setShortAddress(reader.readElementContentAsInt("ShortAddress"));
                entry.setForwardLqi((short) reader.readElementContentAsInt("ForwardLqi"));
                entry.setReverseLqi((short) reader.readElementContentAsInt("ReverseLqi"));
                entry.setDutyCycle((short) reader.readElementContentAsInt("DutyCycle"));
                entry.setForwardTxPowerOffset((short) reader.readElementContentAsInt("ForwardTxPowerOffset"));
                entry.setReverseTxPowerOffset((short) reader.readElementContentAsInt("ReverseTxPowerOffset"));
                entry.setPosValidTime((short) reader.readElementContentAsInt("PosValidTime"));
                if (getVersion() > 0) {
                    entry.setSlotNumber(reader.readElementContentAsInt("SlotNumber"));
                }
                if (getVersion() > 0) {
                    entry.setOffset((short) reader.readElementContentAsInt("Offset"));
                }
                if (getVersion() > 0) {
                    entry.setClockDrift((short) reader.readElementContentAsInt("ClockDrift"));
                }
                if (getVersion() > 0) {
                    entry.setTimingAccuracy((short) reader.readElementContentAsInt("TimingAccuracy"));
                }
                if (getVersion() > 0) {
                    entry.setReverseLqiValidTime((short) reader.readElementContentAsInt("ReverseLqiValidTime"));
                }
                macPosTableRfEntries.add(entry);
            }
            reader.readEndElement("MacPosTableRf");
        }
        macPosTableRf = macPosTableRfEntries.toArray(new GXDLMSHybridRfPosEntry[macPosTableRfEntries.size()]);
        macOperatingModeRf = (short) reader.readElementContentAsInt("MacOperatingModeRf");
        macChannelNumberRf = reader.readElementContentAsInt("MacChannelNumberRf");
        macDutyCycleUsageRf = (short) reader.readElementContentAsInt("MacDutyCycleUsageRf");
        macDutyCyclePeriodRf = reader.readElementContentAsInt("MacDutyCyclePeriodRf");
        macDutyCycleLimitRf = reader.readElementContentAsInt("MacDutyCycleLimitRf");
        macDutyCycleThresholdRf = (short) reader.readElementContentAsInt("MacDutyCycleThresholdRf");
        macDisablePhyRf = reader.readElementContentAsInt("MacDisablePhyRf") != 0;
        if (getVersion() > 0) {
            macFrequencyBandRf = (short) reader.readElementContentAsInt("MacFrequencyBandRf");
        }
        if (getVersion() > 0) {
            macTransmitAttenRf = (short) reader.readElementContentAsInt("MacTransmitAttenRf");
        }
        if (getVersion() > 0) {
            macAdaptivePowerStepRf = (short) reader.readElementContentAsInt("MacAdaptivePowerStepRf");
        }
        if (getVersion() > 0) {
            macAdaptivePowerHighBoundRf = (short) reader.readElementContentAsInt("MacAdaptivePowerHighBoundRf");
        }
        if (getVersion() > 0) {
            macAdaptivePowerLowBoundRf = (short) reader.readElementContentAsInt("MacAdaptivePowerLowBoundRf");
        }
        if (getVersion() > 0) {
            macPosRecentEntriesRf = reader.readElementContentAsInt("MacPosRecentEntriesRf");
        }
        if (getVersion() > 0) {
            macHoppingEnabledRf = reader.readElementContentAsInt("MacHoppingEnabledRf") != 0;
        }
        if (getVersion() > 0) {
            macBroadcastIntervalDurationRf = reader.readElementContentAsInt("MacBroadcastIntervalDurationRf");
        }
        if (getVersion() > 0) {
            macBroadcastSlotDurationRf = (short) reader.readElementContentAsInt("MacBroadcastSlotDurationRf");
        }
        if (getVersion() > 0) {
            macUnicastSlotDurationRf = (short) reader.readElementContentAsInt("MacUnicastSlotDurationRf");
        }
        if (getVersion() > 0) {
            macExtendedBitmapRf = reader.readElementContentAsString("MacExtendedBitmapRf");
        }
        if (getVersion() > 0) {
            macBeaconRandomizationWindowLengthRf = reader.readElementContentAsInt("MacBeaconRandomizationWindowLengthRf");
        }
        if (getVersion() > 0) {
            macAdditionalChannelScanTimeRf = (short) reader.readElementContentAsInt("MacAdditionalChannelScanTimeRf");
        }
        if (getVersion() > 0) {
            macMaxCcaAttemptsRetriesRf = (short) reader.readElementContentAsInt("MacMaxCcaAttemptsRetriesRf");
        }
        if (getVersion() > 0) {
            macMinInterTxIntervalRf = reader.readElementContentAsInt("MacMinInterTxIntervalRf");
        }
        if (getVersion() > 0) {
            macInitialRetryTimeRf = reader.readElementContentAsInt("MacInitialRetryTimeRf");
        }
        if (getVersion() > 0) {
            macMaximumRetryTimeRf = reader.readElementContentAsInt("MacMaximumRetryTimeRf");
        }
        if (getVersion() > 0) {
            macMaxClockDriftRf = (short) reader.readElementContentAsInt("MacMaxClockDriftRf");
        }
        if (getVersion() > 0) {
            macFhUnicastScheduleAddressRf = reader.readElementContentAsInt("MacFhUnicastScheduleAddressRf");
        }
        if (getVersion() > 0) {
            macFhUnicastSlotNumberRf = reader.readElementContentAsInt("MacFhUnicastSlotNumberRf");
        }
        if (getVersion() > 0) {
            macFhUnicastOffsetRf = (short) reader.readElementContentAsInt("MacFhUnicastOffsetRf");
        }
        if (getVersion() > 0) {
            macMinGuardTimeRf = (short) reader.readElementContentAsInt("MacMinGuardTimeRf");
        }
        if (getVersion() > 0) {
            macMaxBcastResyncWaitUnitRf = (short) reader.readElementContentAsInt("MacMaxBcastResyncWaitUnitRf");
        }
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("MacMaxBeRf", macMaxBeRf);
        writer.writeElementString("MacMaxCsmaBackoffsRf", macMaxCsmaBackoffsRf);
        writer.writeElementString("MacMaxFrameRetriesRf", macMaxFrameRetriesRf);
        writer.writeElementString("MacMinBeRf", macMinBeRf);
        writer.writeElementString("MacFrameCounterRf", macFrameCounterRf);
        writer.writeElementString("MacDuplicateDetectionTtlRf", macDuplicateDetectionTtlRf);
        writer.writeStartElement("MacPosTableRf");
        if (macPosTableRf != null) {
            for (GXDLMSHybridRfPosEntry entry : macPosTableRf) {
                writer.writeStartElement("Item");
                writer.writeElementString("ShortAddress", entry.getShortAddress());
                writer.writeElementString("ForwardLqi", entry.getForwardLqi());
                writer.writeElementString("ReverseLqi", entry.getReverseLqi());
                writer.writeElementString("DutyCycle", entry.getDutyCycle());
                writer.writeElementString("ForwardTxPowerOffset", entry.getForwardTxPowerOffset());
                writer.writeElementString("ReverseTxPowerOffset", entry.getReverseTxPowerOffset());
                writer.writeElementString("PosValidTime", entry.getPosValidTime());
                if (getVersion() > 0) {
                    writer.writeElementString("SlotNumber", entry.getSlotNumber());
                }
                if (getVersion() > 0) {
                    writer.writeElementString("Offset", entry.getOffset());
                }
                if (getVersion() > 0) {
                    writer.writeElementString("ClockDrift", entry.getClockDrift());
                }
                if (getVersion() > 0) {
                    writer.writeElementString("TimingAccuracy", entry.getTimingAccuracy());
                }
                if (getVersion() > 0) {
                    writer.writeElementString("ReverseLqiValidTime", entry.getReverseLqiValidTime());
                }
                writer.writeEndElement();
            }
        }
        writer.writeEndElement();
        writer.writeElementString("MacOperatingModeRf", macOperatingModeRf);
        writer.writeElementString("MacChannelNumberRf", macChannelNumberRf);
        writer.writeElementString("MacDutyCycleUsageRf", macDutyCycleUsageRf);
        writer.writeElementString("MacDutyCyclePeriodRf", macDutyCyclePeriodRf);
        writer.writeElementString("MacDutyCycleLimitRf", macDutyCycleLimitRf);
        writer.writeElementString("MacDutyCycleThresholdRf", macDutyCycleThresholdRf);
        writer.writeElementString("MacDisablePhyRf", macDisablePhyRf);
        if (getVersion() > 0) {
            writer.writeElementString("MacFrequencyBandRf", macFrequencyBandRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacTransmitAttenRf", macTransmitAttenRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacAdaptivePowerStepRf", macAdaptivePowerStepRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacAdaptivePowerHighBoundRf", macAdaptivePowerHighBoundRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacAdaptivePowerLowBoundRf", macAdaptivePowerLowBoundRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacPosRecentEntriesRf", macPosRecentEntriesRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacHoppingEnabledRf", macHoppingEnabledRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacBroadcastIntervalDurationRf", macBroadcastIntervalDurationRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacBroadcastSlotDurationRf", macBroadcastSlotDurationRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacUnicastSlotDurationRf", macUnicastSlotDurationRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacExtendedBitmapRf", macExtendedBitmapRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacBeaconRandomizationWindowLengthRf", macBeaconRandomizationWindowLengthRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacAdditionalChannelScanTimeRf", macAdditionalChannelScanTimeRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacMaxCcaAttemptsRetriesRf", macMaxCcaAttemptsRetriesRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacMinInterTxIntervalRf", macMinInterTxIntervalRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacInitialRetryTimeRf", macInitialRetryTimeRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacMaximumRetryTimeRf", macMaximumRetryTimeRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacMaxClockDriftRf", macMaxClockDriftRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacFhUnicastScheduleAddressRf", macFhUnicastScheduleAddressRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacFhUnicastSlotNumberRf", macFhUnicastSlotNumberRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacFhUnicastOffsetRf", macFhUnicastOffsetRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacMinGuardTimeRf", macMinGuardTimeRf);
        }
        if (getVersion() > 0) {
            writer.writeElementString("MacMaxBcastResyncWaitUnitRf", macMaxBcastResyncWaitUnitRf);
        }
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
    }

}
