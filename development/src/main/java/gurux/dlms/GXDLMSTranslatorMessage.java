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

import gurux.dlms.enums.InterfaceType;
import gurux.dlms.enums.RequestTypes;

/**
 * XML translator message detailed data.
 */
public class GXDLMSTranslatorMessage {
    /**
     * Creates a {@code GXDLMSTranslatorMessage} with default values.
     */
    public GXDLMSTranslatorMessage() {
    }

    /**
     * Message to convert to XML.
     */
    private GXByteBuffer message;

    /**
     * Converted XML.
     */
    private String xml;
    /**
     * Executed Command.
     */
    private int command;
    /**
     * System title from AARQ or AARE messages.
     */
    private byte[] systemTitle;

    /**
     * Dedicated key from AARQ messages.
     */
    private byte[] dedicatedKey;
    /**
     * Interface type.
     */
    private InterfaceType interfaceType;

    /**
     * Source address.
     */
    private int sourceAddress;
    /**
     * Target address.
     */
    private int targetAddress;
    /**
     * Is more data available. Return None if more data is not available or
     * Frame or Block type.
     */
    private java.util.Set<RequestTypes> moreData;
    /**
     * Occurred exception.
     */
    private RuntimeException exception;

    /**
     * Returns the message.
     * @return Message.
     */
    public final GXByteBuffer getMessage() {
        return message;
    }

    /**
     * Sets the message.
     * @param value New message.
     */
    public final void setMessage(GXByteBuffer value) {
        message = value;
    }

    /**
     * Returns the XML.
     * @return Converted XML.
     */
    public final String getXml() {
        return xml;
    }

    /**
     * Sets the XML.
     * @param value
     *            Converted XML.
     */
    public final void setXml(String value) {
        xml = value;
    }

    /**
     * Returns the command.
     * @return Executed Command.
     */
    public final int getCommand() {
        return command;
    }

    /**
     * Sets the command.
     * @param value
     *            Executed Command.
     */
    public final void setCommand(int value) {
        command = value;
    }

    /**
     * Returns the system title.
     * @return System title from AARQ or AARE messages.
     */
    public final byte[] getSystemTitle() {
        return systemTitle;
    }

    /**
     * Sets the system title.
     * @param value
     *            System title from AARQ or AARE messages.
     */
    public final void setSystemTitle(byte[] value) {
        systemTitle = value;
    }

    /**
     * Returns the dedicated key.
     * @return Dedicated key from AARQ messages.
     */
    public final byte[] getDedicatedKey() {
        return dedicatedKey;
    }

    /**
     * Sets the dedicated key.
     * @param value
     *            Dedicated key from AARQ messages.
     */
    public final void setDedicatedKey(byte[] value) {
        dedicatedKey = value;
    }

    /**
     * Returns the interface type.
     * @return Interface type.
     */
    public final InterfaceType getInterfaceType() {
        return interfaceType;
    }

    /**
     * Sets the interface type.
     * @param value
     *            Interface type.
     */
    public final void setInterfaceType(final InterfaceType value) {
        interfaceType = value;
    }

    /**
     * Returns the source address.
     * @return Source address.
     */
    public final int getSourceAddress() {
        return sourceAddress;
    }

    /**
     * Sets the source address.
     * @param value
     *            Source address.
     */
    public final void setSourceAddress(final int value) {
        sourceAddress = value;
    }

    /**
     * Returns the target address.
     * @return Target address.
     */
    public final int getTargetAddress() {
        return targetAddress;
    }

    /**
     * Sets the target address.
     * @param value
     *            Target address.
     */
    public final void setTargetAddress(final int value) {
        targetAddress = value;
    }

    /**
     * Returns the more data.
     * @return Is more data available. Return None if more data is not available
     *         or Frame or Block type.
     */
    public final java.util.Set<RequestTypes> getMoreData() {
        return moreData;
    }

    /**
     * Sets the more data.
     * @param value
     *            Is more data available. Return None if more data is not
     *            available or Frame or Block type.
     */
    public final void setMoreData(final java.util.Set<RequestTypes> value) {
        moreData = value;
    }

    /**
     * Returns the exception.
     * @return Occurred exception.
     */
    public final RuntimeException getException() {
        return exception;
    }

    /**
     * Sets the exception.
     * @param value
     *            Occurred exception.
     */
    public final void setException(final RuntimeException value) {
        exception = value;
    }

}