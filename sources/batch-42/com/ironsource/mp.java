package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.config.VersionInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class mp extends r7 {
    public static final mp P;

    public static final class a {
        public final void a() {
            new dk().b(ContextProvider.getInstance().getApplicationContext());
            mp.P.a(new wb(517, new ri().a()));
        }
    }

    static {
        mp mpVar = new mp();
        P = mpVar;
        mpVar.H = "outcome";
        mpVar.G = 0;
        mpVar.I = "PXL";
        mpVar.e();
    }

    private mp() {
    }

    @Override // com.ironsource.r7
    public void a(ArrayList<wb> arrayList) {
    }

    @Override // com.ironsource.r7
    public int c(wb wbVar) {
        return 1;
    }

    @Override // com.ironsource.r7
    public void d() {
    }

    @Override // com.ironsource.r7
    public boolean d(wb wbVar) {
        return true;
    }

    @Override // com.ironsource.r7
    public String e(int i) {
        return VersionInfo.MAVEN_GROUP;
    }

    @Override // com.ironsource.r7
    public void f(wb wbVar) {
    }

    @Override // com.ironsource.r7
    public boolean g(wb wbVar) {
        return false;
    }

    @Override // com.ironsource.r7
    public boolean h(wb wbVar) {
        return false;
    }

    @Override // com.ironsource.r7
    public boolean j(wb wbVar) {
        return false;
    }
}
