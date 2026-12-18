package com.pgl.ssdk;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class o<A, B> {
    private final A a;
    private final B b;

    public static <A, B> o<A, B> a(A a, B b) {
        return new o<>(a, b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        A a = this.a;
        if (a == null) {
            if (oVar.a != null) {
                return false;
            }
        } else if (!a.equals(oVar.a)) {
            return false;
        }
        B b = this.b;
        if (b == null) {
            if (oVar.b != null) {
                return false;
            }
        } else if (!b.equals(oVar.b)) {
            return false;
        }
        return true;
    }

    public A a() {
        return this.a;
    }

    public B b() {
        return this.b;
    }

    public int hashCode() {
        A a = this.a;
        int iHashCode = ((a == null ? 0 : a.hashCode()) + 31) * 31;
        B b = this.b;
        return iHashCode + (b != null ? b.hashCode() : 0);
    }

    public o(A a, B b) {
        this.a = a;
        this.b = b;
    }
}
