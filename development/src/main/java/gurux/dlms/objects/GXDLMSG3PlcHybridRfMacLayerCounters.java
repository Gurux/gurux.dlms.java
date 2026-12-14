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

/** Records G3 hybrid RF MAC transmission, reception, integrity, and security counters.
 * Instances are mutable and require external synchronization when shared.
 */
public class GXDLMSG3PlcHybridRfMacLayerCounters extends GXDLMSObject implements IGXDLMSBase {

    /** Count of transmitted RF data packets acknowledged after exactly one retry. */
    private long macRetryCountRf;

    /** Gets count of transmitted RF data packets acknowledged after exactly one retry.
     * @return Count of transmitted RF data packets acknowledged after exactly one retry.
     */
    public long getMacRetryCountRf() {
        return macRetryCountRf;
    }

    /** Sets count of transmitted RF data packets acknowledged after exactly one retry.
     * @param value Count of transmitted RF data packets acknowledged after exactly one retry.
     */
    public void setMacRetryCountRf(final long value) {
        macRetryCountRf = value;
    }

    /** Count of transmitted RF data packets acknowledged after more than one retry. */
    private long macMultipleRetryCountRf;

    /** Gets count of transmitted RF data packets acknowledged after more than one retry.
     * @return Count of transmitted RF data packets acknowledged after more than one retry.
     */
    public long getMacMultipleRetryCountRf() {
        return macMultipleRetryCountRf;
    }

    /** Sets count of transmitted RF data packets acknowledged after more than one retry.
     * @param value Count of transmitted RF data packets acknowledged after more than one retry.
     */
    public void setMacMultipleRetryCountRf(final long value) {
        macMultipleRetryCountRf = value;
    }

    /** Count of transmitted RF data packets that exhausted the frame retry limit. */
    private long macTxFailCountRf;

    /** Gets count of transmitted RF data packets that exhausted the frame retry limit.
     * @return Count of transmitted RF data packets that exhausted the frame retry limit.
     */
    public long getMacTxFailCountRf() {
        return macTxFailCountRf;
    }

    /** Sets count of transmitted RF data packets that exhausted the frame retry limit.
     * @param value Count of transmitted RF data packets that exhausted the frame retry limit.
     */
    public void setMacTxFailCountRf(final long value) {
        macTxFailCountRf = value;
    }

    /** Count of RF data packets acknowledged after the initial transmission. */
    private long macTxSuccessCountRf;

    /** Gets count of RF data packets acknowledged after the initial transmission.
     * @return Count of RF data packets acknowledged after the initial transmission.
     */
    public long getMacTxSuccessCountRf() {
        return macTxSuccessCountRf;
    }

    /** Sets count of RF data packets acknowledged after the initial transmission.
     * @param value Count of RF data packets acknowledged after the initial transmission.
     */
    public void setMacTxSuccessCountRf(final long value) {
        macTxSuccessCountRf = value;
    }

    /** Count of RF data packets discarded because their frame check sequence was incorrect. */
    private long macFcsErrorCountRf;

    /** Gets count of RF data packets discarded because their frame check sequence was incorrect.
     * @return Count of RF data packets discarded because their frame check sequence was incorrect.
     */
    public long getMacFcsErrorCountRf() {
        return macFcsErrorCountRf;
    }

    /** Sets count of RF data packets discarded because their frame check sequence was incorrect.
     * @param value Count of RF data packets discarded because their frame check sequence was incorrect.
     */
    public void setMacFcsErrorCountRf(final long value) {
        macFcsErrorCountRf = value;
    }

    /** Count of RF data packets for which incoming security processing did not succeed. */
    private long macSecurityFailureCountRf;

    /** Gets count of RF data packets for which incoming security processing did not succeed.
     * @return Count of RF data packets for which incoming security processing did not succeed.
     */
    public long getMacSecurityFailureCountRf() {
        return macSecurityFailureCountRf;
    }

    /** Sets count of RF data packets for which incoming security processing did not succeed.
     * @param value Count of RF data packets for which incoming security processing did not succeed.
     */
    public void setMacSecurityFailureCountRf(final long value) {
        macSecurityFailureCountRf = value;
    }

    /** Count of RF data packets with a previously received sequence number. */
    private long macDuplicateFrameCountRf;

    /** Gets count of RF data packets with a previously received sequence number.
     * @return Count of RF data packets with a previously received sequence number.
     */
    public long getMacDuplicateFrameCountRf() {
        return macDuplicateFrameCountRf;
    }

    /** Sets count of RF data packets with a previously received sequence number.
     * @param value Count of RF data packets with a previously received sequence number.
     */
    public void setMacDuplicateFrameCountRf(final long value) {
        macDuplicateFrameCountRf = value;
    }

    /** Count of RF data packets received correctly. */
    private long macRxSuccessCountRf;

    /** Gets count of RF data packets received correctly.
     * @return Count of RF data packets received correctly.
     */
    public long getMacRxSuccessCountRf() {
        return macRxSuccessCountRf;
    }

