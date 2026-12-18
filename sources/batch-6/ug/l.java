package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.queue.MpscLinkedQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableBufferTimed.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l<T, U extends Collection<? super T>> extends ug.a<T, U> {
    public final long b;
    public final long c;
    public final TimeUnit d;
    public final fg.s e;
    public final Callable<U> f;
    public final int g;
    public final boolean h;

    /* JADX INFO: compiled from: ObservableBufferTimed.java */
    public static final class a<T, U extends Collection<? super T>> extends pg.j<T, U, U> implements Runnable, jg.b {
        public final Callable<U> g;
        public final long h;
        public final TimeUnit i;
        public final int j;
        public final boolean k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final fg.s.c f11l;
        public U m;
        public jg.b n;
        public jg.b o;
        public long p;
        public long q;

        public void onError(Throwable th2) {
            synchronized (this) {
                this.m = null;
            }
            ((pg.j) this).b.onError(th2);
            this.f11l.dispose();
        }

        public void onNext(T t) {
            synchronized (this) {
                U u = this.m;
                if (u == null) {
                    return;
                }
                u.add(t);
                if (u.size() < this.j) {
                    return;
                }
                this.m = null;
                this.p++;
                if (this.k) {
                    this.n.dispose();
                }
                l(u, false, this);
                try {
                    U u3 = (U) ng.a.e(this.g.call(), "The buffer supplied is null");
                    synchronized (this) {
                        this.m = u3;
                        this.q++;
                    }
                    if (this.k) {
                        fg.s.c cVar = this.f11l;
                        long j = this.h;
                        this.n = cVar.d(this, j, j, this.i);
                    }
                } catch (Throwable th2) {
                    kg.a.b(th2);
                    ((pg.j) this).b.onError(th2);
                    dispose();
                }
            }
        }

        public a(fg.r<? super U> rVar, Callable<U> callable, long j, TimeUnit timeUnit, int i, boolean z, fg.s.c cVar) {
            super(rVar, new MpscLinkedQueue());
            this.g = callable;
            this.h = j;
            this.i = timeUnit;
            this.j = i;
            this.k = z;
            this.f11l = cVar;
        }

        public void dispose() {
            if (((pg.j) this).d) {
                return;
            }
            ((pg.j) this).d = true;
            this.o.dispose();
            this.f11l.dispose();
            synchronized (this) {
                this.m = null;
            }
        }

        public boolean isDisposed() {
            return ((pg.j) this).d;
        }

        public void onComplete() {
            U u;
            this.f11l.dispose();
            synchronized (this) {
                u = this.m;
                this.m = null;
            }
            ((pg.j) this).c.offer(u);
            ((pg.j) this).e = true;
            if (g()) {
                yg.k.c(((pg.j) this).c, ((pg.j) this).b, false, this, this);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.o, bVar)) {
                this.o = bVar;
                try {
                    this.m = (U) ng.a.e(this.g.call(), "The buffer supplied is null");
                    ((pg.j) this).b.onSubscribe(this);
                    fg.s.c cVar = this.f11l;
                    long j = this.h;
                    this.n = cVar.d(this, j, j, this.i);
                } catch (Throwable th2) {
                    kg.a.b(th2);
                    bVar.dispose();
                    EmptyDisposable.error(th2, ((pg.j) this).b);
                    this.f11l.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U u = (U) ng.a.e(this.g.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    U u3 = this.m;
                    if (u3 != null && this.p == this.q) {
                        this.m = u;
                        l(u3, false, this);
                    }
                }
            } catch (Throwable th2) {
                kg.a.b(th2);
                dispose();
                ((pg.j) this).b.onError(th2);
            }
        }

        /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
        public void d(fg.r<? super U> rVar, U u) {
            rVar.onNext(u);
        }
    }

    /* JADX INFO: compiled from: ObservableBufferTimed.java */
    public static final class b<T, U extends Collection<? super T>> extends pg.j<T, U, U> implements Runnable, jg.b {
        public final Callable<U> g;
        public final long h;
        public final TimeUnit i;
        public final fg.s j;
        public jg.b k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public U f12l;
        public final AtomicReference<jg.b> m;

        public void onComplete() {
            U u;
            synchronized (this) {
                u = this.f12l;
                this.f12l = null;
            }
            if (u != null) {
                ((pg.j) this).c.offer(u);
                ((pg.j) this).e = true;
                if (g()) {
                    yg.k.c(((pg.j) this).c, ((pg.j) this).b, false, null, this);
                }
            }
            DisposableHelper.dispose(this.m);
        }

        public void onError(Throwable th2) {
            synchronized (this) {
                this.f12l = null;
            }
            ((pg.j) this).b.onError(th2);
            DisposableHelper.dispose(this.m);
        }

        public void onNext(T t) {
            synchronized (this) {
                U u = this.f12l;
                if (u == null) {
                    return;
                }
                u.add(t);
            }
        }

        public b(fg.r<? super U> rVar, Callable<U> callable, long j, TimeUnit timeUnit, fg.s sVar) {
            super(rVar, new MpscLinkedQueue());
            this.m = new AtomicReference<>();
            this.g = callable;
            this.h = j;
            this.i = timeUnit;
            this.j = sVar;
        }

        public void dispose() {
            DisposableHelper.dispose(this.m);
            this.k.dispose();
        }

        public boolean isDisposed() {
            return this.m.get() == DisposableHelper.DISPOSED;
        }

        /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
        public void d(fg.r<? super U> rVar, U u) {
            ((pg.j) this).b.onNext(u);
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.k, bVar)) {
                this.k = bVar;
                try {
                    this.f12l = (U) ng.a.e(this.g.call(), "The buffer supplied is null");
                    ((pg.j) this).b.onSubscribe(this);
                    if (((pg.j) this).d) {
                        return;
                    }
                    fg.s sVar = this.j;
                    long j = this.h;
                    jg.b bVarE = sVar.e(this, j, j, this.i);
                    if (androidx.lifecycle.e.a(this.m, null, bVarE)) {
                        return;
                    }
                    bVarE.dispose();
                } catch (Throwable th2) {
                    kg.a.b(th2);
                    dispose();
                    EmptyDisposable.error(th2, ((pg.j) this).b);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            U u;
            try {
                U u3 = (U) ng.a.e(this.g.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    u = this.f12l;
                    if (u != null) {
                        this.f12l = u3;
                    }
                }
                if (u == null) {
                    DisposableHelper.dispose(this.m);
                } else {
                    i(u, false, this);
                }
            } catch (Throwable th2) {
                kg.a.b(th2);
                ((pg.j) this).b.onError(th2);
                dispose();
            }
        }
    }

    /* JADX INFO: compiled from: ObservableBufferTimed.java */
    public static final class c<T, U extends Collection<? super T>> extends pg.j<T, U, U> implements Runnable, jg.b {
        public final Callable<U> g;
        public final long h;
        public final long i;
        public final TimeUnit j;
        public final fg.s.c k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final List<U> f13l;
        public jg.b m;

        /* JADX INFO: compiled from: ObservableBufferTimed.java */
        public final class a implements Runnable {
            public final U a;

            public a(U u) {
                this.a = u;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.this) {
                    c.this.f13l.remove(this.a);
                }
                c cVar = c.this;
                cVar.l(this.a, false, cVar.k);
            }
        }

        /* JADX INFO: compiled from: ObservableBufferTimed.java */
        public final class b implements Runnable {
            public final U a;

            public b(U u) {
                this.a = u;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.this) {
                    c.this.f13l.remove(this.a);
                }
                c cVar = c.this;
                cVar.l(this.a, false, cVar.k);
            }
        }

        public void onComplete() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.f13l);
                this.f13l.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((pg.j) this).c.offer((Collection) it.next());
            }
            ((pg.j) this).e = true;
            if (g()) {
                yg.k.c(((pg.j) this).c, ((pg.j) this).b, false, this.k, this);
            }
        }

        public void onError(Throwable th2) {
            ((pg.j) this).e = true;
            p();
            ((pg.j) this).b.onError(th2);
            this.k.dispose();
        }

        public void onNext(T t) {
            synchronized (this) {
                Iterator<U> it = this.f13l.iterator();
                while (it.hasNext()) {
                    it.next().add(t);
                }
            }
        }

        public void p() {
            synchronized (this) {
                this.f13l.clear();
            }
        }

        public c(fg.r<? super U> rVar, Callable<U> callable, long j, long j2, TimeUnit timeUnit, fg.s.c cVar) {
            super(rVar, new MpscLinkedQueue());
            this.g = callable;
            this.h = j;
            this.i = j2;
            this.j = timeUnit;
            this.k = cVar;
            this.f13l = new LinkedList();
        }

        public void dispose() {
            if (((pg.j) this).d) {
                return;
            }
            ((pg.j) this).d = true;
            p();
            this.m.dispose();
            this.k.dispose();
        }

        public boolean isDisposed() {
            return ((pg.j) this).d;
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.m, bVar)) {
                this.m = bVar;
                try {
                    Collection collection = (Collection) ng.a.e(this.g.call(), "The buffer supplied is null");
                    this.f13l.add((U) collection);
                    ((pg.j) this).b.onSubscribe(this);
                    fg.s.c cVar = this.k;
                    long j = this.i;
                    cVar.d(this, j, j, this.j);
                    this.k.c(new b(collection), this.h, this.j);
                } catch (Throwable th2) {
                    kg.a.b(th2);
                    bVar.dispose();
                    EmptyDisposable.error(th2, ((pg.j) this).b);
                    this.k.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((pg.j) this).d) {
                return;
            }
            try {
                Collection collection = (Collection) ng.a.e(this.g.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    if (((pg.j) this).d) {
                        return;
                    }
                    this.f13l.add((U) collection);
                    this.k.c(new a(collection), this.h, this.j);
                }
            } catch (Throwable th2) {
                kg.a.b(th2);
                ((pg.j) this).b.onError(th2);
                dispose();
            }
        }

        /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
        public void d(fg.r<? super U> rVar, U u) {
            rVar.onNext(u);
        }
    }

    public void subscribeActual(fg.r<? super U> rVar) {
        if (this.b == this.c && this.g == Integer.MAX_VALUE) {
            ((ug.a) this).a.subscribe(new b(new ah.e(rVar), this.f, this.b, this.d, this.e));
            return;
        }
        fg.s.c cVarA = this.e.a();
        if (this.b == this.c) {
            ((ug.a) this).a.subscribe(new a(new ah.e(rVar), this.f, this.b, this.d, this.g, this.h, cVarA));
        } else {
            ((ug.a) this).a.subscribe(new c(new ah.e(rVar), this.f, this.b, this.c, this.d, cVarA));
        }
    }

    public l(fg.p<T> pVar, long j, long j2, TimeUnit timeUnit, fg.s sVar, Callable<U> callable, int i, boolean z) {
        super(pVar);
        this.b = j;
        this.c = j2;
        this.d = timeUnit;
        this.e = sVar;
        this.f = callable;
        this.g = i;
        this.h = z;
    }
}
