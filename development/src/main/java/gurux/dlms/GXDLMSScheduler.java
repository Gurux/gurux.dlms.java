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
package gurux.dlms;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

import gurux.dlms.enums.DateTimeExtraInfo;
import gurux.dlms.enums.DateTimeSkips;
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.enums.ObjectType;
import gurux.dlms.objects.*;
import gurux.dlms.objects.enums.ScriptActionType;

/** Synchronous COSEM scheduling for both server APIs. */
final class GXDLMSScheduler {
    private static final Logger LOG = Logger.getLogger(GXDLMSScheduler.class.getName());
    private final GXDLMSServerBase server;
    private final Map<GXDLMSObject, Long> executed = new WeakHashMap<>();

    GXDLMSScheduler(final GXDLMSServerBase value) {
        server = value;
    }

    // Match wall-clock fields without converting the encoded deviation.
    private static final class Pattern {
        private final int year, month, day, weekday, hour, minute, second;

        Pattern(final GXDateTime value, final boolean dateOnly, final boolean timeOnly) {
            Calendar c = value.getMeterCalendar();
            java.util.Set<DateTimeSkips> skip = value.getSkip();
            year = timeOnly || skip.contains(DateTimeSkips.YEAR) ? -1 : c.get(Calendar.YEAR);
            month = timeOnly || skip.contains(DateTimeSkips.MONTH) ? -1 : c.get(Calendar.MONTH) + 1;
            if (timeOnly) {
                day = -1;
            } else if (value.getExtra().contains(DateTimeExtraInfo.LAST_DAY)) {
                day = -2;
            } else if (value.getExtra().contains(DateTimeExtraInfo.LAST_DAY2)) {
                day = -3;
            } else {
                day = skip.contains(DateTimeSkips.DAY) ? -1 : c.get(Calendar.DAY_OF_MONTH);
            }
            weekday = timeOnly || skip.contains(DateTimeSkips.DAY_OF_WEEK) ? -1 : value.getDayOfWeek();
            hour = dateOnly || skip.contains(DateTimeSkips.HOUR) ? -1 : c.get(Calendar.HOUR_OF_DAY);
            minute = dateOnly || skip.contains(DateTimeSkips.MINUTE) ? -1 : c.get(Calendar.MINUTE);
            second = dateOnly || skip.contains(DateTimeSkips.SECOND) ? -1 : c.get(Calendar.SECOND);
        }

        boolean empty() {
            return year == -1 && month == -1 && day == -1 && hour == -1 && minute == -1 && second == -1;
        }

        private int dayOfMonth(final LocalDateTime t) {
            return day < -1 ? t.toLocalDate().lengthOfMonth() + day + 2 : day;
        }

        private static int compare(final int field, final int actual) {
            return field == -1 ? 0 : Integer.compare(field, actual);
        }

        int compareTo(final LocalDateTime t) {
            int r = compare(year, t.getYear());
            if (r == 0) {
                r = compare(month, t.getMonthValue());
            }
            if (r == 0) {
                r = compare(dayOfMonth(t), t.getDayOfMonth());
            }
            if (r == 0 && weekday >= 1 && weekday <= 7) {
                r = compare(weekday, t.getDayOfWeek().getValue());
            }
            if (r == 0) {
                r = compare(hour, t.getHour());
            }
            if (r == 0) {
                r = compare(minute, t.getMinute());
            }
            return r == 0 ? compare(second, t.getSecond()) : r;
        }

