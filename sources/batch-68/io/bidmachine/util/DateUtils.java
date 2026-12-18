package io.bidmachine.util;

import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import wh.p;

/* JADX INFO: compiled from: DateUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class DateUtils {
    public static final DateUtils INSTANCE = new DateUtils();

    private DateUtils() {
    }

    public static final boolean isOlderThanDate(long j2, Date date) {
        p.g(date, "whenDate");
        return isOlderThanDate(new Date(j2), date);
    }

    public static final boolean isYearValid(int i) {
        return 1900 <= i && i <= createCalendar().get(1);
    }

    public static final int daysBetween(Date date, Date date2) {
        p.g(date, "startDate");
        p.g(date2, "endDate");
        return DateUtilsKt.daysBetween(date, date2);
    }

    public static final long getBeginOfDayMs(Date date) {
        p.g(date, "date");
        return DateUtilsKt.getBeginOfDayMs(date);
    }

    public static final Date getDateDaysAgo(int i) {
        Calendar calendar = DateUtilsKt.toCalendar(new Date());
        calendar.add(6, -i);
        Date time = calendar.getTime();
        p.f(time, "Date().toCalendar().appl…AR, -days)\n        }.time");
        return time;
    }

    public static final int getUtcOffsetMinutes() {
        return (int) TimeUnit.MILLISECONDS.toMinutes(TimeZone.getDefault().getOffset(System.currentTimeMillis()));
    }

    public static final boolean isOlderThanDate(Date date, Date date2) {
        p.g(date, "date");
        p.g(date2, "whenDate");
        return DateUtilsKt.isOlderThanDate(date, date2);
    }

    public static final void setupCalendarStartOfDay(Calendar calendar) {
        p.g(calendar, "calendar");
        DateUtilsKt.setupCalendarStartOfDay(calendar);
    }

    public static final Calendar toCalendar(Date date) {
        p.g(date, "date");
        return DateUtilsKt.toCalendar(date);
    }

    public static final Calendar createCalendar() {
        Calendar calendar = Calendar.getInstance();
        p.f(calendar, "getInstance()");
        return calendar;
    }
}
