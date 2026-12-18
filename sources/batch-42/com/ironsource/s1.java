package com.ironsource;

import com.unity3d.mediation.LevelPlay;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class s1 implements j8 {
    private final zl a;
    private final Map<LevelPlay.AdFormat, s> b;

    public s1(zl zlVar, Map<LevelPlay.AdFormat, s> map) {
        wh.p.g(zlVar, "tools");
        wh.p.g(map, "adFormatsConfigurations");
        this.a = zlVar;
        this.b = map;
    }

    private final void a(jf.a aVar, String str, s.d dVar) {
        g8 g8VarB = dVar.b();
        if (g8VarB != null) {
            m8 m8Var = m8.ShowCount;
            a(aVar.a(str, m8Var, new d8(g8VarB.a(), g8VarB.b(), g8VarB.c())), str, m8Var);
        }
    }

    private final void a(Object obj, String str, m8 m8Var) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            this.a.a(str, new h8().a(m8Var), th.getMessage());
        }
    }

    private final void b(jf.a aVar, String str, s.d dVar) {
        gp gpVarE = dVar.e();
        if (gpVarE != null) {
            m8 m8Var = m8.Pacing;
            a(aVar.a(str, m8Var, new d8(gpVarE.a(), gpVarE.b(), gpVarE.c())), str, m8Var);
        }
    }

    @Override // com.ironsource.j8
    public void a(jf.a aVar) {
        wh.p.g(aVar, "cappingService");
        Iterator<Map.Entry<LevelPlay.AdFormat, s>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : it.next().getValue().a().entrySet()) {
                String str = (String) entry.getKey();
                s.d dVar = (s.d) entry.getValue();
                a(aVar, str, dVar);
                b(aVar, str, dVar);
            }
        }
    }
}
