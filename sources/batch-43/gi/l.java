package gi;

import wh.p;

/* JADX INFO: compiled from: measureTime.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class l<T> {
    public final T a;
    public final long b;

    public l(T t, long j) {
        this.a = t;
        this.b = j;
    }

    public /* synthetic */ l(Object obj, long j, wh.i iVar) {
        this(obj, j);
    }

    public final T a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return p.b(this.a, lVar.a) && b.k(this.b, lVar.b);
    }

    public int hashCode() {
        T t = this.a;
        return ((t == null ? 0 : t.hashCode()) * 31) + b.y(this.b);
    }

    public String toString() {
        return "TimedValue(value=" + this.a + ", duration=" + ((Object) b.I(this.b)) + ')';
    }

    public final T c() {
        return this.a;
    }
}
