package com.inmobi.media;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Da extends Lambda implements vh.l {
    public static final Da a = new Da();

    public Da() {
        super(1);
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
                        x5 x5Var = (x5) obj2;
                        B6 b6 = Ea.a;
                        wh.p.g(x5Var, "incident");
                        if ((x5Var instanceof h3) || (x5Var instanceof zd)) {
                            for (vb vbVar : j5.a()) {
                                B6 b7 = B6.c;
                                String str = "TYPE - " + ((S1) x5Var).a + ", TIMESTAMP - " + ((S1) x5Var).b + ", PAYLOAD - " + x5Var.a();
                                vbVar.getClass();
                                wh.p.g(b7, "logLevel");
                                wh.p.g("LOGGER CRASH", "tag");
                                wh.p.g(str, "message");
                                vbVar.a.a(b7, "LOGGER CRASH", str);
                                if (x5Var instanceof h3) {
                                    vbVar.a.b();
                                }
                            }
                        } else if (Ea.e.getANRConfig().getAppExitReason().getReportToLogs() && (x5Var instanceof b1)) {
                            new E5(Ea.e.getANRConfig().getAppExitReason().getIncompleteLogThresholdTime()).a(((S1) x5Var).a, x5Var.a(), ((b1) x5Var).g, ((S1) x5Var).b);
                        }
                    }
                    break;
            }
        } else {
            B6 b8 = Ea.a;
            for (vb vbVar2 : j5.a()) {
                B6 b9 = B6.c;
                String str2 = "SYSTEM SHUTDOWN RECEIVED - " + i;
                vbVar2.getClass();
                wh.p.g(b9, "logLevel");
                wh.p.g("LOGGER CRASH", "tag");
                wh.p.g(str2, "message");
                vbVar2.a.a(b9, "LOGGER CRASH", str2);
                vbVar2.a.b();
            }
            AtomicBoolean atomicBoolean = Ea.c;
            atomicBoolean.set(false);
            h7 h7VarF = Kb.f();
            Da da = Ea.g;
            h7VarF.a(da);
            Ea.b = null;
            atomicBoolean.set(false);
            Kb.f().a(da);
            Ea.b = null;
        }
        return ih.s.a;
    }
}
