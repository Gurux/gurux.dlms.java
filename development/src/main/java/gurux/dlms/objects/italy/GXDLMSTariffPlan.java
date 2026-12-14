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

package gurux.dlms.objects.italy;

import java.util.ArrayList;
import java.util.List;
import javax.xml.stream.XMLStreamException;
import gurux.dlms.GXDLMSSettings;
import gurux.dlms.ValueEventArgs;
import gurux.dlms.enums.DataType;
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.enums.ObjectType;
import gurux.dlms.internal.GXCommon;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Calendar;
import gurux.dlms.GXArray;
import gurux.dlms.GXStructure;
import gurux.dlms.GXBitString;
import gurux.dlms.GXByteBuffer;
import gurux.dlms.GXDLMSClient;
import gurux.dlms.GXDateTime;
import gurux.dlms.GXDate;
import gurux.dlms.GXTime;
import gurux.dlms.GXUInt8;
import gurux.dlms.GXUInt16;
import gurux.dlms.enums.DateTimeSkips;
import gurux.dlms.objects.GXDLMSObject;
import gurux.dlms.objects.IGXDLMSBase;
import gurux.dlms.objects.GXXmlReader;
import gurux.dlms.objects.GXXmlWriter;
import gurux.dlms.objects.italy.enums.DefaultTariffBand;
/**
 * Configures an Italian UNI/TS 11291-11 tariff calendar and activation time.
 * Instances are mutable and must be externally synchronized when shared.
 * Array and collection accessors retain caller-owned references.
 */
public class GXDLMSTariffPlan extends GXDLMSObject implements IGXDLMSBase {
    /** Tariff calendar or program name. */
    private String calendarName;

    /**
     * Gets tariff calendar or program name.
     * @return Tariff calendar or program name.
     */
    public final String getCalendarName() {
        return calendarName;
    }

    /**
     * Sets tariff calendar or program name.
     * @param value Tariff calendar or program name.
     */
    public final void setCalendarName(final String value) {
        calendarName = value;
    }

    /** Whether the tariff plan is enabled. */
    private boolean enabled;

    /**
     * Gets whether the tariff plan is enabled.
     * @return Whether the tariff plan is enabled.
     */
    public final boolean isEnabled() {
        return enabled;
    }

    /**
     * Sets whether the tariff plan is enabled.
     * @param value Whether the tariff plan is enabled.
     */
    public final void setEnabled(final boolean value) {
        enabled = value;
    }

    /** Default tariff band, seasonal intervals and special days. */
    private GXTariffPlan plan = new GXTariffPlan();

    /**
     * Gets default tariff band, seasonal intervals and special days.
     * @return Default tariff band, seasonal intervals and special days.
     */
    public final GXTariffPlan getPlan() {
        return plan;
    }

    /**
     * Sets default tariff band, seasonal intervals and special days.
     * @param value Default tariff band, seasonal intervals and special days.
     */
    public final void setPlan(final GXTariffPlan value) {
        plan = value;
    }

    /** Date and time at which the plan is activated. */
    private GXDateTime activationTime;

    /**
     * Gets date and time at which the plan is activated.
     * @return Date and time at which the plan is activated.
     */
    public final GXDateTime getActivationTime() {
        return activationTime;
    }

    /**
     * Sets date and time at which the plan is activated.
     * @param value Date and time at which the plan is activated.
     */
    public final void setActivationTime(final GXDateTime value) {
        activationTime = value;
    }

    /** Creates the standard logical-name instance. */
    public GXDLMSTariffPlan() {
        this("0.0.94.39.21.101", 0);
    }

    /**
     * Creates a logical-name instance.
     * @param ln Six-component COSEM logical name.
     */
    public GXDLMSTariffPlan(final String ln) {
        this(ln, 0);
    }

    /**
     * Creates a logical-name or short-name instance.
     * @param ln Six-component COSEM logical name.
     * @param sn Base short name, or zero for logical-name referencing.
     */
    public GXDLMSTariffPlan(final String ln, final int sn) {
        super(ObjectType.TARIFF_PLAN, ln, sn);
        setVersion(0);
    }

