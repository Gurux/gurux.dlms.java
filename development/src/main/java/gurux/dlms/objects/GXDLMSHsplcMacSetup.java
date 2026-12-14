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

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.stream.XMLStreamException;
import gurux.dlms.GXDLMSSettings;
import gurux.dlms.GXDLMSTranslator;
import gurux.dlms.ValueEventArgs;
import gurux.dlms.enums.DataType;
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.enums.ObjectType;
import gurux.dlms.internal.GXCommon;
import gurux.dlms.objects.enums.HsplcEncryptionMode;

/** Configures HS-PLC ISO/IEC 12139-1 station identities, encryption, and collision avoidance.
 * Instances are mutable and require external synchronization when shared.
 */
public class GXDLMSHsplcMacSetup extends GXDLMSObject implements IGXDLMSBase {

    /** Primary HS-PLC group identifier, represented using the COSEM unsigned 64-bit wire type. */
    private BigInteger groupId = BigInteger.ZERO;

    /** Gets primary HS-PLC group identifier, represented using the COSEM unsigned 64-bit wire type.
     * @return Primary HS-PLC group identifier, represented using the COSEM unsigned 64-bit wire type.
     */
    public BigInteger getGroupId() {
        return groupId;
    }

    /** Sets primary HS-PLC group identifier, represented using the COSEM unsigned 64-bit wire type.
     * @param value Primary HS-PLC group identifier, represented using the COSEM unsigned 64-bit wire type.
     */
    public void setGroupId(final BigInteger value) {
        groupId = value;
    }

    /** Secondary HS-PLC group identifier, represented using the COSEM unsigned 64-bit wire type. */
    private BigInteger secondaryGroupId = BigInteger.ZERO;

    /** Gets secondary HS-PLC group identifier, represented using the COSEM unsigned 64-bit wire type.
     * @return Secondary HS-PLC group identifier, represented using the COSEM unsigned 64-bit wire type.
     */
    public BigInteger getSecondaryGroupId() {
        return secondaryGroupId;
    }

    /** Sets secondary HS-PLC group identifier, represented using the COSEM unsigned 64-bit wire type.
     * @param value Secondary HS-PLC group identifier, represented using the COSEM unsigned 64-bit wire type.
     */
    public void setSecondaryGroupId(final BigInteger value) {
        secondaryGroupId = value;
    }

    /** Identifier of this HS-PLC station. */
    private BigInteger stationId = BigInteger.ZERO;

    /** Gets identifier of this HS-PLC station.
     * @return Identifier of this HS-PLC station.
     */
    public BigInteger getStationId() {
        return stationId;
    }

    /** Sets identifier of this HS-PLC station.
     * @param value Identifier of this HS-PLC station.
     */
    public void setStationId(final BigInteger value) {
        stationId = value;
    }

    /** Identifier of the directly neighbouring parent station towards the access point. */
    private BigInteger parentStationId = BigInteger.ZERO;

    /** Gets identifier of the directly neighbouring parent station towards the access point.
     * @return Identifier of the directly neighbouring parent station towards the access point.
     */
    public BigInteger getParentStationId() {
        return parentStationId;
    }

    /** Sets identifier of the directly neighbouring parent station towards the access point.
     * @param value Identifier of the directly neighbouring parent station towards the access point.
     */
    public void setParentStationId(final BigInteger value) {
        parentStationId = value;
    }

    /** Whether the station currently operates as a repeater. */
    private boolean repeaterStatus;

    /** Gets whether the station currently operates as a repeater.
     * @return Whether the station currently operates as a repeater.
     */
    public boolean isRepeaterStatus() {
        return repeaterStatus;
    }

    /** Sets whether the station currently operates as a repeater.
     * @param value Whether the station currently operates as a repeater.
     */
    public void setRepeaterStatus(final boolean value) {
        repeaterStatus = value;
    }

    /** Encryption algorithm selected by the HS-PLC MAC layer. */
    private HsplcEncryptionMode encryptionMode = HsplcEncryptionMode.AES128;

