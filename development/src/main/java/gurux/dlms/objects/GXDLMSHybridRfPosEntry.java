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

/** Describes one RF neighbour, including link quality, power adaptation, and hopping timing. */
public class GXDLMSHybridRfPosEntry {

    /** Creates a mutable protocol table entry. */
    public GXDLMSHybridRfPosEntry() {
    }

    /** MAC short address identifying the neighbouring node. */
    private int shortAddress;

    /** Gets mAC short address identifying the neighbouring node.
     * @return MAC short address identifying the neighbouring node.
     */
    public int getShortAddress() {
        return shortAddress;
    }

    /** Sets mAC short address identifying the neighbouring node.
     * @param value MAC short address identifying the neighbouring node.
     */
    public void setShortAddress(final int value) {
        shortAddress = value;
    }

    /** Smoothed link quality measured from packets received from this neighbour. */
    private short forwardLqi;

    /** Gets smoothed link quality measured from packets received from this neighbour.
     * @return Smoothed link quality measured from packets received from this neighbour.
     */
    public short getForwardLqi() {
        return forwardLqi;
    }

    /** Sets smoothed link quality measured from packets received from this neighbour.
     * @param value Smoothed link quality measured from packets received from this neighbour.
     */
    public void setForwardLqi(final short value) {
        forwardLqi = value;
    }

    /** Smoothed reverse link quality reported by the neighbour; 255 means not measured. */
    private short reverseLqi;

    /** Gets smoothed reverse link quality reported by the neighbour; 255 means not measured.
     * @return Smoothed reverse link quality reported by the neighbour; 255 means not measured.
     */
    public short getReverseLqi() {
        return reverseLqi;
    }

    /** Sets smoothed reverse link quality reported by the neighbour; 255 means not measured.
     * @param value Smoothed reverse link quality reported by the neighbour; 255 means not measured.
     */
    public void setReverseLqi(final short value) {
        reverseLqi = value;
    }

    /** Last duty-cycle usage percentage reported by the neighbour. */
    private short dutyCycle;

    /** Gets last duty-cycle usage percentage reported by the neighbour.
     * @return Last duty-cycle usage percentage reported by the neighbour.
     */
    public short getDutyCycle() {
        return dutyCycle;
    }

    /** Sets last duty-cycle usage percentage reported by the neighbour.
     * @param value Last duty-cycle usage percentage reported by the neighbour.
     */
    public void setDutyCycle(final short value) {
        dutyCycle = value;
    }

    /** Transmit-power reduction in decibels for transmissions to this neighbour. */
    private short forwardTxPowerOffset;

    /** Gets transmit-power reduction in decibels for transmissions to this neighbour.
     * @return Transmit-power reduction in decibels for transmissions to this neighbour.
     */
    public short getForwardTxPowerOffset() {
        return forwardTxPowerOffset;
    }

    /** Sets transmit-power reduction in decibels for transmissions to this neighbour.
     * @param value Transmit-power reduction in decibels for transmissions to this neighbour.
     */
    public void setForwardTxPowerOffset(final short value) {
        forwardTxPowerOffset = value;
    }

    /** Transmit-power reduction in decibels reported for transmissions from this neighbour. */
    private short reverseTxPowerOffset;

    /** Gets transmit-power reduction in decibels reported for transmissions from this neighbour.
     * @return Transmit-power reduction in decibels reported for transmissions from this neighbour.
     */
    public short getReverseTxPowerOffset() {
        return reverseTxPowerOffset;
    }

    /** Sets transmit-power reduction in decibels reported for transmissions from this neighbour.
     * @param value Transmit-power reduction in decibels reported for transmissions from this neighbour.
     */
    public void setReverseTxPowerOffset(final short value) {
        reverseTxPowerOffset = value;
    }

    /** Remaining validity of this RF neighbour entry, in minutes. */
    private short posValidTime;

    /** Gets remaining validity of this RF neighbour entry, in minutes.
     * @return Remaining validity of this RF neighbour entry, in minutes.
     */
    public short getPosValidTime() {
        return posValidTime;
    }

    /** Sets remaining validity of this RF neighbour entry, in minutes.
     * @param value Remaining validity of this RF neighbour entry, in minutes.
     */
    public void setPosValidTime(final short value) {
        posValidTime = value;
    }

    /** Current hopping slot number computed for this neighbour. */
    private int slotNumber;

    /** Gets current hopping slot number computed for this neighbour.
     * @return Current hopping slot number computed for this neighbour.
     */
    public int getSlotNumber() {
        return slotNumber;
    }

    /** Sets current hopping slot number computed for this neighbour.
     * @param value Current hopping slot number computed for this neighbour.
     */
    public void setSlotNumber(final int value) {
        slotNumber = value;
    }

    /** Offset in milliseconds from the start of the neighbour hopping slot. */
    private short offset;

    /** Gets offset in milliseconds from the start of the neighbour hopping slot.
     * @return Offset in milliseconds from the start of the neighbour hopping slot.
     */
    public short getOffset() {
        return offset;
    }

    /** Sets offset in milliseconds from the start of the neighbour hopping slot.
     * @param value Offset in milliseconds from the start of the neighbour hopping slot.
     */
    public void setOffset(final short value) {
        offset = value;
    }

    /** Maximum absolute neighbour clock drift in parts per million; 255 means unspecified. */
    private short clockDrift;

    /** Gets maximum absolute neighbour clock drift in parts per million; 255 means unspecified.
     * @return Maximum absolute neighbour clock drift in parts per million; 255 means unspecified.
     */
    public short getClockDrift() {
        return clockDrift;
    }

    /** Sets maximum absolute neighbour clock drift in parts per million; 255 means unspecified.
     * @param value Maximum absolute neighbour clock drift in parts per million; 255 means unspecified.
     */
    public void setClockDrift(final short value) {
        clockDrift = value;
    }

    /** Neighbour timing accuracy in units of ten microseconds. */
    private short timingAccuracy;

    /** Gets neighbour timing accuracy in units of ten microseconds.
     * @return Neighbour timing accuracy in units of ten microseconds.
     */
    public short getTimingAccuracy() {
        return timingAccuracy;
    }

    /** Sets neighbour timing accuracy in units of ten microseconds.
     * @param value Neighbour timing accuracy in units of ten microseconds.
     */
    public void setTimingAccuracy(final short value) {
        timingAccuracy = value;
    }

    /** Remaining validity of the reverse link quality, in minutes. */
    private short reverseLqiValidTime;

    /** Gets remaining validity of the reverse link quality, in minutes.
     * @return Remaining validity of the reverse link quality, in minutes.
     */
    public short getReverseLqiValidTime() {
        return reverseLqiValidTime;
    }

    /** Sets remaining validity of the reverse link quality, in minutes.
     * @param value Remaining validity of the reverse link quality, in minutes.
     */
    public void setReverseLqiValidTime(final short value) {
        reverseLqiValidTime = value;
    }
}
