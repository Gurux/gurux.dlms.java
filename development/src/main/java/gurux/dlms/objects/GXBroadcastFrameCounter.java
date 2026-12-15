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

import gurux.dlms.GXDateTime;

/**
 * Last received frame counter and client identification.
 */
public class GXBroadcastFrameCounter {
    /**
     * Creates a {@code GXBroadcastFrameCounter} with default values.
     */
    public GXBroadcastFrameCounter() {
    }

    /**
     * Client ID.
     */
    private short clientId;

    /**
     * Counter.
     */
    private long counter;

    /**
     * Time stamp.
     */
    private GXDateTime timeStamp;

    /**
     * Returns the client ID.
     * @return Client ID.
     */
    public final short getClientId() {
        return clientId;
    }

    /**
     * Sets the client ID.
     * @param value
     *            Client ID.
     */
    public final void setClientId(final short value) {
        clientId = value;
    }

    /**
     * Returns the counter.
     * @return Counter.
     */
    public final long getCounter() {
        return counter;
    }

    /**
     * Sets the counter.
     * @param value
     *            Counter.
     */
    public final void setCounter(final long value) {
        counter = value;
    }

    /**
     * Returns the time stamp.
     * @return Time stamp.
     */
    public final GXDateTime getTimeStamp() {
        return timeStamp;
    }

    /**
     * Sets the time stamp.
     * @param value
     *            Time stamp.
     */
    public final void setTimeStamp(final GXDateTime value) {
        timeStamp = value;
    }
}