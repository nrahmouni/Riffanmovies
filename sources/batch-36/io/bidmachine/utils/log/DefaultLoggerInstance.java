package io.bidmachine.utils.log;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.utils.lazy.LazyValue;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class DefaultLoggerInstance implements LoggerInstance {
    private static final int MAX_CHAR_COUNT = 1000;

    @NonNull
    private final String tag;

    public void d(@NonNull Object obj, @NonNull String str) {
        prepareAndLog(3, obj, str, null, null);
    }

    public void e(@NonNull Object obj, @NonNull String str) {
        prepareAndLog(6, obj, str, null, null);
    }

    public boolean isLoggable(int i) {
        return true;
    }

    public void w(@NonNull Object obj, @NonNull String str) {
        prepareAndLog(5, obj, str, null, null);
    }

    @NonNull
    private static String buildStackTraceString(@NonNull Throwable th) {
        StringWriter stringWriter = new StringWriter(256);
        PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
        th.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    @NonNull
    public String buildMessage(@Nullable Object obj, @Nullable String str, @Nullable LazyValue<String> lazyValue, @Nullable Throwable th) {
        StringBuilder sb = new StringBuilder();
        if (obj != null) {
            sb.append("[");
            sb.append(obj);
            sb.append("] ");
        }
        if (str != null) {
            sb.append(str);
        } else if (lazyValue != null) {
            sb.append((String) lazyValue.get());
        }
        if (th != null) {
            if (sb.length() != 0) {
                sb.append("\n");
            }
            sb.append(buildStackTraceString(th));
        }
        return sb.toString();
    }

    public void d(@NonNull String str) {
        prepareAndLog(3, null, str, null, null);
    }

    public void e(@NonNull String str) {
        prepareAndLog(6, null, str, null, null);
    }

    public void w(@NonNull String str) {
        prepareAndLog(5, null, str, null, null);
    }

    public DefaultLoggerInstance(@NonNull String str) {
        this.tag = str;
    }

    public void d(@NonNull Object obj, @NonNull LazyValue<String> lazyValue) {
        prepareAndLog(3, obj, null, lazyValue, null);
    }

    public void e(@NonNull Object obj, @NonNull LazyValue<String> lazyValue) {
        prepareAndLog(6, obj, null, lazyValue, null);
    }

    public void log(int i, @NonNull String str) {
        if (str.length() > MAX_CHAR_COUNT) {
            int length = ((str.length() + MAX_CHAR_COUNT) - 1) / MAX_CHAR_COUNT;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                String str2 = this.tag;
                int length2 = str.length();
                int i5 = i3 + MAX_CHAR_COUNT;
                printLog(i, str2, str.substring(i3, Math.min(length2, i5)));
                i2++;
                i3 = i5;
            }
            return;
        }
        printLog(i, this.tag, str);
    }

    public void prepareAndLog(int i, @Nullable Object obj, @Nullable String str, @Nullable LazyValue<String> lazyValue, @Nullable Throwable th) {
        if (isLoggable(i)) {
            log(i, buildMessage(obj, str, lazyValue, th));
        }
    }

    public void printLog(int i, @NonNull String str, @NonNull String str2) {
        Log.println(i, str, str2);
    }

    public void w(@NonNull Object obj, @NonNull LazyValue<String> lazyValue) {
        prepareAndLog(5, obj, null, lazyValue, null);
    }

    public void d(@NonNull LazyValue<String> lazyValue) {
        prepareAndLog(3, null, null, lazyValue, null);
    }

    public void e(@NonNull LazyValue<String> lazyValue) {
        prepareAndLog(6, null, null, lazyValue, null);
    }

    public void w(@NonNull LazyValue<String> lazyValue) {
        prepareAndLog(5, null, null, lazyValue, null);
    }

    public void w(@NonNull Throwable th) {
        prepareAndLog(5, null, null, null, th);
    }
}
