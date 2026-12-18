package io.bidmachine.util;

import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import wh.p;

/* JADX INFO: compiled from: DateUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class DateUtilsKt {
    private static final long DAY_IN_MS = TimeUnit.DAYS.toMillis(1L);

    public static final int daysBetween(Date date, Date date2) {
        p.g(date, "<this>");
        p.g(date2, "other");
        return (int) (Math.abs(getBeginOfDayMs(date2) - getBeginOfDayMs(date)) / DAY_IN_MS);
    }

    public static final long getBeginOfDayMs(Date date) {
        p.g(date, "<this>");
        Calendar calendar = toCalendar(date);
        setupCalendarStartOfDay(calendar);
        return calendar.getTimeInMillis();
    }

    public static final boolean isOlderThanDate(Date date, Date date2) {
        p.g(date, "<this>");
        p.g(date2, "whenDate");
        return date.before(date2);
    }

    public static final void setupCalendarStartOfDay(Calendar calendar) {
        p.g(calendar, "<this>");
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
    }

    public static final Calendar toCalendar(Date date) {
        p.g(date, "<this>");
        Calendar calendarCreateCalendar = DateUtils.createCalendar();
        calendarCreateCalendar.setTime(date);
        return calendarCreateCalendar;
    }
}
