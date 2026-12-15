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

package gurux.dlms.objects.enums;

/**
 * Push operation method defines what service class is used with push messages.
 */
public enum PushOperationMethod {
    /**
     * Unconfirmed, retry on supporting protocol layer failure.
     */
    UNCONFIRMED_FAILURE,
    /**
     * Unconfirmed, retry on missing supporting protocol layer confirmation.
     */
    UNCONFIRMED_MISSING,
    /**
     * Confirmed, retry on missing confirmation.
     */
    CONFIRMED;

    /**
     * Returns the numeric code.
     * @return Encoded value.
     */
    public int getValue() {
        return this.ordinal();
    }

    /**
     * Looks up the push operation method constant by its encoded value.
     * @param value Encoded value to look up.
     * @return Matching push operation method constant.
     */
    public static PushOperationMethod forValue(int value) {
        return values()[value];
    }
}