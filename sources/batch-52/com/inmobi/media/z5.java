package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class z5 {
    public static e6 a;

    public static final e6 a() {
        e6 e6VarA;
        if (a == null) {
            Context contextD = Kb.d();
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6VarA = d6.a(contextD, "CrashSession-store");
            } else {
                e6VarA = null;
            }
            a = e6VarA;
        }
        return a;
    }

    public static final long a(l3 l3Var) {
        wh.p.g(l3Var, "crashType");
        e6 e6VarA = a();
        if (e6VarA == null) {
            return 0L;
        }
        String str = l3Var.b;
        wh.p.g(str, "key");
        return e6VarA.a.getLong(str, 0L);
    }
}
