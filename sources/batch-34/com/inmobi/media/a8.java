package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a8 implements G8 {
    public final /* synthetic */ d8 a;
    public final /* synthetic */ C8 b;

    public a8(d8 d8Var, C8 c8) {
        this.a = d8Var;
        this.b = c8;
    }

    public final void a(byte b) {
        t7 t7Var = this.a.b;
        if (t7Var.t || !(t7Var instanceof A8) || b == 4) {
            return;
        }
        try {
            if (b == 0) {
                ld ldVar = ((t7) ((A8) t7Var)).p;
                if (ldVar != null) {
                    ldVar.a((byte) 5);
                }
            } else if (b == 1) {
                ((A8) t7Var).g(this.b);
            } else if (b == 2) {
                ((A8) t7Var).f(this.b);
            } else if (b == 3) {
                ((A8) t7Var).h(this.b);
            } else if (b != 5) {
            } else {
                ((A8) t7Var).d(this.b);
            }
        } catch (Exception e) {
            d8 d8Var = this.a;
            f5 f5Var = d8Var.f;
            if (f5Var != null) {
                String str = d8Var.g;
                wh.p.f(str, "access$getTAG$p(...)");
                StringBuilder sb = new StringBuilder("SDK encountered unexpected error in handling (");
                sb.append((int) b);
                sb.append(") event; ");
                ((g5) f5Var).b(str, Ed.a(e, sb));
            }
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }
}
