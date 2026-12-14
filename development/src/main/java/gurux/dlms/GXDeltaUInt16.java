// --------------------------------------------------------------------------
// Gurux Ltd
//
// Copyright (c) Gurux Ltd.
//
// This file is part of Gurux Device Framework.
//
// Commit: $Format:%H$
// Date:   $Format:%cI$
//
// This software is available under either of the following licenses:
//
// 1. GNU General Public License, version 2 only (GPL-2.0-only).
//    See the LICENSE file included with this distribution.
//
// 2. A commercial license granted by Gurux Ltd under a separate written
//    agreement. Use under this option requires a valid commercial license
//    and is governed by the terms of that agreement.
//
// If you have not obtained a commercial license from Gurux Ltd,
// use of this software is governed by GPL-2.0-only.
//
// Commercial licensing: https://www.gurux.fi/
//
// SPDX-License-Identifier: GPL-2.0-only OR LicenseRef-Gurux-Commercial
// --------------------------------------------------------------------------

package gurux.dlms;

import java.lang.annotation.Native;

/**
 * GXDeltaUInt16 represents a mutable delta UInt16 value.
 * Instances require external synchronization when shared across threads.
 */
public class GXDeltaUInt16 extends Number implements Comparable<GXDeltaUInt16> {
    /** Serialization version retained for compatibility. */
    private static final long serialVersionUID = 1L;

    /**
     * A constant holding the minimum value an {@code GXDeltaUInt16} can have.
     */
    @Native
    public static final int MIN_VALUE = 0x0000000;

    /**
     * A constant holding the maximum value an {@code GXDeltaUInt16} can have,
     * 2<sup>16</sup> - 1.
     */
    @Native
    public static final int MAX_VALUE = 0xffff;

    /**
     * Delta value; its serialized field name is retained for compatibility.
     */
    private int _value;

    /**
     * Creates a zero-valued delta.
     */
    public GXDeltaUInt16() {
    }

    /**
     * Creates a delta with the supplied numeric representation.
     * 
     * @param value
     *            Initial delta value.
     */
    public GXDeltaUInt16(final int value) {
        _value = value;
    }

    /**
     * Returns the numeric delta representation.
     * @return Delta value.
     */
    public int getValue() {
        return _value;
    }

    /**
     * Updates the numeric delta representation.
     * @param value
     *            Delta value.
     */
    public void setValue(final int value) {
        _value = value;
    }

    /** Returns the delta using the legacy accessor.
     * @return Delta value.
     * @deprecated Use {@link #getValue()} instead.
     */
    @Deprecated
    public int get_value() {
        return getValue();
    }

    /** Updates the delta using the legacy accessor.
     * @param value Delta value.
     * @deprecated Use {@link #setValue(int)} instead.
     */
    @Deprecated
    public void set_value(final int value) {
        setValue(value);
    }

    /** {@inheritDoc} */
    @Override
    public int intValue() {
        return _value;
    }

    /** {@inheritDoc} */
    @Override
    public long longValue() {
        return _value;
    }

    /** {@inheritDoc} */
    @Override
    public float floatValue() {
        return _value;
    }

    /** {@inheritDoc} */
    @Override
    public double doubleValue() {
        return _value;
    }

    /** {@inheritDoc} */
    @Override
    public int compareTo(GXDeltaUInt16 o) {
        return compare(this._value, o._value);
    }

    /** Compares two numeric delta representations.
     * @param x First numeric representation.
     * @param y Second numeric representation.
     * @return A negative number, zero, or a positive number according to ordering.
     */
    public static int compare(final int x, final int y) {
        return (x < y) ? -1 : ((x == y) ? 0 : 1);
    }

    /** {@inheritDoc} */
    @Override
    public boolean equals(Object x) {
        if (x instanceof GXDeltaUInt16) {
            return ((Integer) _value).equals(((GXDeltaUInt16) x)._value);
        }
        return ((Integer) _value).equals(x);
    }

    /** {@inheritDoc} */
    @Override
    public int hashCode() {
        return ((Integer) _value).hashCode();
    }
}