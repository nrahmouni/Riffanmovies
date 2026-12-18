package ul;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: DateTimeDatatype.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class i extends org.fourthline.cling.model.types.a<Calendar> {
    public String[] b;
    public String c;

    /* JADX INFO: renamed from: j, reason: from bridge method before code generation */
    public String e(Calendar calendar) throws InvalidValueException {
        if (calendar == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.c);
        simpleDateFormat.setTimeZone(k());
        return simpleDateFormat.format(calendar.getTime());
    }

    public String l(String str) {
        if (str.endsWith("Z")) {
            return str.substring(0, str.length() - 1) + "+0000";
        }
        if (str.length() <= 7 || str.charAt(str.length() - 3) != ':') {
            return str;
        }
        if (str.charAt(str.length() - 6) != '-' && str.charAt(str.length() - 6) != '+') {
            return str;
        }
        return str.substring(0, str.length() - 3) + str.substring(str.length() - 2);
    }

    /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
    public Calendar c(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        Date dateI = i(str, this.b);
        if (dateI != null) {
            Calendar calendar = Calendar.getInstance(k());
            calendar.setTime(dateI);
            return calendar;
        }
        throw new InvalidValueException("Can't parse date/time from: " + str);
    }

    public i(String[] strArr, String str) {
        this.b = strArr;
        this.c = str;
    }

    public Date i(String str, String[] strArr) {
        String strL = l(str);
        Date date = null;
        for (String str2 : strArr) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2);
            simpleDateFormat.setTimeZone(k());
            try {
                date = simpleDateFormat.parse(strL);
            } catch (ParseException unused) {
            }
        }
        return date;
    }

    public TimeZone k() {
        return TimeZone.getDefault();
    }
}
