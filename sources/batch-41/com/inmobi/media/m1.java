package com.inmobi.media;

import android.os.Message;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class m1 implements l1 {
    public final /* synthetic */ n1 a;

    @Override // com.inmobi.media.l1
    public final void a(m9 m9Var, String str, j jVar) {
        wh.p.g(m9Var, "response");
        wh.p.g(str, "locationOnDisk");
        wh.p.g(jVar, "asset");
        r1 r1Var = (r1) this.a.a.get();
        AdConfig.AssetCacheConfig assetCacheConfig = r1Var != null ? r1.c : null;
        if (assetCacheConfig == null) {
            r1 r1Var2 = r1.a;
            wh.p.f("r1", "access$getTAG$p(...)");
            return;
        }
        r1 r1Var3 = r1.a;
        wh.p.f("r1", "access$getTAG$p(...)");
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
        r1Var.a(jVar2, (byte) -1);
        n1 n1Var = this.a;
        n1Var.getClass();
        try {
            n1Var.sendEmptyMessage(3);
        } catch (Exception unused) {
            r1 r1Var4 = r1.a;
            wh.p.f("r1", "access$getTAG$p(...)");
        }
    }

    public m1(n1 n1Var) {
        this.a = n1Var;
    }

    @Override // com.inmobi.media.l1
    public final void a(j jVar) {
        wh.p.g(jVar, "asset");
        r1 r1Var = (r1) this.a.a.get();
        if (r1Var != null) {
            r1 r1Var2 = r1.a;
            wh.p.f("r1", "access$getTAG$p(...)");
            r1.k.remove(jVar.b);
            int i = jVar.d;
            if (i > 0) {
                jVar.d = i - 1;
                jVar.e = System.currentTimeMillis();
                Db.a().a(jVar);
                this.a.a();
                return;
            }
            r1Var.a(jVar, jVar.l);
            n1 n1Var = this.a;
            n1Var.getClass();
            try {
                Message messageObtain = Message.obtain();
                messageObtain.what = 4;
                messageObtain.obj = jVar;
                n1Var.sendMessage(messageObtain);
                return;
            } catch (Exception unused) {
                r1 r1Var3 = r1.a;
                wh.p.f("r1", "access$getTAG$p(...)");
                return;
            }
        }
        r1 r1Var4 = r1.a;
        wh.p.f("r1", "access$getTAG$p(...)");
    }
}
