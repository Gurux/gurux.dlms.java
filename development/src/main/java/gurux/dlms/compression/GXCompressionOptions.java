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
    private Compression algorithm = Compression.NONE;
    private final GXV44CompressionOptions v44 = new GXV44CompressionOptions();

    public final Compression getAlgorithm() {
        return algorithm;
    }

    public final void setAlgorithm(final Compression value) {
        if (value == null) {
            throw new IllegalArgumentException("Invalid compression algorithm.");
        }
        algorithm = value;
    }

    public final GXV44CompressionOptions getV44() {
        return v44;
    }

    public final boolean getEnableCompression() {
        return algorithm != Compression.NONE;
    }

    public final void setEnableCompression(final boolean value) {
        algorithm = value ? Compression.V44 : Compression.NONE;
    }

    public final int getDefaultCodewordSize() {
        return v44.getDefaultCodewordSize();
    }

    public final void setDefaultCodewordSize(final int value) {
        v44.setDefaultCodewordSize(value);
    }

    public final int getDefaultOrdinalSize() {
        return v44.getDefaultOrdinalSize();
    }

    public final void setDefaultOrdinalSize(final int value) {
        v44.setDefaultOrdinalSize(value);
    }

    public final int getMaxCodewords() {
        return v44.getMaxCodewords();
    }

    public final void setMaxCodewords(final int value) {
        v44.setMaxCodewords(value);
    }

    public final MaximumStringLength getMaximumStringLength() {
        return v44.getMaximumStringLength();
    }

    public final void setMaximumStringLength(final MaximumStringLength value) {
        v44.setMaximumStringLength(value);
    }

    public final long getMaxDictionarySize() {
        return v44.getMaxDictionarySize();
    }

    public final void setMaxDictionarySize(final long value) {
        v44.setMaxDictionarySize(value);
    }
}
