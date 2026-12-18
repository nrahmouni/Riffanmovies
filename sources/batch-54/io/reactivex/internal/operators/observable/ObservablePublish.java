package io.reactivex.internal.operators.observable;

import androidx.lifecycle.e;
import fg.p;
import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import lg.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ObservablePublish<T> extends zg.a<T> {
    public final p<T> a;
    public final AtomicReference<a<T>> b;
    public final p<T> c;

    public static final class a<T> implements r<T>, jg.b {
        public static final InnerDisposable[] e = new InnerDisposable[0];
        public static final InnerDisposable[] f = new InnerDisposable[0];
        public final AtomicReference<a<T>> a;
        public final AtomicReference<jg.b> d = new AtomicReference<>();
        public final AtomicReference<InnerDisposable<T>[]> b = new AtomicReference<>(e);
        public final AtomicBoolean c = new AtomicBoolean();

        public boolean a(InnerDisposable<T> innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = this.b.get();
                if (innerDisposableArr == f) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!e.a(this.b, innerDisposableArr, innerDisposableArr2));
            return true;
        }

        public void b(InnerDisposable<T> innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = this.b.get();
                int length = innerDisposableArr.length;
                if (length == 0) {
                    return;
                }
                int i = -1;
                for (int i2 = 0; i2 < length; i2++) {
                    if (innerDisposableArr[i2].equals(innerDisposable)) {
                        i = i2;
                        break;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    innerDisposableArr2 = e;
                } else {
                    InnerDisposable[] innerDisposableArr3 = new InnerDisposable[length - 1];
                    System.arraycopy(innerDisposableArr, 0, innerDisposableArr3, 0, i);
                    System.arraycopy(innerDisposableArr, i + 1, innerDisposableArr3, i, (length - i) - 1);
                    innerDisposableArr2 = innerDisposableArr3;
                }
            } while (!e.a(this.b, innerDisposableArr, innerDisposableArr2));
        }

        public void dispose() {
            AtomicReference<InnerDisposable<T>[]> atomicReference = this.b;
            InnerDisposable<T>[] innerDisposableArr = f;
            if (atomicReference.getAndSet(innerDisposableArr) != innerDisposableArr) {
                e.a(this.a, this, null);
                DisposableHelper.dispose(this.d);
            }
        }

        public boolean isDisposed() {
            return this.b.get() == f;
        }

        public void onComplete() {
            e.a(this.a, this, null);
            for (InnerDisposable<T> innerDisposable : this.b.getAndSet(f)) {
                innerDisposable.child.onComplete();
            }
        }

        public void onError(Throwable th) {
            e.a(this.a, this, null);
            InnerDisposable<T>[] andSet = this.b.getAndSet(f);
            if (andSet.length == 0) {
                bh.a.s(th);
                return;
            }
            for (InnerDisposable<T> innerDisposable : andSet) {
                innerDisposable.child.onError(th);
            }
        }

        public void onNext(T t) {
            for (InnerDisposable<T> innerDisposable : this.b.get()) {
                innerDisposable.child.onNext(t);
            }
        }

        public void onSubscribe(jg.b bVar) {
            DisposableHelper.setOnce(this.d, bVar);
        }

        public a(AtomicReference<a<T>> atomicReference) {
            this.a = atomicReference;
        }
    }

    public static final class b<T> implements p<T> {
        public final AtomicReference<a<T>> a;

        public void subscribe(r<? super T> rVar) {
            InnerDisposable innerDisposable = new InnerDisposable(rVar);
            rVar.onSubscribe(innerDisposable);
            while (true) {
                a<T> aVar = this.a.get();
                if (aVar == null || aVar.isDisposed()) {
                    a<T> aVar2 = new a<>(this.a);
                    if (e.a(this.a, aVar, aVar2)) {
                        aVar = aVar2;
                    } else {
                        continue;
                    }
                }
                if (aVar.a(innerDisposable)) {
                    innerDisposable.setParent(aVar);
                    return;
                }
            }
        }

        public b(AtomicReference<a<T>> atomicReference) {
            this.a = atomicReference;
        }
    }

    public static final class InnerDisposable<T> extends AtomicReference<Object> implements jg.b {
        private static final long serialVersionUID = -1100270633763673112L;
        public final r<? super T> child;

        public void setParent(a<T> aVar) {
            if (compareAndSet(null, aVar)) {
                return;
            }
            aVar.b(this);
        }

        public InnerDisposable(r<? super T> rVar) {
            this.child = rVar;
        }

        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet != null && andSet != this) {
                ((a) andSet).b(this);
            }
        }

        public boolean isDisposed() {
            if (get() == this) {
                return true;
            }
            return false;
        }
    }

    public static <T> zg.a<T> d(p<T> pVar) {
        AtomicReference atomicReference = new AtomicReference();
        return bh.a.p(new ObservablePublish(new b(atomicReference), pVar, atomicReference));
    }

    public void b(g<? super jg.b> gVar) {
        a<T> aVar;
        while (true) {
            aVar = this.b.get();
            if (aVar != null && !aVar.isDisposed()) {
                break;
            }
            a<T> aVar2 = new a<>(this.b);
            if (e.a(this.b, aVar, aVar2)) {
                aVar = aVar2;
                break;
            }
        }
        boolean z = !aVar.c.get() && aVar.c.compareAndSet(false, true);
        try {
            gVar.accept(aVar);
            if (z) {
                this.a.subscribe(aVar);
            }
        } catch (Throwable th) {
            kg.a.b(th);
            throw ExceptionHelper.d(th);
        }
    }

    public void subscribeActual(r<? super T> rVar) {
        this.c.subscribe(rVar);
    }

    public ObservablePublish(p<T> pVar, p<T> pVar2, AtomicReference<a<T>> atomicReference) {
        this.c = pVar;
        this.a = pVar2;
        this.b = atomicReference;
    }
}
