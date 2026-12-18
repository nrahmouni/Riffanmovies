package com.inmobi.media;

import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f6 extends Lambda implements vh.l {
    public final /* synthetic */ g6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(g6 g6Var) {
        super(1);
        this.a = g6Var;
    }

    public final Object invoke(Object obj) {
        b2 b2Var = (b2) obj;
        wh.p.g(b2Var, "it");
        int i = b2Var.a;
        if (i != 1 && i != 2) {
            switch (i) {
                case 150:
                case 151:
                case 152:
                    Map map = b2Var.c;
                    if (map != null && map.containsKey("data")) {
                        Object obj2 = b2Var.c.get("data");
                        wh.p.e(obj2, "null cannot be cast to non-null type com.inmobi.commons.core.incident.IncidentEvent");
                        this.a.b((x5) obj2);
                    }
                    break;
            }
        } else {
            g6 g6Var = this.a;
            g4 g4Var = g6Var.b;
            if (g4Var != null) {
                ScheduledExecutorService scheduledExecutorService = g4Var.h;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                }
                g4Var.h = null;
                g4Var.e.set(false);
                g4Var.f.set(true);
                g4Var.g.clear();
                g4Var.i = null;
            }
            g6Var.b = null;
            Kb.f().a(g6Var.d);
        }
        return ih.s.a;
    }
}
