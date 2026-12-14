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

/** Tracks ISO/IEC 14908 network and adaptation-layer traffic counters, with reset support in version one.
 * Instances are mutable and require external synchronization when shared.
 */
public class GXDLMSIsoIec14908Status extends GXDLMSObject implements IGXDLMSBase {

    /** Count of network packets received with CRC errors or fewer than eight bytes. */
    private int transmissionErrors;

    /** Gets count of network packets received with CRC errors or fewer than eight bytes.
     * @return Count of network packets received with CRC errors or fewer than eight bytes.
     */
    public int getTransmissionErrors() {
        return transmissionErrors;
    }

    /** Sets count of network packets received with CRC errors or fewer than eight bytes.
     * @param value Count of network packets received with CRC errors or fewer than eight bytes.
     */
    public void setTransmissionErrors(final int value) {
        transmissionErrors = value;
    }

    /** Count of transactions without the expected acknowledgement after all configured retries. */
    private int transmitTxFailure;

    /** Gets count of transactions without the expected acknowledgement after all configured retries.
     * @return Count of transactions without the expected acknowledgement after all configured retries.
     */
    public int getTransmitTxFailure() {
        return transmitTxFailure;
    }

    /** Sets count of transactions without the expected acknowledgement after all configured retries.
     * @param value Count of transactions without the expected acknowledgement after all configured retries.
     */
    public void setTransmitTxFailure(final int value) {
        transmitTxFailure = value;
    }

    /** Count of transaction retries, excluding repeated-service messages. */
    private int transmitTxRetries;

    /** Gets count of transaction retries, excluding repeated-service messages.
     * @return Count of transaction retries, excluding repeated-service messages.
     */
    public int getTransmitTxRetries() {
        return transmitTxRetries;
    }

    /** Sets count of transaction retries, excluding repeated-service messages.
     * @param value Count of transaction retries, excluding repeated-service messages.
     */
    public void setTransmitTxRetries(final int value) {
        transmitTxRetries = value;
    }

    /** Count of incoming packets discarded because the transaction database was full. */
    private int receiveTxFull;

    /** Gets count of incoming packets discarded because the transaction database was full.
     * @return Count of incoming packets discarded because the transaction database was full.
     */
    public int getReceiveTxFull() {
        return receiveTxFull;
    }

    /** Sets count of incoming packets discarded because the transaction database was full.
     * @param value Count of incoming packets discarded because the transaction database was full.
     */
    public void setReceiveTxFull(final int value) {
        receiveTxFull = value;
    }

    /** Count of addressed messages discarded because no application buffer was available. */
    private int lostMessages;

    /** Gets count of addressed messages discarded because no application buffer was available.
     * @return Count of addressed messages discarded because no application buffer was available.
     */
    public int getLostMessages() {
        return lostMessages;
    }

    /** Sets count of addressed messages discarded because no application buffer was available.
     * @param value Count of addressed messages discarded because no application buffer was available.
     */
    public void setLostMessages(final int value) {
        lostMessages = value;
    }

    /** Count of messages lost because the network buffer was missing or too small. */
    private int missedMessages;

    /** Gets count of messages lost because the network buffer was missing or too small.
     * @return Count of messages lost because the network buffer was missing or too small.
     */
    public int getMissedMessages() {
        return missedMessages;
    }

    /** Sets count of messages lost because the network buffer was missing or too small.
     * @param value Count of messages lost because the network buffer was missing or too small.
     */
    public void setMissedMessages(final int value) {
        missedMessages = value;
    }

    /** Count of layer-2 messages with a valid CRC, including messages addressed to other nodes. */
    private int layer2Received;

    /** Gets count of layer-2 messages with a valid CRC, including messages addressed to other nodes.
     * @return Count of layer-2 messages with a valid CRC, including messages addressed to other nodes.
     */
    public int getLayer2Received() {
        return layer2Received;
    }

    /** Sets count of layer-2 messages with a valid CRC, including messages addressed to other nodes.
     * @param value Count of layer-2 messages with a valid CRC, including messages addressed to other nodes.
     */
    public void setLayer2Received(final int value) {
        layer2Received = value;
    }

    /** Count of messages transmitted from layer 3 of the protocol processor. */
    private int layer3Received;

    /** Gets count of messages transmitted from layer 3 of the protocol processor.
     * @return Count of messages transmitted from layer 3 of the protocol processor.
     */
    public int getLayer3Received() {
        return layer3Received;
    }