    /** {@inheritDoc} */
    @Override
    public Object[] getValues() {
        return new Object[] { getLogicalName(), calendarName, enabled, plan, activationTime };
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
        int[] result = new int[attributes.size()];
        for (int pos = 0; pos < result.length; ++pos) {
            result[pos] = attributes.get(pos);
        }
        return result;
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
            return DataType.OCTET_STRING;
        case 3:
            return DataType.BOOLEAN;
        case 4:
            return DataType.STRUCTURE;
        case 5:
            return DataType.STRUCTURE;
        default:
            throw new IllegalArgumentException(ItalyObjectMessages.get("InvalidAttributeIndex"));
        }
    }

    /** {@inheritDoc} */
    @Override
    public String[] getNames() {
        return new String[] { ItalyObjectMessages.get("LogicalName"), ItalyObjectMessages.get("CalendarName"), ItalyObjectMessages.get("Enabled"), ItalyObjectMessages.get("Plan"), ItalyObjectMessages.get("ActivationTime") };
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
            return calendarName == null ? null : calendarName.getBytes(StandardCharsets.US_ASCII);
        case 3:
            return enabled;
        case 4:
            return encode(settings, planValues());
        case 5:
            return encodeActivation(settings);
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
            calendarName = e.getValue() instanceof byte[] ? new String((byte[]) e.getValue(), StandardCharsets.US_ASCII) : (String) e.getValue();
            break;
        case 3:
            enabled = (Boolean) e.getValue();
            break;
        case 4:
            decodePlan(e.getValue());
            break;
        case 5:
            decodeActivation(settings, e.getValue());
            break;
        default:
            e.setError(ErrorCode.READ_WRITE_DENIED);
            break;
        }
    }

    /** {@inheritDoc} */
    @Override
    public void load(final GXXmlReader reader) throws XMLStreamException {
        calendarName = reader.readElementContentAsString("Name");
        enabled = reader.readElementContentAsInt("Enabled") != 0;
        Object planValue = reader.readElementContentAsObject("Plan", null, null, 0);
        if (planValue != null) {
            decodePlan(planValue);
        }
        activationTime = reader.readElementContentAsDateTime("ActivationTime");
    }

    /** {@inheritDoc} */
    @Override
    public void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("Name", calendarName);
        writer.writeElementString("Enabled", enabled);
        writer.writeElementObject("Plan", planValues());
        writer.writeElementString("ActivationTime", activationTime);
    }

    /** {@inheritDoc} */
    @Override
    public void postLoad(final GXXmlReader reader) {
        // All attributes are self-contained.
    }

    /**
     * Builds the normative tariff-plan structure.
     * @return Four-field structure with two seasons and unsigned special-day identifiers.
     */
    private GXStructure planValues() {
        GXStructure result = new GXStructure();
        result.add(new GXUInt8(plan.getDefaultTariffBand()));
        GXArray seasons = new GXArray();
        seasons.add(seasonValues(plan.getWinterSeason()));
        seasons.add(seasonValues(plan.getSummerSeason()));
        result.add(seasons);
        result.add(new GXBitString(plan.getWeeklyActivation()));
        GXArray days = new GXArray();
        if (plan.getSpecialDays() != null) {
            for (int day : plan.getSpecialDays()) {
                days.add(new GXUInt16(day));
            }
        }
        result.add(days);
        return result;
    }

    /**
     * Builds a season activation date and three interval arrays.
     * @param season Seasonal descriptor.
     * @return Five-field season structure.
     */
    private static GXStructure seasonValues(final GXBandDescriptor season) {
        GXStructure result = new GXStructure();
        result.add(new GXUInt8(season.getDayOfMonth()));
        result.add(new GXUInt8(season.getMonth()));
        result.add(intervalValues(season.getWorkingDayIntervals()));
        result.add(intervalValues(season.getSaturdayIntervals()));
        result.add(intervalValues(season.getHolidayIntervals()));
        return result;
    }

    /**
     * Packs the start hour, tariff band and enabled state of five intervals.
     * @param intervals Five interval records.
     * @return Array of five unsigned packed octets.
     * @throws IllegalArgumentException If the interval count is not five.
     */
    private static GXArray intervalValues(final GXDLMSInterval[] intervals) {
        if (intervals == null || intervals.length != 5) {
            throw new IllegalArgumentException(ItalyObjectMessages.get("InvalidIntervals"));
        }
        GXArray result = new GXArray();
        for (GXDLMSInterval interval : intervals) {
            int packed = (interval.getStartHour() & 31) | (interval.getIntervalTariff().getValue() << 5)
                    | (interval.isUseInterval() ? 128 : 0);
            result.add(new GXUInt8((short) packed));
        }
        return result;
    }

    /**
     * Encodes a typed structure including its AXDR tag.
     * @param settings Serialization settings, or null for defaults.
     * @param value Structure to encode.
     * @return AXDR structure bytes.
     */
    private static byte[] encode(final GXDLMSSettings settings, final GXStructure value) {
        GXByteBuffer data = new GXByteBuffer();
        GXCommon.setData(settings, data, DataType.STRUCTURE, value);
        return data.array();
    }

    /**
     * Encodes activation time and date as separate COSEM octet strings.
     * @param settings Serialization settings.
     * @return Two-field structure including its AXDR tag.
     */
    private byte[] encodeActivation(final GXDLMSSettings settings) {
        GXByteBuffer data = new GXByteBuffer();
        data.setUInt8(DataType.STRUCTURE.getValue());
        data.setUInt8(2);
        if (activationTime == null) {
            // Encode the minimum-date sentinel independently of the host calendar and time zone.
            GXCommon.setData(settings, data, DataType.OCTET_STRING, new byte[] {0, 0, 0, 0});
            GXCommon.setData(settings, data, DataType.OCTET_STRING, new byte[] {0, 1, 1, 1, 1});
            return data.array();
        }
        GXCommon.setData(settings, data, DataType.OCTET_STRING,
                new GXTime(activationTime));
        GXCommon.setData(settings, data, DataType.OCTET_STRING,
                new GXDate(activationTime));
        return data.array();
    }

    /**
     * Applies a decoded tariff-plan structure.
     * @param value Four-field COSEM structure.
     * @throws IllegalArgumentException If structure or interval counts are invalid.
     */
    private void decodePlan(final Object value) {
        List<?> fields = fields(value, 4);
        GXTariffPlan decoded = new GXTariffPlan();
        decoded.setDefaultTariffBand(((Number) fields.get(0)).shortValue());
        List<?> seasons = fields(fields.get(1), 2);
        decodeSeason(decoded.getWinterSeason(), seasons.get(0));
        decodeSeason(decoded.getSummerSeason(), seasons.get(1));
        decoded.setWeeklyActivation(fields.get(2).toString());
        List<?> days = (List<?>) fields.get(3);
        int[] specialDays = new int[days.size()];
        for (int pos = 0; pos < days.size(); ++pos) {
            specialDays[pos] = ((Number) days.get(pos)).intValue();
        }
        decoded.setSpecialDays(specialDays);
        plan = decoded;
    }

    /**
     * Applies one season's date and packed interval arrays.
     * @param season Destination seasonal descriptor.
     * @param value Five-field season structure.
     */
    private static void decodeSeason(final GXBandDescriptor season, final Object value) {
        List<?> fields = fields(value, 5);
        season.setDayOfMonth(((Number) fields.get(0)).shortValue());
        season.setMonth(((Number) fields.get(1)).shortValue());
        decodeIntervals(season.getWorkingDayIntervals(), fields.get(2));
        decodeIntervals(season.getSaturdayIntervals(), fields.get(3));
        decodeIntervals(season.getHolidayIntervals(), fields.get(4));
    }

    /**
     * Decodes five packed interval octets.
     * @param intervals Destination interval records.
     * @param value Array of five unsigned octets.
     */
    private static void decodeIntervals(final GXDLMSInterval[] intervals, final Object value) {
        List<?> values = fields(value, 5);
        for (int pos = 0; pos < intervals.length; ++pos) {
            int packed = ((Number) values.get(pos)).intValue();
            intervals[pos].setStartHour((short) (packed & 31));
            intervals[pos].setIntervalTariff(DefaultTariffBand.forValue((packed >> 5) & 3));
            intervals[pos].setUseInterval((packed & 128) != 0);
        }
    }

    /**
     * Validates the field count of a decoded structure or fixed-size array.
     * @param value Decoded list.
     * @param count Required field count.
     * @return Validated fields.
     * @throws IllegalArgumentException If the count or value type is invalid.
     */
    private static List<?> fields(final Object value, final int count) {
        if (!(value instanceof List<?>) || ((List<?>) value).size() != count) {
            throw new IllegalArgumentException(ItalyObjectMessages.get("InvalidStructure"));
        }
        return (List<?>) value;
    }

    /**
     * Combines the activation time and date while preserving skipped components.
     * @param settings Decoding settings, or null for defaults.
     * @param value Two octet-string fields, a date-time string or null.
     */
    private void decodeActivation(final GXDLMSSettings settings, final Object value) {
        if (value instanceof List<?>) {
            List<?> parts = fields(value, 2);
            GXDateTime time = (GXDateTime) GXDLMSClient.changeType((byte[]) parts.get(0), DataType.TIME, settings);
            GXDateTime date = (GXDateTime) GXDLMSClient.changeType((byte[]) parts.get(1), DataType.DATE, settings);
            Calendar calendar = (Calendar) date.getMeterCalendar().clone();
            for (int component : new int[] {Calendar.HOUR_OF_DAY, Calendar.MINUTE, Calendar.SECOND, Calendar.MILLISECOND}) {
                calendar.set(component, time.getMeterCalendar().get(component));
            }
            activationTime = new GXDateTime(calendar);
            activationTime.getSkip().clear();
            for (DateTimeSkips skip : date.getSkip()) {
                if (skip != DateTimeSkips.HOUR && skip != DateTimeSkips.MINUTE && skip != DateTimeSkips.SECOND
                        && skip != DateTimeSkips.MILLISECOND) {
                    activationTime.getSkip().add(skip);
                }
            }
            for (DateTimeSkips skip : time.getSkip()) {
                if (skip != DateTimeSkips.YEAR && skip != DateTimeSkips.MONTH && skip != DateTimeSkips.DAY
                        && skip != DateTimeSkips.DAY_OF_WEEK) {
                    activationTime.getSkip().add(skip);
                }
            }
        } else {
            activationTime = value == null ? null : new GXDateTime((String) value);
        }
    }

}
