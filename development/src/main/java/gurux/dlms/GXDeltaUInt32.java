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
 * GXDeltaUInt32 represents a mutable delta UInt32 value.
 * Instances require external synchronization when shared across threads.
 */
public class GXDeltaUInt32 extends Number implements Comparable<GXDeltaUInt32> {

    /** Serialization version retained for compatibility. */
    private static final long serialVersionUID = 1L;

    /**
     * A constant holding the minimum value an {@code GXDeltaUInt32} can have.
     */
    @Native
    public static final long MIN_VALUE = 0x0000000;

    /**
     * Legacy maximum-value constant, retained with its original signed bit pattern.
     */
    @Native
    public static final long MAX_VALUE = 0xffffffff;

    /**
     * Delta value; its serialized field name is retained for compatibility.
     */
    private long _value;

    /**
     * Creates a zero-valued delta.
     */
    public GXDeltaUInt32() {
    }

    /**
     * Creates a delta with the supplied numeric representation.
     * 
     * @param value
     *            Initial delta value.
     */
    public GXDeltaUInt32(final long value) {
        _value = value;
    }

    /**
     * Returns the numeric delta representation.
     * @return Delta value.
     */
    public long getValue() {
        return _value;
    }

    /**
     * Updates the numeric delta representation.
     * @param value
     *            Delta value.
     */
    public void setValue(final long value) {
        _value = value;
    }

    /** Returns the delta using the legacy accessor.
     * @return Delta value.
     * @deprecated Use {@link #getValue()} instead.
     */
    @Deprecated
    public long get_value() {
        return getValue();
    }

    /** Updates the delta using the legacy accessor.
     * @param value Delta value.
     * @deprecated Use {@link #setValue(long)} instead.
     */
    @Deprecated
    public void set_value(final long value) {
        setValue(value);
    }

    /** {@inheritDoc} */
    @Override
    public int intValue() {
        return (int) _value;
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
    public int compareTo(GXDeltaUInt32 o) {
        return compare(this._value, o._value);
    }

    /** Compares two numeric delta representations.
     * @param x First numeric representation.
     * @param y Second numeric representation.
     * @return A negative number, zero, or a positive number according to ordering.
     */
    public static int compare(final long x, final long y) {
        return (x < y) ? -1 : ((x == y) ? 0 : 1);
    }

    /** {@inheritDoc} */
    @Override
    public boolean equals(Object x) {
        if (x instanceof GXDeltaUInt32) {
            return ((Long) _value).equals(((GXDeltaUInt32) x)._value);
        }
        return ((Long) _value).equals(x);
    }

    /** {@inheritDoc} */
    @Override
    public int hashCode() {
        return ((Long) _value).hashCode();
    }
}