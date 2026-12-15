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

/**
 * Describes the physical and logical addresses of a meter
 */
public class GXServerAddress {
    private int physicalAddress;
    private HDLCAddressType hdlcAddress = HDLCAddressType.DEFAULT;
    private String formula;
    private int logicalAddress;
    private boolean selected;

    /**
     * Constructor.
     */
    public GXServerAddress() {
    }

    /**
     * Constructor.
     * 
     * @param address
     *            HDLC address type.
     * @param value
     *            Physical address.
     */
    public GXServerAddress(final HDLCAddressType address, final int value) {
        setHDLCAddress(address);
        setPhysicalAddress(value);
    }

    /**
     * Returns the selected.
     * @return Is server address enabled.
     */
    public final boolean getSelected() {
        return selected;
    }

    /**
     * Sets the selected.
     * @param value
     *            Is server address enabled.
     */
    public final void setSelected(final boolean value) {
        selected = value;
    }

    /**
     * Returns the HDLC address.
     * @return HDLC address.
     */
    public final HDLCAddressType getHDLCAddress() {
        return hdlcAddress;
    }

    /**
     * Sets the HDLC address.
     * @param value New HDLC address.
     */
    public final void setHDLCAddress(final HDLCAddressType value) {
        hdlcAddress = value;
    }

    /**
     * Returns the formula.
     * @return Formula.
     */
    public final String getFormula() {
        return formula;
    }

    /**
     * Sets the formula.
     * @param value New formula.
     */
    public final void setFormula(final String value) {
        formula = value;
    }

    /**
     * Returns the physical address.
     * @return Physical address.
     */
    public final int getPhysicalAddress() {
        return physicalAddress;
    }

    /**
     * Sets the physical address.
     * @param value New physical address.
     */
    public final void setPhysicalAddress(final int value) {
        physicalAddress = value;
    }

    /**
     * Returns the logical address.
     * @return Logical address.
     */
    public final int getLogicalAddress() {
        return logicalAddress;
    }

    /**
     * Sets the logical address.
     * @param value New logical address.
     */
    public final void setLogicalAddress(final int value) {
        logicalAddress = value;
    }
}