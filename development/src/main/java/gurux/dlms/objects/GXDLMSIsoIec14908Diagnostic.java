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
import gurux.dlms.GXDLMSClient;
import gurux.dlms.GXDLMSSettings;
import gurux.dlms.ValueEventArgs;
import gurux.dlms.enums.DataType;
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.enums.ObjectType;
import gurux.dlms.internal.GXCommon;
import gurux.dlms.objects.enums.IsoIec14908SignalQuality;
import gurux.dlms.objects.enums.IsoIec14908ModuleState;

/** Reports ISO/IEC 14908 signal quality, module state, and communication failures.
 * Instances are mutable and require external synchronization when shared.
 */
public class GXDLMSIsoIec14908Diagnostic extends GXDLMSObject implements IGXDLMSBase {

    /** Quality and inactivity status derived from the last packet received by this device. */
    private IsoIec14908SignalQuality plcSignalQualityStatus = IsoIec14908SignalQuality.NO_TRAFFIC;

    /** Gets quality and inactivity status derived from the last packet received by this device.
     * @return Quality and inactivity status derived from the last packet received by this device.
     */
    public IsoIec14908SignalQuality getPlcSignalQualityStatus() {
        return plcSignalQualityStatus;
    }

    /** Sets quality and inactivity status derived from the last packet received by this device.
     * @param value Quality and inactivity status derived from the last packet received by this device.
     */
    public void setPlcSignalQualityStatus(final IsoIec14908SignalQuality value) {
        plcSignalQualityStatus = value;
    }

    /** Last state received from the power line communication module. */
    private IsoIec14908ModuleState comModuleState = IsoIec14908ModuleState.INVALID;

    /** Gets last state received from the power line communication module.
     * @return Last state received from the power line communication module.
     */
    public IsoIec14908ModuleState getComModuleState() {
        return comModuleState;
    }

    /** Sets last state received from the power line communication module.
     * @param value Last state received from the power line communication module.
     */
    public void setComModuleState(final IsoIec14908ModuleState value) {
        comModuleState = value;
    }

    /** Received-message status byte, including the transceiver phase in the three high bits. */
    private short receivedMessageStatus;

    /** Gets received-message status byte, including the transceiver phase in the three high bits.
     * @return Received-message status byte, including the transceiver phase in the three high bits.
     */
    public short getReceivedMessageStatus() {
        return receivedMessageStatus;
    }

    /** Sets received-message status byte, including the transceiver phase in the three high bits.
     * @param value Received-message status byte, including the transceiver phase in the three high bits.
     */
    public void setReceivedMessageStatus(final short value) {
        receivedMessageStatus = value;
    }

    /** Count of addressed inbound packets discarded because no lower-layer receive buffer was available. */
    private int noReceiveBuffer;

    /** Gets count of addressed inbound packets discarded because no lower-layer receive buffer was available.
     * @return Count of addressed inbound packets discarded because no lower-layer receive buffer was available.
     */
    public int getNoReceiveBuffer() {
        return noReceiveBuffer;
    }

    /** Sets count of addressed inbound packets discarded because no lower-layer receive buffer was available.
     * @param value Count of addressed inbound packets discarded because no lower-layer receive buffer was available.
     */
    public void setNoReceiveBuffer(final int value) {
        noReceiveBuffer = value;
    }

    /** Count of adaptation-layer transmissions attempted while no stack buffer was available. */
    private int transmitNoData;

    /** Gets count of adaptation-layer transmissions attempted while no stack buffer was available.
     * @return Count of adaptation-layer transmissions attempted while no stack buffer was available.
     */
    public int getTransmitNoData() {
        return transmitNoData;
    }

    /** Sets count of adaptation-layer transmissions attempted while no stack buffer was available.
     * @param value Count of adaptation-layer transmissions attempted while no stack buffer was available.
     */
    public void setTransmitNoData(final int value) {
        transmitNoData = value;
    }

    /** Count of overflows of the MAC predictive backlog counter. */
    private int backlogOverflows;

    /** Gets count of overflows of the MAC predictive backlog counter.
     * @return Count of overflows of the MAC predictive backlog counter.
     */
    public int getBacklogOverflows() {
        return backlogOverflows;
    }

    /** Sets count of overflows of the MAC predictive backlog counter.
     * @param value Count of overflows of the MAC predictive backlog counter.
     */
    public void setBacklogOverflows(final int value) {
        backlogOverflows = value;
    }

    /** Count of acknowledgements or responses received after their transaction had completed. */
    private int lateAck;

    /** Gets count of acknowledgements or responses received after their transaction had completed.
     * @return Count of acknowledgements or responses received after their transaction had completed.
     */
    public int getLateAck() {
        return lateAck;
    }

