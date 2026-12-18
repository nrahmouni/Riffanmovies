package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class w4 {
    public static final w4 a = new w4();
    public static final String b = "trials_fail";
    public static final String c = "parsing";
    public static final String d = "other";
    public static final String e = "disabled";
    public static final String f = "-1";

    private w4() {
    }

    public static /* synthetic */ String a(w4 w4Var, boolean z, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return w4Var.a(z, num);
    }

    public final String a(boolean z) {
        if (!z) {
            return f;
        }
        return "fallback_" + System.currentTimeMillis();
    }

    public final String a(boolean z, Integer num) {
        if (!z) {
            return e;
        }
        boolean z2 = false;
        if (((num != null && num.intValue() == 1003) || (num != null && num.intValue() == 1008)) || (num != null && num.intValue() == 1002)) {
            return c;
        }
        if ((num != null && num.intValue() == 1006) || (num != null && num.intValue() == 1001)) {
            z2 = true;
        }
        return z2 ? b : d;
    }
}
