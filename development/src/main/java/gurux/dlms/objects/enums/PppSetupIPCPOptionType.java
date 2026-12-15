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

import java.util.HashMap;

/**
 * Defines the PPP setup IPCP option type constants.
 */
public enum PppSetupIPCPOptionType {
    /**
     * IP compression protocol.
     */
    IP_COMPRESSION_PROTOCOL(2),
    /**
     * Pref local IP.
     */
    PREF_LOCAL_IP(3),
    /**
     * Pref peer IP.
     */
    PREF_PEER_IP(20),
    /**
     * Gao.
     */
    GAO(21),
    /**
     * Usip.
     */
    USIP(22);

    private int intValue;
    private static HashMap<Integer, PppSetupIPCPOptionType> mappings;

    private static HashMap<Integer, PppSetupIPCPOptionType> getMappings() {
        if (mappings == null) {
            synchronized (PppSetupIPCPOptionType.class) {
                mappings = new HashMap<Integer, PppSetupIPCPOptionType>();
            }
        }
        return mappings;
    }

    PppSetupIPCPOptionType(final int value) {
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
     * Looks up the PPP setup IPCP option type constant by its encoded value.
     * @param value Encoded value to look up.
     * @return Matching PPP setup IPCP option type constant.
     */
    public static PppSetupIPCPOptionType forValue(final int value) {
        PppSetupIPCPOptionType ret = getMappings().get(value);
        if (ret == null) {
            throw new IllegalArgumentException(
                    "Invalid PPP setup IP CP option type enum value.");
        }
        return ret;
    }
}