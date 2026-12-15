package gurux.dlms.objects;

/**
 * Data protection agreed key.
 */
public class GXDLMSDataProtectionAgreedKey {
    /**
     * Creates a {@code GXDLMSDataProtectionAgreedKey} with default values.
     */
    public GXDLMSDataProtectionAgreedKey() {
    }

    /**
     * Key parameters.
     */
    private byte[] parameters;

    /**
     * Key ciphered data.
     */
    private byte[] data;

    /**
     * Returns the parameters.
     * @return Parameters.
     */
    public final byte[] getParameters() {
        return parameters;
    }

    /**
     * Sets the parameters.
     * @param value New parameters.
     */
    public final void setParameters(final byte[] value) {
        parameters = value;
    }

    /**
     * Returns the data.
     * @return Key ciphered data.
     */
    public final byte[] getData() {
        return data;
    }

    /**
     * Sets the data.
     * @param value
     *            Key ciphered data.
     */
    public final void setData(final byte[] value) {
        data = value;
    }
}