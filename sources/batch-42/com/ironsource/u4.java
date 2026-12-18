package com.ironsource;

import com.ironsource.mediationsdk.config.VersionInfo;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class u4 implements v4 {
    private final zi a;
    private final com.ironsource.mediationsdk.d b;
    private final b5 c;

    public u4(zi ziVar, com.ironsource.mediationsdk.d dVar, b5 b5Var) {
        wh.p.g(ziVar, "instanceInfo");
        wh.p.g(dVar, "auctionDataUtils");
        this.a = ziVar;
        this.b = dVar;
        this.c = b5Var;
    }

    private final void a(List<String> list, String str) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.b.a(str, this.a.e(), com.ironsource.mediationsdk.d.b().a(it.next(), this.a.e(), this.a.f(), this.a.d(), VersionInfo.MAVEN_GROUP, VersionInfo.MAVEN_GROUP, VersionInfo.MAVEN_GROUP, VersionInfo.MAVEN_GROUP));
        }
    }

    @Override // com.ironsource.v4
    public void a(String str) {
        List listH;
        wh.p.g(str, "methodName");
        b5 b5Var = this.c;
        if (b5Var == null || (listH = b5Var.b()) == null) {
            listH = jh.s.h();
        }
        a(listH, str);
    }

    @Override // com.ironsource.v4
    public void b(String str) {
        List listH;
        wh.p.g(str, "methodName");
        b5 b5Var = this.c;
        if (b5Var == null || (listH = b5Var.c()) == null) {
            listH = jh.s.h();
        }
        a(listH, str);
    }

    @Override // com.ironsource.v4
    public void c(String str) {
        List listH;
        wh.p.g(str, "methodName");
        b5 b5Var = this.c;
        if (b5Var == null || (listH = b5Var.a()) == null) {
            listH = jh.s.h();
        }
        a(listH, str);
    }
}
