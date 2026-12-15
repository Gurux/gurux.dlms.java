//
// --------------------------------------------------------------------------
//  Gurux Ltd
package gurux.dlms;

import gurux.dlms.enums.ErrorCode;
import gurux.dlms.objects.GXDLMSObject;

/**
 * Access item is used to generate Access Service message.
 */
public class GXDLMSAccessItem {
    /**
     * COSEM target object.
     */
    private GXDLMSObject target;
    /**
     * Executed command type.
     */
    private int command;

    /**
     * Attribute index.
     */
    private int index;

    /**
     * Reply error code.
     */
    private ErrorCode error;

    /*
     * Reply value.
     */
    private Object value;

    /**
     * Returns the target.
     * @return COSEM target object.
     */
    public final GXDLMSObject getTarget() {
        return target;
    }

    /**
     * Sets the target.
     * @param value
     *            COSEM target object.
     */
    public final void setTarget(final GXDLMSObject value) {
        target = value;
    }

    /**
     * Returns the command.
     * @return Executed command type.
     */
    public final int getCommand() {
        return command;
    }

    /**
     * Returns the index.
     * @return Attribute index.
     */
    public final int getIndex() {
        return index;
    }

    /**
     * Sets the index.
     * @param value
     *            Attribute index.
     */
    public final void setIndex(final int value) {
        index = value;
    }

    /**
     * Constructor.
     */
    public GXDLMSAccessItem() {
    }

    /**
     * Constructor.
     * 
     * @param commandType
     *            Command to execute.
     * @param targetObject
     *            COSEM target object.
     * @param attributeIndex
     *            Attribute index.
     */
    public GXDLMSAccessItem(final int commandType,
            final GXDLMSObject targetObject, final int attributeIndex) {
        command = commandType;
        target = targetObject;
        index = attributeIndex;
    }

    /**
     * Returns the error.
     * @return Reply error code.
     */
    public ErrorCode getError() {
        return error;
    }

    /**
     * Sets the error.
     * @param error
     *            Reply error code.
     */
    public void setError(final ErrorCode error) {
        this.error = error;
    }

    /**
     * Returns the value.
     * @return Reply value.
     */
    public Object getValue() {
        return value;
    }

    /**
     * Sets the value.
     * @param val
     *            Reply value
     */
    public void setValue(final Object val) {
        value = val;
    }
}