    /** Sets count of messages transmitted from layer 3 of the protocol processor.
     * @param value Count of messages transmitted from layer 3 of the protocol processor.
     */
    public void setLayer3Received(final int value) {
        layer3Received = value;
    }

    /** Count of received messages delivered to the adaptation layer. */
    private long messagesReceived;

    /** Gets count of received messages delivered to the adaptation layer.
     * @return Count of received messages delivered to the adaptation layer.
     */
    public long getMessagesReceived() {
        return messagesReceived;
    }

    /** Sets count of received messages delivered to the adaptation layer.
     * @param value Count of received messages delivered to the adaptation layer.
     */
    public void setMessagesReceived(final long value) {
        messagesReceived = value;
    }

    /** Count of correct messages received at the adaptation layer. */
    private long messagesValidated;

    /** Gets count of correct messages received at the adaptation layer.
     * @return Count of correct messages received at the adaptation layer.
     */
    public long getMessagesValidated() {
        return messagesValidated;
    }

    /** Sets count of correct messages received at the adaptation layer.
     * @param value Count of correct messages received at the adaptation layer.
     */
    public void setMessagesValidated(final long value) {
        messagesValidated = value;
    }

    /** Reset Defaults. */
    private long[] resetDefaults = new long[10];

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
    public GXDLMSIsoIec14908Status() {
        this("0.0.32.2.0.255", 0);
    }

