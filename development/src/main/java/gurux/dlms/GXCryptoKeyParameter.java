package gurux.dlms;

import java.security.PrivateKey;
import java.security.PublicKey;

import gurux.dlms.enums.CryptoKeyType;
import gurux.dlms.enums.Security;
import gurux.dlms.objects.enums.CertificateType;
import gurux.dlms.objects.enums.SecurityPolicy;
import gurux.dlms.objects.enums.SecuritySuite;

/**
 * Crypto key parameter is used to get public or private key.
 */
public class GXCryptoKeyParameter {
    /**
     * Creates a {@code GXCryptoKeyParameter} with default values.
     */
    public GXCryptoKeyParameter() {
    }


    private int command;
    /**
     * Crypto key type.
     */
    private CryptoKeyType keyType;

    /**
     * Is data encrypted or decrypted.
     */
    private boolean encrypt;

    /**
     * Encrypted data.
     */
    private byte[] encrypted;

    /**
     * Decrypted data.
     */
    private byte[] plainText;

    /**
     * Used security.
     */
    private Security security;

    /**
     * Used security suite.
     */
    private SecuritySuite securitySuite;

    /**
     * Used security policy.
     */
    private java.util.Set<SecurityPolicy> securityPolicy;

    /**
     * Used certificate type.
     */
    private CertificateType certificateType;

    /**
     * System title
     */
    private byte[] systemTitle;

    /**
     * Recipient system title.
     */
    private byte[] recipientSystemTitle;

    /**
     * Block cipher key.
     */
    private byte[] blockCipherKey;

    /**
     * Authentication key.
     */
    private byte[] authenticationKey;

    /**
     * Frame counter. Invocation counter.
     */
    private long invocationCounter;

    /**
     * Transaction Id.
     */
    private byte[] transactionId;

    /**
     * Private key to used to encrypt the data.
     */
    private PrivateKey privateKey;

    /**
     * Public key to used to decrypt the data.
     */
    private PublicKey publicKey;

    /**
     * Returns the encrypt.
     * @return Is data encrypted or decrypted.
     */
    public final boolean getEncrypt() {
        return encrypt;
    }

    /**
     * Sets the encrypt.
     * @param value
     *            Is data encrypted or decrypted.
     */
    public final void setEncrypt(final boolean value) {
        encrypt = value;
    }

    /**
     * Returns the security suite.
     * @return Used security suite.
     */
    public final SecuritySuite getSecuritySuite() {
        return securitySuite;
    }

    /**
     * Sets the security suite.
     * @param value
     *            Used security suite.
     */
    public final void setSecuritySuite(final SecuritySuite value) {
        securitySuite = value;
    }

    /**
     * Returns the certificate type.
     * @return Used certificate type.
     */
    public final CertificateType getCertificateType() {
        return certificateType;
    }

    /**
     * Sets the certificate type.
     * @param value
     *            Used certificate type.
     */
    public final void setCertificateType(final CertificateType value) {
        certificateType = value;
    }

    /**
     * Returns the system title.
     * @return System title
     */
    public final byte[] getSystemTitle() {
        return systemTitle;
    }

    /**
     * Sets the system title.
     * @param value
     *            System title
     */
    public final void setSystemTitle(final byte[] value) {
        systemTitle = value;
    }

    /**
     * Returns the private key.
     * @return Private key to used to encrypt the data.
     */
    public final PrivateKey getPrivateKey() {
        return privateKey;
    }

    /**
     * Sets the private key.
     * @param value
     *            Private key to used to encrypt the data.
     */
    public final void setPrivateKey(final PrivateKey value) {
        privateKey = value;
    }

    /**
     * Returns the public key.
     * @return Public key to used to decrypt the data.
     */
    public final PublicKey getPublicKey() {
        return publicKey;
    }

    /**
     * Sets the public key.
     * @param value
     *            Public key to used to decrypt the data.
     */
    public final void setPublicKey(final PublicKey value) {
        publicKey = value;
    }

    /**
     * Returns the plain text.
     * @return Decrypted data.
     */
    public byte[] getPlainText() {
        return plainText;
    }

    /**
     * Sets the plain text.
     * @param value
     *            Decrypted data.
     */
    public void setPlainText(final byte[] value) {
        plainText = value;
    }

    /**
     * Returns the encrypted.
     * @return Encrypted data.
     */
    public byte[] getEncrypted() {
        return encrypted;
    }

    /**
     * Sets the encrypted.
     * @param value
     *            Encrypted data.
     */
    public void setEncrypted(final byte[] value) {
        encrypted = value;
    }

    /**
     * Returns the security policy.
     * @return Used security policy.
     */
    public java.util.Set<SecurityPolicy> getSecurityPolicy() {
        return securityPolicy;
    }

    /**
     * Sets the security policy.
     * @param value
     *            Used security policy.
     */
    public void setSecurityPolicy(final java.util.Set<SecurityPolicy> value) {
        securityPolicy = value;
    }

    /**
     * Returns the recipient system title.
     * @return Recipient system title.
     */
    public byte[] getRecipientSystemTitle() {
        return recipientSystemTitle;
    }

    /**
     * Sets the recipient system title.
     * @param value
     *            Recipient system title.
     */
    public void setRecipientSystemTitle(final byte[] value) {
        recipientSystemTitle = value;
    }

    /**
     * Returns the block cipher key.
     * @return Block cipher key.
     */
    public byte[] getBlockCipherKey() {
        return blockCipherKey;
    }

    /**
     * Sets the block cipher key.
     * @param value
     *            Block cipher key.
     */
    public void setBlockCipherKey(final byte[] value) {
        blockCipherKey = value;
    }

    /**
     * Returns the authentication key.
     * @return Authentication key.
     */
    public byte[] getAuthenticationKey() {
        return authenticationKey;
    }

    /**
     * Sets the authentication key.
     * @param value
     *            Authentication key.
     */
    public void setAuthenticationKey(final byte[] value) {
        authenticationKey = value;
    }

    /**
     * Returns the invocation counter.
     * @return Frame counter. Invocation counter.
     */
    public long getInvocationCounter() {
        return invocationCounter;
    }

    /**
     * Sets the invocation counter.
     * @param value
     *            Frame counter. Invocation counter.
     */
    public void setInvocationCounter(final long value) {
        invocationCounter = value;
    }

    /**
     * Returns the transaction ID.
     * @return Transaction Id.
     */
    public byte[] getTransactionId() {
        return transactionId;
    }

    /**
     * Sets the transaction ID.
     * @param value
     *            Transaction Id.
     */
    public void setTransactionId(byte[] value) {
        transactionId = value;
    }

    /**
     * Returns the key type.
     * @return Crypto key type.
     */
    public CryptoKeyType getKeyType() {
        return keyType;
    }

    /**
     * Sets the key type.
     * @param value
     *            Crypto key type.
     */
    public void setKeyType(final CryptoKeyType value) {
        keyType = value;
    }

    /**
     * Returns the command.
     * @return Command.
     */
    public int getCommand() {
        return command;
    }

    /**
     * Sets the command.
     * @param value
     *            Command.
     */
    public void setCommand(final int value) {
        command = value;
    }

    /**
     * Returns the security.
     * @return Used security
     */
    public Security getSecurity() {
        return security;
    }

    /**
     * Sets the security.
     * @param value
     *            Used security
     */
    public void setSecurity(final Security value) {
        security = value;
    }
}
