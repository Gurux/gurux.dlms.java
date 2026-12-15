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
 * Represents adjacent cell data.
 */
public class GXAdjacentCell {
    /**
     * Creates a {@code GXAdjacentCell} with default values.
     */
    public GXAdjacentCell() {
    }

    /**
     * Four-byte cell ID.
     */
    private long cellId;

    /**
     * Signal quality.
     */
    private short signalQuality;

    /**
     * Returns the cell ID.
     * @return Four-byte cell ID.
     */
    public final long getCellId() {
        return cellId;
    }

    /**
     * Sets the cell ID.
     * @param value
     *            Four-byte cell ID.
     */
    public final void setCellId(long value) {
        cellId = value;
    }

    /**
     * Returns the signal quality.
     * @return Signal quality.
     */
    public final short getSignalQuality() {
        return signalQuality;
    }

    /**
     * Sets the signal quality.
     * @param value
     *            Signal quality.
     */
    public final void setSignalQuality(final short value) {
        signalQuality = value;
    }
}