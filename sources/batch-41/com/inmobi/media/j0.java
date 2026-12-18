package com.inmobi.media;

import com.inmobi.adquality.models.AdQualityResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class j0 implements X9 {
    public final /* synthetic */ n0 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Wb c;
    public final /* synthetic */ String d;

    public final void a(Object obj) {
        String str = (String) obj;
        wh.p.g(str, "result");
        this.a.a("file saved - " + str + " , isReporting - " + this.b);
        n0 n0Var = this.a;
        Wb wb = this.c;
        String str2 = this.d;
        boolean z = this.b;
        n0Var.getClass();
        wh.p.g(str, "result");
        wh.p.g(wb, "process");
        wh.p.g(str2, "beacon");
        ih.s sVar = null;
        if (z) {
            n0Var.a(new AdQualityResult(str, null, str2, n0Var.k.toString()), false);
            return;
        }
        n0Var.f.remove(wb);
        AdQualityResult adQualityResult = n0Var.i;
        if (adQualityResult != null) {
            adQualityResult.setImageLocation(str);
            sVar = ih.s.a;
        }
        if (sVar == null) {
            n0Var.i = new AdQualityResult(str, null, str2, null, 8, null);
        }
        n0Var.a("file is saved. result - " + n0Var.i);
        n0Var.a(true);
    }

    public j0(n0 n0Var, boolean z, Wb wb, String str) {
        this.a = n0Var;
        this.b = z;
        this.c = wb;
        this.d = str;
    }

    public final void onError(Exception exc) {
        n0 n0Var = this.a;
        Wb wb = this.c;
        n0Var.getClass();
        wh.p.g(wb, "process");
        n0Var.a(exc, "error in running process - ".concat(Wb.class.getSimpleName()));
        n0Var.f.remove(wb);
        n0Var.a(true);
    }
}
