package com.inmobi.media;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class s7 extends ab {
    public final /* synthetic */ t7 a;

    public final void a(HashMap map) {
        wh.p.g(map, "params");
        O0 o0 = this.a.w;
        if (o0 != null) {
            o0.a();
        }
    }

    public final void d(Ya ya) {
        wh.p.g(ya, "renderView");
        O0 o0 = this.a.w;
        if (o0 != null) {
            o0.b();
        }
    }

    public s7(t7 t7Var) {
        this.a = t7Var;
    }

    public final void c() {
        O0 o0 = this.a.w;
        if (o0 != null) {
            o0.c();
        }
    }

    public final void e(Ya ya) {
        wh.p.g(ya, "renderView");
        O0 o0 = this.a.w;
        if (o0 != null) {
            o0.d();
        }
    }

    public final void a() {
        O0 o0 = this.a.w;
        if (o0 != null) {
            o0.g();
        }
    }

    public final void d() {
        O0 o0;
        t7 t7Var = this.a;
        if (t7Var.a != 0 || (o0 = t7Var.w) == null) {
            return;
        }
        o0.e();
    }

    public final void a(rc rcVar) {
        wh.p.g(rcVar, "telemetryOnAdImpression");
        O0 o0 = this.a.w;
        if (o0 != null) {
            wh.p.g(rcVar, "telemetryOnAdImpression");
            rcVar.getClass();
            wh.p.g("nativeBeacon", "<set-?>");
            rcVar.e = "nativeBeacon";
            if (o0.a.Z()) {
                rcVar.b();
            } else {
                o0.a.D.a(rcVar);
            }
        }
    }

    public final void a(String str) {
        wh.p.g(str, "log");
        O0 o0 = this.a.w;
        if (o0 != null) {
            wh.p.g(str, "log");
            f5 f5Var = o0.a.j;
            if (f5Var != null) {
                String strE = Q0.e();
                wh.p.f(strE, "<get-TAG>(...)");
                ((g5) f5Var).a(strE, "onImraidLog");
            }
            if (o0.a.Z()) {
                return;
            }
            E0 e0 = (E0) o0.b.get();
            if (e0 != null) {
                e0.a(str);
                return;
            }
            f5 f5Var2 = o0.a.j;
            if (f5Var2 != null) {
                String strE2 = Q0.e();
                wh.p.f(strE2, "<get-TAG>(...)");
                ((g5) f5Var2).b(strE2, "listener is null");
            }
        }
    }
}
