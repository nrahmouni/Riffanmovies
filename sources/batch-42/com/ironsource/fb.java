package com.ironsource;

import java.util.Date;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class fb {
    private long a = new Date().getTime();

    public static long a(fb fbVar) {
        if (fbVar == null) {
            return 0L;
        }
        return new Date().getTime() - fbVar.a;
    }
}
