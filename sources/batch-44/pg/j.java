package pg;

import fg.r;

/* JADX INFO: compiled from: QueueDrainObserver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class j<T, U, V> extends l implements r<T>, yg.h<U, V> {
    public final r<? super V> b;
    public final og.g<U> c;
    public volatile boolean d;
    public volatile boolean e;
    public Throwable f;

    public void d(r<? super V> rVar, U u) {
    }

    public final Throwable a() {
        return this.f;
    }

    public final int c(int i) {
        return this.a.addAndGet(i);
    }

    public final boolean e() {
        return this.e;
    }

    public final boolean f() {
        return this.d;
    }

    public final boolean g() {
        return this.a.getAndIncrement() == 0;
    }

    public final boolean h() {
        return this.a.get() == 0 && this.a.compareAndSet(0, 1);
    }

    public final void i(U u, boolean z, jg.b bVar) {
        r<? super V> rVar = this.b;
        og.g<U> gVar = this.c;
        if (this.a.get() == 0 && this.a.compareAndSet(0, 1)) {
            d(rVar, u);
            if (c(-1) == 0) {
                return;
            }
        } else {
            gVar.offer(u);
            if (!g()) {
                return;
            }
        }
        yg.k.c(gVar, rVar, z, bVar, this);
    }

    public final void l(U u, boolean z, jg.b bVar) {
        r<? super V> rVar = this.b;
        og.g<U> gVar = this.c;
        if (this.a.get() != 0 || !this.a.compareAndSet(0, 1)) {
            gVar.offer(u);
            if (!g()) {
                return;
            }
        } else if (gVar.isEmpty()) {
            d(rVar, u);
            if (c(-1) == 0) {
                return;
            }
        } else {
            gVar.offer(u);
        }
        yg.k.c(gVar, rVar, z, bVar, this);
    }

    public j(r<? super V> rVar, og.g<U> gVar) {
        this.b = rVar;
        this.c = gVar;
    }
}