    /** Gets encryption algorithm selected by the HS-PLC MAC layer.
     * @return Encryption algorithm selected by the HS-PLC MAC layer.
     */
    public HsplcEncryptionMode getEncryptionMode() {
        return encryptionMode;
    }

    /** Sets encryption algorithm selected by the HS-PLC MAC layer.
     * @param value Encryption algorithm selected by the HS-PLC MAC layer.
     */
    public void setEncryptionMode(final HsplcEncryptionMode value) {
        encryptionMode = value;
    }

    /** Encryption key used during the initial PLC registration period. */
    private byte[] initialEncryptionKey;

    /** Gets encryption key used during the initial PLC registration period.
     * @return Encryption key used during the initial PLC registration period.
     */
    public byte[] getInitialEncryptionKey() {
        return initialEncryptionKey;
    }

    /** Sets encryption key used during the initial PLC registration period.
     * @param value Encryption key used during the initial PLC registration period.
     */
    public void setInitialEncryptionKey(final byte[] value) {
        initialEncryptionKey = value;
    }

    /** Whether Request To Send and Clear To Send collision avoidance is enabled. */
    private boolean rtsCts;

    /** Gets whether Request To Send and Clear To Send collision avoidance is enabled.
     * @return Whether Request To Send and Clear To Send collision avoidance is enabled.
     */
    public boolean isRtsCts() {
        return rtsCts;
    }

