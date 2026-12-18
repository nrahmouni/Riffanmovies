package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c8 {
    private String a;
    private String b;
    private String c;

    public c8(String str, String str2, String str3) {
        wh.p.g(str, "cachedAppKey");
        wh.p.g(str2, "cachedUserId");
        wh.p.g(str3, "cachedSettings");
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static /* synthetic */ c8 a(c8 c8Var, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c8Var.a;
        }
        if ((i & 2) != 0) {
            str2 = c8Var.b;
        }
        if ((i & 4) != 0) {
            str3 = c8Var.c;
        }
        return c8Var.a(str, str2, str3);
    }

    public final c8 a(String str, String str2, String str3) {
        wh.p.g(str, "cachedAppKey");
        wh.p.g(str2, "cachedUserId");
        wh.p.g(str3, "cachedSettings");
        return new c8(str, str2, str3);
    }

    public final String a() {
        return this.a;
    }

    public final void a(String str) {
        wh.p.g(str, "<set-?>");
        this.a = str;
    }

    public final String b() {
        return this.b;
    }

    public final void b(String str) {
        wh.p.g(str, "<set-?>");
        this.c = str;
    }

    public final String c() {
        return this.c;
    }

    public final void c(String str) {
        wh.p.g(str, "<set-?>");
        this.b = str;
    }

    public final String d() {
        return this.a;
    }

    public final String e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c8)) {
            return false;
        }
        c8 c8Var = (c8) obj;
        return wh.p.b(this.a, c8Var.a) && wh.p.b(this.b, c8Var.b) && wh.p.b(this.c, c8Var.c);
    }

    public final String f() {
        return this.b;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "CachedResponse(cachedAppKey=" + this.a + ", cachedUserId=" + this.b + ", cachedSettings=" + this.c + ')';
    }
}
