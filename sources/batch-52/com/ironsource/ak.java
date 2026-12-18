package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ak {
    private final String a;
    private final String b;

    public ak(String str, String str2) {
        wh.p.g(str, "advId");
        wh.p.g(str2, "advIdType");
        this.a = str;
        this.b = str2;
    }

    public static /* synthetic */ ak a(ak akVar, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = akVar.a;
        }
        if ((i & 2) != 0) {
            str2 = akVar.b;
        }
        return akVar.a(str, str2);
    }

    public final ak a(String str, String str2) {
        wh.p.g(str, "advId");
        wh.p.g(str2, "advIdType");
        return new ak(str, str2);
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ak)) {
            return false;
        }
        ak akVar = (ak) obj;
        return wh.p.b(this.a, akVar.a) && wh.p.b(this.b, akVar.b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "IronSourceAdvId(advId=" + this.a + ", advIdType=" + this.b + ')';
    }
}
