package com.fyber.inneractive.sdk.mraid;

import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.web.I;
import java.util.Map;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.mraid.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class AbstractC0008f {
    public String a;
    public final Map b;
    public final I c;
    public final g0 d;

    public abstract void a();

    public abstract boolean b();

    public final int a(String str) {
        String str2 = (String) this.b.get(str);
        if (str2 == null) {
            return -1;
        }
        try {
            return Integer.parseInt(str2, 10);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public AbstractC0008f(Map map, I i, g0 g0Var) {
        this.b = map;
        this.d = g0Var;
        this.c = i;
    }
}
