package com.aliyun.sls.android.producer.utils;

import android.content.Context;
import android.os.SystemClock;
import com.aliyun.sls.android.producer.Log;
import com.aliyun.sls.android.producer.LogProducerHttpTool;
import com.qihoo.SdkProtected.OSETSDK.a;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@a
public class TimeUtils {
    private static long elapsedRealTime;
    private static long serverTime;

    private TimeUtils() {
    }

    public static void fixTime(Log log) {
        Map content;
        String strValueOf;
        if (log == null || (content = log.getContent()) == null || content.size() == 0 || !content.containsKey("local_timestamp")) {
            return;
        }
        Date date = new Date();
        String str = (String) content.get("local_timestamp");
        if (str.length() < 10) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        } else {
            strValueOf = str.substring(0, 10) + String.valueOf(date.getTime()).substring(10);
        }
        date.setTime(safe2Long(strValueOf));
        content.put("local_time_fixed", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS", Locale.getDefault()).format(date));
        content.put("local_timestamp_fixed", strValueOf);
    }

    public static long getTimeInMillis() {
        if (0 == elapsedRealTime) {
            return System.currentTimeMillis() / 1000;
        }
        return serverTime + ((SystemClock.elapsedRealtime() - elapsedRealTime) / 1000);
    }

    private static long safe2Long(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return System.currentTimeMillis();
        }
    }

    public static void startUpdateServerTime(Context context, String str, String str2) {
        if (context == null || context.getPackageManager().checkPermission("android.permission.INTERNET", context.getPackageName()) == 0) {
            if (str.contains("http")) {
                str = str.substring(str.indexOf("://") + 3);
            }
            final String str3 = "https://" + str2 + "." + str + "/servertime";
            final String[] strArr = {"x-log-apiversion", "0.6.0"};
            ThreadUtils.exec(new Runnable() { // from class: com.aliyun.sls.android.producer.utils.TimeUtils.1
                @Override // java.lang.Runnable
                public void run() {
                    LogProducerHttpTool.android_http_post(str3, "GET", strArr, new byte[0]);
                }
            });
        }
    }

    public static void updateServerTime(long j) {
        serverTime = j;
        elapsedRealTime = SystemClock.elapsedRealtime();
    }
}
