package com.ironsource;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class wa {
    private static wa h;
    private String a;
    private String b;
    private String c;
    private String d;
    private int e;
    private String f;
    private final rf g;

    private wa(Context context) {
        rf rfVarF = qm.S().f();
        this.g = rfVarF;
        this.a = rfVarF.g();
        this.b = rfVarF.e();
        this.c = rfVarF.m();
        this.d = rfVarF.p();
        this.e = rfVarF.l();
        this.f = rfVarF.j(context);
    }

    public static wa b(Context context) {
        if (h == null) {
            h = new wa(context);
        }
        return h;
    }

    public static void g() {
        h = null;
    }

    public float a(Context context) {
        return this.g.m(context);
    }

    public int a() {
        return this.e;
    }

    public String b() {
        return this.f;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.a;
    }

    public String e() {
        return this.c;
    }

    public String f() {
        return this.d;
    }
}
