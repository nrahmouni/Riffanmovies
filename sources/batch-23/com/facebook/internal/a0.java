package com.facebook.internal;

import android.util.Log;
import com.facebook.LoggingBehavior;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a0 {
    public static final a e = new a(null);
    public static final HashMap<String, String> f = new HashMap<>();
    public final LoggingBehavior a;
    public final String b;
    public StringBuilder c;
    public int d;

    /* JADX INFO: compiled from: Logger.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final synchronized void d(String str) {
            wh.p.g(str, "accessToken");
            o1.t tVar = o1.t.a;
            if (!o1.t.H(LoggingBehavior.INCLUDE_ACCESS_TOKENS)) {
                e(str, "ACCESS_TOKEN_REMOVED");
            }
        }

        public final synchronized void e(String str, String str2) {
            wh.p.g(str, "original");
            wh.p.g(str2, "replace");
            a0.f.put(str, str2);
        }

        public final synchronized String f(String str) {
            String strK;
            strK = str;
            for (Map.Entry entry : a0.f.entrySet()) {
                strK = fi.y.K(strK, (String) entry.getKey(), (String) entry.getValue(), false, 4, null);
            }
            return strK;
        }

        public final void a(LoggingBehavior loggingBehavior, int i, String str, String str2) {
            wh.p.g(loggingBehavior, "behavior");
            wh.p.g(str, "tag");
            wh.p.g(str2, "string");
            if (o1.t.H(loggingBehavior)) {
                String strF = f(str2);
                if (!fi.y.O(str, "FacebookSDK.", false, 2, null)) {
                    str = wh.p.p("FacebookSDK.", str);
                }
                Log.println(i, str, strF);
                if (loggingBehavior == LoggingBehavior.DEVELOPER_ERRORS) {
                    new Exception().printStackTrace();
                }
            }
        }

        public final void b(LoggingBehavior loggingBehavior, String str, String str2) {
            wh.p.g(loggingBehavior, "behavior");
            wh.p.g(str, "tag");
            wh.p.g(str2, "string");
            a(loggingBehavior, 3, str, str2);
        }

        public final void c(LoggingBehavior loggingBehavior, String str, String str2, Object... objArr) {
            wh.p.g(loggingBehavior, "behavior");
            wh.p.g(str, "tag");
            wh.p.g(str2, "format");
            wh.p.g(objArr, "args");
            if (o1.t.H(loggingBehavior)) {
                wh.v vVar = wh.v.a;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                String str3 = String.format(str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                wh.p.f(str3, "java.lang.String.format(format, *args)");
                a(loggingBehavior, 3, str, str3);
            }
        }
    }

    public a0(LoggingBehavior loggingBehavior, String str) {
        wh.p.g(loggingBehavior, "behavior");
        wh.p.g(str, "tag");
        this.d = 3;
        this.a = loggingBehavior;
        this.b = wh.p.p("FacebookSDK.", k0.l(str, "tag"));
        this.c = new StringBuilder();
    }

    public final void b(String str) {
        wh.p.g(str, "string");
        if (g()) {
            this.c.append(str);
        }
    }

    public final void c(String str, Object... objArr) {
        wh.p.g(str, "format");
        wh.p.g(objArr, "args");
        if (g()) {
            StringBuilder sb = this.c;
            wh.v vVar = wh.v.a;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            String str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            wh.p.f(str2, "java.lang.String.format(format, *args)");
            sb.append(str2);
        }
    }

    public final void d(String str, Object obj) {
        wh.p.g(str, "key");
        wh.p.g(obj, "value");
        c("  %s:\t%s\n", str, obj);
    }

    public final void e() {
        String string = this.c.toString();
        wh.p.f(string, "contents.toString()");
        f(string);
        this.c = new StringBuilder();
    }

    public final void f(String str) {
        wh.p.g(str, "string");
        e.a(this.a, this.d, this.b, str);
    }

    public final boolean g() {
        o1.t tVar = o1.t.a;
        return o1.t.H(this.a);
    }
}
