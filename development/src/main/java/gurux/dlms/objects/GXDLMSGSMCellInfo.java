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

/**
 * Represents GSM cell info data.
 */
public class GXDLMSGSMCellInfo {
    /**
     * Creates a {@code GXDLMSGSMCellInfo} with default values.
     */
    public GXDLMSGSMCellInfo() {
    }

    /**
     * Four-byte cell ID.
     */
    private long cellId;

    /**
     * Bit Error Rate.
     */
    private int ber;

    /**
     * Two byte location area code (LAC).
     */
    private int locationId;
    /**
     * Signal quality.
     */
    private int signalQuality;

    /**
     * Mobile Country Code.
     */
    private int mobileCountryCode;

    /**
     * Mobile Network Code.
     */
    private int mobileNetworkCode;

    /**
     * Absolute radio frequency channel number.
     */
    private long channelNumber;

    /**
     * Returns the cell ID.
     * @return Four-byte cell ID.
     */
    public final long getCellId() {
        return cellId;
    }

    /**
     * Sets the cell ID.
     * @param value
     *            Four-byte cell ID.
     */
    public final void setCellId(final long value) {
        cellId = value;
    }

    /**
     * Returns the location ID.
     * @return Two byte location area code (LAC).
     */
    public final int getLocationId() {
        return locationId;
    }

    /**
     * Sets the location ID.
     * @param value
     *            Two byte location area code (LAC).
     */
    public final void setLocationId(final int value) {
        locationId = value;
    }

    /**
     * Returns the signal quality.
     * @return Signal quality.
     */
    public final int getSignalQuality() {
        return signalQuality;
    }

    /**
     * Sets the signal quality.
     * @param value
     *            Signal quality.
     */
    public final void setSignalQuality(final int value) {
        signalQuality = value;
    }

    /**
     * Returns the BER.
     * @return Bit Error Rate.
     */
    public final int getBer() {
        return ber;
    }

    /**
     * Sets the BER.
     * @param value
     *            Bit Error Rate.
     */
    public final void setBer(final int value) {
        ber = value;
    }

    /**
     * Returns the mobile country code.
     * @return Mobile Country Code.
     */
    public int getMobileCountryCode() {
        return mobileCountryCode;
    }

    /**
     * Sets the mobile country code.
     * @param value
     *            Mobile Country Code.
     */
    public void setMobileCountryCode(final int value) {
        mobileCountryCode = value;
    }

    /**
     * Returns the channel number.
     * @return Absolute radio frequency channel number.
     */
    public long getChannelNumber() {
        return channelNumber;
    }

    /**
     * Sets the channel number.
     * @param value
     *            Absolute radio frequency channel number.
     */
    public void setChannelNumber(final long value) {
        channelNumber = value;
    }

    /**
     * Returns the mobile network code.
     * @return Mobile Network Code.
     */
    public int getMobileNetworkCode() {
        return mobileNetworkCode;
    }

    /**
     * Sets the mobile network code.
     * @param value
     *            Mobile Network Code.
     */
    public void setMobileNetworkCode(final int value) {
        mobileNetworkCode = value;
    }

}