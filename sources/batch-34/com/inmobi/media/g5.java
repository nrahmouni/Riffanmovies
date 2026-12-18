package com.inmobi.media;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class g5 implements f5 {
    public Ca a;
    public final dc b;

    public g5(Context context, double d, B6 b6, boolean z, boolean z2, int i, long j, boolean z3) {
        wh.p.g(context, "context");
        wh.p.g(b6, "logLevel");
        if (!z2) {
            this.b = new dc();
        }
        if (z) {
            return;
        }
        Ca ca = new Ca(context, d, b6, j, i, z3);
        this.a = ca;
        CopyOnWriteArrayList copyOnWriteArrayList = K6.a;
        wh.p.d(ca);
        wh.p.g(ca, "logger");
        Objects.toString(ca);
        K6.a.add(new WeakReference(ca));
    }

    public final void a(String str, String str2) {
        wh.p.g(str, "tag");
        wh.p.g(str2, "message");
        Ca ca = this.a;
        if (ca != null) {
            ca.a(B6.b, str, str2);
        }
        if (this.b != null) {
            wh.p.g(str, "tag");
            wh.p.g(str2, "message");
        }
    }

    public final void b(String str, String str2) {
        wh.p.g(str, "tag");
        wh.p.g(str2, "message");
        Ca ca = this.a;
        if (ca != null) {
            ca.a(B6.c, str, str2);
        }
        if (this.b != null) {
            wh.p.g(str, "tag");
            wh.p.g(str2, "message");
        }
    }

    public final void c(String str, String str2) {
        wh.p.g(str, "tag");
        wh.p.g(str2, "message");
        Ca ca = this.a;
        if (ca != null) {
            ca.a(B6.a, str, str2);
        }
        if (this.b != null) {
            wh.p.g(str, "tag");
            wh.p.g(str2, "message");
        }
    }

    public final void d(String str, String str2) {
        wh.p.g(str, "tag");
        wh.p.g(str2, "message");
        Ca ca = this.a;
        if (ca != null) {
            ca.a(B6.d, str, str2);
        }
        if (this.b != null) {
            wh.p.g(str, "tag");
            wh.p.g("STATE_CHANGE: " + str2, "message");
        }
    }

    public final void e(String str, String str2) {
        wh.p.g(str, com.ironsource.a9.h.W);
        wh.p.g(str2, com.ironsource.a9.h.X);
        Ca ca = this.a;
        if (ca != null) {
            wh.p.g(str, com.ironsource.a9.h.W);
            wh.p.g(str2, com.ironsource.a9.h.X);
            Objects.toString(ca.i);
            if (ca.i.get()) {
                return;
            }
            ca.h.put(str, str2);
        }
    }

    public final void a(String str, String str2, Exception exc) {
        wh.p.g(str, "tag");
        wh.p.g(str2, "message");
        wh.p.g(exc, "error");
        Ca ca = this.a;
        if (ca != null) {
            ca.a(B6.c, str, str2 + "\nError: " + ih.d.b(exc));
        }
        if (this.b != null) {
            wh.p.g(str, "tag");
            wh.p.g(str2, "message");
            wh.p.g(exc, "error");
        }
    }

    public final void b() {
        Ca ca = this.a;
        if (ca != null) {
            ca.a();
        }
    }

    public final void a(boolean z) {
        Ca ca = this.a;
        if (ca != null) {
            Objects.toString(ca.i);
            if (!ca.i.get()) {
                ca.d = z;
            }
        }
        if (z) {
            return;
        }
        Ca ca2 = this.a;
        if (ca2 == null || !ca2.f.a()) {
            CopyOnWriteArrayList copyOnWriteArrayList = K6.a;
            J6.a(this.a);
            this.a = null;
        }
    }

    public final void a() {
        Ca ca = this.a;
        if (ca != null) {
            ca.b();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = K6.a;
        J6.a(this.a);
    }
}
