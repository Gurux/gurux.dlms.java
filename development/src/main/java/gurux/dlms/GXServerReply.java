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

import java.util.HashSet;
import java.util.Set;

import gurux.dlms.enums.Command;
import gurux.dlms.enums.RequestTypes;

/**
 * Carries a received request and the server response across processing steps
 */
public class GXServerReply {

    /**
     * Connection info.
     */
    private GXDLMSConnectionEventArgs connectionInfo;

    /**
     * Server received data.
     */
    private byte[] data;

    /**
     * Server reply message.
     */
    private byte[] reply;

    /**
     * Message count to send.
     */
    private int count;

    /**
     * Is GBT streaming in progress.
     */
    private Set<RequestTypes> moreData = new HashSet<RequestTypes>();

    /**
     * HDLC window count to send.
     */
    private short hdlcWindowCount;
    /**
     * Received command.
     */
    private Command command;
    /**
     * Gateway information.
     */
    private GXDLMSGateway gateway;
    /**
     * Baudrate is changed when optical probe is used.
     */
    private int newBaudRate;

    /**
     * Constructor.
     * 
     * @param value
     *            Received data.
     */
    public GXServerReply(byte[] value) {
        data = value;
    }

    /**
     * Returns the data.
     * @return the data
     */
    public final byte[] getData() {
        return data;
    }

    /**
     * Sets the data.
     * @param value
     *            The data to set.
     */
    public final void setData(final byte[] value) {
        data = value;
    }

    /**
     * Returns the reply.
     * @return The reply message.
     */
    public final byte[] getReply() {
        return reply;
    }

    /**
     * Sets the reply.
     * @param value
     *            the replyMessages to set
     */
    public final void setReply(final byte[] value) {
        reply = value;
    }

    /**
     * Returns the connection info.
     * @return Connection info.
     */
    public final GXDLMSConnectionEventArgs getConnectionInfo() {
        return connectionInfo;
    }

    /**
     * Sets the connection info.
     * @param value
     *            Connection info.
     */
    public final void setConnectionInfo(final GXDLMSConnectionEventArgs value) {
        connectionInfo = value;
    }

    /**
     * Checks whether the streaming flag is set.
     * @return Is GBT streaming in progress.
     */
    public final boolean isStreaming() {
        return (getCount() != 0 && RequestTypes.toInteger(moreData) == 0) || (hdlcWindowCount != 0
                && RequestTypes.toInteger(moreData) == RequestTypes.FRAME.getValue());
    }

    /**
     * Returns the count.
     * @return Message count to send.
     */
    public final int getCount() {
        return count;
    }

    /**
     * Sets the count.
     * @param value
     *            Message count to send.
     */
    public final void setCount(final int value) {
        count = value;
    }

    /**
     * Returns the more data.
     * @return Is GBT streaming in progress.
     */
    public Set<RequestTypes> getMoreData() {
        return moreData;
    }

    /**
     * Returns the more data.
     * @param value
     *            Is GBT streaming in progress.
     */
    public void getMoreData(final Set<RequestTypes> value) {
        moreData = value;
    }

    /**
     * Returns the HDLC window count.
     * @return HDLC window count to send.
     */
    public final short getHdlcWindowCount() {
        return hdlcWindowCount;
    }

    /**
     * Sets the HDLC window count.
     * @param value
     *            HDLC window count to send.
     */
    public final void setHdlcWindowCount(final short value) {
        hdlcWindowCount = value;
    }

    /**
     * Returns the command.
     * @return Received command.
     */
    public final Command getCommand() {
        return command;
    }

    /**
     * Sets the command.
     * @param value
     *            Received command.
     */
    public final void setCommand(Command value) {
        command = value;
    }

    /**
     * Returns the gateway.
     * @return Gateway.
     */
    public final GXDLMSGateway getGateway() {
        return gateway;
    }

    /**
     * Sets the gateway.
     * @param value New gateway.
     */
    public final void setGateway(final GXDLMSGateway value) {
        gateway = value;
    }

    /**
     * Returns the new baud rate.
     * @return Baudrate is changed when optical probe is used.
     */
    public final int getNewBaudRate() {
        return newBaudRate;
    }

    /**
     * Sets the new baud rate.
     * @param value
     *            Baudrate is changed when optical probe is used.
     */
    public final void setNewBaudRate(final int value) {
        newBaudRate = value;
    }
}
