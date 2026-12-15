//
// --------------------------------------------------------------------------
//  Gurux Ltd
//
//
// Filename:        $HeadURL$
//
// Version:         $Revision$,
//                  $Date$
//                  $Author$
//
// Copyright (c) Gurux Ltd
//
//---------------------------------------------------------------------------
//
//  DESCRIPTION
//
// This file is a part of Gurux Device Framework.
//
// Gurux Device Framework is Open Source software; you can redistribute it
// and/or modify it under the terms of the GNU General Public License
// as published by the Free Software Foundation; version 2 of the License.
// Gurux Device Framework is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
// See the GNU General Public License for more details.
//
// More information of Gurux products: https://www.gurux.org
//
// This code is licensed under the GNU General Public License v2.
// Full text may be retrieved at http://www.gnu.org/licenses/gpl-2.0.txt
//---------------------------------------------------------------------------

package gurux.dlms.compression;

import gurux.dlms.compression.enums.MaximumStringLength;
import gurux.dlms.enums.Compression;

/** Compression is disabled until an algorithm is selected. */
public class GXCompressionOptions {
    /**
     * Creates a {@code GXCompressionOptions} with default values.
     */
    public GXCompressionOptions() {
    }

    private Compression algorithm = Compression.NONE;
    private final GXV44CompressionOptions v44 = new GXV44CompressionOptions();

    /**
     * Returns the algorithm.
     * @return Algorithm.
     */
    public final Compression getAlgorithm() {
        return algorithm;
    }

    /**
     * Sets the algorithm.
     * @param value New algorithm.
     */
    public final void setAlgorithm(final Compression value) {
        if (value == null) {
            throw new IllegalArgumentException("Invalid compression algorithm.");
        }
        algorithm = value;
    }

    /**
     * Returns the V.44 parameters used by this configuration.
     * @return The mutable V.44 settings.
     */
    public final GXV44CompressionOptions getV44() {
        return v44;
    }

    /**
     * Returns whether to compress protected messages.
     * @return True when a compression algorithm is selected.
     */
    public final boolean getEnableCompression() {
        return algorithm != Compression.NONE;
    }

    /**
     * Selects V.44 when enabled and disables compression otherwise.
     * @param value Whether to compress protected messages.
     */
    public final void setEnableCompression(final boolean value) {
        algorithm = value ? Compression.V44 : Compression.NONE;
    }

    /**
     * Returns the default codeword size.
     * @return Default codeword size.
     */
    public final int getDefaultCodewordSize() {
        return v44.getDefaultCodewordSize();
    }

    /**
     * Sets the default codeword size.
     * @param value New default codeword size.
     */
    public final void setDefaultCodewordSize(final int value) {
        v44.setDefaultCodewordSize(value);
    }

    /**
     * Returns the default ordinal size.
     * @return Default ordinal size.
     */
    public final int getDefaultOrdinalSize() {
        return v44.getDefaultOrdinalSize();
    }

    /**
     * Sets the default ordinal size.
     * @param value New default ordinal size.
     */
    public final void setDefaultOrdinalSize(final int value) {
        v44.setDefaultOrdinalSize(value);
    }

    /**
     * Returns the maximum number of codewords.
     * @return Max codewords.
     */
    public final int getMaxCodewords() {
        return v44.getMaxCodewords();
    }

    /**
     * Sets the maximum number of codewords.
     * @param value New max codewords.
     */
    public final void setMaxCodewords(final int value) {
        v44.setMaxCodewords(value);
    }

    /**
     * Returns the maximum string length.
     * @return Maximum string length.
     */
    public final MaximumStringLength getMaximumStringLength() {
        return v44.getMaximumStringLength();
    }

    /**
     * Sets the maximum string length.
     * @param value New maximum string length.
     */
    public final void setMaximumStringLength(final MaximumStringLength value) {
        v44.setMaximumStringLength(value);
    }

    /**
     * Returns the maximum dictionary size.
     * @return Max dictionary size.
     */
    public final long getMaxDictionarySize() {
        return v44.getMaxDictionarySize();
    }

    /**
     * Sets the maximum dictionary size.
     * @param value New max dictionary size.
     */
    public final void setMaxDictionarySize(final long value) {
        v44.setMaxDictionarySize(value);
    }
}
