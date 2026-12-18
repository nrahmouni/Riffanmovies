package io.bidmachine.iab.mraid;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.utils.LogListener;
import io.bidmachine.iab.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class MraidLog {
    private static final Logger a = new Logger("MraidLog");

    public static void addLogListener(@Nullable LogListener logListener) {
        a.addLogListener(logListener);
    }

    public static boolean canSendDLog() {
        return a.canSendDLog();
    }

    public static boolean canSendELog() {
        return a.canSendELog();
    }

    public static boolean canSendWLog() {
        return a.canSendWLog();
    }

    public static void d(@NonNull String str, @Nullable String str2, @Nullable Object... objArr) {
        a.d(str, str2, objArr);
    }

    public static void e(@NonNull String str, @Nullable String str2, @Nullable Object... objArr) {
        a.e(str, str2, objArr);
    }

    @Nullable
    public static Logger.LogLevel getLoggingLevel() {
        return a.getLoggingLevel();
    }

    public static boolean removeLogListener(@Nullable LogListener logListener) {
        return a.removeLogListener(logListener);
    }

    public static void setLoggingLevel(@Nullable Logger.LogLevel logLevel) {
        a.setLoggingLevel(logLevel);
    }

    public static void w(@NonNull String str, @Nullable String str2, @Nullable Object... objArr) {
        a.w(str, str2, objArr);
    }

    public static void e(@NonNull String str, @NonNull Throwable th) {
        a.e(str, th);
    }
}
