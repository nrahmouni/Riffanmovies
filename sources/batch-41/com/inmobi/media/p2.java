package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class p2 {
    public final q2 a;
    public final f5 b;

    public p2(q2 q2Var, f5 f5Var) {
        wh.p.g(q2Var, "mEventHandler");
        this.a = q2Var;
        this.b = f5Var;
    }

    public final void a(i2 i2Var) {
        HashMap map;
        wh.p.g(i2Var, "click");
        try {
            f5 f5Var = this.b;
            if (f5Var != null) {
                String strF = u2.f();
                wh.p.f(strF, "access$getTAG$p(...)");
                ((g5) f5Var).c(strF, "ping - " + i2Var.a);
            }
            l9 l9Var = new l9(i2Var.b, this.b);
            HashMap mapA = u2.a(u2.a, i2Var);
            if (!mapA.isEmpty()) {
                l9Var.i.putAll(mapA);
            }
            boolean z = false;
            l9Var.x = false;
            l9Var.t = false;
            l9Var.u = false;
            Map map2 = i2Var.c;
            if (map2 != null && (map = l9Var.j) != null) {
                map.putAll(map2);
            }
            l9Var.r = i2Var.d;
            AdConfig.ImaiConfig imaiConfigC = u2.c();
            if (imaiConfigC != null) {
                l9Var.p = imaiConfigC.getPingTimeout() * 1000;
                l9Var.q = imaiConfigC.getPingTimeout() * 1000;
            }
            wh.p.g(l9Var, "mRequest");
            m9 m9VarB = l9Var.b();
            if (!m9VarB.b()) {
                this.a.a(i2Var);
                return;
            }
            i9 i9Var = m9VarB.c;
            c4 c4Var = i9Var != null ? i9Var.a : c4.e;
            if (c4.k == c4Var) {
                this.a.a(i2Var);
                return;
            }
            if (!i2Var.d && (c4.u == c4Var || c4.w == c4Var)) {
                this.a.a(i2Var);
                return;
            }
            if (p9.a && (c4Var == c4.q || c4Var == c4.p || c4Var == c4.o || c4Var == c4.n || c4Var == c4.r)) {
                z = true;
            }
            if (z) {
                return;
            }
            this.a.a(i2Var, c4Var);
        } catch (Exception unused) {
            wh.p.f(u2.f(), "access$getTAG$p(...)");
            q2 q2Var = this.a;
            c4 c4Var2 = c4.e;
            wh.p.g(c4Var2, "errorCode");
            q2Var.a(i2Var, c4Var2);
        }
    }
}
