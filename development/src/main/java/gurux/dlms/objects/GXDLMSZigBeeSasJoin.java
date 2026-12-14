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

package gurux.dlms.objects;

import java.util.ArrayList;
import java.util.List;
import javax.xml.stream.XMLStreamException;
import gurux.dlms.GXDLMSSettings;
import gurux.dlms.ValueEventArgs;
import gurux.dlms.enums.DataType;
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.enums.ObjectType;
import gurux.dlms.internal.GXCommon;

/**
 * Controls scan attempts and retry intervals used to discover and rejoin a ZigBee network.
 * Instances are mutable and must be externally synchronized when shared.
 * Array and collection accessors retain caller-owned references.
 */
public class GXDLMSZigBeeSasJoin extends GXDLMSObject implements IGXDLMSBase {
    /** Maximum consecutive network discovery scans. */
    private short scanAttempts = 3;

    /**
     * Gets maximum consecutive network discovery scans.
     * @return Maximum consecutive network discovery scans.
     */
    public final short getScanAttempts() {
        return scanAttempts;
    }

    /**
     * Sets maximum consecutive network discovery scans.
     * @param value Maximum consecutive network discovery scans.
     */
    public final void setScanAttempts(final short value) {
        scanAttempts = value;
    }

    /** Delay between discovery scans in seconds. */
    private int timeBetweenScans = 1;

    /**
     * Gets delay between discovery scans in seconds.
     * @return Delay between discovery scans in seconds.
     */
    public final int getTimeBetweenScans() {
        return timeBetweenScans;
    }

    /**
     * Sets delay between discovery scans in seconds.
     * @param value Delay between discovery scans in seconds.
     */
    public final void setTimeBetweenScans(final int value) {
        timeBetweenScans = value;
    }

    /** Delay before attempting to rejoin in seconds. */
    private int rejoinInterval = 60;

    /**
     * Gets delay before attempting to rejoin in seconds.
     * @return Delay before attempting to rejoin in seconds.
     */
    public final int getRejoinInterval() {
        return rejoinInterval;
    }

    /**
     * Sets delay before attempting to rejoin in seconds.
     * @param value Delay before attempting to rejoin in seconds.
     */
    public final void setRejoinInterval(final int value) {
        rejoinInterval = value;
    }

    /** Delay after unsuccessful network rejoin in seconds. */
    private int rejoinRetryInterval = 900;

    /**
     * Gets delay after unsuccessful network rejoin in seconds.
     * @return Delay after unsuccessful network rejoin in seconds.
     */
    public final int getRejoinRetryInterval() {
        return rejoinRetryInterval;
    }

    /**
     * Sets delay after unsuccessful network rejoin in seconds.
     * @param value Delay after unsuccessful network rejoin in seconds.
     */
    public final void setRejoinRetryInterval(final int value) {
        rejoinRetryInterval = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSZigBeeSasJoin() {
        this("0.0.30.1.0.255", 0);
    }

    /**
     * Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSZigBeeSasJoin(final String ln) {
        this(ln, 0);
    }

    /**
     * Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSZigBeeSasJoin(final String ln, final int sn) {
        super(ObjectType.ZIG_BEE_SAS_JOIN, ln, sn);
        setVersion(0);
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        return new Object[] { getLogicalName(), scanAttempts, timeBetweenScans, rejoinInterval, rejoinRetryInterval };
    }

    /** {@inheritDoc} */
    @Override
    public int[] getAttributeIndexToRead(final boolean all) {
        List<Integer> attributes = new ArrayList<Integer>();
        for (int index = 1; index <= getAttributeCount(); ++index) {
            if (all || (index == 1 ? getLogicalName() == null || getLogicalName().isEmpty() : canRead(index))) {
                attributes.add(index);
            }
        }
        return GXDLMSObjectHelpers.toIntArray(attributes);
    }

    /** {@inheritDoc} */
    @Override
    public int getAttributeCount() {
        return 5;
    }

    /** {@inheritDoc} */
    @Override
    public int getMethodCount() {
        return 0;
    }

    /**
     * {@inheritDoc}
     * @throws IllegalArgumentException If the attribute index is invalid.
     */
    @Override
    public DataType getDataType(final int index) {
        switch (index) {
        case 1:
            return DataType.OCTET_STRING;
        case 2:
            return DataType.UINT8;
        case 3:
            return DataType.UINT16;
        case 4:
            return DataType.UINT16;
        case 5:
            return DataType.UINT16;
        default:
            throw new IllegalArgumentException(CoreObjectsMessages.get("InvalidAttributeIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        return new String[] { CoreObjectsMessages.get("LogicalName"), CoreObjectsMessages.get("ScanAttempts"), CoreObjectsMessages.get("TimeBetweenScans"), CoreObjectsMessages.get("RejoinInterval"), CoreObjectsMessages.get("RejoinRetryInterval") };
    }

    /** {@inheritDoc} */
    @Override
    public String[] getMethodNames() {
        return new String[] {  };
    }

    /** {@inheritDoc} */
    @Override
    public Object getValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        switch (e.getIndex()) {
        case 1:
            return GXCommon.logicalNameToBytes(getLogicalName());
        case 2:
            return scanAttempts;
        case 3:
            return timeBetweenScans;
        case 4:
            return rejoinInterval;
        case 5:
            return rejoinRetryInterval;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            return null;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void setValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        switch (e.getIndex()) {
        case 1:
            setLogicalName(GXCommon.toLogicalName(e.getValue()));
            break;
        case 2:
            scanAttempts = ((Number) e.getValue()).shortValue();
            break;
        case 3:
            timeBetweenScans = ((Number) e.getValue()).intValue();
            break;
        case 4:
            rejoinInterval = ((Number) e.getValue()).intValue();
            break;
        case 5:
            rejoinRetryInterval = ((Number) e.getValue()).intValue();
            break;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            break;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        scanAttempts = (short) reader.readElementContentAsInt("ScanAttempts");
        timeBetweenScans = reader.readElementContentAsInt("TimeBetweenScans");
        rejoinInterval = reader.readElementContentAsInt("RejoinInterval");
        rejoinRetryInterval = reader.readElementContentAsInt("RejoinRetryInterval");
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("ScanAttempts", scanAttempts);
        writer.writeElementString("TimeBetweenScans", timeBetweenScans);
        writer.writeElementString("RejoinInterval", rejoinInterval);
        writer.writeElementString("RejoinRetryInterval", rejoinRetryInterval);
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
        // All attributes are self-contained.
    }

}
