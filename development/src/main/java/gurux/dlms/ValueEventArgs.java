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
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.objects.GXDLMSObject;

/**
 * Carries the target, value and status of a COSEM attribute or method operation
 */
public class ValueEventArgs {
    /**
     * Object value.
     */
    private Object eventValue;
    /**
     * Is request handled.
     */
    private boolean handled;
    /**
     * Target DLMS object
     */
    private GXDLMSObject target;
    /**
     * Attribute index.
     */
    private int index;
    /**
     * Data type of the value.
     */
    private DataType dataType;
    /**
     * Optional selector.
     */
    private int selector;
    /**
     * Optional parameters.
     */
    private Object parameters;

    /**
     * Occurred error.
     */
    private ErrorCode error = ErrorCode.OK;

    /**
     * Is action. This is reserved for internal use.
     */
    private boolean action;

    /**
     * Is action. This is reserved for internal use.
     */
    private GXDLMSSettings settings;

    /**
     * Is value max PDU size skipped when converting data to bytes.
     */
    private boolean skipMaxPduSize;

    /**
     * Is reply handled as byte array or octet string.
     */
    private boolean byteArray = false;

    /**
     * Row to PDU is used with Profile Generic to tell how many rows are fit to
     * one PDU.
     */
    private int rowToPdu;
    /**
     * Rows begin index.
     */
    private long rowBeginIndex;
    /**
     * Rows end index.
     */
    private long rowEndIndex;

    /**
     * DLMS server.
     */
    private GXDLMSServerBase server;

    /**
     * Invoke ID.
     */
    private long invokeId;

    /**
     * Returns the target.
     * @return Target DLMS object.
     */
    public final GXDLMSObject getTarget() {
        return target;
    }

    private void setTarget(final GXDLMSObject value) {
        target = value;
    }

    /**
     * Returns the index.
     * @return Attribute index of queried object.
     */
    public final int getIndex() {
        return index;
    }

    /**
     * Sets the index.
     * @param value New index.
     */
    public final void setIndex(final int value) {
        index = value;
    }

    /**
     * Returns the value.
     * @return Object value.
     */
    public final Object getValue() {
        return eventValue;
    }

    /**
     * Sets the value.
     * @param value
     *            Object value.
     */
    public final void setValue(final Object value) {
        eventValue = value;
    }

    /**
     * Returns the data type.
     * @return Data type of the value.
     */
    public final DataType getDataType() {
        return dataType;
    }

    /**
     * Sets the data type.
     * @param value
     *            Data type of the value.
     */
    public final void setDataType(final DataType value) {
        dataType = value;
    }

    /**
     * Returns the handled.
     * @return Is request handled.
     */
    public final boolean getHandled() {
        return handled;
    }

    /**
     * Sets the handled.
     * @param value
     *            Is request handled.
     */
    public final void setHandled(final boolean value) {
        handled = value;
    }

    /**
     * Returns the selector.
     * @return Optional selector.
     */
    public final int getSelector() {
        return selector;
    }

    /**
     * Sets the selector.
     * @param value
     *            Selector.
     */
    public final void setSelector(final int value) {
        selector = value;
    }

    /**
     * Returns the parameters.
     * @return Optional parameters.
     */
    public final Object getParameters() {
        return parameters;
    }

    /**
     * Sets the parameters.
     * @param value
     *            Optional parameters.
     */
    public final void setParameters(final Object value) {
        parameters = value;
    }

    /**
     * Constructor.
     * 
     * @param svr
     *            DLMS server.
     * @param eventTarget
     *            Event target.
     * @param eventIndex
     *            Event index.
     * @param readSelector
     *            Optional read event selector.
     * @param forParameters
     *            Optional parameters.
     */
    public ValueEventArgs(final GXDLMSServerBase svr,
            final GXDLMSObject eventTarget, final int eventIndex,
            final int readSelector, final Object forParameters) {
        server = svr;
        settings = svr.getSettings();
        dataType = DataType.NONE;
        setTarget(eventTarget);
        setIndex(eventIndex);
        selector = readSelector;
        parameters = forParameters;
    }

