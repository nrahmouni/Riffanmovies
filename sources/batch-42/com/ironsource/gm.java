package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gm {
    private final aj a;
    private final String b;
    private final long c;
    private final boolean d;
    private final boolean e;

    public gm(aj ajVar, String str, long j, boolean z, boolean z2) {
        wh.p.g(ajVar, "instanceType");
        wh.p.g(str, "adSourceNameForEvents");
        this.a = ajVar;
        this.b = str;
        this.c = j;
        this.d = z;
        this.e = z2;
    }

    public /* synthetic */ gm(aj ajVar, String str, long j, boolean z, boolean z2, int i, wh.i iVar) {
        this(ajVar, str, j, z, (i & 16) != 0 ? true : z2);
    }

    public static /* synthetic */ gm a(gm gmVar, aj ajVar, String str, long j, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            ajVar = gmVar.a;
        }
        if ((i & 2) != 0) {
            str = gmVar.b;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            j = gmVar.c;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            z = gmVar.d;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = gmVar.e;
        }
        return gmVar.a(ajVar, str2, j2, z3, z2);
    }

    public final aj a() {
        return this.a;
    }

    public final gm a(aj ajVar, String str, long j, boolean z, boolean z2) {
        wh.p.g(ajVar, "instanceType");
        wh.p.g(str, "adSourceNameForEvents");
        return new gm(ajVar, str, j, z, z2);
    }

    public final String b() {
        return this.b;
    }

    public final long c() {
        return this.c;
    }

    public final boolean d() {
        return this.d;
    }

    public final boolean e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gm)) {
            return false;
        }
        gm gmVar = (gm) obj;
        return this.a == gmVar.a && wh.p.b(this.b, gmVar.b) && this.c == gmVar.c && this.d == gmVar.d && this.e == gmVar.e;
    }

    public final String f() {
        return this.b;
    }

    public final aj g() {
        return this.a;
    }

    public final long h() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Long.hashCode(this.c)) * 31;
        boolean z = this.d;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.e;
        return i + (z2 ? 1 : z2);
    }

    public final boolean i() {
        return this.e;
    }

    public final boolean j() {
        return this.d;
    }

    public String toString() {
        return "LoadTaskConfig(instanceType=" + this.a + ", adSourceNameForEvents=" + this.b + ", loadTimeoutInMills=" + this.c + ", isOneFlow=" + this.d + ", isMultipleAdObjects=" + this.e + ')';
    }
}