    /** Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSIsoIec14908Status(final String ln) {
        this(ln, 0);
    }

    /** Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSIsoIec14908Status(final String ln, final int sn) {
        super(ObjectType.ISO_IEC_14908_STATUS, ln, sn);
        setVersion(1);
        transmissionErrors = 0;
        transmitTxFailure = 0;
        transmitTxRetries = 0;
        receiveTxFull = 0;
        lostMessages = 0;
        missedMessages = 0;
        layer2Received = 0;
        layer3Received = 0;
        messagesReceived = 0;
        messagesValidated = 0;
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        Object[] values = new Object[] { getLogicalName(), transmissionErrors, transmitTxFailure, transmitTxRetries, receiveTxFull, lostMessages, missedMessages, layer2Received, layer3Received, messagesReceived, messagesValidated };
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
        return 11;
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
        String[] names = new String[] { PlcObjectResources.get("LogicalName"), PlcObjectResources.get("TransmissionErrors"), PlcObjectResources.get("TransmitTxFailure"), PlcObjectResources.get("TransmitTxRetries"), PlcObjectResources.get("ReceiveTxFull"), PlcObjectResources.get("LostMessages"), PlcObjectResources.get("MissedMessages"), PlcObjectResources.get("Layer2Received"), PlcObjectResources.get("Layer3Received"), PlcObjectResources.get("MessagesReceived"), PlcObjectResources.get("MessagesValidated") };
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
            return DataType.UINT16;
        case 3:
            return DataType.UINT16;
        case 4:
            return DataType.UINT16;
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
        case 10:
            return DataType.UINT32;
        case 11:
            return DataType.UINT32;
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
            return transmissionErrors;
        case 3:
            return transmitTxFailure;
        case 4:
            return transmitTxRetries;
        case 5:
            return receiveTxFull;
        case 6:
            return lostMessages;
        case 7:
            return missedMessages;
        case 8:
            return layer2Received;
        case 9:
            return layer3Received;
        case 10:
            return messagesReceived;
        case 11:
            return messagesValidated;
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
            transmissionErrors = ((Number) e.getValue()).intValue();
            break;
        case 3:
            transmitTxFailure = ((Number) e.getValue()).intValue();
            break;
        case 4:
            transmitTxRetries = ((Number) e.getValue()).intValue();
            break;
        case 5:
            receiveTxFull = ((Number) e.getValue()).intValue();
            break;
        case 6:
            lostMessages = ((Number) e.getValue()).intValue();
            break;
        case 7:
            missedMessages = ((Number) e.getValue()).intValue();
            break;
        case 8:
            layer2Received = ((Number) e.getValue()).intValue();
            break;
        case 9:
            layer3Received = ((Number) e.getValue()).intValue();
            break;
        case 10:
            messagesReceived = ((Number) e.getValue()).longValue();
            break;
        case 11:
            messagesValidated = ((Number) e.getValue()).longValue();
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
        if (resetDefaults == null || resetDefaults.length != 10) {
            e.setError(ErrorCode.UNMATCHED_TYPE);
            return null;
        }
        for (int pos = 0; pos < resetDefaults.length; ++pos) {
            if (resetDefaults[pos] < 0 || resetDefaults[pos] > (pos < 8 ? 65535L : 4294967295L)) {
                e.setError(ErrorCode.UNMATCHED_TYPE);
                return null;
            }
        }
        transmissionErrors = (int) resetDefaults[0];
        transmitTxFailure = (int) resetDefaults[1];
        transmitTxRetries = (int) resetDefaults[2];
        receiveTxFull = (int) resetDefaults[3];
        lostMessages = (int) resetDefaults[4];
        missedMessages = (int) resetDefaults[5];
        layer2Received = (int) resetDefaults[6];
        layer3Received = (int) resetDefaults[7];
        messagesReceived = resetDefaults[8];
        messagesValidated = resetDefaults[9];
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        transmissionErrors = reader.readElementContentAsInt("TransmissionErrors");
        transmitTxFailure = reader.readElementContentAsInt("TransmitTxFailure");
        transmitTxRetries = reader.readElementContentAsInt("TransmitTxRetries");
        receiveTxFull = reader.readElementContentAsInt("ReceiveTxFull");
        lostMessages = reader.readElementContentAsInt("LostMessages");
        missedMessages = reader.readElementContentAsInt("MissedMessages");
        layer2Received = reader.readElementContentAsInt("Layer2Received");
        layer3Received = reader.readElementContentAsInt("Layer3Received");
        messagesReceived = reader.readElementContentAsULong("MessagesReceived");
        messagesValidated = reader.readElementContentAsULong("MessagesValidated");
        resetDefaults = new long[10];
        resetDefaults[0] = reader.readElementContentAsULong("DefaultTransmissionErrors");
        resetDefaults[1] = reader.readElementContentAsULong("DefaultTransmitTxFailure");
        resetDefaults[2] = reader.readElementContentAsULong("DefaultTransmitTxRetries");
        resetDefaults[3] = reader.readElementContentAsULong("DefaultReceiveTxFull");
        resetDefaults[4] = reader.readElementContentAsULong("DefaultLostMessages");
        resetDefaults[5] = reader.readElementContentAsULong("DefaultMissedMessages");
        resetDefaults[6] = reader.readElementContentAsULong("DefaultLayer2Received");
        resetDefaults[7] = reader.readElementContentAsULong("DefaultLayer3Received");
        resetDefaults[8] = reader.readElementContentAsULong("DefaultMessagesReceived");
        resetDefaults[9] = reader.readElementContentAsULong("DefaultMessagesValidated");
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("TransmissionErrors", transmissionErrors);
        writer.writeElementString("TransmitTxFailure", transmitTxFailure);
        writer.writeElementString("TransmitTxRetries", transmitTxRetries);
        writer.writeElementString("ReceiveTxFull", receiveTxFull);
        writer.writeElementString("LostMessages", lostMessages);
        writer.writeElementString("MissedMessages", missedMessages);
        writer.writeElementString("Layer2Received", layer2Received);
        writer.writeElementString("Layer3Received", layer3Received);
        writer.writeElementString("MessagesReceived", messagesReceived);
        writer.writeElementString("MessagesValidated", messagesValidated);
        writer.writeElementString("DefaultTransmissionErrors", resetDefaults != null && resetDefaults.length > 0 ? resetDefaults[0] : 0);
        writer.writeElementString("DefaultTransmitTxFailure", resetDefaults != null && resetDefaults.length > 1 ? resetDefaults[1] : 0);
        writer.writeElementString("DefaultTransmitTxRetries", resetDefaults != null && resetDefaults.length > 2 ? resetDefaults[2] : 0);
        writer.writeElementString("DefaultReceiveTxFull", resetDefaults != null && resetDefaults.length > 3 ? resetDefaults[3] : 0);
        writer.writeElementString("DefaultLostMessages", resetDefaults != null && resetDefaults.length > 4 ? resetDefaults[4] : 0);
        writer.writeElementString("DefaultMissedMessages", resetDefaults != null && resetDefaults.length > 5 ? resetDefaults[5] : 0);
        writer.writeElementString("DefaultLayer2Received", resetDefaults != null && resetDefaults.length > 6 ? resetDefaults[6] : 0);
        writer.writeElementString("DefaultLayer3Received", resetDefaults != null && resetDefaults.length > 7 ? resetDefaults[7] : 0);
        writer.writeElementString("DefaultMessagesReceived", resetDefaults != null && resetDefaults.length > 8 ? resetDefaults[8] : 0);
        writer.writeElementString("DefaultMessagesValidated", resetDefaults != null && resetDefaults.length > 9 ? resetDefaults[9] : 0);
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
    }

}
