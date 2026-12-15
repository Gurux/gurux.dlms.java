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
package gurux.dlms.plc.enums;

/**
 * Source address enum values.
 */
public enum PlcSourceAddress {
    /**
     * Initiator.
     */
    INITIATOR(0xC00),
    /**
     * A new meter.
     */
    NEW(0xFFE);

    private int value;
    private static java.util.HashMap<Integer, PlcSourceAddress> mappings;

    private static java.util.HashMap<Integer, PlcSourceAddress> getMappings() {
        synchronized (PlcSourceAddress.class) {
            if (mappings == null) {
                mappings = new java.util.HashMap<Integer, PlcSourceAddress>();
            }
        }
        return mappings;
    }

    PlcSourceAddress(final int mode) {
        this.value = mode;
        getMappings().put(mode, this);
    }

    /**
     * Returns the numeric code.
     * @return Encoded value.
     */
    public final int getValue() {
        return value;
    }

    /**
     * Looks up the PLC source address constant by its encoded value.
     * @param value Encoded value to look up.
     * @return Matching PLC source address constant.
     */
    public static PlcSourceAddress forValue(final int value) {
        return getMappings().get(value);
    }
}