    /** Sets count of acknowledgements or responses received after their transaction had completed.
     * @param value Count of acknowledgements or responses received after their transaction had completed.
     */
    public void setLateAck(final int value) {
        lateAck = value;
    }

    /** Count of invalid frequencies detected by the communication stack. */
    private int frequencyInvalid;

    /** Gets count of invalid frequencies detected by the communication stack.
     * @return Count of invalid frequencies detected by the communication stack.
     */
    public int getFrequencyInvalid() {
        return frequencyInvalid;
    }

    /** Sets count of invalid frequencies detected by the communication stack.
     * @param value Count of invalid frequencies detected by the communication stack.
     */
    public void setFrequencyInvalid(final int value) {
        frequencyInvalid = value;
    }

    /** Reset Defaults. */
    private long[] resetDefaults = new long[5];

    /** Gets reset Defaults.
     * @return Reset Defaults.
     */
    public long[] getResetDefaults() {
        return resetDefaults;
    }

    /** Sets reset Defaults.
     * @param value Reset Defaults.
     */
    public void setResetDefaults(final long[] value) {
        resetDefaults = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSIsoIec14908Diagnostic() {
        this("0.0.32.3.0.255", 0);
    }

    /** Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSIsoIec14908Diagnostic(final String ln) {
        this(ln, 0);
    }

    /** Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSIsoIec14908Diagnostic(final String ln, final int sn) {
        super(ObjectType.ISO_IEC_14908_DIAGNOSTIC, ln, sn);
        setVersion(1);
        noReceiveBuffer = 0;
        transmitNoData = 0;
        backlogOverflows = 0;
        lateAck = 0;
        frequencyInvalid = 0;
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        Object[] values = new Object[] { getLogicalName(), plcSignalQualityStatus, comModuleState, receivedMessageStatus, noReceiveBuffer, transmitNoData, backlogOverflows, lateAck, frequencyInvalid };
        return java.util.Arrays.copyOf(values, getAttributeCount());
    }

    /** Returns the highest supported COSEM version.
     * @return Highest supported object version.
     */
    public int getMaxSupportedVersion() {
        return 1;
    }

    /** {@inheritDoc} */
    @Override
    public int getAttributeCount() {
        return 9;
    }

    /** {@inheritDoc} */
    @Override
    public int getMethodCount() {
        return getVersion() == 0 ? 0 : 1;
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
        String[] names = new String[] { PlcObjectResources.get("LogicalName"), PlcObjectResources.get("PlcSignalQualityStatus"), PlcObjectResources.get("ComModuleState"), PlcObjectResources.get("ReceivedMessageStatus"), PlcObjectResources.get("NoReceiveBuffer"), PlcObjectResources.get("TransmitNoData"), PlcObjectResources.get("BacklogOverflows"), PlcObjectResources.get("LateAck"), PlcObjectResources.get("FrequencyInvalid") };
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
            return DataType.ENUM;
        case 3:
            return DataType.ENUM;
        case 4:
            return DataType.UINT8;
        case 5:
            return DataType.UINT16;
        case 6:
            return DataType.UINT16;
        case 7:
            return DataType.UINT16;
        case 8:
            return DataType.UINT16;
        case 9:
            return DataType.UINT16;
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
            return plcSignalQualityStatus.getValue();
        case 3:
            return comModuleState.getValue();
        case 4:
            return receivedMessageStatus;
        case 5:
            return noReceiveBuffer;
        case 6:
            return transmitNoData;
        case 7:
            return backlogOverflows;
        case 8:
            return lateAck;
        case 9:
            return frequencyInvalid;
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
            plcSignalQualityStatus = IsoIec14908SignalQuality.forValue(((Number) e.getValue()).intValue());
            break;
        case 3:
            comModuleState = IsoIec14908ModuleState.forValue(((Number) e.getValue()).intValue());
            break;
        case 4:
            receivedMessageStatus = ((Number) e.getValue()).shortValue();
            break;
        case 5:
            noReceiveBuffer = ((Number) e.getValue()).intValue();
            break;
        case 6:
            transmitNoData = ((Number) e.getValue()).intValue();
            break;
        case 7:
            backlogOverflows = ((Number) e.getValue()).intValue();
            break;
        case 8:
            lateAck = ((Number) e.getValue()).intValue();
            break;
        case 9:
            frequencyInvalid = ((Number) e.getValue()).intValue();
            break;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            break;
        }
    }

