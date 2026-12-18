package eh;

import androidx.lifecycle.e;
import fg.r;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: BehaviorSubject.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a<T> extends c<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object[] f99h = new Object[0];
    public static final C0005a[] i = new C0005a[0];
    public static final C0005a[] j = new C0005a[0];
    public final AtomicReference<Object> a;
    public final AtomicReference<C0005a<T>[]> b;
    public final ReadWriteLock c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lock f100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lock f101e;
    public final AtomicReference<Throwable> f;
    public long g;

    /* JADX INFO: renamed from: eh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BehaviorSubject.java */
    public static final class C0005a<T> implements jg.b, yg.a.a<Object> {
        public final r<? super T> a;
        public final a<T> b;
        public boolean c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f102d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public yg.a<Object> f103e;
        public boolean f;
        public volatile boolean g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f104h;

        public void a() {
            if (this.g) {
                return;
            }
            synchronized (this) {
                if (this.g) {
                    return;
                }
                if (this.c) {
                    return;
                }
                a<T> aVar = this.b;
                Lock lock = aVar.f100d;
                lock.lock();
                this.f104h = aVar.g;
                Object obj = aVar.a.get();
                lock.unlock();
                this.f102d = obj != null;
                this.c = true;
                if (obj == null || test(obj)) {
                    return;
                }
                b();
            }
        }

        public void b() {
            yg.a<Object> aVar;
            while (!this.g) {
                synchronized (this) {
                    aVar = this.f103e;
                    if (aVar == null) {
                        this.f102d = false;
                        return;
                    }
                    this.f103e = null;
                }
                aVar.d(this);
            }
        }

        public void c(Object obj, long j) {
            if (this.g) {
                return;
            }
            if (!this.f) {
                synchronized (this) {
                    if (this.g) {
                        return;
                    }
                    if (this.f104h == j) {
                        return;
                    }
                    if (this.f102d) {
                        yg.a<Object> aVar = this.f103e;
                        if (aVar == null) {
                            aVar = new yg.a<>(4);
                            this.f103e = aVar;
                        }
                        aVar.c(obj);
                        return;
                    }
                    this.c = true;
                    this.f = true;
                }
            }
            test(obj);
        }

        @Override // jg.b
        public void dispose() {
            if (this.g) {
                return;
            }
            this.g = true;
            this.b.e(this);
        }

        @Override // jg.b
        public boolean isDisposed() {
            return this.g;
        }

        public boolean test(Object obj) {
            return this.g || NotificationLite.accept(obj, this.a);
        }

        public C0005a(r<? super T> rVar, a<T> aVar) {
            this.a = rVar;
            this.b = aVar;
        }
    }

    public static <T> a<T> d() {
        return new a<>();
    }

    public boolean c(C0005a<T> c0005a) {
        C0005a<T>[] c0005aArr;
        C0005a[] c0005aArr2;
        do {
            c0005aArr = this.b.get();
            if (c0005aArr == j) {
                return false;
            }
            int length = c0005aArr.length;
            c0005aArr2 = new C0005a[length + 1];
            System.arraycopy(c0005aArr, 0, c0005aArr2, 0, length);
            c0005aArr2[length] = c0005a;
        } while (!e.a(this.b, c0005aArr, c0005aArr2));
        return true;
    }

    public void e(C0005a<T> c0005a) {
        C0005a<T>[] c0005aArr;
        C0005a[] c0005aArr2;
        do {
            c0005aArr = this.b.get();
            int length = c0005aArr.length;
            if (length == 0) {
                return;
            }
            int i2 = -1;
            for (int i3 = 0; i3 < length; i3++) {
                if (c0005aArr[i3] == c0005a) {
                    i2 = i3;
                    break;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (length == 1) {
                c0005aArr2 = i;
            } else {
                C0005a[] c0005aArr3 = new C0005a[length - 1];
                System.arraycopy(c0005aArr, 0, c0005aArr3, 0, i2);
                System.arraycopy(c0005aArr, i2 + 1, c0005aArr3, i2, (length - i2) - 1);
                c0005aArr2 = c0005aArr3;
            }
        } while (!e.a(this.b, c0005aArr, c0005aArr2));
    }

    public void f(Object obj) {
        this.f101e.lock();
        this.g++;
        this.a.lazySet(obj);
        this.f101e.unlock();
    }

    public C0005a<T>[] g(Object obj) {
        AtomicReference<C0005a<T>[]> atomicReference = this.b;
        C0005a<T>[] c0005aArr = j;
        C0005a<T>[] andSet = atomicReference.getAndSet(c0005aArr);
        if (andSet != c0005aArr) {
            f(obj);
        }
        return andSet;
    }

    public void onComplete() {
        if (e.a(this.f, null, ExceptionHelper.a)) {
            Object objComplete = NotificationLite.complete();
            for (C0005a<T> c0005a : g(objComplete)) {
                c0005a.c(objComplete, this.g);
            }
        }
    }

    public void onError(Throwable th) {
        ng.a.e(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!e.a(this.f, null, th)) {
            bh.a.s(th);
            return;
        }
        Object objError = NotificationLite.error(th);
        for (C0005a<T> c0005a : g(objError)) {
            c0005a.c(objError, this.g);
        }
    }

    public void onNext(T t) {
        ng.a.e(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f.get() != null) {
            return;
        }
        Object next = NotificationLite.next(t);
        f(next);
        for (C0005a<T> c0005a : this.b.get()) {
            c0005a.c(next, this.g);
        }
    }

    public void onSubscribe(jg.b bVar) {
        if (this.f.get() != null) {
            bVar.dispose();
        }
    }

    @Override // fg.k
    public void subscribeActual(r<? super T> rVar) {
        C0005a<T> c0005a = new C0005a<>(rVar, this);
        rVar.onSubscribe(c0005a);
        if (c(c0005a)) {
            if (c0005a.g) {
                e(c0005a);
                return;
            } else {
                c0005a.a();
                return;
            }
        }
        Throwable th = this.f.get();
        if (th == ExceptionHelper.a) {
            rVar.onComplete();
        } else {
            rVar.onError(th);
        }
    }

    public a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock;
        this.f100d = reentrantReadWriteLock.readLock();
        this.f101e = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference<>(i);
        this.a = new AtomicReference<>();
        this.f = new AtomicReference<>();
    }
}
