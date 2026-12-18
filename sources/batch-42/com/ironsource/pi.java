package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class pi {
    private final String a;
    private final String b;
    private u0 c;
    private boolean d;
    private String e;
    private String f;

    public pi(String str, String str2) {
        wh.p.g(str, "appKey");
        wh.p.g(str2, "userId");
        this.a = str;
        this.b = str2;
    }

    public static /* synthetic */ pi a(pi piVar, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = piVar.a;
        }
        if ((i & 2) != 0) {
            str2 = piVar.b;
        }
        return piVar.a(str, str2);
    }

    public final pi a(String str, String str2) {
        wh.p.g(str, "appKey");
        wh.p.g(str2, "userId");
        return new pi(str, str2);
    }

    public final <T> T a(pm<pi, T> pmVar) {
        wh.p.g(pmVar, "mapper");
        return pmVar.a(this);
    }

    public final String a() {
        return this.a;
    }

    public final void a(u0 u0Var) {
        this.c = u0Var;
    }

    public final void a(String str) {
        this.f = str;
    }

    public final void a(boolean z) {
        this.d = z;
    }

    public final String b() {
        return this.b;
    }

    public final void b(String str) {
        this.e = str;
    }

    public final boolean c() {
        return this.d;
    }

    public final String d() {
        return this.a;
    }

    public final u0 e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pi)) {
            return false;
        }
        pi piVar = (pi) obj;
        return wh.p.b(this.a, piVar.a) && wh.p.b(this.b, piVar.b);
    }

    public final String f() {
        return this.f;
    }

    public final String g() {
        return this.e;
    }

    public final String h() {
        return this.b;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "InitConfig(appKey=" + this.a + ", userId=" + this.b + ')';
    }
}
