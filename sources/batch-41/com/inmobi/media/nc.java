package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class nc {
    public static final e6 a;
    public static int b;
    public static Integer c;

    public static int a() {
        if (b == -1) {
            e6 e6Var = a;
            int i = 0;
            if (e6Var != null) {
                wh.p.g("count", "key");
                i = e6Var.a.getInt("count", 0);
            }
            b = i;
        }
        return b;
    }

    static {
        e6 e6VarA;
        Context contextD = Kb.d();
        if (contextD != null) {
            ConcurrentHashMap concurrentHashMap = e6.b;
            e6VarA = d6.a(contextD, "imtelemetrydboverflow");
        } else {
            e6VarA = null;
        }
        a = e6VarA;
        b = -1;
    }
}
