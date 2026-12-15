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

import gurux.dlms.GXDate;

/**
 * Maps a calendar date to a special day identifier.
 */
public class GXDLMSSpecialDay {
    /**
     * Creates a {@code GXDLMSSpecialDay} with default values.
     */
    public GXDLMSSpecialDay() {
    }

    private int index;
    private GXDate date;
    private int dayId;

    /**
     * Returns the index.
     * @return Index.
     */
    public final int getIndex() {
        return index;
    }

    /**
     * Sets the index.
     * @param value New index.
     */
    public final void setIndex(final int value) {
        index = value;
    }

    /**
     * Returns the date.
     * @return Date.
     */
    public final GXDate getDate() {
        return date;
    }

    /**
     * Sets the date.
     * @param value New date.
     */
    public final void setDate(final GXDate value) {
        date = value;
    }

    /**
     * Returns the day ID.
     * @return Day ID.
     */
    public final int getDayId() {
        return dayId;
    }

    /**
     * Sets the day ID.
     * @param value New day ID.
     */
    public final void setDayId(final int value) {
        dayId = value;
    }
}