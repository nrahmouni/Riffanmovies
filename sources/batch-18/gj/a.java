package gj;

import gj.c;

/* JADX INFO: compiled from: FinitePool.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a<T extends c<T>> implements b<T> {
    public final d<T> a;
    public final int b;
    public final boolean c;
    public T d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30e;

    @Override // gj.b
    public T acquire() {
        T t = this.d;
        if (t != null) {
            this.d = (T) t.b();
            this.f30e--;
        } else {
            t = (T) this.a.newInstance();
        }
        if (t != null) {
            t.e(null);
            t.f(false);
            this.a.b(t);
        }
        return t;
    }

    public a(d<T> dVar, int i) {
        if (i > 0) {
            this.a = dVar;
            this.b = i;
            this.c = false;
            return;
        }
        throw new IllegalArgumentException("The pool limit must be > 0");
    }

    @Override // gj.b
    public void a(T t) {
        if (!t.g()) {
            if (this.c || this.f30e < this.b) {
                this.f30e++;
                t.e(this.d);
                t.f(true);
                this.d = t;
            }
            this.a.a(t);
            return;
        }
        System.out.print("[FinitePool] Element is already in pool: " + t);
    }
}
