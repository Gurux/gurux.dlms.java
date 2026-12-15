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

package gurux.dlms.manufacturersettings;

import gurux.dlms.enums.ObjectType;

/**
 * Stores OBIS code entries.
 */
public class GXObisCodeCollection extends java.util.ArrayList<GXObisCode> {
    /**
     * Creates an empty OBIS code collection.
     */
    public GXObisCodeCollection() {
    }

    private static final long serialVersionUID = 1L;

    /**
     * Looks up an object by logical name.
     * @param type Type identifier.
     * @param ln Logical name of the object.
     * @param skipItem Skip item.
     * @return Matching entry, or null if none is found.
     */
    public final GXObisCode findByLN(final ObjectType type, final String ln,
            final GXObisCode skipItem) {
        for (GXObisCode it : this) {
            if ((it.getObjectType() == type || type == ObjectType.NONE)
                    && it.getLogicalName().equals(ln) && it != skipItem) {
                return it;
            }
        }
        return null;
    }
}