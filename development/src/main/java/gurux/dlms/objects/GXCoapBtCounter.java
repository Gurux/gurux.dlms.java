package gurux.dlms.objects;

/**
 * Bt counter.
 */
public class GXCoapBtCounter {
    /**
     * Creates a {@code GXCoapBtCounter} with default values.
     */
    public GXCoapBtCounter() {
    }

    /**
     * CoAP Block-Wise Transfers started.
     */
    private long blockWiseTransferStarted;

    /**
     * CoAP Block-Wise Transfers completed.
     */
    private long blockWiseTransferCompleted;

    /**
     * CoAP Block-Wise Transfers timeouts.
     */
    private long blockWiseTransferTimeout;

    /**
     * Returns the block wise transfer started.
     * @return CoAP Block-Wise Transfers started.
     */
    public final long getBlockWiseTransferStarted() {
        return blockWiseTransferStarted;
    }

    /**
     * Sets the block wise transfer started.
     * @param value
     *            CoAP Block-Wise Transfers started.
     */
    public final void setBlockWiseTransferStarted(final long value) {
        blockWiseTransferStarted = value;
    }

    /**
     * Returns the block wise transfer completed.
     * @return CoAP Block-Wise Transfers completed.
     */
    public final long getBlockWiseTransferCompleted() {
        return blockWiseTransferCompleted;
    }

    /**
     * Sets the block wise transfer completed.
     * @param value
     *            CoAP Block-Wise Transfers completed.
     */
    public final void setBlockWiseTransferCompleted(final long value) {
        blockWiseTransferCompleted = value;
    }

    /**
     * Returns the block wise transfer timeout.
     * @return CoAP Block-Wise Transfers timeouts.
     */
    public final long getBlockWiseTransferTimeout() {
        return blockWiseTransferTimeout;
    }

    /**
     * Sets the block wise transfer timeout.
     * @param value
     *            CoAP Block-Wise Transfers timeouts.
     */
    public final void setBlockWiseTransferTimeout(final long value) {
        blockWiseTransferTimeout = value;
    }
}