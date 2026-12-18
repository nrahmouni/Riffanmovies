package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class z0 implements s1 {
    public final /* synthetic */ A0 a;

    public static final void a(A0 a0, byte b) {
        wh.p.g(a0, "this$0");
        Q0 q0 = a0.a;
        Y y = a0.c;
        short s = 5;
        if (b == 1) {
            s = 78;
        } else if (b == 2) {
            s = 79;
        } else if (b == 3) {
            s = 80;
        } else if (b == 4) {
            s = 81;
        } else if (b != 5) {
            if (b == 6) {
                s = 77;
            } else if (b == 7) {
                s = 31;
            } else {
                s = b == 8 ? (short) 27 : (short) 82;
            }
        }
        q0.a(y, false, s);
    }

    public z0(A0 a0) {
        this.a = a0;
    }

    public static final void a(A0 a0) {
        wh.p.g(a0, "this$0");
        a0.a.a(a0.c, true, (short) 0);
    }

    @Override // com.inmobi.media.s1
    public final void a(k kVar, byte b) {
        wh.p.g(kVar, "assetBatch");
        this.a.h.a(kVar, b);
        A0 a0 = this.a;
        f5 f5Var = a0.f;
        if (f5Var != null) {
            String str = a0.d;
            StringBuilder sbA = j6.a(str, "access$getTAG$p(...)", "Notifying failure  to ad unit with placement ID (");
            sbA.append(this.a.c);
            sbA.append(')');
            ((g5) f5Var).b(str, sbA.toString());
        }
        new Handler(Looper.getMainLooper()).post(new z6.k7(this.a, b));
    }

    @Override // com.inmobi.media.s1
    public final void a(k kVar) {
        wh.p.g(kVar, "assetBatch");
        this.a.h.a(kVar);
        A0 a0 = this.a;
        f5 f5Var = a0.f;
        if (f5Var != null) {
            String str = a0.d;
            StringBuilder sbA = j6.a(str, "access$getTAG$p(...)", "Notifying ad unit with placement ID (");
            sbA.append(this.a.c);
            sbA.append(')');
            ((g5) f5Var).a(str, sbA.toString());
        }
        new Handler(Looper.getMainLooper()).post(new z6.l7(this.a));
    }
}
