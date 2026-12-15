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
 * Stores the cellular quality of service parameters for a packet data connection
 */
public class GXDLMSQualityOfService {
    /**
     * Creates a {@code GXDLMSQualityOfService} with default values.
     */
    public GXDLMSQualityOfService() {
    }

    private int precedence;
    private int delay;
    private int reliability;
    private int peakThroughput;
    private int meanThroughput;

    /**
     * Returns the precedence.
     * @return Precedence.
     */
    public final int getPrecedence() {
        return precedence;
    }

    /**
     * Sets the precedence.
     * @param value New precedence.
     */
    public final void setPrecedence(final int value) {
        precedence = value;
    }

    /**
     * Returns the delay.
     * @return Delay.
     */
    public final int getDelay() {
        return delay;
    }

    /**
     * Sets the delay.
     * @param value New delay.
     */
    public final void setDelay(final int value) {
        delay = value;
    }

    /**
     * Returns the reliability.
     * @return Reliability.
     */
    public final int getReliability() {
        return reliability;
    }

    /**
     * Sets the reliability.
     * @param value New reliability.
     */
    public final void setReliability(final int value) {
        reliability = value;
    }

    /**
     * Returns the peak throughput.
     * @return Peak throughput.
     */
    public final int getPeakThroughput() {
        return peakThroughput;
    }

    /**
     * Sets the peak throughput.
     * @param value New peak throughput.
     */
    public final void setPeakThroughput(final int value) {
        peakThroughput = value;
    }

    /**
     * Returns the mean throughput.
     * @return Mean throughput.
     */
    public final int getMeanThroughput() {
        return meanThroughput;
    }

    /**
     * Sets the mean throughput.
     * @param value New mean throughput.
     */
    public final void setMeanThroughput(final int value) {
        meanThroughput = value;
    }
}
