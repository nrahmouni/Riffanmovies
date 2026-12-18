package com.ironsource;

import com.inmobi.commons.core.configs.RootConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class xo {
    private final String a;
    private final String b;

    public xo(String str, String str2) {
        wh.p.g(str, a9.h.H);
        this.a = str;
        this.b = str2;
    }

    public /* synthetic */ xo(String str, String str2, int i, wh.i iVar) {
        this(str, (i & 2) != 0 ? RootConfig.DEFAULT_URL : str2);
    }

    public static /* synthetic */ xo a(xo xoVar, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xoVar.a;
        }
        if ((i & 2) != 0) {
            str2 = xoVar.b;
        }
        return xoVar.a(str, str2);
    }

    public final xo a(String str, String str2) {
        wh.p.g(str, a9.h.H);
        return new xo(str, str2);
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xo)) {
            return false;
        }
        xo xoVar = (xo) obj;
        return wh.p.b(this.a, xoVar.a) && wh.p.b(this.b, xoVar.b);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "OpenUrl(url=" + this.a + ", packageName=" + this.b + ')';
    }
}
