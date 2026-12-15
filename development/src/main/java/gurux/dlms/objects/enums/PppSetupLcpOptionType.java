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
package gurux.dlms.objects.enums;

import java.util.HashMap;

/**
 * Defines the PPP setup LCP option type constants.
 */
public enum PppSetupLcpOptionType {
    /**
     * Max rec unit.
     */
    MAX_REC_UNIT(1),
    /** Async control char map. */
    ASYNC_CONTROL_CHAR_MAP(2),
    /** Auth protocol. */
    AUTH_PROTOCOL(3),
    /**
     * Magic number.
     */
    MAGIC_NUMBER(5),
    /** Protocol field compression. */
    PROTOCOL_FIELD_COMPRESSION(7),
    /**
     * Address and ctrl compression.
     */
    ADDRESS_AND_CTRL_COMPRESSION(8),
    /** FCS alternatives. */
    FCS_ALTERNATIVES(9),
    /** Callback. */
    CALLBACK(13);

    private int intValue;
    private static HashMap<Integer, PppSetupLcpOptionType> mappings;

    private static java.util.HashMap<Integer, PppSetupLcpOptionType>
            getMappings() {
        if (mappings == null) {
            synchronized (PppSetupLcpOptionType.class) {
                if (mappings == null) {
                    mappings = new HashMap<Integer, PppSetupLcpOptionType>();
                }
            }
        }
        return mappings;
    }

    PppSetupLcpOptionType(final int value) {
        intValue = value;
        getMappings().put(value, this);
    }

    /**
     * Returns the numeric code.
     * @return Encoded value.
     */
    public int getValue() {
        return intValue;
    }

    /**
     * Looks up the PPP setup LCP option type constant by its encoded value.
     * @param value Encoded value to look up.
     * @return Matching PPP setup LCP option type constant.
     */
    public static PppSetupLcpOptionType forValue(final int value) {
        PppSetupLcpOptionType ret = getMappings().get(value);
        if (ret == null) {
            throw new IllegalArgumentException(
                    "Invalid PPP setup LCP option type enum value.");
        }
        return ret;
    }
}