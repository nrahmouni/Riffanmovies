package i1;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import w0.e;

/* JADX INFO: compiled from: StackTraceUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a {
    public static final String a;

    public static StackTraceElement[] a(StackTraceElement[] stackTraceElementArr, int i) {
        int length = stackTraceElementArr.length;
        if (i > 0) {
            length = Math.min(i, length);
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[length];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, length);
        return stackTraceElementArr2;
    }

    public static StackTraceElement[] c(StackTraceElement[] stackTraceElementArr, String str) {
        int i;
        int length = stackTraceElementArr.length;
        for (int i2 = length - 1; i2 >= 0; i2--) {
            String className = stackTraceElementArr[i2].getClassName();
            if (className.startsWith(a) || (str != null && className.startsWith(str))) {
                i = i2 + 1;
                int i3 = length - i;
                StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[i3];
                System.arraycopy(stackTraceElementArr, i, stackTraceElementArr2, 0, i3);
                return stackTraceElementArr2;
            }
        }
        i = 0;
        int i5 = length - i;
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i5];
        System.arraycopy(stackTraceElementArr, i, stackTraceElementArr3, 0, i5);
        return stackTraceElementArr3;
    }

    static {
        String name = e.class.getName();
        a = name.substring(0, name.lastIndexOf(46) + 1);
    }

    public static String d(Throwable th) {
        if (th == null) {
            return "";
        }
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof UnknownHostException) {
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    public static StackTraceElement[] b(StackTraceElement[] stackTraceElementArr, String str, int i) {
        return a(c(stackTraceElementArr, str), i);
    }
}
