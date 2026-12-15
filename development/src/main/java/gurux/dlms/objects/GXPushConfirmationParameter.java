package gurux.dlms.objects;

import gurux.dlms.GXDateTime;

/**
 * Push confirmation parameters.
 */
public class GXPushConfirmationParameter {
    /**
     * Creates a {@code GXPushConfirmationParameter} with default values.
     */
    public GXPushConfirmationParameter() {
    }

    /**
     * Confirmation start date. Fields of date-time not specified are not used.
     */
    private GXDateTime startDate;
    /**
     * Confirmation time interval in seconds. Disabled, if zero.
     */
    private long interval;

    /**
     * Returns the start date.
     * @return Confirmation start date. Fields of date-time not specified are
     *         not used.
     */
    public final GXDateTime getStartDate() {
        return startDate;
    }

    /**
     * Sets the start date.
     * @param value
     *            Confirmation start date. Fields of date-time not specified are
     *            not used.
     */
    public final void setStartDate(final GXDateTime value) {
        startDate = value;
    }

    /**
     * Returns the interval.
     * @return Confirmation time interval in seconds. Disabled, if zero.
     */
    public final long getInterval() {
        return interval;
    }

    /**
     * Sets the interval.
     * @param value
     *            Confirmation time interval in seconds. Disabled, if zero.
     */
    public final void setInterval(final long value) {
        interval = value;
    }
}