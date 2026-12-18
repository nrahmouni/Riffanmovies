package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class q1 implements l1 {
    @Override // com.inmobi.media.l1
    public final void a(m9 m9Var, String str, j jVar) {
        wh.p.g(m9Var, "response");
        wh.p.g(str, "locationOnDisk");
        wh.p.g(jVar, "asset");
        r1 r1Var = r1.a;
        wh.p.f("r1", "access$getTAG$p(...)");
        AdConfig.AssetCacheConfig assetCacheConfig = r1.c;
        if (assetCacheConfig != null) {
            i iVarA = new i().a(jVar.b, str, m9Var, assetCacheConfig.getMaxRetries(), assetCacheConfig.getTimeToLive());
            int i = iVarA.a;
            String str2 = iVarA.c;
            if (str2 == null) {
                str2 = "";
            }
            j jVar2 = new j(i, str2, iVarA.d, iVarA.b, iVarA.e, iVarA.f, iVarA.g, iVarA.h);
            Db.a().a(jVar2);
            jVar2.j = jVar.j;
            jVar2.k = jVar.k;
            r1.a.a(jVar2, (byte) -1);
        }
        try {
            r1 r1Var2 = r1.a;
            if (r1.j.get()) {
                return;
            }
            r1Var2.c();
        } catch (Exception e) {
            r1 r1Var3 = r1.a;
            wh.p.f("r1", "access$getTAG$p(...)");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    @Override // com.inmobi.media.l1
    public final void a(j jVar) {
        wh.p.g(jVar, "asset");
        r1 r1Var = r1.a;
        wh.p.f("r1", "access$getTAG$p(...)");
        String str = jVar.b;
        r1 r1Var2 = r1.a;
        r1.k.remove(str);
        if (jVar.d <= 0) {
            wh.p.f("r1", "access$getTAG$p(...)");
            r1Var2.a(jVar, jVar.l);
            k1 k1VarA = Db.a();
            k1VarA.getClass();
            wh.p.g(jVar, "asset");
            k1VarA.a("id = ?", new String[]{String.valueOf(jVar.a)});
        } else {
            wh.p.f("r1", "access$getTAG$p(...)");
            jVar.e = System.currentTimeMillis();
            Db.a().a(jVar);
            if (p9.a(false) != null) {
                r1Var2.a(jVar, jVar.l);
            }
        }
        try {
            if (r1.j.get()) {
                return;
            }
            r1Var2.c();
        } catch (Exception e) {
            r1 r1Var3 = r1.a;
            wh.p.f("r1", "access$getTAG$p(...)");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }
}