    /**
     * Constructor.
     * 
     * @param s
     *            DLMS settings.
     * @param eventTarget
     *            Event target.
     * @param eventIndex
     *            Event index.
     * @param readSelector
     *            Optional read event selector.
     * @param forParameters
     *            Optional parameters.
     */
    public ValueEventArgs(final GXDLMSSettings s,
            final GXDLMSObject eventTarget, final int eventIndex,
            final int readSelector, final Object forParameters) {
        settings = s;
        dataType = DataType.NONE;
        setTarget(eventTarget);
        setIndex(eventIndex);
        selector = readSelector;
        parameters = forParameters;
    }

    /**
     * Constructor.
     * 
     * @param eventTarget
     *            Event target.
     * @param eventIndex
     *            Event index.
     * @param readSelector
     *            Optional read event selector.
     * @param forParameters
     *            Optional parameters.
     */
    public ValueEventArgs(final GXDLMSObject eventTarget, final int eventIndex,
            final int readSelector, final Object forParameters) {
        dataType = DataType.NONE;
        setTarget(eventTarget);
        setIndex(eventIndex);
        selector = readSelector;
        parameters = forParameters;
    }

    /**
     * Returns the error.
     * @return Occurred error.
     */
    public final ErrorCode getError() {
        return error;
    }

    /**
     * Sets the error.
     * @param value
     *            Occurred error.
     */
    public final void setError(final ErrorCode value) {
        error = value;
    }

    /**
     * Checks whether the action flag is set.
     * @return Is action.
     */
    public final boolean isAction() {
        return action;
    }

    /**
     * Sets the action.
     * @param value
     *            Is action.
     */
    public final void setAction(final boolean value) {
        action = value;
    }

    /**
     * Returns the settings.
     * @return DLMS settings.
     */
    public final GXDLMSSettings getSettings() {
        return settings;
    }

    /**
     * Checks whether the skip max PDU size flag is set.
     * @return Is value max PDU size skipped when converting data to bytes.
     */
    public final boolean isSkipMaxPduSize() {
        return skipMaxPduSize;
    }

    /**
     * Sets the skip max PDU size.
     * @param value
     *            Is value max PDU size skipped when converting data to bytes.
     */
    public final void setSkipMaxPduSize(final boolean value) {
        skipMaxPduSize = value;
    }

    /**
     * Checks whether the byte array flag is set.
     * @return Is reply handled as byte array or octet string.
     */
    public boolean isByteArray() {
        return byteArray;
    }

    /**
     * Sets the byte array.
     * @param value
     *            Is reply handled as byte array or octet string.
     */
    public void setByteArray(final boolean value) {
        byteArray = value;
    }

    /**
     * Returns the row to PDU.
     * @return How many rows are read to one PDU.
     */
    public final int getRowToPdu() {
        return rowToPdu;
    }

    /**
     * Sets the row to PDU.
     * @param value
     *            How many rows are read to one PDU.
     */
    public final void setRowToPdu(final int value) {
        rowToPdu = value;
    }

    /**
     * Returns the row end index.
     * @return Rows end index.
     */
    public final long getRowEndIndex() {
        return rowEndIndex;
    }

    /**
     * Sets the row end index.
     * @param value
     *            Rows end index.
     */
    public final void setRowEndIndex(final long value) {
        rowEndIndex = value;
    }

    /**
     * Returns the row begin index.
     * @return Rows begin index.
     */
    public final long getRowBeginIndex() {
        return rowBeginIndex;
    }

    /**
     * Sets the row begin index.
     * @param value
     *            Rows begin index.
     */
    public final void setRowBeginIndex(final long value) {
        rowBeginIndex = value;
    }

    /**
     * Returns the server.
     * @return DLMS server.
     */
    public final GXDLMSServerBase getServer() {
        return server;
    }

    /**
     * Returns the invoke ID.
     * @return Invoke ID.
     */
    public final long getInvokeId() {
        return invokeId;
    }

    /**
     * Sets the invoke ID.
     * @param value
     *            Invoke ID.
     */
    public final void setInvokeId(final long value) {
        invokeId = value;
    }
}