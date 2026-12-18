package com.ironsource;

import java.util.Map;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class mq {
    private final zl a;
    private final Map<String, s.d> b;
    private final Map<String, s.d> c;

    public mq(zl zlVar, Map<String, s.d> map, Map<String, s.d> map2) {
        wh.p.g(zlVar, "tools");
        this.a = zlVar;
        this.b = map;
        this.c = map2;
    }

    private final Object a(String str, Integer num) {
        Object objA;
        if (str == null || num == null) {
            Result.a aVar = Result.Companion;
            objA = kotlin.c.a(new Exception("name - " + str + " or amount - " + num + " is not provided or invalid"));
        } else {
            Result.a aVar2 = Result.Companion;
            objA = ih.s.a;
        }
        return Result.constructor-impl(objA);
    }

    private final void a(ig.a aVar, String str, String str2, Integer num) {
        Object objA = a(str2, num);
        if (Result.isSuccess-impl(objA)) {
            wh.p.d(str2);
            wh.p.d(num);
            aVar.b(str, str2, num.intValue());
        }
        Throwable th = Result.exceptionOrNull-impl(objA);
        if (th != null) {
            this.a.b(str, 3004, th.getMessage());
        }
    }

    private final void b(ig.a aVar, String str, String str2, Integer num) {
        Object objA = a(str2, num);
        if (Result.isSuccess-impl(objA)) {
            wh.p.d(str2);
            wh.p.d(num);
            aVar.a(str, str2, num.intValue());
        }
        Throwable th = Result.exceptionOrNull-impl(objA);
        if (th != null) {
            this.a.b(str, 3004, th.getMessage());
        }
    }

    public final void a(ig.a aVar) {
        wh.p.g(aVar, "rewardService");
        Map<String, s.d> map = this.c;
        if (map != null && (r0 = map.entrySet().iterator()) != null) {
            for (Map.Entry<String, s.d> entry : map.entrySet()) {
                String key = entry.getKey();
                kq kqVarF = entry.getValue().f();
                if (kqVarF != null) {
                    b(aVar, key, kqVarF.b(), kqVarF.a());
                }
            }
        }
        Map<String, s.d> map2 = this.b;
        if (map2 == null || (r0 = map2.entrySet().iterator()) == null) {
            return;
        }
        for (Map.Entry<String, s.d> entry2 : map2.entrySet()) {
            String key2 = entry2.getKey();
            kq kqVarA = entry2.getValue().a();
            if (kqVarA != null) {
                a(aVar, key2, kqVarA.b(), kqVarA.a());
            }
        }
    }
}
