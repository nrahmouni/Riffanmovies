package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hm implements oc<gm> {
    private final String a;
    private final cq b;
    private final c3 c;
    private final boolean d;

    public hm(String str, cq cqVar, c3 c3Var, boolean z) {
        wh.p.g(str, "adm");
        wh.p.g(cqVar, "providerName");
        wh.p.g(c3Var, "adapterConfigs");
        this.a = str;
        this.b = cqVar;
        this.c = c3Var;
        this.d = z;
    }

    @Override // com.ironsource.oc
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public gm a() throws Exception {
        yi yiVarA = this.c.a(this.b);
        new r0(this.a, yiVarA, this.d).a();
        if (yiVarA != null) {
            return new gm(yiVarA.c(), yiVarA.b(), yiVarA.e(), yiVarA.a(), false, 16, null);
        }
        return null;
    }
}
