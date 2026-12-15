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

package gurux.dlms;

import gurux.dlms.enums.DataType;
import gurux.dlms.objects.GXDLMSObject;

/**
 * Identifies the attribute and value for a write operation
 */
public class GXWriteItem {

    /**
     * Constructor.
     */
    public GXWriteItem() {
        dataType = DataType.NONE;
    }

    /**
     * Constructor.
     * 
     * @param object
     *            Object to write.
     * @param attributeIndex
     *            Attribute index.
     */
    public GXWriteItem(final GXDLMSObject object, final int attributeIndex) {
        dataType = DataType.NONE;
        target = object;
        index = attributeIndex;
    }

    /**
     * Written object.
     */
    private GXDLMSObject target;

    /**
     * Attribute index to write.
     */
    private int index;

    /**
     * Data type to write.
     */
    private DataType dataType;

    /**
     * Parameter selector.
     */
    private int selector;
    /**
     * Optional parameters.
     */
    private Object parameters;

    /**
     * Returns the selector.
     * @return the selector
     */
    public final int getSelector() {
        return selector;
    }

    /**
     * Sets the selector.
     * @param value
     *            the selector to set
     */
    public final void setSelector(final int value) {
        selector = value;
    }

    /**
     * Returns the data type.
     * @return the data type
     */
    public final DataType getDataType() {
        return dataType;
    }

    /**
     * Sets the data type.
     * @param value
     *            the objectType to set
     */
    public final void setDataType(final DataType value) {
        dataType = value;
    }

    /**
     * Returns the parameters.
     * @return the parameters
     */
    public final Object getParameters() {
        return parameters;
    }

    /**
     * Sets the parameters.
     * @param value
     *            the parameters to set
     */
    public final void setParameters(final Object value) {
        parameters = value;
    }

    /**
     * Returns the target.
     * @return the target.
     */
    public final GXDLMSObject getTarget() {
        return target;
    }

    /**
     * Sets the target.
     * @param value
     *            the target to set.
     */
    public final void setTarget(final GXDLMSObject value) {
        target = value;
    }

    /**
     * Returns the index.
     * @return the index.
     */
    public final int getIndex() {
        return index;
    }

    /**
     * Sets the index.
     * @param value
     *            the index to set.
     */
    public final void setIndex(final int value) {
        index = value;
    }
}
