// --------------------------------------------------------------------------
// Gurux Ltd
//
// Copyright (c) Gurux Ltd.
//
// SPDX-License-Identifier: GPL-2.0-only OR LicenseRef-Gurux-Commercial
// --------------------------------------------------------------------------
package gurux.dlms;

/**
 * Indicates that the available data is shorter than required for parsing.
 */
public class GXDLMSInsufficientDataException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    /**
     * Expected length.
     */
    private final int expectedLength;
    /**
     * Actual length.
     */
    private final int actualLength;

    /**
     * Initializes a new instance with the specified error information.
     *
     * @param expectedLength Number of bytes required.
     * @param actualLength Number of bytes available.
     */
    public GXDLMSInsufficientDataException(final int expectedLength, final int actualLength) {
        super("Insufficient data. Expected " + expectedLength + " bytes, but only "
                + actualLength + " bytes are available.");
        this.expectedLength = expectedLength;
        this.actualLength = actualLength;
    }

    /**
     * Returns the expected length.
     * @return Number of bytes required.
     */
    public final int getExpectedLength() {
        return expectedLength;
    }

    /**
     * Returns the actual length.
     * @return Number of bytes available.
     */
    public final int getActualLength() {
        return actualLength;
    }
}