        // Skip entire unmatched calendar fields instead of scanning by second.
        Instant next(final LocalDateTime now) {
            LocalDateTime t = now.plusSeconds(1);
            // Gregorian dates and weekdays repeat every 400 years.
            int lastYear = year == -1 ? now.getYear() + 400 : year;
            while (t.getYear() <= lastYear) {
                if (year != -1 && year > t.getYear()) {
                    t = LocalDateTime.of(year, 1, 1, 0, 0);
                } else if (compare(month, t.getMonthValue()) != 0) {
                    t = t.toLocalDate().withDayOfMonth(1).plusMonths(1).atStartOfDay();
                } else if (compare(dayOfMonth(t), t.getDayOfMonth()) != 0
                        || (weekday >= 1 && weekday <= 7 && weekday != t.getDayOfWeek().getValue())) {
                    t = t.toLocalDate().plusDays(1).atStartOfDay();
                } else if (compare(hour, t.getHour()) != 0) {
                    t = t.plusHours(1).withMinute(0).withSecond(0);
                } else if (compare(minute, t.getMinute()) != 0) {
                    t = t.plusMinutes(1).withSecond(0);
                } else if (compare(second, t.getSecond()) != 0) {
                    t = t.plusSeconds((second - t.getSecond() + 60) % 60);
                } else {
                    return t.toInstant(ZoneOffset.UTC);
                }
            }
            return null;
        }
    }

    private static boolean inWindow(final Map.Entry<GXDateTime, GXDateTime> pair, final LocalDateTime now,
            final boolean includeEnd) {
        return pair.getKey() != null && pair.getValue() != null
                && new Pattern(pair.getKey(), false, false).compareTo(now) <= 0
                && new Pattern(pair.getValue(), false, false).compareTo(now) >= (includeEnd ? 0 : 1);
    }

    private boolean invoke(final GXDLMSObject target, final int index, final Object parameter, final boolean action) {
        if (target == null) {
            return false;
        }
        ValueEventArgs e = new ValueEventArgs(server, target, index, 0, action ? parameter : null);
        ValueEventArgs[] args = {e};
        e.setAction(action);
        try {
            if (action) {
                server.notifyAction(args);
                if (!e.getHandled() && e.getError() == ErrorCode.OK) {
                    if (target instanceof GXDLMSActivityCalendar && index == 1) {
                        activate((GXDLMSActivityCalendar) target);
                    } else if (target instanceof GXDLMSProfileGeneric && index == 2) {
                        ((GXDLMSProfileGeneric) target).captureScheduled(server);
                    } else {
                        target.invoke(server.getSettings(), e);
                    }
                    server.notifyPostAction(args);
                }
            } else {
                e.setValue(parameter);
                server.notifyWrite(args);
                if (!e.getHandled() && e.getError() == ErrorCode.OK) {
                    target.setValue(server.getSettings(), e);
                    server.notifyPostWrite(args);
                }
            }
            return e.getError() == ErrorCode.OK;
        } catch (Exception ex) {
            LOG.log(Level.WARNING, ex.getMessage(), ex);
            return false;
        }
    }

    private static byte[] copy(final byte[] value) {
        return value == null ? null : value.clone();
    }

