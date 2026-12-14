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

import static gurux.dlms.objects.GXDLMSDataObjectSupport.*;

import gurux.dlms.*;
import gurux.dlms.enums.*;
import gurux.dlms.internal.GXCommon;
import gurux.dlms.objects.enums.*;

import java.security.*;
import java.util.*;

import javax.crypto.*;

/** Common class, logical-name pattern and attribute captured by a Register table. */
public class GXDLMSRegisterTableDefinition {
    /** Initializes an empty register definition. */
    public GXDLMSRegisterTableDefinition() {}

    /** Common interface class of captured objects. */
    private ObjectType classId = ObjectType.REGISTER;

    /**
     * Gets common interface class of captured objects.
     *
     * @return Common interface class of captured objects.
     */
    public ObjectType getClassId() {
        return classId;
    }

    /**
     * Sets common interface class of captured objects.
     *
     * @param value Common interface class of captured objects.
     */
    public void setClassId(final ObjectType value) {
        classId = value;
    }

    /** Common logical name with group E set to 255. */
    private String logicalName = "0.0.0.0.255.255";

    /**
     * Gets common logical name with group e set to 255.
     *
     * @return Common logical name with group E set to 255.
     */
    public String getLogicalName() {
        return logicalName;
    }

    /**
     * Sets common logical name with group e set to 255.
     *
     * @param value Common logical name with group E set to 255.
     */
    public void setLogicalName(final String value) {
        logicalName = value;
    }

    /** Group E identifiers in capture order. */
    private byte[] groupEValues = new byte[0];

    /**
     * Gets group e identifiers in capture order.
     *
     * @return Group E identifiers in capture order.
     */
    public byte[] getGroupEValues() {
        return groupEValues;
    }

    /**
     * Sets group e identifiers in capture order.
     *
     * @param value Group E identifiers in capture order.
     */
    public void setGroupEValues(final byte[] value) {
        groupEValues = value;
    }

    /** Attribute index; zero selects all public attributes. */
    private int attributeIndex = 2;

    /**
     * Gets attribute index; zero selects all public attributes.
     *
     * @return Attribute index; zero selects all public attributes.
     */
    public int getAttributeIndex() {
        return attributeIndex;
    }

    /**
     * Sets attribute index; zero selects all public attributes.
     *
     * @param value Attribute index; zero selects all public attributes.
     */
    public void setAttributeIndex(final int value) {
        attributeIndex = value;
    }

    /**
     * Checks whether the definition has a valid protocol representation.
     *
     * @throws IllegalArgumentException The wildcard, class identifier, cells or attribute index is
     *     invalid.
     */
    void validate() {
        byte[] ln = GXCommon.logicalNameToBytes(logicalName);
        if (ln.length != 6
                || (ln[4] & 255) != 255
                || classId == null
                || classId.getValue() <= 0
                || classId.getValue() > 65535
                || attributeIndex < 0
                || attributeIndex > 127
                || groupEValues == null) {
            throw new IllegalArgumentException(message("invalidDefinition"));
        }
    }
}
