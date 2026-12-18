package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class P0 extends E1 {
    public final /* synthetic */ Q0 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P0(Q0 q0, String str, String str2) {
        super(q0);
        this.d = q0;
        this.e = str;
        this.f = str2;
    }

    public final void a() {
        Q0 q0 = (Q0) ((E1) this).b.get();
        if (q0 != null) {
            h hVarM = q0.m();
            if (hVarM == null || !wh.p.b(hVarM.s(), this.e)) {
                f5 f5Var = this.d.j;
                if (f5Var != null) {
                    String strE = Q0.e();
                    wh.p.f(strE, "<get-TAG>(...)");
                    ((g5) f5Var).b(strE, "Impression ID is null for saveBlob");
                    return;
                }
                return;
            }
            Q0.a(q0, hVarM, this.f);
            f5 f5Var2 = this.d.j;
            if (f5Var2 != null) {
                String strE2 = Q0.e();
                StringBuilder sbA = j6.a(strE2, "<get-TAG>(...)", "Updated blob ");
                sbA.append(this.f);
                ((g5) f5Var2).c(strE2, sbA.toString());
            }
        }
    }
}
