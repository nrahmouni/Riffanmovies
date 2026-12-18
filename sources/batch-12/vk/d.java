package vk;

import java.io.PrintStream;
import java.security.AccessControlException;
import java.util.Properties;
import okhttp3.HttpUrl;
import tk.i;

/* JADX INFO: compiled from: StdErrLog.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d extends a {
    public static final String i = System.getProperty("line.separator");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static i f34j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Properties f35k;
    public static final boolean l;
    public static final boolean m;
    public int a;
    public int b;
    public PrintStream c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String g;
    public boolean h;

    public d() {
        this(null);
    }

    public static int t(String str, String str2) {
        if (str2 == null) {
            return -1;
        }
        String strTrim = str2.trim();
        if ("ALL".equalsIgnoreCase(strTrim)) {
            return 0;
        }
        if ("DEBUG".equalsIgnoreCase(strTrim)) {
            return 1;
        }
        if ("INFO".equalsIgnoreCase(strTrim)) {
            return 2;
        }
        if ("WARN".equalsIgnoreCase(strTrim)) {
            return 3;
        }
        System.err.println("Unknown StdErrLog level [" + str + "]=[" + strTrim + "], expecting only [ALL, DEBUG, INFO, WARN] as values.");
        return -1;
    }

    public final void o(StringBuilder sb, String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (!Character.isISOControl(cCharAt)) {
                sb.append(cCharAt);
            } else if (cCharAt == '\n') {
                sb.append('|');
            } else if (cCharAt == '\r') {
                sb.append('<');
            } else {
                sb.append('?');
            }
        }
    }

    public final void p(StringBuilder sb, String str, String str2, Throwable th) {
        q(sb, str, str2, new Object[0]);
        if (v()) {
            r(sb, String.valueOf(th), new Object[0]);
        } else {
            s(sb, th);
        }
    }

    public final void r(StringBuilder sb, String str, Object... objArr) {
        if (str == null) {
            str = HttpUrl.FRAGMENT_ENCODE_SET;
            for (int i2 = 0; i2 < objArr.length; i2++) {
                str = str + "{} ";
            }
        }
        int length = 0;
        for (Object obj : objArr) {
            int iIndexOf = str.indexOf("{}", length);
            if (iIndexOf < 0) {
                o(sb, str.substring(length));
                sb.append(" ");
                sb.append(obj);
                length = str.length();
            } else {
                o(sb, str.substring(length, iIndexOf));
                sb.append(String.valueOf(obj));
                length = iIndexOf + 2;
            }
        }
        o(sb, str.substring(length));
    }

    public final void y(StringBuilder sb, String str, int i2, String str2) {
        sb.setLength(0);
        sb.append(str);
        if (i2 > 99) {
            sb.append('.');
        } else if (i2 > 9) {
            sb.append(".0");
        } else {
            sb.append(".00");
        }
        sb.append(i2);
        sb.append(str2);
        if (this.e) {
            sb.append(this.f);
        } else {
            sb.append(this.g);
        }
        sb.append(':');
        if (this.d) {
            for (StackTraceElement stackTraceElement : new Throwable().getStackTrace()) {
                String className = stackTraceElement.getClassName();
                if (!className.equals(d.class.getName()) && !className.equals(b.class.getName())) {
                    if (this.e || !className.startsWith("org.eclipse.jetty.")) {
                        sb.append(className);
                    } else {
                        sb.append(n(className));
                    }
                    sb.append('#');
                    sb.append(stackTraceElement.getMethodName());
                    if (stackTraceElement.getFileName() != null) {
                        sb.append('(');
                        sb.append(stackTraceElement.getFileName());
                        sb.append(':');
                        sb.append(stackTraceElement.getLineNumber());
                        sb.append(')');
                    }
                    sb.append(':');
                    return;
                }
            }
        }
    }

    static {
        Properties properties = new Properties();
        f35k = properties;
        Properties properties2 = b.a;
        l = Boolean.parseBoolean(properties2.getProperty("org.eclipse.jetty.util.log.SOURCE", properties2.getProperty("org.eclipse.jetty.util.log.stderr.SOURCE", "false")));
        m = Boolean.parseBoolean(b.a.getProperty("org.eclipse.jetty.util.log.stderr.LONG", "false"));
        properties.putAll(b.a);
        String[] strArr = {"DEBUG", "org.eclipse.jetty.util.log.DEBUG", "org.eclipse.jetty.util.log.stderr.DEBUG"};
        for (int i2 = 0; i2 < 3; i2++) {
            String str = strArr[i2];
            if (System.getProperty(str) != null) {
                System.err.printf("System Property [%s] has been deprecated! (Use org.eclipse.jetty.LEVEL=DEBUG instead)%n", str);
            }
        }
        try {
            f34j = new i("yyyy-MM-dd HH:mm:ss");
        } catch (Exception e) {
            e.printStackTrace(System.err);
        }
    }

    public d(String str) {
        this(str, f35k);
    }

    public static String n(String str) {
        String[] strArrSplit = str.split("\\.");
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < strArrSplit.length - 1; i2++) {
            sb.append(strArrSplit[i2].charAt(0));
        }
        if (sb.length() > 0) {
            sb.append('.');
        }
        sb.append(strArrSplit[strArrSplit.length - 1]);
        return sb.toString();
    }

    public static int u(Properties properties, String str) {
        while (str != null && str.length() > 0) {
            int iT = t(str + ".LEVEL", properties.getProperty(str + ".LEVEL"));
            if (iT != -1) {
                return iT;
            }
            int iLastIndexOf = str.lastIndexOf(46);
            str = iLastIndexOf >= 0 ? str.substring(0, iLastIndexOf) : null;
        }
        return t("log.LEVEL", properties.getProperty("log.LEVEL", "INFO"));
    }

    @Override // vk.c
    public void a(Throwable th) {
        d(HttpUrl.FRAGMENT_ENCODE_SET, th);
    }

    @Override // vk.c
    public void b(String str, Throwable th) {
        if (this.a <= 2) {
            StringBuilder sb = new StringBuilder(64);
            p(sb, ":INFO:", str, th);
            PrintStream printStream = this.c;
            if (printStream == null) {
                printStream = System.err;
            }
            printStream.println(sb);
        }
    }

    @Override // vk.c
    public void c(String str, Throwable th) {
        if (this.a <= 3) {
            StringBuilder sb = new StringBuilder(64);
            p(sb, ":WARN:", str, th);
            PrintStream printStream = this.c;
            if (printStream == null) {
                printStream = System.err;
            }
            printStream.println(sb);
        }
    }

    @Override // vk.c
    public void d(String str, Throwable th) {
        if (this.a <= 1) {
            StringBuilder sb = new StringBuilder(64);
            p(sb, ":DBUG:", str, th);
            PrintStream printStream = this.c;
            if (printStream == null) {
                printStream = System.err;
            }
            printStream.println(sb);
        }
    }

    @Override // vk.c
    public void e(Throwable th) {
        c(HttpUrl.FRAGMENT_ENCODE_SET, th);
    }

    @Override // vk.c
    public boolean f() {
        return this.a <= 1;
    }

    @Override // vk.c
    public void g(String str, Object... objArr) {
        if (this.a <= 3) {
            StringBuilder sb = new StringBuilder(64);
            q(sb, ":WARN:", str, objArr);
            PrintStream printStream = this.c;
            if (printStream == null) {
                printStream = System.err;
            }
            printStream.println(sb);
        }
    }

    @Override // vk.c
    public String getName() {
        return this.f;
    }

    @Override // vk.c
    public void h(Throwable th) {
        if (this.a <= 0) {
            StringBuilder sb = new StringBuilder(64);
            p(sb, ":IGNORED:", HttpUrl.FRAGMENT_ENCODE_SET, th);
            PrintStream printStream = this.c;
            if (printStream == null) {
                printStream = System.err;
            }
            printStream.println(sb);
        }
    }

    @Override // vk.c
    public void i(String str, Object... objArr) {
        if (this.a <= 1) {
            StringBuilder sb = new StringBuilder(64);
            q(sb, ":DBUG:", str, objArr);
            PrintStream printStream = this.c;
            if (printStream == null) {
                printStream = System.err;
            }
            printStream.println(sb);
        }
    }

    @Override // vk.c
    public void k(String str, Object... objArr) {
        if (this.a <= 2) {
            StringBuilder sb = new StringBuilder(64);
            q(sb, ":INFO:", str, objArr);
            PrintStream printStream = this.c;
            if (printStream == null) {
                printStream = System.err;
            }
            printStream.println(sb);
        }
    }

    public c m(String str) {
        d dVar = new d(str);
        dVar.w(this.e);
        dVar.x(this.d);
        dVar.c = this.c;
        int i2 = this.a;
        if (i2 != this.b) {
            dVar.a = i2;
        }
        return dVar;
    }

    public final void q(StringBuilder sb, String str, String str2, Object... objArr) {
        y(sb, f34j.c(), f34j.b(), str);
        r(sb, str2, objArr);
    }

    public final void s(StringBuilder sb, Throwable th) {
        if (th == null) {
            sb.append("null");
            return;
        }
        sb.append(i);
        r(sb, th.toString(), new Object[0]);
        StackTraceElement[] stackTrace = th.getStackTrace();
        for (int i2 = 0; stackTrace != null && i2 < stackTrace.length; i2++) {
            sb.append(i);
            sb.append("\tat ");
            r(sb, stackTrace[i2].toString(), new Object[0]);
        }
        Throwable cause = th.getCause();
        if (cause == null || cause == th) {
            return;
        }
        sb.append(i);
        sb.append("Caused by: ");
        s(sb, cause);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("StdErrLog:");
        sb.append(this.f);
        sb.append(":LEVEL=");
        int i2 = this.a;
        if (i2 == 0) {
            sb.append("ALL");
        } else if (i2 == 1) {
            sb.append("DEBUG");
        } else if (i2 == 2) {
            sb.append("INFO");
        } else if (i2 != 3) {
            sb.append("?");
        } else {
            sb.append("WARN");
        }
        return sb.toString();
    }

    public boolean v() {
        return this.h;
    }

    public void w(boolean z) {
        this.e = z;
    }

    public void x(boolean z) {
        this.d = z;
    }

    public d(String str, Properties properties) {
        Properties properties2;
        this.a = 2;
        this.c = null;
        this.d = l;
        this.e = m;
        this.h = false;
        if (properties != null && properties != (properties2 = f35k)) {
            properties2.putAll(properties);
        }
        str = str == null ? HttpUrl.FRAGMENT_ENCODE_SET : str;
        this.f = str;
        this.g = n(str);
        int iU = u(properties, str);
        this.a = iU;
        this.b = iU;
        try {
            this.d = Boolean.parseBoolean(properties.getProperty(str + ".SOURCE", Boolean.toString(this.d)));
        } catch (AccessControlException unused) {
            this.d = l;
        }
    }
}
