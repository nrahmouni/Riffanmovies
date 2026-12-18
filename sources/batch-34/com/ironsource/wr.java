package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class wr {
    private final String a;
    private final String b;
    private final List<IronSource.AD_UNIT> c;

    public wr(String str, String str2, List<IronSource.AD_UNIT> list) {
        wh.p.g(str, "appKey");
        wh.p.g(list, "legacyAdFormats");
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public /* synthetic */ wr(String str, String str2, List list, int i, wh.i iVar) {
        this(str, (i & 2) != 0 ? null : str2, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ wr a(wr wrVar, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wrVar.a;
        }
        if ((i & 2) != 0) {
            str2 = wrVar.b;
        }
        if ((i & 4) != 0) {
            list = wrVar.c;
        }
        return wrVar.a(str, str2, list);
    }

    public final wr a(String str, String str2, List<IronSource.AD_UNIT> list) {
        wh.p.g(str, "appKey");
        wh.p.g(list, "legacyAdFormats");
        return new wr(str, str2, list);
    }

    public final String a() {
        return this.a;
    }

    public final void a(List<? extends IronSource.AD_UNIT> list) {
        wh.p.g(list, yr.e);
        this.c.clear();
        this.c.addAll(list);
    }

    public final String b() {
        return this.b;
    }

    public final List<IronSource.AD_UNIT> c() {
        return this.c;
    }

    public final String d() {
        return this.a;
    }

    public final List<IronSource.AD_UNIT> e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wr)) {
            return false;
        }
        wr wrVar = (wr) obj;
        return wh.p.b(this.a, wrVar.a) && wh.p.b(this.b, wrVar.b) && wh.p.b(this.c, wrVar.c);
    }

    public final String f() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "SdkInitRequest(appKey=" + this.a + ", userId=" + this.b + ", legacyAdFormats=" + this.c + ')';
    }
}
