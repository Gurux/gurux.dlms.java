package gurux.dlms.objects;

import gurux.dlms.objects.enums.DataProtectionWrappedKeyType;

/**
 * Data protection wrapped key.
 */
public class GXDLMSDataProtectionWrappeddKey {
    /**
     * Creates a {@code GXDLMSDataProtectionWrappeddKey} with default values.
     */
    public GXDLMSDataProtectionWrappeddKey() {
    }

    /**
     * Data protectionKey type.
     */
    private DataProtectionWrappedKeyType keyType = DataProtectionWrappedKeyType.MASTER_KEY;

    /**
     * Key ciphered data.
     */
    private byte[] key;

    /**
     * Returns the key type.
     * @return Data protectionKey type.
     */
    public final DataProtectionWrappedKeyType getKeyType() {
        return keyType;
    }

    /**
     * Sets the key type.
     * @param value
     *            Data protectionKey type.
     */
    public final void setKeyType(final DataProtectionWrappedKeyType value) {
        keyType = value;
    }

    /**
     * Returns the key.
     * @return Key ciphered data.
     */
    public final byte[] getKey() {
        return key;
    }

    /**
     * Sets the key.
     * @param value
     *            Key ciphered data.
     */
    public final void setKey(final byte[] value) {
        key = value;
    }
}