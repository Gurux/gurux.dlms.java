package gurux.dlms.objects;

import gurux.dlms.GXDateTime;

/**
 * CoAP Capture time.
 */
public class GXCoapCaptureTime {
    /**
     * Creates a {@code GXCoapCaptureTime} with default values.
     */
    public GXCoapCaptureTime() {
    }

    /**
     * The most recent change attribute Id (3, 4 or 5).
     */
    private byte attributeId;
    /**
     * Time stamp.
     */
    private GXDateTime timeStamp;

    /**
     * Returns the attribute ID.
     * @return The most recent change attribute Id (3, 4 or 5).
     */
    public final byte getAttributeId() {
        return attributeId;
    }

    /**
     * Sets the attribute ID.
     * @param value
     *            The most recent change attribute Id (3, 4 or 5).
     */
    public final void setAttributeId(final byte value) {
        attributeId = value;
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