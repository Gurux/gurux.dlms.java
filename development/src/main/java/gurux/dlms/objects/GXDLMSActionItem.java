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
 * References a script table and the script to execute
 */
public class GXDLMSActionItem {
    /**
     * Creates a {@code GXDLMSActionItem} with default values.
     */
    public GXDLMSActionItem() {
    }

    private String logicalName;
    private int scriptSelector;

    /**
     * Returns the logical name.
     * @return Logical name.
     */
    public final String getLogicalName() {
        return logicalName;
    }

    /**
     * Sets the logical name.
     * @param value New logical name.
     */
    public final void setLogicalName(final String value) {
        logicalName = value;
    }

    /**
     * Returns the script selector.
     * @return Script selector.
     */
    public final int getScriptSelector() {
        return scriptSelector;
    }

    /**
     * Sets the script selector.
     * @param value New script selector.
     */
    public final void setScriptSelector(final int value) {
        scriptSelector = value;
    }

    @Override
    public final String toString() {
        return logicalName + " " + String.valueOf(scriptSelector);
    }
}