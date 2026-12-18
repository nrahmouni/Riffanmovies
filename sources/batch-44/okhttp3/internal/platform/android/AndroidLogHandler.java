package okhttp3.internal.platform.android;

import java.util.logging.Handler;
import java.util.logging.LogRecord;
import wh.p;

/* JADX INFO: compiled from: AndroidLog.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AndroidLogHandler extends Handler {
    public static final AndroidLogHandler INSTANCE = new AndroidLogHandler();

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        p.g(logRecord, "record");
        AndroidLog androidLog = AndroidLog.INSTANCE;
        String loggerName = logRecord.getLoggerName();
        p.f(loggerName, "record.loggerName");
        int iAccess$getAndroidLevel = AndroidLogKt.access$getAndroidLevel(logRecord);
        String message = logRecord.getMessage();
        p.f(message, "record.message");
        androidLog.androidLog$okhttp(loggerName, iAccess$getAndroidLevel, message, logRecord.getThrown());
    }

    private AndroidLogHandler() {
    }
}
