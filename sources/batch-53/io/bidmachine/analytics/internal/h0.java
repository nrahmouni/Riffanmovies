package io.bidmachine.analytics.internal;

import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class h0 {
    private final String a;
    private final String b;
    private final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f167e;
    private final q0 f;
    private final boolean g;

    public static final class a {
        private final String a;
        private final String b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return wh.p.b(this.a, aVar.a) && wh.p.b(this.b, aVar.b);
        }

        public final String a() {
            return this.b;
        }

        public final String b() {
            return this.a;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            return "Rule(tag=" + this.a + ", path=" + this.b + ')';
        }

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    public h0(String str, String str2, long j, String str3, a aVar, q0 q0Var, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.f166d = str3;
        this.f167e = aVar;
        this.f = q0Var;
        this.g = z;
    }

    public final h0 a(String str, String str2, long j, String str3, a aVar, q0 q0Var, boolean z) {
        return new h0(str, str2, j, str3, aVar, q0Var, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return wh.p.b(this.a, h0Var.a) && wh.p.b(this.b, h0Var.b) && this.c == h0Var.c && wh.p.b(this.f166d, h0Var.f166d) && wh.p.b(this.f167e, h0Var.f167e) && wh.p.b(this.f, h0Var.f) && this.g == h0Var.g;
    }

    public /* synthetic */ h0(String str, String str2, long j, String str3, a aVar, q0 q0Var, boolean z, int i, wh.i iVar) {
        this((i & 1) != 0 ? UUID.randomUUID().toString() : str, str2, (i & 4) != 0 ? System.currentTimeMillis() : j, str3, aVar, (i & 32) != 0 ? null : q0Var, (i & 64) != 0 ? true : z);
    }

    public final q0 b() {
        return this.f;
    }

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.b;
    }

    public final a e() {
        return this.f167e;
    }

    public final long f() {
        return this.c;
    }

    public final boolean g() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    public int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Long.hashCode(this.c)) * 31) + this.f166d.hashCode()) * 31) + this.f167e.hashCode()) * 31;
        q0 q0Var = this.f;
        int iHashCode2 = (iHashCode + (q0Var == null ? 0 : q0Var.hashCode())) * 31;
        boolean z = this.g;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode2 + r1;
    }

    public String toString() {
        return "ReaderRecord(id=" + this.a + ", name=" + this.b + ", timestamp=" + this.c + ", dataHash=" + this.f166d + ", rule=" + this.f167e + ", error=" + this.f + ", isDirty=" + this.g + ')';
    }

    public final String a() {
        return this.f166d;
    }
}
