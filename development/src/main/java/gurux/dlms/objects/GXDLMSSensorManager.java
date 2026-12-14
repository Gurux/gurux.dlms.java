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
import javax.xml.stream.XMLStreamException;

/** Physical sensor description and monitoring of raw and processed measurements. */
public class GXDLMSSensorManager extends GXDLMSObject implements IGXDLMSBase {
    /** Initializes standard protocol defaults. */
    public GXDLMSSensorManager() {
        this("0.0.0.0.0.0", 0);
    }

    /**
     * Initializes an object with a logical name.
     *
     * @param ln Six-component logical name.
     */
    public GXDLMSSensorManager(final String ln) {
        this(ln, 0);
    }

    /**
     * Initializes an object with logical and short names.
     *
     * @param ln Six-component logical name.
     * @param sn Short-name address.
     */
    public GXDLMSSensorManager(final String ln, final int sn) {
        super(ObjectType.SENSOR_MANAGER, ln, sn);
    }

    /** {@inheritDoc} */
    @Override
    public int getAttributeCount() {
        return 15;
    }

    /** {@inheritDoc} */
    @Override
    public int getMethodCount() {
        return 1;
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
                return DataType.OCTET_STRING;
            case 3:
                return DataType.OCTET_STRING;
            case 4:
                return DataType.ENUM;
            case 5:
                return DataType.OCTET_STRING;
            case 6:
                return DataType.ENUM;
            case 7:
                return super.getDataType(index) == DataType.NONE
                        ? GXDLMSConverter.getDLMSDataType(rawValue)
                        : super.getDataType(index);
            case 8:
                return DataType.STRUCTURE;
            case 9:
                return super.getDataType(index) == DataType.NONE
                        ? GXDLMSConverter.getDLMSDataType(status)
                        : super.getDataType(index);
            case 10:
                return DataType.DATETIME;
            case 11:
                return DataType.ARRAY;
            case 12:
                return DataType.ARRAY;
            case 13:
                return DataType.STRUCTURE;
            case 14:
                return DataType.ARRAY;
            case 15:
                return DataType.ARRAY;
            default:
                throw new IllegalArgumentException(message("invalidIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        return labels(
                "logicalName",
                "serialNumber",
                "metrologicalIdentification",
                "outputType",
                "adjustmentMethod",
                "sealingMethod",
                "rawValue",
                "scalerUnit",
                "status",
                "captureTime",
                "rawValueThresholds",
                "rawValueActions",
                "processedValue",
                "processedValueThresholds",
                "processedValueActions");
    }

    /** {@inheritDoc} */
    @Override
    public String[] getMethodNames() {
        return labels("reset");
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {}

    /** Sensor serial number octets. */
    private byte[] serialNumber = new byte[0];

    /**
     * Gets sensor serial number octets.
     *
     * @return Sensor serial number octets.
     */
    public byte[] getSerialNumber() {
        return serialNumber;
    }

    /**
     * Sets sensor serial number octets.
     *
     * @param value Sensor serial number octets.
     */
    public void setSerialNumber(final byte[] value) {
        serialNumber = value;
    }

    /** Calibration identification octets. */
    private byte[] metrologicalIdentification = new byte[0];

    /**
     * Gets calibration identification octets.
     *
     * @return Calibration identification octets.
     */
    public byte[] getMetrologicalIdentification() {
        return metrologicalIdentification;
    }

    /**
     * Sets calibration identification octets.
     *
     * @param value Calibration identification octets.
     */
    public void setMetrologicalIdentification(final byte[] value) {
        metrologicalIdentification = value;
    }

    /** Sensor output technology. */
    private SensorOutputType outputType = SensorOutputType.NOT_SPECIFIED;

    /**
     * Gets sensor output technology.
     *
     * @return Sensor output technology.
     */
    public SensorOutputType getOutputType() {
        return outputType;
    }

    /**
     * Sets sensor output technology.
     *
     * @param value Sensor output technology.
     */
    public void setOutputType(final SensorOutputType value) {
        outputType = value;
    }

    /** Adjustment method description. */
    private byte[] adjustmentMethod = new byte[0];

    /**
     * Gets adjustment method description.
     *
     * @return Adjustment method description.
     */
    public byte[] getAdjustmentMethod() {
        return adjustmentMethod;
    }

    /**
     * Sets adjustment method description.
     *
     * @param value Adjustment method description.
     */
    public void setAdjustmentMethod(final byte[] value) {
        adjustmentMethod = value;
    }

    /** Sensor seal type. */
    private SensorSealingMethod sealingMethod = SensorSealingMethod.NONE;

    /**
     * Gets sensor seal type.
     *
     * @return Sensor seal type.
     */
    public SensorSealingMethod getSealingMethod() {
        return sealingMethod;
    }

    /**
     * Sets sensor seal type.
     *
     * @param value Sensor seal type.
     */
    public void setSealingMethod(final SensorSealingMethod value) {
        sealingMethod = value;
    }

    /** Physical value captured from the sensor. */
    private Object rawValue;

    /**
     * Gets physical value captured from the sensor.
     *
     * @return Physical value captured from the sensor.
     */
    public Object getRawValue() {
        return rawValue;
    }

    /**
     * Sets physical value captured from the sensor.
     *
     * @param value Physical value captured from the sensor.
     */
    public void setRawValue(final Object value) {
        rawValue = value;
    }

    /** Raw-value scaling exponent. */
    private byte scaler = 0;

    /**
     * Gets raw-value scaling exponent.
     *
     * @return Raw-value scaling exponent.
     */
    public byte getScaler() {
        return scaler;
    }

    /**
     * Sets raw-value scaling exponent.
     *
     * @param value Raw-value scaling exponent.
     */
    public void setScaler(final byte value) {
        scaler = value;
    }

    /** Engineering unit of raw measurements. */
    private Unit unit = Unit.NONE;

    /**
     * Gets engineering unit of raw measurements.
     *
     * @return Engineering unit of raw measurements.
     */
    public Unit getUnit() {
        return unit;
    }

    /**
     * Sets engineering unit of raw measurements.
     *
     * @param value Engineering unit of raw measurements.
     */
    public void setUnit(final Unit value) {
        unit = value;
    }

    /** Instance-specific measurement status. */
    private Object status;

    /**
     * Gets instance-specific measurement status.
     *
     * @return Instance-specific measurement status.
     */
    public Object getStatus() {
        return status;
    }

    /**
     * Sets instance-specific measurement status.
     *
     * @param value Instance-specific measurement status.
     */
    public void setStatus(final Object value) {
        status = value;
    }

    /** Raw-value capture timestamp. */
    private GXDateTime captureTime = new GXDateTime(new Date(0));

    /**
     * Gets raw-value capture timestamp.
     *
     * @return Raw-value capture timestamp.
     */
    public GXDateTime getCaptureTime() {
        return captureTime;
    }

    /**
     * Sets raw-value capture timestamp.
     *
     * @param value Raw-value capture timestamp.
     */
    public void setCaptureTime(final GXDateTime value) {
        captureTime = value;
    }

    /** Raw-value threshold values. */
    private Object[] rawValueThresholds = new Object[0];

    /**
     * Gets raw-value threshold values.
     *
     * @return Raw-value threshold values.
     */
    public Object[] getRawValueThresholds() {
        return rawValueThresholds;
    }

    /**
     * Sets raw-value threshold values.
     *
     * @param value Raw-value threshold values.
     */
    public void setRawValueThresholds(final Object[] value) {
        rawValueThresholds = value;
    }

    /** Raw-value threshold scripts. */
    private GXDLMSActionSet[] rawValueActions = new GXDLMSActionSet[0];

    /**
     * Gets raw-value threshold scripts.
     *
     * @return Raw-value threshold scripts.
     */
    public GXDLMSActionSet[] getRawValueActions() {
        return rawValueActions;
    }

    /**
     * Sets raw-value threshold scripts.
     *
     * @param value Raw-value threshold scripts.
     */
    public void setRawValueActions(final GXDLMSActionSet[] value) {
        rawValueActions = value;
    }

    /** Processed-value attribute reference. */
    private GXDLMSMonitoredValue processedValue = defaultProcessed();

    /**
     * Gets processed-value attribute reference.
     *
     * @return Processed-value attribute reference.
     */
    public GXDLMSMonitoredValue getProcessedValue() {
        return processedValue;
    }

    /**
     * Sets processed-value attribute reference.
     *
     * @param value Processed-value attribute reference.
     */
    public void setProcessedValue(final GXDLMSMonitoredValue value) {
        processedValue = value;
    }

    /** Processed-value threshold values. */
    private Object[] processedValueThresholds = new Object[0];

    /**
     * Gets processed-value threshold values.
     *
     * @return Processed-value threshold values.
     */
    public Object[] getProcessedValueThresholds() {
        return processedValueThresholds;
    }

    /**
     * Sets processed-value threshold values.
     *
     * @param value Processed-value threshold values.
     */
    public void setProcessedValueThresholds(final Object[] value) {
        processedValueThresholds = value;
    }

    /** Processed-value threshold scripts. */
    private GXDLMSActionSet[] processedValueActions = new GXDLMSActionSet[0];

    /**
     * Gets processed-value threshold scripts.
     *
     * @return Processed-value threshold scripts.
     */
    public GXDLMSActionSet[] getProcessedValueActions() {
        return processedValueActions;
    }

    /**
     * Sets processed-value threshold scripts.
     *
     * @param value Processed-value threshold scripts.
     */
    public void setProcessedValueActions(final GXDLMSActionSet[] value) {
        processedValueActions = value;
    }

    /** Instance-specific value restored by reset. */
    private Object defaultRawValue;

    /**
     * Gets instance-specific value restored by reset.
     *
     * @return Instance-specific value restored by reset.
     */
    public Object getDefaultRawValue() {
        return defaultRawValue;
    }

    /**
     * Sets instance-specific value restored by reset.
     *
     * @param value Instance-specific value restored by reset.
     */
    public void setDefaultRawValue(final Object value) {
        defaultRawValue = value;
    }

    /**
     * Requests restoration of the sensor default raw value.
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
     * Builds an unspecified attribute reference.
     *
     * @return Reference with the zero logical name.
     */
    private static GXDLMSMonitoredValue defaultProcessed() {
        GXDLMSMonitoredValue ret = new GXDLMSMonitoredValue();
        ret.setLogicalName("0.0.0.0.0.0");
        return ret;
    }

    /**
     * Builds the processed attribute reference.
     *
     * @return Class identifier, logical name and signed attribute index.
     */
    private GXStructure processedValues() {
        GXDLMSMonitoredValue ref = processedValue == null ? defaultProcessed() : processedValue;
        return structure(
                new GXUInt16(ref.getObjectType().getValue()),
                GXCommon.logicalNameToBytes(ref.getLogicalName()),
                (byte) ref.getAttributeIndex());
    }

    /**
     * Parses a processed attribute reference.
     *
     * @param value Three-field decoded structure.
     * @return Processed attribute reference.
     */
    private static GXDLMSMonitoredValue decodeProcessed(final Object value) {
        GXDLMSMonitoredValue ret = defaultProcessed();
        if (value != null) {
            List<?> f = list(value);
            ret.setObjectType(ObjectType.forValue(number(f.get(0))));
            ret.setLogicalName(GXCommon.toLogicalName(f.get(1)));
            ret.setAttributeIndex(number(f.get(2)));
        }
        return ret;
    }

    /**
     * Builds nested up and down script references.
     *
     * @param actions Threshold scripts.
     * @return Typed action-set array.
     */
    private static GXArray actionValues(final GXDLMSActionSet[] actions) {
        GXArray ret = new GXArray();
        if (actions != null) {
            for (GXDLMSActionSet a : actions) {
                ret.add(
                        structure(
                                structure(
                                        GXCommon.logicalNameToBytes(
                                                a.getActionUp().getLogicalName()),
                                        new GXUInt16(a.getActionUp().getScriptSelector())),
                                structure(
                                        GXCommon.logicalNameToBytes(
                                                a.getActionDown().getLogicalName()),
                                        new GXUInt16(a.getActionDown().getScriptSelector()))));
            }
        }
        return ret;
    }

    /**
     * Parses nested threshold scripts.
     *
     * @param value Decoded action-set array.
     * @return Typed action pairs.
     */
    private static GXDLMSActionSet[] decodeActions(final Object value) {
        List<GXDLMSActionSet> ret = new ArrayList<GXDLMSActionSet>();
        for (Object item : list(value)) {
            List<?> fields = list(item);
            List<?> up = list(fields.get(0));
            List<?> down = list(fields.get(1));
            GXDLMSActionSet a = new GXDLMSActionSet();
            a.getActionUp().setLogicalName(GXCommon.toLogicalName(up.get(0)));
            a.getActionUp().setScriptSelector(number(up.get(1)));
            a.getActionDown().setLogicalName(GXCommon.toLogicalName(down.get(0)));
            a.getActionDown().setScriptSelector(number(down.get(1)));
            ret.add(a);
        }
        return ret.toArray(new GXDLMSActionSet[ret.size()]);
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        return new Object[] {
            getLogicalName(),
            serialNumber,
            metrologicalIdentification,
            outputType,
            adjustmentMethod,
            sealingMethod,
            rawValue,
            new Object[] {scaler, unit},
            status,
            captureTime,
            rawValueThresholds,
            rawValueActions,
            processedValue,
            processedValueThresholds,
            processedValueActions
        };
    }

    /** {@inheritDoc} */
    @Override
    public Object getValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        switch (e.getIndex()) {
            case 1:
                return GXCommon.logicalNameToBytes(getLogicalName());
            case 2:
                return serialNumber;
            case 3:
                return metrologicalIdentification;
            case 4:
                return outputType.getValue();
            case 5:
                return adjustmentMethod;
            case 6:
                return sealingMethod.getValue();
            case 7:
                return rawValue;
            case 8:
                return encode(
                        settings,
                        DataType.STRUCTURE,
                        structure(scaler, new GXEnum(unit.getValue())));
            case 9:
                return status;
            case 10:
                return captureTime;
            case 11:
                return encode(settings, DataType.ARRAY, array(rawValueThresholds));
            case 12:
                return encode(settings, DataType.ARRAY, actionValues(rawValueActions));
            case 13:
                return encode(settings, DataType.STRUCTURE, processedValues());
            case 14:
                return encode(settings, DataType.ARRAY, array(processedValueThresholds));
            case 15:
                return encode(settings, DataType.ARRAY, actionValues(processedValueActions));
            default:
                e.setError(ErrorCode.READ_WRITE_DENIED);
                return null;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void setValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        Object value = e.getValue();
        switch (e.getIndex()) {
            case 1:
                setLogicalName(GXCommon.toLogicalName(value));
                break;
            case 2:
                serialNumber = (byte[]) value;
                break;
            case 3:
                metrologicalIdentification = (byte[]) value;
                break;
            case 4:
                outputType = SensorOutputType.forValue(number(value));
                break;
            case 5:
                adjustmentMethod = (byte[]) value;
                break;
            case 6:
                sealingMethod = SensorSealingMethod.forValue(number(value));
                break;
            case 7:
                rawValue = value;
                break;
            case 8:
                List<?> fields = list(value);
                scaler = ((Number) fields.get(0)).byteValue();
                unit = Unit.forValue(number(fields.get(1)));
                break;
            case 9:
                status = value;
                break;
            case 10:
                captureTime =
                        value instanceof GXDateTime
                                ? (GXDateTime) value
                                : (GXDateTime)
                                        GXDLMSClient.changeType(
                                                (byte[]) value,
                                                DataType.DATETIME,
                                                settings != null
                                                        && settings.getUseUtc2NormalTime());
                break;
            case 11:
                rawValueThresholds = list(value).toArray();
                break;
            case 12:
                rawValueActions = decodeActions(value);
                break;
            case 13:
                processedValue = decodeProcessed(value);
                break;
            case 14:
                processedValueThresholds = list(value).toArray();
                break;
            case 15:
                processedValueActions = decodeActions(value);
                break;
            default:
                e.setError(ErrorCode.READ_WRITE_DENIED);
                break;
        }
    }

    /** {@inheritDoc} */
    @Override
    public byte[] invoke(final GXDLMSSettings settings, final ValueEventArgs e) {
        if (e.getIndex() == 1) {
            rawValue = defaultRawValue;
            captureTime = new GXDateTime(new Date());
        } else {
            e.setError(ErrorCode.READ_WRITE_DENIED);
        }
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        defaultRawValue = reader.readElementContentAsObject("DefaultRawValue", null, null, 0);
        serialNumber = GXCommon.hexToBytes(reader.readElementContentAsString("SerialNumber"));
        metrologicalIdentification =
                GXCommon.hexToBytes(
                        reader.readElementContentAsString("MetrologicalIdentification"));
        outputType = SensorOutputType.forValue(reader.readElementContentAsInt("OutputType"));
        adjustmentMethod =
                GXCommon.hexToBytes(reader.readElementContentAsString("AdjustmentMethod"));
        sealingMethod =
                SensorSealingMethod.forValue(reader.readElementContentAsInt("SealingMethod"));
        rawValue = reader.readElementContentAsObject("RawValue", null, this, 7);
        scaler = (byte) reader.readElementContentAsInt("Scaler");
        unit = Unit.forValue(reader.readElementContentAsInt("Unit"));
        status = reader.readElementContentAsObject("Status", null, this, 9);
        Object time = reader.readElementContentAsObject("CaptureTime", new GXDateTime(new Date(0)), null, 0);
        captureTime =
                time instanceof GXDateTime
                        ? (GXDateTime) time
                        : (GXDateTime)
                                GXDLMSClient.changeType((byte[]) time, DataType.DATETIME, false);
        rawValueThresholds =
                list(reader.readElementContentAsObject("RawValueThresholds", null, null, 0))
                        .toArray();
        rawValueActions =
                decodeActions(reader.readElementContentAsObject("RawValueActions", null, null, 0));
        processedValue =
                decodeProcessed(reader.readElementContentAsObject("ProcessedValue", null, null, 0));
        processedValueThresholds =
                list(reader.readElementContentAsObject("ProcessedValueThresholds", null, null, 0))
                        .toArray();
        processedValueActions =
                decodeActions(
                        reader.readElementContentAsObject("ProcessedValueActions", null, null, 0));
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementObject("DefaultRawValue", defaultRawValue);
        writer.writeElementString("SerialNumber", GXCommon.toHex(serialNumber, false));
        writer.writeElementString(
                "MetrologicalIdentification", GXCommon.toHex(metrologicalIdentification, false));
        writer.writeElementString("OutputType", outputType.getValue());
        writer.writeElementString("AdjustmentMethod", GXCommon.toHex(adjustmentMethod, false));
        writer.writeElementString("SealingMethod", sealingMethod.getValue());
        writer.writeElementObject("RawValue", rawValue, getDataType(7), getUIDataType(7));
        writer.writeElementString("Scaler", scaler);
        writer.writeElementString("Unit", unit.getValue());
        writer.writeElementObject("Status", status, getDataType(9), getUIDataType(9));
        writer.writeElementObject("CaptureTime", captureTime);
        writer.writeElementObject("RawValueThresholds", array(rawValueThresholds));
        writer.writeElementObject("RawValueActions", actionValues(rawValueActions));
        writer.writeElementObject("ProcessedValue", processedValues());
        writer.writeElementObject("ProcessedValueThresholds", array(processedValueThresholds));
        writer.writeElementObject("ProcessedValueActions", actionValues(processedValueActions));
    }
}

