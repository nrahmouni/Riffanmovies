package com.inmobi.media;

import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class C4 {
    public static final z4 k = new z4();
    public final byte a;
    public final String b;
    public final int c;
    public final int d;
    public final int e;
    public final f5 f;
    public M4 g;
    public F4 h;
    public final LinkedHashMap i = new LinkedHashMap();
    public final A4 j = new A4(this);

    public final void a(View view) {
        M4 m4;
        wh.p.g(view, "view");
        f5 f5Var = this.f;
        if (f5Var != null) {
            ((g5) f5Var).c("HtmlAdTracker", "stopTrackingForImpression");
        }
        if (wh.p.b(this.b, "video") || wh.p.b(this.b, "audio") || (m4 = this.g) == null) {
            return;
        }
        wh.p.g(view, "view");
        m4.a.remove(view);
        m4.b.remove(view);
        m4.c.a(view);
        if (m4.a.isEmpty()) {
            f5 f5Var2 = this.f;
            if (f5Var2 != null) {
                ((g5) f5Var2).a("HtmlAdTracker", "Impression tracker is free, removing it");
            }
            M4 m5 = this.g;
            if (m5 != null) {
                m5.a.clear();
                m5.b.clear();
                m5.c.a();
                m5.e.removeMessages(0);
                m5.c.b();
            }
            this.g = null;
        }
    }

    public final void b(View view) {
        wh.p.g(view, "view");
        f5 f5Var = this.f;
        if (f5Var != null) {
            ((g5) f5Var).c("HtmlAdTracker", "stopTrackingForVisibility");
        }
        F4 f4 = this.h;
        if (f4 != null) {
            f4.a(view);
            if (((yd) f4).a.isEmpty()) {
                f5 f5Var2 = this.f;
                if (f5Var2 != null) {
                    ((g5) f5Var2).a("HtmlAdTracker", "Visibility tracker is free, removing it");
                }
                F4 f5 = this.h;
                if (f5 != null) {
                    f5.b();
                }
                this.h = null;
            }
        }
        this.i.remove(view);
    }

    public C4(byte b, String str, int i, int i2, int i3, f5 f5Var) {
        this.a = b;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = f5Var;
    }

    public final void b() {
        f5 f5Var = this.f;
        if (f5Var != null) {
            ((g5) f5Var).c("HtmlAdTracker", "onActivityStopped");
        }
        M4 m4 = this.g;
        if (m4 != null) {
            wh.p.f(m4.d, "TAG");
            m4.c.a();
            m4.e.removeCallbacksAndMessages(null);
            m4.b.clear();
        }
        F4 f4 = this.h;
        if (f4 != null) {
            f4.e();
        }
    }

    public final void a() {
        f5 f5Var = this.f;
        if (f5Var != null) {
            ((g5) f5Var).c("HtmlAdTracker", "onActivityStarted");
        }
        M4 m4 = this.g;
        if (m4 != null) {
            wh.p.f(m4.d, "TAG");
            for (Map.Entry entry : m4.a.entrySet()) {
                View view = (View) entry.getKey();
                K4 k4 = (K4) entry.getValue();
                m4.c.a(view, k4.a, k4.b);
            }
            if (!m4.e.hasMessages(0)) {
                m4.e.postDelayed(m4.f, m4.g);
            }
            m4.c.f();
        }
        F4 f4 = this.h;
        if (f4 != null) {
            f4.f();
        }
    }
}