    /** Sets whether Request To Send and Clear To Send collision avoidance is enabled.
     * @param value Whether Request To Send and Clear To Send collision avoidance is enabled.
     */
    public void setRtsCts(final boolean value) {
        rtsCts = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSHsplcMacSetup() {
        this("0.0.33.0.0.255", 0);
    }

    /** Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSHsplcMacSetup(final String ln) {
        this(ln, 0);
    }

    /** Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSHsplcMacSetup(final String ln, final int sn) {
        super(ObjectType.HSPLC_MAC_SETUP, ln, sn);
        setVersion(0);
        initialEncryptionKey = new byte[16];
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        Object[] values = new Object[] { getLogicalName(), groupId, secondaryGroupId, stationId, parentStationId, repeaterStatus, encryptionMode, initialEncryptionKey, rtsCts };
        return java.util.Arrays.copyOf(values, getAttributeCount());
    }

    /** Returns the highest supported COSEM version.
     * @return Highest supported object version.
     */
    public int getMaxSupportedVersion() {
        return 0;
    }

    /** {@inheritDoc} */
    @Override
    public int getAttributeCount() {
        return 9;
    }

    /** {@inheritDoc} */
    @Override
    public int getMethodCount() {
        return 0;
    }

    /** {@inheritDoc} */
    @Override
    public int[] getAttributeIndexToRead(final boolean all) {
        List<Integer> indexes = new ArrayList<Integer>();
        for (int index = 1; index <= getAttributeCount(); ++index) {
            if (all || (index == 1 ? getLogicalName() == null || getLogicalName().isEmpty() : canRead(index))) {
                indexes.add(index);
            }
        }
        return GXDLMSObjectHelpers.toIntArray(indexes);
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        String[] names = new String[] { PlcObjectResources.get("LogicalName"), PlcObjectResources.get("GroupId"), PlcObjectResources.get("SecondaryGroupId"), PlcObjectResources.get("StationId"), PlcObjectResources.get("ParentStationId"), PlcObjectResources.get("RepeaterStatus"), PlcObjectResources.get("EncryptionMode"), PlcObjectResources.get("InitialEncryptionKey"), PlcObjectResources.get("RtsCts") };
        return java.util.Arrays.copyOf(names, getAttributeCount());
    }

    /** {@inheritDoc} */
    @Override
    public String[] getMethodNames() {
        return getMethodCount() == 0 ? new String[0] : new String[] { PlcObjectResources.get("Reset") };
    }

    /** {@inheritDoc} */
    @Override
    public DataType getDataType(final int index) {
        if (index < 1 || index > getAttributeCount()) {
            throw new IllegalArgumentException(PlcObjectResources.get("InvalidIndex"));
        }
        switch (index) {
        case 1:
            return DataType.OCTET_STRING;
        case 2:
            return DataType.UINT64;
        case 3:
            return DataType.UINT64;
        case 4:
            return DataType.UINT64;
        case 5:
            return DataType.UINT64;
        case 6:
            return DataType.BOOLEAN;
        case 7:
            return DataType.ENUM;
        case 8:
            return DataType.OCTET_STRING;
        case 9:
            return DataType.BOOLEAN;
        default:
            throw new IllegalArgumentException(PlcObjectResources.get("InvalidIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public Object getValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > getAttributeCount()) {
            e.setError(ErrorCode.READ_WRITE_DENIED);
            return null;
        }
        switch (e.getIndex()) {
        case 1:
            return GXCommon.logicalNameToBytes(getLogicalName());
        case 2:
            return groupId;
        case 3:
            return secondaryGroupId;
        case 4:
            return stationId;
        case 5:
            return parentStationId;
        case 6:
            return repeaterStatus;
        case 7:
            return encryptionMode.getValue();
        case 8:
            return initialEncryptionKey;
        case 9:
            return rtsCts;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            return null;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void setValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        if (e.getIndex() < 1 || e.getIndex() > getAttributeCount()) {
            e.setError(ErrorCode.READ_WRITE_DENIED);
            return;
        }
        switch (e.getIndex()) {
        case 1:
            setLogicalName(GXCommon.toLogicalName(e.getValue()));
            break;
        case 2:
            groupId = new BigInteger(e.getValue().toString());
            break;
        case 3:
            secondaryGroupId = new BigInteger(e.getValue().toString());
            break;
        case 4:
            stationId = new BigInteger(e.getValue().toString());
            break;
        case 5:
            parentStationId = new BigInteger(e.getValue().toString());
            break;
        case 6:
            repeaterStatus = (Boolean) e.getValue();
            break;
        case 7:
            encryptionMode = HsplcEncryptionMode.forValue(((Number) e.getValue()).intValue());
            break;
        case 8:
            initialEncryptionKey = (byte[]) e.getValue();
            break;
        case 9:
            rtsCts = (Boolean) e.getValue();
            break;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            break;
        }
    }

    /** {@inheritDoc} */
    @Override
    public byte[] invoke(final GXDLMSSettings settings, final ValueEventArgs e) {
        e.setError(ErrorCode.READ_WRITE_DENIED);
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        groupId = new BigInteger(reader.readElementContentAsString("GroupId", "0"));
        secondaryGroupId = new BigInteger(reader.readElementContentAsString("SecondaryGroupId", "0"));
        stationId = new BigInteger(reader.readElementContentAsString("StationId", "0"));
        parentStationId = new BigInteger(reader.readElementContentAsString("ParentStationId", "0"));
        repeaterStatus = reader.readElementContentAsInt("RepeaterStatus") != 0;
        encryptionMode = HsplcEncryptionMode.forValue(reader.readElementContentAsInt("EncryptionMode"));
        initialEncryptionKey = GXDLMSTranslator.hexToBytes(reader.readElementContentAsString("InitialEncryptionKey"));
        rtsCts = reader.readElementContentAsInt("RtsCts") != 0;
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("GroupId", groupId);
        writer.writeElementString("SecondaryGroupId", secondaryGroupId);
        writer.writeElementString("StationId", stationId);
        writer.writeElementString("ParentStationId", parentStationId);
        writer.writeElementString("RepeaterStatus", repeaterStatus);
        writer.writeElementString("EncryptionMode", encryptionMode.getValue());
        writer.writeElementString("InitialEncryptionKey", GXDLMSTranslator.toHex(initialEncryptionKey));
        writer.writeElementString("RtsCts", rtsCts);
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
    }

}
