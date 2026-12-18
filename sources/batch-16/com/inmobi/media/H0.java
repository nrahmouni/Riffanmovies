package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class H0 extends E1 {
    public final /* synthetic */ Q0 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ a2 f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H0(Q0 q0, String str, a2 a2Var, String str2, String str3) {
        super(q0);
        this.d = q0;
        this.e = str;
        this.f = a2Var;
        this.g = str2;
        this.h = str3;
    }

    public final void a() {
        Q0 q0 = (Q0) ((E1) this).b.get();
        if (q0 != null) {
            try {
                h hVarM = q0.m();
                if (hVarM == null || !wh.p.b(hVarM.s(), this.e)) {
                    f5 f5Var = this.d.j;
                    if (f5Var != null) {
                        String strE = Q0.e();
                        wh.p.f(strE, "<get-TAG>(...)");
                        ((g5) f5Var).c(strE, "Returning blob as empty string");
                    }
                    a2 a2Var = this.f;
                    String str = this.g;
                    String str2 = this.h;
                    Ya ya = (Ya) a2Var;
                    ya.getClass();
                    wh.p.g(str, "jsCallbackNamespace");
                    wh.p.g(str2, "callback");
                    wh.p.g("", "blob");
                    f5 f5Var2 = ya.i;
                    if (f5Var2 != null) {
                        String str3 = Ya.P0;
                        wh.p.f(str3, "TAG");
                        ((g5) f5Var2).a(str3, "retrievedBlob");
                    }
                    ya.a(str, str2 + "();");
                    return;
                }
                String strF = hVarM.F();
                a2 a2Var2 = this.f;
                String str4 = this.g;
                String str5 = this.h;
                Ya ya2 = (Ya) a2Var2;
                ya2.getClass();
                wh.p.g(str4, "jsCallbackNamespace");
                wh.p.g(str5, "callback");
                wh.p.g(strF, "blob");
                f5 f5Var3 = ya2.i;
                if (f5Var3 != null) {
                    String str6 = Ya.P0;
                    wh.p.f(str6, "TAG");
                    ((g5) f5Var3).a(str6, "retrievedBlob");
                }
                ya2.a(str4, str5 + '(' + strF + ");");
                f5 f5Var4 = this.d.j;
                if (f5Var4 != null) {
                    String strE2 = Q0.e();
                    wh.p.f(strE2, "<get-TAG>(...)");
                    ((g5) f5Var4).c(strE2, "Returning blob " + strF);
                }
            } catch (Exception e) {
                f5 f5Var5 = this.d.j;
                if (f5Var5 != null) {
                    String strE3 = Q0.e();
                    wh.p.f(strE3, "<get-TAG>(...)");
                    ((g5) f5Var5).a(strE3, "Exception while getBlob", e);
                }
                w5 w5Var = w5.a;
                w5.d.a(c5.a(e, "event"));
            }
        }
    }
}