    // Active profiles must stay unchanged when the next passive plan is edited.
    private static void activate(final GXDLMSActivityCalendar c) {
        GXDLMSSeasonProfile[] seasons = c.getSeasonProfilePassive();
        if (seasons != null) {
            seasons = seasons.clone();
            for (int i = 0; i < seasons.length; ++i) {
                GXDLMSSeasonProfile source = seasons[i];
                GXDLMSSeasonProfile dest = new GXDLMSSeasonProfile();
                dest.setName(copy(source.getName()));
                dest.setWeekName(copy(source.getWeekName()));
                if (source.getStart() != null) {
                    GXDateTime start = new GXDateTime(source.getStart());
                    start.setMeterCalendar((Calendar) source.getStart().getMeterCalendar().clone());
                    start.setDayOfWeek(source.getStart().getDayOfWeek());
                    dest.setStart(start);
                }
                seasons[i] = dest;
            }
        }
        GXDLMSWeekProfile[] weeks = c.getWeekProfileTablePassive();
        if (weeks != null) {
            weeks = weeks.clone();
            for (int i = 0; i < weeks.length; ++i) {
                GXDLMSWeekProfile source = weeks[i];
                GXDLMSWeekProfile dest = new GXDLMSWeekProfile();
                dest.setName(copy(source.getName()));
                dest.setMonday(source.getMonday());
                dest.setTuesday(source.getTuesday());
                dest.setWednesday(source.getWednesday());
                dest.setThursday(source.getThursday());
                dest.setFriday(source.getFriday());
                dest.setSaturday(source.getSaturday());
                dest.setSunday(source.getSunday());
                weeks[i] = dest;
            }
        }
        GXDLMSDayProfile[] days = c.getDayProfileTablePassive();
        if (days != null) {
            days = days.clone();
            for (int i = 0; i < days.length; ++i) {
                GXDLMSDayProfileAction[] actions = days[i].getDaySchedules();
                if (actions != null) {
                    actions = actions.clone();
                    for (int j = 0; j < actions.length; ++j) {
                        GXDLMSDayProfileAction a = actions[j];
                        GXTime start = null;
                        if (a.getStartTime() != null) {
                            start = new GXTime(a.getStartTime());
                            start.setMeterCalendar((Calendar) a.getStartTime().getMeterCalendar().clone());
                        }
                        actions[j] = new GXDLMSDayProfileAction(start, a.getScriptLogicalName(), a.getScriptSelector());
                    }
                }
                days[i] = new GXDLMSDayProfile(days[i].getDayId(), actions);
            }
        }
        c.setCalendarNameActive(c.getCalendarNamePassive());
        c.setSeasonProfileActive(seasons);
        c.setWeekProfileTableActive(weeks);
        c.setDayProfileTableActive(days);
    }

    private void script(final GXDLMSScriptTable table, final int selector, final LocalDateTime now) {
        if (table == null) {
            return;
        }
        for (GXDLMSScript s : table.getScripts()) {
            if (s.getId() != selector) {
                continue;
            }
            for (GXDLMSScriptAction a : s.getActions()) {
                GXDLMSObject target = a.getTarget();
                if (target == null && a.getLogicalName() != null) {
                    target = server.getItems().findByLN(a.getObjectType(), a.getLogicalName());
                }
                if (target instanceof GXDLMSPushSetup) {
                    java.util.List<Map.Entry<GXDateTime, GXDateTime>> windows =
                            ((GXDLMSPushSetup) target).getCommunicationWindow();
                    if (windows != null && !windows.isEmpty() && windows.stream().noneMatch(w -> inWindow(w, now, false))) {
                        continue;
                    }
                }
                if (!invoke(target, a.getIndex(), a.getParameter(), a.getType() == ScriptActionType.EXECUTE)) {
                    return;
                }
            }
        }
    }

    private int dayId(final GXDLMSActivityCalendar c, final LocalDateTime now) {
        for (GXDLMSObject item : server.getItems()) {
            if (item instanceof GXDLMSSpecialDaysTable) {
                GXDLMSSpecialDay[] entries = ((GXDLMSSpecialDaysTable) item).getEntries();
                if (entries != null) {
                    for (GXDLMSSpecialDay entry : entries) {
                        if (entry.getDate() != null && new Pattern(entry.getDate(), true, false).compareTo(now) == 0) {
                            return entry.getDayId();
                        }
                    }
                }
            }
        }
        GXDLMSSeasonProfile[] seasons = c.getSeasonProfileActive();
        if (seasons == null || seasons.length == 0 || c.getWeekProfileTableActive() == null) {
            return -1;
        }
        GXDLMSSeasonProfile season = seasons[seasons.length - 1];
        for (GXDLMSSeasonProfile candidate : seasons) {
            if (candidate.getStart() != null) {
                Pattern start = new Pattern(candidate.getStart(), true, false);
                if (!start.empty() && start.compareTo(now) <= 0) {
                    season = candidate;
                }
            }
        }
        for (GXDLMSWeekProfile w : c.getWeekProfileTableActive()) {
            if (Arrays.equals(w.getName(), season.getWeekName())) {
                int[] days = {w.getMonday(), w.getTuesday(), w.getWednesday(), w.getThursday(),
                        w.getFriday(), w.getSaturday(), w.getSunday()};
                return days[now.getDayOfWeek().getValue() - 1];
            }
        }
        return -1;
    }

