package jh;

/* JADX INFO: compiled from: IndexedValue.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class d0<T> {
    public final int a;
    public final T b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.a == d0Var.a && wh.p.b(this.b, d0Var.b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        T t = this.b;
        return iHashCode + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        return "IndexedValue(index=" + this.a + ", value=" + this.b + ')';
    }

    public final int a() {
        return this.a;
    }

    public final T b() {
        return this.b;
    }

    public d0(int i, T t) {
        this.a = i;
        this.b = t;
    }
}
