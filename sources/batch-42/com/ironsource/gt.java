package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gt implements pm<at, u> {
    @Override // com.ironsource.pm
    public u a(at atVar) {
        mg mgVarE;
        String strC;
        String strG;
        String strI;
        String strH;
        wh.p.g(atVar, "input");
        ht htVarB = atVar.b();
        n0 n0VarA = atVar.a();
        String str = (n0VarA == null || (strH = n0VarA.h()) == null) ? "0" : strH;
        n0 n0VarA2 = atVar.a();
        String str2 = (n0VarA2 == null || (strI = n0VarA2.i()) == null) ? "0" : strI;
        n0 n0VarA3 = atVar.a();
        String str3 = (n0VarA3 == null || (strG = n0VarA3.g()) == null) ? "0" : strG;
        n0 n0VarA4 = atVar.a();
        if (n0VarA4 == null || (mgVarE = n0VarA4.e()) == null) {
            mgVarE = mg.c;
        }
        mg mgVar = mgVarE;
        n0 n0VarA5 = atVar.a();
        if (n0VarA5 == null || (strC = n0VarA5.c()) == null) {
            strC = "0";
        }
        return new u(htVarB, str, str2, str3, mgVar, strC);
    }
}
