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
 * Pairs the actions for upward and downward threshold crossings
 */
public class GXDLMSActionSet {
    private GXDLMSActionItem actionUp;
    private GXDLMSActionItem actionDown;

    /**
     * Constructor.
     */
    public GXDLMSActionSet() {
        setActionUp(new GXDLMSActionItem());
        setActionDown(new GXDLMSActionItem());
    }

    /**
     * Returns the action up.
     * @return Action up.
     */
    public final GXDLMSActionItem getActionUp() {
        return actionUp;
    }

    /**
     * Sets the action up.
     * @param value New action up.
     */
    public final void setActionUp(final GXDLMSActionItem value) {
        actionUp = value;
    }

    /**
     * Returns the action down.
     * @return Action down.
     */
    public final GXDLMSActionItem getActionDown() {
        return actionDown;
    }

    /**
     * Sets the action down.
     * @param value New action down.
     */
    public final void setActionDown(final GXDLMSActionItem value) {
        actionDown = value;
    }
}
