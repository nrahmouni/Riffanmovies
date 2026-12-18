package com.ironsource;

import com.unity3d.mediation.LevelPlay;
import java.util.Map;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class rp {
    private final zl a;
    private final Map<LevelPlay.AdFormat, s> b;

    public rp(zl zlVar, Map<LevelPlay.AdFormat, s> map) {
        wh.p.g(zlVar, "tools");
        wh.p.g(map, "adFormatsConfigurations");
        this.a = zlVar;
        this.b = map;
    }

    private final void a(dg.a aVar, String str, LevelPlay.AdFormat adFormat, s.d dVar) {
        g8 g8VarB = dVar.b();
        if (g8VarB != null) {
            m8 m8Var = m8.ShowCount;
            a(aVar.a(str, adFormat, m8Var, new d8(g8VarB.a(), g8VarB.b(), g8VarB.c())), str, adFormat, m8Var);
        }
    }

    private final void a(Object obj, String str, LevelPlay.AdFormat adFormat, m8 m8Var) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            this.a.a(str, adFormat, new h8().a(m8Var), th.getMessage());
        }
    }

    private final void b(dg.a aVar, String str, LevelPlay.AdFormat adFormat, s.d dVar) {
        m8 m8Var = m8.Delivery;
        na naVarC = dVar.c();
        a(aVar.a(str, adFormat, m8Var, new d8(naVarC != null ? Boolean.valueOf(naVarC.a()) : null, null, null, 6, null)), str, adFormat, m8Var);
    }

    private final void c(dg.a aVar, String str, LevelPlay.AdFormat adFormat, s.d dVar) {
        gp gpVarE = dVar.e();
        if (gpVarE != null) {
            m8 m8Var = m8.Pacing;
            a(aVar.a(str, adFormat, m8Var, new d8(gpVarE.a(), gpVarE.b(), l8.Second)), str, adFormat, m8Var);
        }
    }

    public final void a(dg.a aVar) {
        wh.p.g(aVar, "cappingService");
        for (Map.Entry<LevelPlay.AdFormat, s> entry : this.b.entrySet()) {
            LevelPlay.AdFormat key = entry.getKey();
            for (Map.Entry entry2 : entry.getValue().c().entrySet()) {
                String str = (String) entry2.getKey();
                s.d dVar = (s.d) entry2.getValue();
                b(aVar, str, key, dVar);
                a(aVar, str, key, dVar);
                c(aVar, str, key, dVar);
            }
        }
    }
}