    /** Sets count of RF data packets received correctly.
     * @param value Count of RF data packets received correctly.
     */
    public void setMacRxSuccessCountRf(final long value) {
        macRxSuccessCountRf = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSG3PlcHybridRfMacLayerCounters() {
        this("0.0.29.3.0.255", 0);
    }

    /** Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSG3PlcHybridRfMacLayerCounters(final String ln) {
        this(ln, 0);
    }

    /** Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSG3PlcHybridRfMacLayerCounters(final String ln, final int sn) {
        super(ObjectType.G3_PLC_HYBRID_RF_MAC_LAYER_COUNTERS, ln, sn);
        setVersion(0);
        macRetryCountRf = 0;
        macMultipleRetryCountRf = 0;
        macTxFailCountRf = 0;
        macTxSuccessCountRf = 0;
        macFcsErrorCountRf = 0;
        macSecurityFailureCountRf = 0;
        macDuplicateFrameCountRf = 0;
        macRxSuccessCountRf = 0;
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        Object[] values = new Object[] { getLogicalName(), macRetryCountRf, macMultipleRetryCountRf, macTxFailCountRf, macTxSuccessCountRf, macFcsErrorCountRf, macSecurityFailureCountRf, macDuplicateFrameCountRf, macRxSuccessCountRf };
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
        return 1;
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
        String[] names = new String[] { PlcObjectResources.get("LogicalName"), PlcObjectResources.get("MacRetryCountRf"), PlcObjectResources.get("MacMultipleRetryCountRf"), PlcObjectResources.get("MacTxFailCountRf"), PlcObjectResources.get("MacTxSuccessCountRf"), PlcObjectResources.get("MacFcsErrorCountRf"), PlcObjectResources.get("MacSecurityFailureCountRf"), PlcObjectResources.get("MacDuplicateFrameCountRf"), PlcObjectResources.get("MacRxSuccessCountRf") };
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
            return DataType.UINT32;
        case 3:
            return DataType.UINT32;
        case 4:
            return DataType.UINT32;
        case 5:
            return DataType.UINT32;
        case 6:
            return DataType.UINT32;
        case 7:
            return DataType.UINT32;
        case 8:
            return DataType.UINT32;
        case 9:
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
            return macRetryCountRf;
        case 3:
            return macMultipleRetryCountRf;
        case 4:
            return macTxFailCountRf;
        case 5:
            return macTxSuccessCountRf;
        case 6:
            return macFcsErrorCountRf;
        case 7:
            return macSecurityFailureCountRf;
        case 8:
            return macDuplicateFrameCountRf;
        case 9:
            return macRxSuccessCountRf;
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
            macRetryCountRf = ((Number) e.getValue()).longValue();
            break;
        case 3:
            macMultipleRetryCountRf = ((Number) e.getValue()).longValue();
            break;
        case 4:
            macTxFailCountRf = ((Number) e.getValue()).longValue();
            break;
        case 5:
            macTxSuccessCountRf = ((Number) e.getValue()).longValue();
            break;
        case 6:
            macFcsErrorCountRf = ((Number) e.getValue()).longValue();
            break;
        case 7:
            macSecurityFailureCountRf = ((Number) e.getValue()).longValue();
            break;
        case 8:
            macDuplicateFrameCountRf = ((Number) e.getValue()).longValue();
            break;
        case 9:
            macRxSuccessCountRf = ((Number) e.getValue()).longValue();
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
        macRetryCountRf = 0;
        macMultipleRetryCountRf = 0;
        macTxFailCountRf = 0;
        macTxSuccessCountRf = 0;
        macFcsErrorCountRf = 0;
        macSecurityFailureCountRf = 0;
        macDuplicateFrameCountRf = 0;
        macRxSuccessCountRf = 0;
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        macRetryCountRf = reader.readElementContentAsULong("MacRetryCountRf");
        macMultipleRetryCountRf = reader.readElementContentAsULong("MacMultipleRetryCountRf");
        macTxFailCountRf = reader.readElementContentAsULong("MacTxFailCountRf");
        macTxSuccessCountRf = reader.readElementContentAsULong("MacTxSuccessCountRf");
        macFcsErrorCountRf = reader.readElementContentAsULong("MacFcsErrorCountRf");
        macSecurityFailureCountRf = reader.readElementContentAsULong("MacSecurityFailureCountRf");
        macDuplicateFrameCountRf = reader.readElementContentAsULong("MacDuplicateFrameCountRf");
        macRxSuccessCountRf = reader.readElementContentAsULong("MacRxSuccessCountRf");
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("MacRetryCountRf", macRetryCountRf);
        writer.writeElementString("MacMultipleRetryCountRf", macMultipleRetryCountRf);
        writer.writeElementString("MacTxFailCountRf", macTxFailCountRf);
        writer.writeElementString("MacTxSuccessCountRf", macTxSuccessCountRf);
        writer.writeElementString("MacFcsErrorCountRf", macFcsErrorCountRf);
        writer.writeElementString("MacSecurityFailureCountRf", macSecurityFailureCountRf);
        writer.writeElementString("MacDuplicateFrameCountRf", macDuplicateFrameCountRf);
        writer.writeElementString("MacRxSuccessCountRf", macRxSuccessCountRf);
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
    }

}
