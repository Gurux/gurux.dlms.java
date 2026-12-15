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

package gurux.dlms.plc;

/**
 * Stores registration parameters for a power line communication device
 */
public class GXDLMSPlcRegister {
    /**
     * Creates a {@code GXDLMSPlcRegister} with default values.
     */
    public GXDLMSPlcRegister() {
    }

    private short responseProbability;
    private int allowedTimeSlots;
    private short discoverReportInitialCredit;
    private short icEqualCredit;

    /**
     * Returns the response probability.
     * @return Response probability.
     */
    public final short getResponseProbability() {
        return responseProbability;
    }

    /**
     * Sets the response probability.
     * @param value New response probability.
     */
    public final void setResponseProbability(final short value) {
        responseProbability = value;
    }

    /**
     * Returns the allowed time slots.
     * @return Allowed time slots.
     */
    public final int getAllowedTimeSlots() {
        return allowedTimeSlots;
    }

    /**
     * Sets the allowed time slots.
     * @param value New allowed time slots.
     */
    public final void setAllowedTimeSlots(final int value) {
        allowedTimeSlots = value;
    }

    /**
     * Returns the discover report initial credit.
     * @return Discover report initial credit.
     */
    public final short getDiscoverReportInitialCredit() {
        return discoverReportInitialCredit;
    }

    /**
     * Sets the discover report initial credit.
     * @param value New discover report initial credit.
     */
    public final void setDiscoverReportInitialCredit(final short value) {
        discoverReportInitialCredit = value;
    }

    /**
     * Returns the IC equal credit.
     * @return IC equal credit.
     */
    public final short getICEqualCredit() {
        return icEqualCredit;
    }

    /**
     * Sets the IC equal credit.
     * @param value New IC equal credit.
     */
    public final void setICEqualCredit(final short value) {
        icEqualCredit = value;
    }
}