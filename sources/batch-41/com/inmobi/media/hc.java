package com.inmobi.media;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hc extends Lambda implements vh.l {
    public static final hc a = new hc();

    public hc() {
        super(1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class c5g5rj.w888ba$agw53h
    	at c5g5rj.w888ba.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:17)
    	at usa6cy.vk34n7.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
    	at rk6g8a.aq9rv5.ur5k65(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
    	at hxx7mf.aq9rv5.apply(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:32)
     */
    public final Object invoke(Object obj) {
        b2 b2Var = (b2) obj;
        wh.p.g(b2Var, "it");
        int i = b2Var.a;
        if (i != 1 && i != 2) {
            switch (i) {
                case 150:
                    qc qcVar = ic.i;
                    if (qcVar != null) {
                        Map map = b2Var.c;
                        Object obj2 = map != null ? map.get("data") : null;
                        h3 h3Var = obj2 instanceof h3 ? (h3) obj2 : null;
                        qcVar.a("CrashEventOccurred", h3Var);
                        if (h3Var != null && wh.p.b(new JSONObject(h3Var.a()).optString("name", ""), "OutOfMemoryError")) {
                            StackTraceElement[] stackTraceElementArr = h3Var.g;
                            if (stackTraceElementArr == null) {
                                wh.p.y("stackTrace");
                                stackTraceElementArr = null;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            E3 e3 = E3.a;
                            linkedHashMap.put("manufacturer", e3.l());
                            linkedHashMap.put("modelName", e3.n());
                            linkedHashMap.put("osVersion", e3.s());
                            B3 b3A = e3.a();
                            linkedHashMap.put("maxHeapSize", Long.valueOf(b3A.a));
                            linkedHashMap.put("freeHeapSize", Long.valueOf(b3A.b));
                            linkedHashMap.put("currentHeapSize", Long.valueOf(b3A.c));
                            linkedHashMap.put("activeThreads", Integer.valueOf(Thread.activeCount()));
                            Set<Thread> setKeySet = Thread.getAllStackTraces().keySet();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj3 : setKeySet) {
                                String name = ((Thread) obj3).getName();
                                wh.p.f(name, "getName(...)");
                                if (fi.b0.U(name, "TIM-", false, 2, null)) {
                                    arrayList.add(obj3);
                                }
                            }
                            linkedHashMap.put("inmobiThreadCount", Integer.valueOf(arrayList.size()));
                            linkedHashMap.put("isSdkInvolved", Boolean.valueOf(Xc.b(stackTraceElementArr)));
                            ic.b("OutOfMemoryEvent", linkedHashMap, mc.SDK);
                        }
                    }
                    break;
                case 151:
                    qc qcVar2 = ic.i;
                    if (qcVar2 != null) {
                        Map map2 = b2Var.c;
                        Object obj4 = map2 != null ? map2.get("data") : null;
                        zd zdVar = obj4 instanceof zd ? (zd) obj4 : null;
                        if (zdVar != null && Xc.a(zdVar) && !E3.a.z()) {
                            qcVar2.a("MainThreadBlockedEvent", zdVar);
                        }
                    }
                    break;
                case 152:
                    qc qcVar3 = ic.i;
                    if (qcVar3 != null) {
                        Map map3 = b2Var.c;
                        Object obj5 = map3 != null ? map3.get("data") : null;
                        qcVar3.a(obj5 instanceof b1 ? (b1) obj5 : null);
                    }
                    break;
                default:
                    ic icVar = ic.a;
                    break;
            }
        } else {
            ic.d.set(false);
            g4 g4Var = ic.f;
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
            ic.f = null;
            ic.i = null;
            Kb.f().a(ic.h);
        }
        return ih.s.a;
    }
}