    /** Builds the counter reset action request.
     * @param client Client that builds the request frames.
     * @return Encoded action request frames.
     * @throws java.security.InvalidKeyException If a security key is invalid.
     * @throws java.security.NoSuchAlgorithmException If a security algorithm is unavailable.
     * @throws javax.crypto.NoSuchPaddingException If the padding algorithm is unavailable.
     * @throws java.security.InvalidAlgorithmParameterException If security parameters are invalid.
     * @throws javax.crypto.IllegalBlockSizeException If a cipher block is invalid.
     * @throws javax.crypto.BadPaddingException If cipher padding is invalid.
     * @throws java.security.SignatureException If signing fails.
     */
    public byte[][] reset(final GXDLMSClient client)
            throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException,
            javax.crypto.NoSuchPaddingException, java.security.InvalidAlgorithmParameterException,
            javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException, java.security.SignatureException {
        return client.method(this, 1, 0, DataType.INT8);
    }

    /** {@inheritDoc} */
    @Override
    public byte[] invoke(final GXDLMSSettings settings, final ValueEventArgs e) {
        if (e.getIndex() != 1 || getMethodCount() == 0) {
            e.setError(ErrorCode.READ_WRITE_DENIED);
            return null;
        }
        if (!(e.getParameters() instanceof Number) || ((Number) e.getParameters()).intValue() != 0) {
            e.setError(ErrorCode.UNMATCHED_TYPE);
            return null;
        }
        if (resetDefaults == null || resetDefaults.length != 5) {
            e.setError(ErrorCode.UNMATCHED_TYPE);
            return null;
        }
        for (int pos = 0; pos < resetDefaults.length; ++pos) {
            if (resetDefaults[pos] < 0 || resetDefaults[pos] > (pos < 5 ? 65535L : 4294967295L)) {
                e.setError(ErrorCode.UNMATCHED_TYPE);
                return null;
            }
        }
        noReceiveBuffer = (int) resetDefaults[0];
        transmitNoData = (int) resetDefaults[1];
        backlogOverflows = (int) resetDefaults[2];
        lateAck = (int) resetDefaults[3];
        frequencyInvalid = (int) resetDefaults[4];
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        plcSignalQualityStatus = IsoIec14908SignalQuality.forValue(reader.readElementContentAsInt("PlcSignalQualityStatus"));
        comModuleState = IsoIec14908ModuleState.forValue(reader.readElementContentAsInt("ComModuleState"));
        receivedMessageStatus = (short) reader.readElementContentAsInt("ReceivedMessageStatus");
        noReceiveBuffer = reader.readElementContentAsInt("NoReceiveBuffer");
        transmitNoData = reader.readElementContentAsInt("TransmitNoData");
        backlogOverflows = reader.readElementContentAsInt("BacklogOverflows");
        lateAck = reader.readElementContentAsInt("LateAck");
        frequencyInvalid = reader.readElementContentAsInt("FrequencyInvalid");
        resetDefaults = new long[5];
        resetDefaults[0] = reader.readElementContentAsULong("DefaultNoReceiveBuffer");
        resetDefaults[1] = reader.readElementContentAsULong("DefaultTransmitNoData");
        resetDefaults[2] = reader.readElementContentAsULong("DefaultBacklogOverflows");
        resetDefaults[3] = reader.readElementContentAsULong("DefaultLateAck");
        resetDefaults[4] = reader.readElementContentAsULong("DefaultFrequencyInvalid");
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("PlcSignalQualityStatus", plcSignalQualityStatus.getValue());
        writer.writeElementString("ComModuleState", comModuleState.getValue());
        writer.writeElementString("ReceivedMessageStatus", receivedMessageStatus);
        writer.writeElementString("NoReceiveBuffer", noReceiveBuffer);
        writer.writeElementString("TransmitNoData", transmitNoData);
        writer.writeElementString("BacklogOverflows", backlogOverflows);
        writer.writeElementString("LateAck", lateAck);
        writer.writeElementString("FrequencyInvalid", frequencyInvalid);
        writer.writeElementString("DefaultNoReceiveBuffer", resetDefaults != null && resetDefaults.length > 0 ? resetDefaults[0] : 0);
        writer.writeElementString("DefaultTransmitNoData", resetDefaults != null && resetDefaults.length > 1 ? resetDefaults[1] : 0);
        writer.writeElementString("DefaultBacklogOverflows", resetDefaults != null && resetDefaults.length > 2 ? resetDefaults[2] : 0);
        writer.writeElementString("DefaultLateAck", resetDefaults != null && resetDefaults.length > 3 ? resetDefaults[3] : 0);
        writer.writeElementString("DefaultFrequencyInvalid", resetDefaults != null && resetDefaults.length > 4 ? resetDefaults[4] : 0);
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
    }

}
