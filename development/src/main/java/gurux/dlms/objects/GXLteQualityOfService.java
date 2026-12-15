package gurux.dlms.objects;

import gurux.dlms.objects.enums.LteCoverageEnhancement;

/**
 * Quality of service of the LTE network.
 */
public class GXLteQualityOfService {
    /**
     * Creates a {@code GXLteQualityOfService} with default values.
     */
    public GXLteQualityOfService() {
    }

    /**
     * Signal quality.
     */
    private byte signalQuality;
    /**
     * Signal level.
     */
    private byte signalLevel;
    /**
     * Signal to noise ratio.
     */
    private byte signalToNoiseRatio;
    /**
     * Coverage enhancement.
     */
    private LteCoverageEnhancement coverageEnhancement = LteCoverageEnhancement.LEVEL0;

    /**
     * Returns the signal quality.
     * @return Signal quality.
     */
    public final byte getSignalQuality() {
        return signalQuality;
    }

    /**
     * Sets the signal quality.
     * @param value
     *            Signal quality.
     */
    public final void setSignalQuality(final byte value) {
        signalQuality = value;
    }

    /**
     * Returns the signal level.
     * @return Signal level.
     */
    public final byte getSignalLevel() {
        return signalLevel;
    }

    /**
     * Sets the signal level.
     * @param value
     *            Signal level.
     */
    public final void setSignalLevel(final byte value) {
        signalLevel = value;
    }

    /**
     * Returns the signal to noise ratio.
     * @return Signal to noise ratio.
     */
    public final byte getSignalToNoiseRatio() {
        return signalToNoiseRatio;
    }

    /**
     * Sets the signal to noise ratio.
     * @param value
     *            Signal to noise ratio.
     */
    public final void setSignalToNoiseRatio(final byte value) {
        signalToNoiseRatio = value;
    }

    /**
     * Returns the coverage enhancement.
     * @return Coverage enhancement.
     */
    public final LteCoverageEnhancement getCoverageEnhancement() {
        return coverageEnhancement;
    }

    /**
     * Sets the coverage enhancement.
     * @param value
     *            Coverage enhancement.
     */
    public final void setCoverageEnhancement(LteCoverageEnhancement value) {
        coverageEnhancement = value;
    }
}