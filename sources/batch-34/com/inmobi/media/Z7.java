package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Z7 implements H8 {
    public final /* synthetic */ d8 a;
    public final /* synthetic */ C8 b;

    public Z7(d8 d8Var, C8 c8) {
        this.a = d8Var;
        this.b = c8;
    }

    public final void a(byte b) {
        t7 t7Var = this.a.b;
        if (t7Var.t || !(t7Var instanceof A8)) {
            return;
        }
        A8 a8 = (A8) t7Var;
        C8 c8 = this.b;
        wh.p.g(c8, "videoAsset");
        if (!((t7) a8).t) {
            if (b == 0) {
                c8.a("firstQuartile", a8.j(c8), null, a8.W);
                f5 f5Var = a8.W;
                if (f5Var != null) {
                    String str = a8.X;
                    wh.p.f(str, "TAG");
                    ((g5) f5Var).c(str, "onVideoQuartileEvent(Q1)");
                }
                ld ldVar = ((t7) a8).p;
                if (ldVar != null) {
                    ldVar.a((byte) 9);
                }
            } else if (b == 1) {
                c8.a("midpoint", a8.j(c8), null, a8.W);
                f5 f5Var2 = a8.W;
                if (f5Var2 != null) {
                    String str2 = a8.X;
                    wh.p.f(str2, "TAG");
                    ((g5) f5Var2).c(str2, "onVideoQuartileEvent(Q2)");
                }
                ld ldVar2 = ((t7) a8).p;
                if (ldVar2 != null) {
                    ldVar2.a((byte) 10);
                }
            } else if (b == 2) {
                c8.a("thirdQuartile", a8.j(c8), null, a8.W);
                f5 f5Var3 = a8.W;
                if (f5Var3 != null) {
                    String str3 = a8.X;
                    wh.p.f(str3, "TAG");
                    ((g5) f5Var3).c(str3, "onVideoQuartileEvent(Q3)");
                }
                ld ldVar3 = ((t7) a8).p;
                if (ldVar3 != null) {
                    ldVar3.a((byte) 11);
                }
            } else if (b == 3) {
                Object obj = ((D7) c8).t.get("didQ4Fire");
                if (wh.p.b(obj instanceof Boolean ? (Boolean) obj : null, Boolean.FALSE)) {
                    a8.d(c8);
                }
            } else {
                f5 f5Var4 = a8.W;
                if (f5Var4 != null) {
                    String str4 = a8.X;
                    wh.p.f(str4, "TAG");
                    ((g5) f5Var4).b(str4, "Unhandled quartileEvent ( " + ((int) b) + " ) for Native Video");
                }
            }
        }
        if (3 == b) {
            try {
                ((A8) this.a.b).c(this.b);
            } catch (Exception e) {
                d8 d8Var = this.a;
                f5 f5Var5 = d8Var.f;
                if (f5Var5 != null) {
                    String str5 = d8Var.g;
                    ((g5) f5Var5).b(str5, Ed.a(e, j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling the onVideoCompleted event; ")));
                }
            }
        }
    }
}
