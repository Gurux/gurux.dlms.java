package gurux.dlms.objects;

/**
 * CoAP request response counter.
 */
public class GXCoapRequestResponseCounter {
    /**
     * Creates a {@code GXCoapRequestResponseCounter} with default values.
     */
    public GXCoapRequestResponseCounter() {
    }

    /**
     * CoAP requests received.
     */
    private long rxRequests;

    /**
     * CoAP requests sent.
     */
    private long txRequests;

    /**
     * CoAP responses received.
     */
    private long rxResponse;
    /**
     * CoAP responses sent.
     */
    private long txResponse;

    /**
     * CoAP client errors sent.
     */
    private long txClientError;
    /**
     * CoAP client errors received.
     */
    private long rxClientError;
    /**
     * CoAP server errors sent.
     */
    private long txServerError;
    /**
     * CoAP server errors received.
     */
    private long rxServerError;

    /**
     * Returns the RX requests.
     * @return CoAP requests received.
     */
    public final long getRxRequests() {
        return rxRequests;
    }

    /**
     * Sets the RX requests.
     * @param value
     *            CoAP requests received.
     */
    public final void setRxRequests(final long value) {
        rxRequests = value;
    }

    /**
     * Returns the TX requests.
     * @return CoAP requests sent.
     */
    public final long getTxRequests() {
        return txRequests;
    }

    /**
     * Sets the TX requests.
     * @param value
     *            CoAP requests sent.
     */
    public final void setTxRequests(final long value) {
        txRequests = value;
    }

    /**
     * Returns the RX response.
     * @return CoAP responses received.
     */
    public final long getRxResponse() {
        return rxResponse;
    }

    /**
     * Sets the RX response.
     * @param value
     *            CoAP responses received.
     */
    public final void setRxResponse(final long value) {
        rxResponse = value;
    }

    /**
     * Returns the TX response.
     * @return CoAP responses sent.
     */
    public final long getTxResponse() {
        return txResponse;
    }

    /**
     * Sets the TX response.
     * @param value
     *            CoAP responses sent.
     */
    public final void setTxResponse(final long value) {
        txResponse = value;
    }

    /**
     * Returns the TX client error.
     * @return CoAP client errors sent.
     */
    public final long getTxClientError() {
        return txClientError;
    }

    /**
     * Sets the TX client error.
     * @param value
     *            CoAP client errors sent.
     */
    public final void setTxClientError(final long value) {
        txClientError = value;
    }

    /**
     * Returns the RX client error.
     * @return CoAP client errors received.
     */
    public final long getRxClientError() {
        return rxClientError;
    }

    /**
     * Sets the RX client error.
     * @param value
     *            CoAP client errors received.
     */
    public final void setRxClientError(final long value) {
        rxClientError = value;
    }

    /**
     * Returns the TX server error.
     * @return CoAP server errors sent.
     */
    public final long getTxServerError() {
        return txServerError;
    }

    /**
     * Sets the TX server error.
     * @param value
     *            CoAP server errors sent.
     */
    public final void setTxServerError(final long value) {
        txServerError = value;
    }

    /**
     * Returns the RX server error.
     * @return CoAP server errors received.
     */
    public final long getRxServerError() {
        return rxServerError;
    }

    /**
     * Sets the RX server error.
     * @param value
     *            CoAP server errors received.
     */
    public final void setRxServerError(final long value) {
        rxServerError = value;
    }
}