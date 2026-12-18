package io.reactivex.observers;

import ah.a;
import androidx.lifecycle.e;
import fg.b;
import fg.h;
import fg.r;
import fg.u;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import og.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class TestObserver<T> extends a<T, TestObserver<T>> implements r<T>, h<T>, u<T>, b {
    public final r<? super T> i;
    public final AtomicReference<jg.b> j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c<T> f9k;

    public enum EmptyObserver implements r<Object> {
        INSTANCE;

        public void onComplete() {
        }

        public void onError(Throwable th) {
        }

        public void onNext(Object obj) {
        }

        public void onSubscribe(jg.b bVar) {
        }
    }

    public TestObserver() {
        this(EmptyObserver.INSTANCE);
    }

    public TestObserver(r<? super T> rVar) {
        this.j = new AtomicReference<>();
        this.i = rVar;
    }

    public final void dispose() {
        DisposableHelper.dispose(this.j);
    }

    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(this.j.get());
    }

    public void onComplete() {
        if (!((a) this).f) {
            ((a) this).f = true;
            if (this.j.get() == null) {
                ((a) this).c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            ((a) this).e = Thread.currentThread();
            ((a) this).d++;
            this.i.onComplete();
        } finally {
            ((a) this).a.countDown();
        }
    }

    public void onError(Throwable th) {
        if (!((a) this).f) {
            ((a) this).f = true;
            if (this.j.get() == null) {
                ((a) this).c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            ((a) this).e = Thread.currentThread();
            if (th == null) {
                ((a) this).c.add(new NullPointerException("onError received a null Throwable"));
            } else {
                ((a) this).c.add(th);
            }
            this.i.onError(th);
        } finally {
            ((a) this).a.countDown();
        }
    }

    public void onNext(T t) {
        if (!((a) this).f) {
            ((a) this).f = true;
            if (this.j.get() == null) {
                ((a) this).c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        ((a) this).e = Thread.currentThread();
        if (((a) this).h != 2) {
            ((a) this).b.add(t);
            if (t == null) {
                ((a) this).c.add(new NullPointerException("onNext received a null value"));
            }
            this.i.onNext(t);
            return;
        }
        while (true) {
            try {
                Object objPoll = this.f9k.poll();
                if (objPoll == null) {
                    return;
                } else {
                    ((a) this).b.add(objPoll);
                }
            } catch (Throwable th) {
                ((a) this).c.add(th);
                this.f9k.dispose();
                return;
            }
        }
    }

    public void onSubscribe(jg.b bVar) {
        ((a) this).e = Thread.currentThread();
        if (bVar == null) {
            ((a) this).c.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (!e.a(this.j, null, bVar)) {
            bVar.dispose();
            if (this.j.get() != DisposableHelper.DISPOSED) {
                ((a) this).c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + bVar));
                return;
            }
            return;
        }
        int i = ((a) this).g;
        if (i != 0 && (bVar instanceof c)) {
            c<T> cVar = (c) bVar;
            this.f9k = cVar;
            int iRequestFusion = cVar.requestFusion(i);
            ((a) this).h = iRequestFusion;
            if (iRequestFusion == 1) {
                ((a) this).f = true;
                ((a) this).e = Thread.currentThread();
                while (true) {
                    try {
                        Object objPoll = this.f9k.poll();
                        if (objPoll != null) {
                            ((a) this).b.add(objPoll);
                        } else {
                            ((a) this).d++;
                            this.j.lazySet(DisposableHelper.DISPOSED);
                            return;
                        }
                    } catch (Throwable th) {
                        ((a) this).c.add(th);
                        return;
                    }
                }
            }
        }
        this.i.onSubscribe(bVar);
    }

    public void onSuccess(T t) {
        onNext(t);
        onComplete();
    }
}
