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

import java.math.BigInteger;
import java.security.*;
import java.util.*;

import javax.crypto.*;
import javax.xml.stream.XMLStreamException;

/**
 * Compact waveform samples retained around a trigger and their measurement scale. Physical
 * acquisition is supplied by overriding the capture hooks.
 */
public class GXDLMSMeasurementDataMonitoring extends GXDLMSObject implements IGXDLMSBase {
    /** Initializes standard protocol defaults. */
    public GXDLMSMeasurementDataMonitoring() {
        this(null, 0);
    }

    /**
     * Initializes an object with a logical name.
     *
     * @param ln Six-component logical name.
     */
    public GXDLMSMeasurementDataMonitoring(final String ln) {
        this(ln, 0);
    }

    /**
     * Initializes an object with logical and short names.
     *
     * @param ln Six-component logical name.
     * @param sn Short-name address.
     */
    public GXDLMSMeasurementDataMonitoring(final String ln, final int sn) {
        super(ObjectType.MEASUREMENT_DATA_MONITORING, ln, sn);
    }

    /** {@inheritDoc} */
    @Override
    public int getAttributeCount() {
        return 9;
    }

    /** {@inheritDoc} */
    @Override
    public int getMethodCount() {
        return 2;
    }

    /** {@inheritDoc} */
    @Override
    public int[] getAttributeIndexToRead(final boolean all) {
        List<Integer> values = new ArrayList<Integer>();
        for (int i = 1; i <= getAttributeCount(); ++i) {
            if (all
                    || (i == 1
                            ? getLogicalName() == null || getLogicalName().isEmpty()
                            : canRead(i))) {
                values.add(i);
            }
        }
        return GXDLMSObjectHelpers.toIntArray(values);
    }

