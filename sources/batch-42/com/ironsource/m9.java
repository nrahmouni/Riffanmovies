package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class m9 {
    private final Throwable a;
    private final String b;
    private final boolean c;

    public m9(Throwable th) {
        wh.p.g(th, "throwable");
        this.a = th;
        StringBuilder sb = new StringBuilder();
        StackTraceElement[] stackTrace = th.getStackTrace();
        wh.p.f(stackTrace, "throwable.stackTrace");
        sb.append(th.toString());
        sb.append(System.lineSeparator());
        boolean z = false;
        for (StackTraceElement stackTraceElement : stackTrace) {
            sb.append(stackTraceElement.toString());
            sb.append(';' + System.lineSeparator());
            String string = stackTraceElement.toString();
            wh.p.f(string, "elem.toString()");
            String strE = n9.d().e();
            wh.p.f(strE, "getInstance().keyword");
            if (fi.b0.U(string, strE, false, 2, null)) {
                z = true;
            }
        }
        Throwable cause = this.a.getCause();
        if (cause != null) {
            sb.append("--CAUSE");
            sb.append(System.lineSeparator());
            sb.append(cause.toString());
            sb.append(System.lineSeparator());
            StackTraceElement[] stackTrace2 = cause.getStackTrace();
            wh.p.f(stackTrace2, "cause.stackTrace");
            for (StackTraceElement stackTraceElement2 : stackTrace2) {
                sb.append(stackTraceElement2.toString());
                sb.append(';' + System.lineSeparator());
                String string2 = stackTraceElement2.toString();
                wh.p.f(string2, "elem.toString()");
                String strE2 = n9.d().e();
                wh.p.f(strE2, "getInstance().keyword");
                if (fi.b0.U(string2, strE2, false, 2, null)) {
                    z = true;
                }
            }
        }
        String string3 = sb.toString();
        wh.p.f(string3, "builder.toString()");
        this.b = string3;
        this.c = z;
    }

    public static /* synthetic */ m9 a(m9 m9Var, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = m9Var.a;
        }
        return m9Var.a(th);
    }

    public final m9 a(Throwable th) {
        wh.p.g(th, "throwable");
        return new m9(th);
    }

    public final Throwable a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final Throwable c() {
        return this.a;
    }

    public final boolean d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m9) && wh.p.b(this.a, ((m9) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "CrashReportWrapper(throwable=" + this.a + ')';
    }
}
