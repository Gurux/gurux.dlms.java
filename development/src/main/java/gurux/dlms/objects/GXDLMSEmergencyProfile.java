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

import gurux.dlms.GXDateTime;

/**
 * Defines when a limiter emergency profile starts and how long it applies
 */
public class GXDLMSEmergencyProfile {
    /**
     * Creates a {@code GXDLMSEmergencyProfile} with default values.
     */
    public GXDLMSEmergencyProfile() {
    }

    private int id;
    private GXDateTime activationTime;
    private long duration;

    /**
     * Returns the ID.
     * @return ID.
     */
    public final int getID() {
        return id;
    }

    /**
     * Sets the ID.
     * @param value New ID.
     */
    public final void setID(final int value) {
        id = value;
    }

    /**
     * Returns the activation time.
     * @return Activation time.
     */
    public final GXDateTime getActivationTime() {
        return activationTime;
    }

    /**
     * Sets the activation time.
     * @param value New activation time.
     */
    public final void setActivationTime(final GXDateTime value) {
        activationTime = value;
    }

    /**
     * Returns the duration.
     * @return Duration.
     */
    public final long getDuration() {
        return duration;
    }

    /**
     * Sets the duration.
     * @param value New duration.
     */
    public final void setDuration(final long value) {
        duration = value;
    }

    @Override
    public final String toString() {
        return String.valueOf(id) + " " + String.valueOf(activationTime) + " "
                + String.valueOf(duration);
    }
}