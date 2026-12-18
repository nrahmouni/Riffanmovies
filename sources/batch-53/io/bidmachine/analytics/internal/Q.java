package io.bidmachine.analytics.internal;

import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class Q {
    public static final a g = new a(null);
    private final String a;
    private final String b;
    private final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, Object> f160e;
    private final q0 f;

    public Q(String str, String str2, String str3, long j, Map<String, ? extends Object> map, q0 q0Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.f159d = j;
        this.f160e = map;
        this.f = q0Var;
    }

    public final Q a(String str, String str2, String str3, long j, Map<String, ? extends Object> map, q0 q0Var) {
        return new Q(str, str2, str3, j, map, q0Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q = (Q) obj;
        return wh.p.b(this.a, q.a) && wh.p.b(this.b, q.b) && wh.p.b(this.c, q.c) && this.f159d == q.f159d && wh.p.b(this.f160e, q.f160e) && wh.p.b(this.f, q.f);
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public /* synthetic */ Q(String str, String str2, String str3, long j, Map map, q0 q0Var, int i, wh.i iVar) {
        this((i & 1) != 0 ? UUID.randomUUID().toString() : str, str2, str3, (i & 8) != 0 ? System.currentTimeMillis() : j, (i & 16) != 0 ? kotlin.collections.a.h() : map, (i & 32) != 0 ? null : q0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Q a(Q q, String str, String str2, String str3, long j, Map map, q0 q0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = q.a;
        }
        if ((i & 2) != 0) {
            str2 = q.b;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = q.c;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            j = q.f159d;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            map = q.f160e;
        }
        Map map2 = map;
        if ((i & 32) != 0) {
            q0Var = q.f;
        }
        return q.a(str, str4, str5, j2, map2, q0Var);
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

    public final String e() {
        return this.c;
    }

    public final long f() {
        return this.f159d;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Long.hashCode(this.f159d)) * 31) + this.f160e.hashCode()) * 31;
        q0 q0Var = this.f;
        return iHashCode + (q0Var == null ? 0 : q0Var.hashCode());
    }

    public String toString() {
        return "MonitorRecord(id=" + this.a + ", name=" + this.b + ", sessionId=" + this.c + ", timestamp=" + this.f159d + ", data=" + this.f160e + ", error=" + this.f + ')';
    }

    public final Map<String, Object> a() {
        return this.f160e;
    }
}
