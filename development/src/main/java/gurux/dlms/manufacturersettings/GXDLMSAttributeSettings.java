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

import gurux.dlms.enums.AccessMode;
import gurux.dlms.enums.AccessMode3;
import gurux.dlms.enums.DataType;
import gurux.dlms.enums.MethodAccessMode;
import gurux.dlms.enums.MethodAccessMode3;

/**
 * Describes the data type and access rights of a COSEM attribute
 */
public class GXDLMSAttributeSettings {
	private int minimumVersion;
	private GXObisValueItemCollection values = new GXObisValueItemCollection();
	private boolean staticValue;
	private DataType uiType = DataType.NONE;
	private MethodAccessMode methodAccess = MethodAccessMode.NO_ACCESS;
	private java.util.Set<MethodAccessMode3> methodAccess3 = new java.util.HashSet<MethodAccessMode3>();
	private AccessMode access = AccessMode.READ_WRITE;
	private java.util.Set<AccessMode3> access3 = new java.util.HashSet<AccessMode3>();
	private DataType type = DataType.NONE;
	private GXAttributeCollection parent;
	private String name;
	private int index;
	private int order;

	/**
	 * Constructor.
	 */
	public GXDLMSAttributeSettings() {
		access3.add(AccessMode3.READ);
		access3.add(AccessMode3.WRITE);
	}

	/**
	 * Constructor.
	 * 
	 * @param forIndex Attribute index.
	 */
	public GXDLMSAttributeSettings(final int forIndex) {
		this();
		setIndex(forIndex);
	}

	/**
	 * Copy settings.
	 * @param target Target object.
	 */
	public final void copyTo(final GXDLMSAttributeSettings target) {
		target.setName(this.getName());
		target.setIndex(getIndex());
		target.setType(getType());
		target.setUIType(getUIType());
		target.setAccess(getAccess());
		target.setAccess3(getAccess3());
		target.setStatic(getStatic());
		target.setValues(getValues());
		target.setOrder(getOrder());
		target.setMinimumVersion(getMinimumVersion());
	}

	/**
	 * Returns the name.
	 * @return Attribute name.
	 */
	public final String getName() {
		return name;
	}

	/**
	 * Sets the name.
	 * @param value Attribute name.
	 */
	public final void setName(final String value) {
		name = value;
	}

	/**
	 * Returns the index.
	 * @return Attribute Index.
	 */
	public final int getIndex() {
		return index;
	}

	/**
	 * Sets the index.
	 * @param value Attribute Index.
	 */
	public final void setIndex(final int value) {
		index = value;
	}

	/**
	 * Parent collection.
	 * @return Parent.
	 */
	public final GXAttributeCollection getParent() {
		return parent;
	}

	/**
	 * Sets the parent.
	 * @param value New parent.
	 */
	public final void setParent(final GXAttributeCollection value) {
		parent = value;
	}

	/**
	 * Returns the type.
	 * @return Attribute data type.
	 */
	public final gurux.dlms.enums.DataType getType() {
		return type;
	}

	/**
	 * Sets the type.
	 * @param value Attribute data type.
	 */
	public final void setType(final DataType value) {
		type = value;
	}

	/**
	 * Returns the UI type.
	 * @return Data type that user ẃant's to see.
	 */
	public final DataType getUIType() {
		return uiType;
	}

	/**
	 * Sets the UI type.
	 * @param value Data type that user ẃant's to see.
	 */
	public final void setUIType(final DataType value) {
		uiType = value;
	}

	/**
	 * Attribute access mode.
	 * @return Access.
	 */
	public final AccessMode getAccess() {
		return access;
	}

	/**
	 * Sets the access.
	 * @param value New access.
	 */
	public final void setAccess(final AccessMode value) {
		access = value;
	}

	/**
	 * Attribute access mode.
	 * @return Access3.
	 */
	public final java.util.Set<AccessMode3> getAccess3() {
		return access3;
	}

	/**
	 * Sets the access3.
	 * @param value New access3.
	 */
	public final void setAccess3(final java.util.Set<AccessMode3> value) {
		access3 = value;
	}

	/**
	 * Method access mode.
	 * @return Method access.
	 */
	public final MethodAccessMode getMethodAccess() {
		return methodAccess;
	}

	/**
	 * Sets the method access.
	 * @param value New method access.
	 */
	public final void setMethodAccess(final MethodAccessMode value) {
		methodAccess = value;
	}

	/**
	 * Method access mode.
	 * @return Method access3.
	 */
	public final java.util.Set<MethodAccessMode3> getMethodAccess3() {
		return methodAccess3;
	}

	/**
	 * Sets the method access3.
	 * @param value New method access3.
	 */
	public final void setMethodAccess3(final java.util.Set<MethodAccessMode3> value) {
		methodAccess3 = value;
	}

	/**
	 * Is attribute static. If it is static it is needed to read only once.
	 * @return Static.
	 */
	public final boolean getStatic() {
		return staticValue;
	}

	/**
	 * Sets the static.
	 * @param value New static.
	 */
	public final void setStatic(final boolean value) {
		staticValue = value;
	}

	/**
	 * Returns the values.
	 * @return Attribute values.
	 */
	public final GXObisValueItemCollection getValues() {
		return values;
	}

	/**
	 * Sets the values.
	 * @param value Attribute values.
	 */
	public final void setValues(final GXObisValueItemCollection value) {
		values = value;
	}

	/**
	 * Returns the order.
	 * @return Read order. User read order to set read order of attributes.
	 */
	public final int getOrder() {
		return order;
	}

	/**
	 * Sets the order.
	 * @param value Read order. User read order to set read order of attributes.
	 */
	public final void setOrder(final int value) {
		order = value;
	}

	/**
	 * Returns the minimum version.
	 * @return Minimum version where this attribute is implemented.
	 */
	public final int getMinimumVersion() {
		return minimumVersion;
	}

	/**
	 * Sets the minimum version.
	 * @param value Minimum version where this attribute is implemented.
	 */
	public final void setMinimumVersion(final int value) {
		minimumVersion = value;
	}
}