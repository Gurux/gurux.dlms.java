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
 * Controls APS fragmentation pacing and the number of unacknowledged blocks.
 * Instances are mutable and must be externally synchronized when shared.
 * Array and collection accessors retain caller-owned references.
 */
public class GXDLMSZigBeeSasApsFragmentation extends GXDLMSObject implements IGXDLMSBase {
    /** Milliseconds between fragmented APS blocks. */
    private int apsInterframeDelay = 50;

    /**
     * Gets milliseconds between fragmented APS blocks.
     * @return Milliseconds between fragmented APS blocks.
     */
    public final int getApsInterframeDelay() {
        return apsInterframeDelay;
    }

    /**
     * Sets milliseconds between fragmented APS blocks.
     * @param value Milliseconds between fragmented APS blocks.
     */
    public final void setApsInterframeDelay(final int value) {
        apsInterframeDelay = value;
    }

    /** Maximum consecutive unacknowledged APS blocks. */
    private int apsMaxWindowSize = 1;

    /**
     * Gets maximum consecutive unacknowledged APS blocks.
     * @return Maximum consecutive unacknowledged APS blocks.
     */
    public final int getApsMaxWindowSize() {
        return apsMaxWindowSize;
    }

    /**
     * Sets maximum consecutive unacknowledged APS blocks.
     * @param value Maximum consecutive unacknowledged APS blocks.
     */
    public final void setApsMaxWindowSize(final int value) {
        apsMaxWindowSize = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSZigBeeSasApsFragmentation() {
        this("0.0.30.2.0.255", 0);
    }

    /**
     * Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSZigBeeSasApsFragmentation(final String ln) {
        this(ln, 0);
    }

    /**
     * Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSZigBeeSasApsFragmentation(final String ln, final int sn) {
        super(ObjectType.ZIG_BEE_SAS_APS_FRAGMENTATION, ln, sn);
        setVersion(0);
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        return new Object[] { getLogicalName(), apsInterframeDelay, apsMaxWindowSize };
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
        return 3;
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
            return DataType.UINT16;
        case 3:
            return DataType.UINT16;
        default:
            throw new IllegalArgumentException(CoreObjectsMessages.get("InvalidAttributeIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        return new String[] { CoreObjectsMessages.get("LogicalName"), CoreObjectsMessages.get("ApsInterframeDelay"), CoreObjectsMessages.get("ApsMaxWindowSize") };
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
            return apsInterframeDelay;
        case 3:
            return apsMaxWindowSize;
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
            apsInterframeDelay = ((Number) e.getValue()).intValue();
            break;
        case 3:
            apsMaxWindowSize = ((Number) e.getValue()).intValue();
            break;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            break;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        apsInterframeDelay = reader.readElementContentAsInt("ApsInterframeDelay");
        apsMaxWindowSize = reader.readElementContentAsInt("ApsMaxWindowSize");
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("ApsInterframeDelay", apsInterframeDelay);
        writer.writeElementString("ApsMaxWindowSize", apsMaxWindowSize);
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
        // All attributes are self-contained.
    }

}