    /** {@inheritDoc} */
    @Override
    public DataType getDataType(final int index) {
        switch (index) {
            case 1:
                return DataType.OCTET_STRING;
            case 2:
                return DataType.COMPACT_ARRAY;
            case 3:
                return DataType.UINT64;
            case 4:
                return DataType.STRUCTURE;
            case 5:
                return DataType.ENUM;
            case 6:
                return DataType.UINT32;
            case 7:
                return DataType.UINT32;
            case 8:
                return DataType.UINT32;
            case 9:
                return DataType.STRUCTURE;
            default:
                throw new IllegalArgumentException(message("invalidIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        return labels(
                "logicalName",
                "waveformData",
                "triggerTime",
                "triggerSource",
                "status",
                "samplingRate",
                "samplesBefore",
                "samplesAfter",
                "scalerUnit");
    }

    /** {@inheritDoc} */
    @Override
    public String[] getMethodNames() {
        return labels("reset", "trigger");
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {}

    /** Homogeneous raw waveform samples. */
    private GXArray waveformData = new GXArray();

    /**
     * Gets homogeneous raw waveform samples.
     *
     * @return Homogeneous raw waveform samples.
     */
    public GXArray getWaveformData() {
        return waveformData;
    }

    /**
     * Sets homogeneous raw waveform samples.
     *
     * @param value Homogeneous raw waveform samples.
     */
    public void setWaveformData(final GXArray value) {
        waveformData = value;
    }

    /** Unsigned 64-bit microseconds-clock trigger timestamp. */
    private BigInteger triggerTime = BigInteger.ZERO;

    /**
     * Gets unsigned 64-bit microseconds-clock trigger timestamp.
     *
     * @return Unsigned 64-bit microseconds-clock trigger timestamp.
     */
    public BigInteger getTriggerTime() {
        return triggerTime;
    }

    /**
     * Sets unsigned 64-bit microseconds-clock trigger timestamp.
     *
     * @param value Unsigned 64-bit microseconds-clock trigger timestamp.
     */
    public void setTriggerTime(final BigInteger value) {
        triggerTime = value;
    }

    /** Capture trigger origin and cause. */
    private GXDLMSMeasurementTriggerSource triggerSource = new GXDLMSMeasurementTriggerSource();

    /**
     * Gets capture trigger origin and cause.
     *
     * @return Capture trigger origin and cause.
     */
    public GXDLMSMeasurementTriggerSource getTriggerSource() {
        return triggerSource;
    }

    /**
     * Sets capture trigger origin and cause.
     *
     * @param value Capture trigger origin and cause.
     */
    public void setTriggerSource(final GXDLMSMeasurementTriggerSource value) {
        triggerSource = value;
    }

    /** Companion-profile waveform status. */
    private int status = 0;

    /**
     * Gets companion-profile waveform status.
     *
     * @return Companion-profile waveform status.
     */
    public int getStatus() {
        return status;
    }

    /**
     * Sets companion-profile waveform status.
     *
     * @param value Companion-profile waveform status.
     */
    public void setStatus(final int value) {
        status = value;
    }

    /** Measurements sampled per cycle. */
    private long samplingRate = 0;

    /**
     * Gets measurements sampled per cycle.
     *
     * @return Measurements sampled per cycle.
     */
    public long getSamplingRate() {
        return samplingRate;
    }

    /**
     * Sets measurements sampled per cycle.
     *
     * @param value Measurements sampled per cycle.
     */
    public void setSamplingRate(final long value) {
        samplingRate = value;
    }

    /** Number of samples retained before the trigger. */
    private long numberOfSamplesBeforeTrigger = 0;

    /**
     * Gets number of samples retained before the trigger.
     *
     * @return Number of samples retained before the trigger.
     */
    public long getNumberOfSamplesBeforeTrigger() {
        return numberOfSamplesBeforeTrigger;
    }

    /**
     * Sets number of samples retained before the trigger.
     *
     * @param value Number of samples retained before the trigger.
     */
    public void setNumberOfSamplesBeforeTrigger(final long value) {
        numberOfSamplesBeforeTrigger = value;
    }

    /** Number of samples recorded after the trigger. */
    private long numberOfSamplesAfterTrigger = 0;

    /**
     * Gets number of samples recorded after the trigger.
     *
     * @return Number of samples recorded after the trigger.
     */
    public long getNumberOfSamplesAfterTrigger() {
        return numberOfSamplesAfterTrigger;
    }

    /**
     * Sets number of samples recorded after the trigger.
     *
     * @param value Number of samples recorded after the trigger.
     */
    public void setNumberOfSamplesAfterTrigger(final long value) {
        numberOfSamplesAfterTrigger = value;
    }

    /** Physical unit of scaled waveform samples. */
    private Unit unit = Unit.NONE;

    /**
     * Gets physical unit of scaled waveform samples.
     *
     * @return Physical unit of scaled waveform samples.
     */
    public Unit getUnit() {
        return unit;
    }

    /**
     * Sets physical unit of scaled waveform samples.
     *
     * @param value Physical unit of scaled waveform samples.
     */
    public void setUnit(final Unit value) {
        unit = value;
    }

    /** Signed decimal scaling exponent. */
    private byte scaler;

    /** Compact-array element description, including an empty array. */
    private DataType waveformDataType = DataType.INT16;

    /**
     * Gets the compact-array sample type.
     *
     * @return Numeric sample type.
     */
    public DataType getWaveformDataType() {
        return waveformDataType;
    }

    /**
     * Sets the compact-array sample type.
     *
     * @param value Numeric sample type.
     * @throws IllegalArgumentException The type is not a numeric waveform alternative.
     */
    public void setWaveformDataType(final DataType value) {
        if (!isSampleType(value)) {
            throw new IllegalArgumentException(message("invalidSampleType"));
        }
        waveformDataType = value;
    }

    /**
     * Gets the multiplier converting samples to engineering values.
     *
     * @return Power-of-ten multiplier.
     */
    public double getScaler() {
        return Math.pow(10, scaler);
    }

    /**
     * Sets the multiplier converting samples to engineering values.
     *
     * @param value Positive power of ten representable by a signed-byte exponent.
     * @throws IllegalArgumentException The multiplier is not representable.
     */
    public void setScaler(final double value) {
        double exponent = Math.log10(value);
        if (Double.isNaN(exponent)
                || Double.isInfinite(exponent)
                || exponent < -128
                || exponent > 127
                || Math.abs(exponent - Math.rint(exponent)) > 1e-10) {
            throw new IllegalArgumentException(message("invalidScaler"));
        }
        scaler = (byte) Math.round(exponent);
    }

    /**
     * Requests waveform capture abortion.
     *
     * @param client Client encoding the request.
     * @return Encoded action request frames.
     * @throws InvalidKeyException Invalid security key.
     * @throws NoSuchAlgorithmException Unavailable security algorithm.
     * @throws NoSuchPaddingException Unavailable cipher padding.
     * @throws InvalidAlgorithmParameterException Invalid cipher parameters.
     * @throws IllegalBlockSizeException Invalid cipher block size.
     * @throws BadPaddingException Invalid cipher padding data.
     * @throws SignatureException Signature generation failed.
     */
    public byte[][] reset(final GXDLMSClient client)
            throws InvalidKeyException,
                    NoSuchAlgorithmException,
                    NoSuchPaddingException,
                    InvalidAlgorithmParameterException,
                    IllegalBlockSizeException,
                    BadPaddingException,
                    SignatureException {
        return client.method(this, 1, (byte) 0, DataType.INT8);
    }

    /**
     * Requests capture of samples around the trigger point.
     *
     * @param client Client encoding the request.
     * @return Encoded action request frames.
     * @throws InvalidKeyException Invalid security key.
     * @throws NoSuchAlgorithmException Unavailable security algorithm.
     * @throws NoSuchPaddingException Unavailable cipher padding.
     * @throws InvalidAlgorithmParameterException Invalid cipher parameters.
     * @throws IllegalBlockSizeException Invalid cipher block size.
     * @throws BadPaddingException Invalid cipher padding data.
     * @throws SignatureException Signature generation failed.
     */
    public byte[][] trigger(final GXDLMSClient client)
            throws InvalidKeyException,
                    NoSuchAlgorithmException,
                    NoSuchPaddingException,
                    InvalidAlgorithmParameterException,
                    IllegalBlockSizeException,
                    BadPaddingException,
                    SignatureException {
        return client.method(this, 2, (byte) 0, DataType.INT8);
    }

    /**
     * Lets the host abort physical waveform acquisition.
     *
     * @return True when the host accepted the abort request.
     */
    protected boolean resetCapture() {
        return false;
    }

    /**
     * Lets the host trigger physical waveform acquisition.
     *
     * @return True when the host accepted the capture request.
     */
    protected boolean triggerCapture() {
        return false;
    }

    /**
     * Checks whether a type is a numeric sample alternative.
     *
     * @param type Sample data type.
     * @return True for the ten integer or floating-point alternatives.
     */
    private static boolean isSampleType(final DataType type) {
        return type == DataType.INT8
                || type == DataType.INT16
                || type == DataType.INT32
                || type == DataType.INT64
                || type == DataType.UINT8
                || type == DataType.UINT16
                || type == DataType.UINT32
                || type == DataType.UINT64
                || type == DataType.FLOAT32
                || type == DataType.FLOAT64;
    }

    /**
     * Validates and copies homogeneous sample data atomically.
     *
     * @param value Decoded compact-array samples.
     * @throws IllegalArgumentException The samples have mixed or nonnumeric types.
     */
    private void parseWaveform(final Object value) {
        GXArray parsed = array(value);
        DataType type = waveformDataType;
        for (int i = 0; i != parsed.size(); ++i) {
            Object sample = parsed.get(i);
            DataType sampleType =
                    sample == null ? DataType.NONE : GXDLMSConverter.getDLMSDataType(sample);
            if (i == 0) {
                type = sampleType;
            }
            if (!isSampleType(sampleType) || sampleType != type) {
                throw new IllegalArgumentException(message("invalidSamples"));
            }
        }
        waveformData = parsed;
        waveformDataType = type;
    }

    /**
     * Encodes untagged samples and their compact-array type description.
     *
     * @param settings Protocol settings.
     * @return Complete compact-array AXDR value.
     * @throws IllegalArgumentException Samples do not match the configured type.
     */
    private byte[] encodeWaveform(final GXDLMSSettings settings) {
        GXByteBuffer contents = new GXByteBuffer();
        if (waveformData != null) {
            for (Object sample : waveformData) {
                if (sample == null || GXDLMSConverter.getDLMSDataType(sample) != waveformDataType) {
                    throw new IllegalArgumentException(message("invalidSamples"));
                }
                byte[] item = encode(settings, waveformDataType, sample);
                contents.set(item, 1, item.length - 1);
            }
        }
        GXByteBuffer data = new GXByteBuffer();
        data.setUInt8(DataType.COMPACT_ARRAY.getValue());
        data.setUInt8(waveformDataType.getValue());
        GXCommon.setObjectCount(contents.size(), data);
        data.set(contents.array());
        return data.array();
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        return new Object[] {
            getLogicalName(),
            waveformData,
            triggerTime,
            triggerSource,
            status,
            samplingRate,
            numberOfSamplesBeforeTrigger,
            numberOfSamplesAfterTrigger,
            new Object[] {getScaler(), unit}
        };
    }

    /** {@inheritDoc} */
    @Override
    public Object getValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        switch (e.getIndex()) {
            case 1:
                return GXCommon.logicalNameToBytes(getLogicalName());
            case 2:
                e.setByteArray(true);
                return encodeWaveform(settings);
            case 3:
                return new GXUInt64(triggerTime);
            case 4:
                if (triggerSource == null || triggerSource.getOrigin() == null) {
                    e.setError(ErrorCode.UNMATCHED_TYPE);
                    return null;
                }
                e.setByteArray(true);
                return encode(
                        settings,
                        DataType.STRUCTURE,
                        structure(
                                new GXEnum(triggerSource.getOrigin().getValue()),
                                new GXUInt16(triggerSource.getCause())));
            case 5:
                return status;
            case 6:
                return samplingRate;
            case 7:
                return numberOfSamplesBeforeTrigger;
            case 8:
                return numberOfSamplesAfterTrigger;
            case 9:
                e.setByteArray(true);
                return encode(
                        settings,
                        DataType.STRUCTURE,
                        structure(scaler, new GXEnum(unit.getValue())));
            default:
                e.setError(ErrorCode.READ_WRITE_DENIED);
                return null;
        }
    }

    /**
     * Validates an unsigned protocol integer.
     *
     * @param value Decoded numeric value.
     * @param maximum Largest permitted value.
     * @return Unsigned value.
     * @throws IllegalArgumentException The value is out of range.
     */
    private static long unsigned(final Object value, final long maximum) {
        long ret = ((Number) value).longValue();
        if (ret < 0 || ret > maximum) {
            throw new IllegalArgumentException(message("invalidUnsigned"));
        }
        return ret;
    }

    /** {@inheritDoc} */
    @Override
    public void setValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        try {
            Object value = e.getValue();
            switch (e.getIndex()) {
                case 1:
                    setLogicalName(GXCommon.toLogicalName(value));
                    break;
                case 2:
                    parseWaveform(value);
                    break;
                case 3:
                    BigInteger timestamp = new BigInteger(value.toString());
                    if (timestamp.signum() < 0 || timestamp.bitLength() > 64) {
                        throw new IllegalArgumentException(message("invalidUnsigned"));
                    }
                    triggerTime = timestamp;
                    break;
                case 4:
                    List<?> f = list(value);
                    if (f.size() != 2) {
                        throw new IllegalArgumentException(message("invalidTriggerSource"));
                    }
                    int origin = (int) unsigned(f.get(0), 1);
                    int cause = (int) unsigned(f.get(1), 65535);
                    if (origin == 0 && cause != 0) {
                        throw new IllegalArgumentException(message("invalidTriggerSource"));
                    }
                    GXDLMSMeasurementTriggerSource source = new GXDLMSMeasurementTriggerSource();
                    source.setOrigin(MeasurementTriggerOrigin.forValue(origin));
                    source.setCause(cause);
                    triggerSource = source;
                    break;
                case 5:
                    status = (int) unsigned(value, 255);
                    break;
                case 6:
                    samplingRate = unsigned(value, 0xFFFFFFFFL);
                    break;
                case 7:
                    numberOfSamplesBeforeTrigger = unsigned(value, 0xFFFFFFFFL);
                    break;
                case 8:
                    numberOfSamplesAfterTrigger = unsigned(value, 0xFFFFFFFFL);
                    break;
                case 9:
                    List<?> su = list(value);
                    if (su.size() != 2) {
                        throw new IllegalArgumentException(message("invalidScaler"));
                    }
                    int exp = number(su.get(0));
                    if (exp < -128 || exp > 127) {
                        throw new IllegalArgumentException(message("invalidScaler"));
                    }
                    Unit parsedUnit = Unit.forValue((int) unsigned(su.get(1), 255));
                    scaler = (byte) exp;
                    unit = parsedUnit;
                    break;
                default:
                    e.setError(ErrorCode.READ_WRITE_DENIED);
                    break;
            }
        } catch (IllegalArgumentException | ClassCastException | NullPointerException ex) {
            e.setError(ErrorCode.UNMATCHED_TYPE);
        }
    }

    /** {@inheritDoc} */
    @Override
    public byte[] invoke(final GXDLMSSettings settings, final ValueEventArgs e) {
        if (e.getIndex() == 1) {
            if (!resetCapture()) {
                e.setError(ErrorCode.READ_WRITE_DENIED);
            }
        } else if (e.getIndex() == 2) {
            if (numberOfSamplesBeforeTrigger == 0
                    || numberOfSamplesAfterTrigger == 0
                    || !triggerCapture()) {
                e.setError(ErrorCode.READ_WRITE_DENIED);
            }
        } else {
            e.setError(ErrorCode.READ_WRITE_DENIED);
        }
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        setWaveformDataType(
                DataType.forValue(
                        reader.readElementContentAsInt(
                                "WaveformDataType", DataType.INT16.getValue())));
        parseWaveform(reader.readElementContentAsObject("WaveformData", new GXArray(), this, 2));
        triggerTime = new BigInteger(reader.readElementContentAsString("TriggerTime", "0"));
        triggerSource = new GXDLMSMeasurementTriggerSource();
        triggerSource.setOrigin(
                MeasurementTriggerOrigin.forValue(reader.readElementContentAsInt("TriggerOrigin")));
        triggerSource.setCause(reader.readElementContentAsInt("TriggerCause"));
        status = reader.readElementContentAsInt("Status");
        samplingRate = reader.readElementContentAsLong("SamplingRate");
        numberOfSamplesBeforeTrigger =
                reader.readElementContentAsLong("NumberOfSamplesBeforeTrigger");
        numberOfSamplesAfterTrigger =
                reader.readElementContentAsLong("NumberOfSamplesAfterTrigger");
        scaler = (byte) reader.readElementContentAsInt("Scaler");
        unit = Unit.forValue(reader.readElementContentAsInt("Unit"));
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("WaveformDataType", waveformDataType.getValue());
        writer.writeElementObject(
                "WaveformData",
                waveformData == null ? new GXArray() : waveformData,
                DataType.ARRAY,
                DataType.NONE);
        writer.writeElementString("TriggerTime", triggerTime);
        writer.writeElementString(
                "TriggerOrigin", triggerSource == null ? 0 : triggerSource.getOrigin().getValue());
        writer.writeElementString(
                "TriggerCause", triggerSource == null ? 0 : triggerSource.getCause());
        writer.writeElementString("Status", status);
        writer.writeElementString("SamplingRate", samplingRate);
        writer.writeElementString("NumberOfSamplesBeforeTrigger", numberOfSamplesBeforeTrigger);
        writer.writeElementString("NumberOfSamplesAfterTrigger", numberOfSamplesAfterTrigger);
        writer.writeElementString("Scaler", scaler);
        writer.writeElementString("Unit", unit.getValue());
    }
}
