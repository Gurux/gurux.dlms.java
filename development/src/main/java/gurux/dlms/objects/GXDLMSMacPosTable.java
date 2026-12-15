package gurux.dlms.objects;

/**
 * Describes a device in the MAC personal operating space table
 */
public class GXDLMSMacPosTable {
    /**
     * Creates a {@code GXDLMSMacPosTable} with default values.
     */
    public GXDLMSMacPosTable() {
    }

    /**
     * The 16-bit address the device is using to communicate through the PAN.
     * PIB attribute 0x53.
     */
    private int shortAddress;

    /**
     * Link Quality Indicator.
     */
    private short lqi;
    /**
     * Valid time.
     */
    private int validTime;

    /**
     * Returns the short address.
     * @return The 16-bit address the device is using to communicate through the
     *         PAN. PIB attribute 0x53.
     */
    public final int getShortAddress() {
        return shortAddress;
    }

    /**
     * Sets the short address.
     * @param value
     *            The 16-bit address the device is using to communicate through
     *            the PAN. PIB attribute 0x53.
     */
    public final void setShortAddress(final int value) {
        shortAddress = value;
    }

    /**
     * Returns the LQI.
     * @return Link Quality Indicator.
     */
    public final short getLQI() {
        return lqi;
    }

    /**
     * Sets the LQI.
     * @param value
     *            Link Quality Indicator.
     */
    public final void setLQI(final short value) {
        lqi = value;
    }

    /**
     * Returns the valid time.
     * @return Valid time.
     */
    public final int getValidTime() {
        return validTime;
    }

    /**
     * Sets the valid time.
     * @param value
     *            Valid time.
     */
    public final void setValidTime(final int value) {
        validTime = value;
    }
}