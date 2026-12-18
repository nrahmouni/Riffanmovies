package pg;

import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: BasicFuseableObserver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class a<T, R> implements r<T>, og.c<R> {
    public final r<? super R> a;
    public jg.b b;
    public og.c<T> c;
    public boolean d;
    public int e;

    public void a() {
    }

    public boolean b() {
        return true;
    }

    public void clear() {
        this.c.clear();
    }

    public final int d(int i) {
        og.c<T> cVar = this.c;
        if (cVar == null || (i & 4) != 0) {
            return 0;
        }
        int iRequestFusion = cVar.requestFusion(i);
        if (iRequestFusion != 0) {
            this.e = iRequestFusion;
        }
        return iRequestFusion;
    }

    public void dispose() {
        this.b.dispose();
    }

    public boolean isDisposed() {
        return this.b.isDisposed();
    }

    public boolean isEmpty() {
        return this.c.isEmpty();
    }

    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onComplete();
    }

    public void onError(Throwable th) {
        if (this.d) {
            bh.a.s(th);
        } else {
            this.d = true;
            this.a.onError(th);
        }
    }

    public final void onSubscribe(jg.b bVar) {
        if (DisposableHelper.validate(this.b, bVar)) {
            this.b = bVar;
            if (bVar instanceof og.c) {
                this.c = (og.c) bVar;
            }
            if (b()) {
                this.a.onSubscribe(this);
                a();
            }
        }
    }

    public a(r<? super R> rVar) {
        this.a = rVar;
    }

    public final void c(Throwable th) {
        kg.a.b(th);
        this.b.dispose();
        onError(th);
    }
}
