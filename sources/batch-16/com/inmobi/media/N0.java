package com.inmobi.media;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class N0 extends Lambda implements vh.a {
    public final /* synthetic */ Q0 a;
    public final /* synthetic */ byte[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N0(Q0 q0, byte[] bArr) {
        super(0);
        this.a = q0;
        this.b = bArr;
    }

    public final Object invoke() {
        this.a.d((byte) 1);
        f5 f5Var = this.a.j;
        if (f5Var != null) {
            String strE = Q0.e();
            StringBuilder sbA = j6.a(strE, "<get-TAG>(...)", "AdUnit ");
            sbA.append(this.a);
            sbA.append(" state - LOADING");
            ((g5) f5Var).d(strE, sbA.toString());
        }
        f5 f5Var2 = this.a.j;
        if (f5Var2 != null) {
            String strE2 = Q0.e();
            wh.p.f(strE2, "<get-TAG>(...)");
            ((g5) f5Var2).c(strE2, "starting load with response worker");
        }
        A aV = this.a.v();
        int iHashCode = this.a.hashCode();
        Q0 q0 = this.a;
        w9 w9VarH = q0.H();
        wh.p.d(w9VarH);
        w6 w6Var = new w6(q0, w9VarH, this.b, this.a.I().l(), this.a.j);
        aV.getClass();
        A.a(iHashCode, w6Var);
        return ih.s.a;
    }
}
