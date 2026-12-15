//
// --------------------------------------------------------------------------
//  Gurux Ltd
// 
//
//
// Filename:        $HeadURL$
//
// Version:         $Revision$,
//                  $Date$
//                  $Author$
//
// Copyright (c) Gurux Ltd
//
//---------------------------------------------------------------------------
//
//  DESCRIPTION
//
// This file is a part of Gurux Device Framework.
//
// Gurux Device Framework is Open Source software; you can redistribute it
// and/or modify it under the terms of the GNU General Public License 
// as published by the Free Software Foundation; version 2 of the License.
// Gurux Device Framework is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of 
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. 
// See the GNU General Public License for more details.
//
// More information of Gurux products: https://www.gurux.org
//
// This code is licensed under the GNU General Public License v2. 
// Full text may be retrieved at http://www.gnu.org/licenses/gpl-2.0.txt
//---------------------------------------------------------------------------

package gurux.dlms.objects;

import gurux.dlms.objects.enums.GainResolution;
import gurux.dlms.objects.enums.Modulation;

/**
 * The neighbour table contains information about all the devices within the POS
 * of the device
 */
public class GXDLMSNeighbourTable {
    /**
     * Creates a {@code GXDLMSNeighbourTable} with default values.
     */
    public GXDLMSNeighbourTable() {
    }

    /**
     * MAC Short Address of the node.
     */
    private int shortAddress;

    /**
     * Is Payload Modulation scheme used.
     */
    private boolean enabled;

    /**
     * Frequency sub-band can be used for communication with the device.
     */
    private String toneMap;

    /**
     * Modulation type.
     */
    private Modulation modulation = Modulation.ROBUST_MODE;
    /**
     * Tx Gain.
     */
    private byte txGain;

    /**
     * Tx Gain resolution.
     */
    private GainResolution txRes = GainResolution.DB6;

    /**
     * Transmitter gain for each group of tones represented by one valid bit of
     * the tone map.
     */
    private String txCoeff;

    /**
     * Link Quality Indicator.
     */
    private short lqi;
    /**
     * Phase difference in multiples of 60 degrees between the mains phase of
     * the local node and the neighbour node.
     */
    private byte phaseDifferential;
    /**
     * Remaining time in minutes until which the tone map response parameters in
     * the neighbour table are considered valid.
     */
    private short tMRValidTime;
    /**
     * Remaining time in minutes until which this entry in the neighbour table
     * is considered valid.
     */
    private short neighbourValidTime;

    /**
     * Returns the short address.
     * @return MAC Short Address of the node.
     */
    public final int getShortAddress() {
        return shortAddress;
    }

    /**
     * Sets the short address.
     * @param value
     *            MAC Short Address of the node.
     */
    public final void setShortAddress(final int value) {
        shortAddress = value;
    }

    /**
     * Returns whether to use payload modulation.
     * @return Is Payload Modulation scheme used.
     */
    public final boolean getEnabled() {
        return enabled;
    }

    /**
     * Sets whether to use payload modulation.
     * @param value
     *            Is Payload Modulation scheme used.
     */
    public final void setEnabled(boolean value) {
        enabled = value;
    }

    /**
     * Returns the tone map.
     * @return Frequency sub-band can be used for communication with the device.
     */
    public final String getToneMap() {
        return toneMap;
    }

    /**
     * Sets the tone map.
     * @param value
     *            Frequency sub-band can be used for communication with the
     *            device.
     */
    public final void setToneMap(String value) {
        toneMap = value;
    }

    /**
     * Returns the modulation.
     * @return Modulation type.
     */
    public final Modulation getModulation() {
        return modulation;
    }

    /**
     * Sets the modulation.
     * @param value
     *            Modulation type.
     */
    public final void setModulation(Modulation value) {
        modulation = value;
    }

    /**
     * Returns the TX gain.
     * @return Tx Gain.
     */
    public final byte getTxGain() {
        return txGain;
    }

    /**
     * Tx Gain.
     * 
     * @param value Transmit gain.
     */
    public final void setTxGain(byte value) {
        txGain = value;
    }

    /**
     * Returns the TX res.
     * @return Tx Gain resolution.
     */
    public final GainResolution getTxRes() {
        return txRes;
    }

    /**
     * Sets the TX res.
     * @param value
     *            Tx Gain resolution.
     */
    public final void setTxRes(GainResolution value) {
        txRes = value;
    }

    /**
     * Returns the TX coeff.
     * @return Transmitter gain for each group of tones represented by one valid
     *         bit of the tone map.
     */
    public final String getTxCoeff() {
        return txCoeff;
    }

    /**
     * Sets the TX coeff.
     * @param value
     *            Transmitter gain for each group of tones represented by one
     *            valid bit of the tone map.
     */
    public final void setTxCoeff(String value) {
        txCoeff = value;
    }

    /**
     * Returns the LQI.
     * @return Link Quality Indicator.
     */
    public final short getLqi() {
        return lqi;
    }

    /**
     * Sets the LQI.
     * @param value
     *            Link Quality Indicator.
     */
    public final void setLqi(final short value) {
        lqi = value;
    }

    /**
     * Returns the phase differential.
     * @return Phase difference in multiples of 60 degrees between the mains
     *         phase of the local node and the neighbour node.
     */
    public final byte getPhaseDifferential() {
        return phaseDifferential;
    }

    /**
     * Sets the phase differential.
     * @param value
     *            Phase difference in multiples of 60 degrees between the mains
     *            phase of the local node and the neighbour node.
     */
    public final void setPhaseDifferential(byte value) {
        phaseDifferential = value;
    }

    /**
     * Returns the tmr valid time.
     * @return Remaining time in minutes until which the tone map response
     *         parameters in the neighbour table are considered valid.
     */
    public final short getTMRValidTime() {
        return tMRValidTime;
    }

    /**
     * Sets the tmr valid time.
     * @param value
     *            Remaining time in minutes until which the tone map response
     *            parameters in the neighbour table are considered valid.
     */
    public final void setTMRValidTime(short value) {
        tMRValidTime = value;
    }

    /**
     * Returns the neighbour valid time.
     * @return Remaining time in minutes until which this entry in the neighbour
     *         table is considered valid.
     */
    public final short getNeighbourValidTime() {
        return neighbourValidTime;
    }

    /**
     * Sets the neighbour valid time.
     * @param value
     *            Remaining time in minutes until which this entry in the
     *            neighbour table is considered valid.
     */
    public final void setNeighbourValidTime(final short value) {
        neighbourValidTime = value;
    }
}