    private Instant calendar(final GXDLMSActivityCalendar c, final LocalDateTime now) {
        Instant next = null;
        if (c.getTime() != null) {
            Pattern activation = new Pattern(c.getTime(), false, false);
            if (!activation.empty()) {
                next = activation.next(now);
                if (activation.compareTo(now) == 0) {
                    invoke(c, 1, null, true);
                }
            }
        }
        int id = dayId(c, now);
        if (id >= 0 && c.getDayProfileTableActive() != null) {
            for (GXDLMSDayProfile d : c.getDayProfileTableActive()) {
                if (d.getDaySchedules() == null) {
                    continue;
                }
                for (GXDLMSDayProfileAction a : d.getDaySchedules()) {
                    if (a.getStartTime() != null) {
                        Pattern start = new Pattern(a.getStartTime(), false, true);
                        next = earlier(next, start.next(now));
                        if (id == d.getDayId() && start.compareTo(now) == 0) {
                            script((GXDLMSScriptTable) server.getItems().findByLN(ObjectType.SCRIPT_TABLE,
                                    a.getScriptLogicalName()), a.getScriptSelector(), now);
                        }
                    }
                }
            }
        }
        return next;
    }

    private static Instant earlier(final Instant current, final Instant candidate) {
        return current == null || (candidate != null && candidate.isBefore(current)) ? candidate : current;
    }

    Instant run(final Instant instant) {
        long time = instant.getEpochSecond();
        LocalDateTime now = LocalDateTime.ofEpochSecond(time, 0, ZoneOffset.UTC);
        Instant next = null;
        for (GXDLMSObject item : server.getItems()) {
            if (item instanceof GXDLMSProfileGeneric) {
                long period = ((GXDLMSProfileGeneric) item).getCapturePeriod();
                if (period > 0) {
                    long remainder = Math.floorMod(time, period);
                    next = earlier(next, Instant.ofEpochSecond(time + (period - remainder)));
                    if (remainder == 0) {
                        invoke(item, 2, null, true);
                    }
                }
            }
        }
        for (GXDLMSObject item : server.getItems()) {
            if (item instanceof GXDLMSActionSchedule) {
                GXDLMSActionSchedule a = (GXDLMSActionSchedule) item;
                if (a.getTarget() == null || a.getExecutionTime() == null) {
                    continue;
                }
                for (GXDateTime d : a.getExecutionTime()) {
                    if (d != null) {
                        Pattern start = new Pattern(d, false, false);
                        next = earlier(next, start.next(now));
                        if (executed.getOrDefault(item, Long.MIN_VALUE) < time && start.compareTo(now) == 0) {
                            executed.put(item, time);
                            script(a.getTarget(), a.getExecutedScriptSelector(), now);
                        }
                    }
                }
            }
        }
        for (GXDLMSObject item : server.getItems()) {
            if (item instanceof GXDLMSActivityCalendar) {
                next = earlier(next, calendar((GXDLMSActivityCalendar) item, now));
            }
        }
        for (GXDLMSObject item : server.getItems()) {
            if (item instanceof GXDLMSAutoConnect) {
                GXDLMSAutoConnect a = (GXDLMSAutoConnect) item;
                if (a.getCallingWindow() != null) {
                    for (Map.Entry<GXDateTime, GXDateTime> pair : a.getCallingWindow()) {
                        if (pair.getKey() != null) {
                            next = earlier(next, new Pattern(pair.getKey(), false, false).next(now));
                            if (executed.getOrDefault(item, Long.MIN_VALUE) < time && inWindow(pair, now, true)) {
                                executed.put(item, time);
                                invoke(item, 1, null, true);
                            }
                        }
                    }
                }
            }
        }
        return next;
    }
}
