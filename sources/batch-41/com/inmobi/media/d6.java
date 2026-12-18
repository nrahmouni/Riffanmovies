package com.inmobi.media;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class d6 {
    public static e6 a(Context context, String str) {
        wh.p.g(context, "context");
        wh.p.g(str, "fileKey");
        wh.p.g(str, "fileKey");
        String str2 = "com.im.keyValueStore." + str;
        e6 e6Var = (e6) e6.b.get(str2);
        if (e6Var != null) {
            return e6Var;
        }
        e6 e6Var2 = new e6(context, str2);
        e6 e6Var3 = (e6) e6.b.putIfAbsent(str2, e6Var2);
        return e6Var3 != null ? e6Var3 : e6Var2;
    }
}
