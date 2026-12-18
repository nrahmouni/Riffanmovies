package com.inmobi.media;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class z8 implements w {
    public final /* synthetic */ A8 a;

    public final void a() {
        wh.p.f(this.a.X, "access$getTAG$p(...)");
        O0 o0 = ((t7) this.a).w;
        if (o0 != null) {
            o0.c();
        }
    }

    public z8(A8 a8) {
        this.a = a8;
    }

    public final void b(Object obj) {
        md viewableAd;
        wh.p.f(this.a.X, "access$getTAG$p(...)");
        C8 c8 = obj instanceof C8 ? (C8) obj : null;
        if (c8 != null) {
            HashMap map = ((D7) c8).t;
            Boolean bool = Boolean.FALSE;
            map.put("didRequestFullScreen", bool);
            map.put("isFullScreen", bool);
            ((D7) c8).w = null;
            HashMap map2 = ((D7) c8).t;
            map2.put("didRequestFullScreen", bool);
            map2.put("isFullScreen", bool);
            ((D7) c8).w = null;
        }
        A8 a8 = this.a;
        if (((t7) a8).a == 0) {
            md viewableAd2 = a8.getViewableAd();
            if (viewableAd2 != null) {
                viewableAd2.a((byte) 2);
            }
            t7 t7Var = ((t7) this.a).v;
            if (t7Var != null && (viewableAd = t7Var.getViewableAd()) != null) {
                viewableAd.a((byte) 16);
            }
            if (c8 != null) {
                c8.a("exitFullscreen", this.a.j(c8), null, this.a.W);
            }
        } else {
            md viewableAd3 = a8.getViewableAd();
            if (viewableAd3 != null) {
                viewableAd3.a((byte) 3);
            }
        }
        O0 o0 = ((t7) this.a).w;
        if (o0 != null) {
            o0.b();
        }
        f5 f5Var = this.a.W;
        if (f5Var != null) {
            ((g5) f5Var).a();
        }
    }

    public final void a(Object obj) {
        if (this.a.f() == null) {
            return;
        }
        C8 c8 = obj instanceof C8 ? (C8) obj : null;
        wh.p.f(this.a.X, "access$getTAG$p(...)");
        if (c8 != null) {
            HashMap map = ((D7) c8).t;
            Boolean bool = Boolean.TRUE;
            map.put("didRequestFullScreen", bool);
            map.put("isFullScreen", bool);
            map.put("shouldAutoPlay", bool);
            D7 d7 = ((D7) c8).w;
            if (d7 != null) {
                HashMap map2 = d7.t;
                map2.put("didRequestFullScreen", bool);
                map2.put("isFullScreen", bool);
                map2.put("shouldAutoPlay", bool);
            }
        }
        A8 a8 = this.a;
        if (((t7) a8).a == 0) {
            md viewableAd = a8.getViewableAd();
            if (viewableAd != null) {
                viewableAd.a((byte) 1);
            }
            if (c8 != null) {
                c8.a("fullscreen", this.a.j(c8), null, this.a.W);
            }
        }
        O0 o0 = ((t7) this.a).w;
        if (o0 != null) {
            o0.d();
        }
    }
}
