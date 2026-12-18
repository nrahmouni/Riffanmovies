package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.subjects.UnicastSubject;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableWindowTimed.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class w1<T> extends ug.a<T, fg.k<T>> {
    public final long b;
    public final long c;
    public final TimeUnit d;
    public final fg.s e;
    public final long f;
    public final int g;
    public final boolean h;

    /* JADX INFO: compiled from: ObservableWindowTimed.java */
    public static final class a<T> extends pg.j<T, Object, fg.k<T>> implements jg.b {
        public final long g;
        public final TimeUnit h;
        public final fg.s i;
        public final int j;
        public final boolean k;
        public final long l;
        public final fg.s.c m;
        public long n;
        public long o;
        public jg.b p;
        public UnicastSubject<T> q;
        public volatile boolean r;
        public final AtomicReference<jg.b> s;

        /* JADX INFO: renamed from: ug.w1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableWindowTimed.java */
        public static final class RunnableC0000a implements Runnable {
            public final long a;
            public final a<?> b;

            @Override // java.lang.Runnable
            public void run() {
                a<?> aVar = this.b;
                if (((pg.j) aVar).d) {
                    aVar.r = true;
                    aVar.o();
                } else {
                    ((pg.j) aVar).c.offer(this);
                }
                if (aVar.g()) {
                    aVar.p();
                }
            }

            public RunnableC0000a(long j, a<?> aVar) {
                this.a = j;
                this.b = aVar;
            }
        }

        public void dispose() {
            ((pg.j) this).d = true;
        }

        public void onComplete() {
            ((pg.j) this).e = true;
            if (g()) {
                p();
            }
            ((pg.j) this).b.onComplete();
            o();
        }

        public a(fg.r<? super fg.k<T>> rVar, long j, TimeUnit timeUnit, fg.s sVar, int i, long j2, boolean z) {
            super(rVar, new MpscLinkedQueue());
            this.s = new AtomicReference<>();
            this.g = j;
            this.h = timeUnit;
            this.i = sVar;
            this.j = i;
            this.l = j2;
            this.k = z;
            if (z) {
                this.m = sVar.a();
            } else {
                this.m = null;
            }
        }

        public boolean isDisposed() {
            return ((pg.j) this).d;
        }

        public void o() {
            DisposableHelper.dispose(this.s);
            fg.s.c cVar = this.m;
            if (cVar != null) {
                cVar.dispose();
            }
        }

        public void onError(Throwable th) {
            ((pg.j) this).f = th;
            ((pg.j) this).e = true;
            if (g()) {
                p();
            }
            ((pg.j) this).b.onError(th);
            o();
        }

        public void onNext(T t) {
            if (this.r) {
                return;
            }
            if (h()) {
                UnicastSubject<T> unicastSubject = this.q;
                unicastSubject.onNext(t);
                long j = this.n + 1;
                if (j >= this.l) {
                    this.o++;
                    this.n = 0L;
                    unicastSubject.onComplete();
                    UnicastSubject<T> unicastSubjectD = UnicastSubject.d(this.j);
                    this.q = unicastSubjectD;
                    ((pg.j) this).b.onNext(unicastSubjectD);
                    if (this.k) {
                        this.s.get().dispose();
                        fg.s.c cVar = this.m;
                        RunnableC0000a runnableC0000a = new RunnableC0000a(this.o, this);
                        long j2 = this.g;
                        DisposableHelper.replace(this.s, cVar.d(runnableC0000a, j2, j2, this.h));
                    }
                } else {
                    this.n = j;
                }
                if (c(-1) == 0) {
                    return;
                }
            } else {
                ((pg.j) this).c.offer(NotificationLite.next(t));
                if (!g()) {
                    return;
                }
            }
            p();
        }

        public void onSubscribe(jg.b bVar) {
            jg.b bVarE;
            if (DisposableHelper.validate(this.p, bVar)) {
                this.p = bVar;
                fg.r rVar = ((pg.j) this).b;
                rVar.onSubscribe(this);
                if (((pg.j) this).d) {
                    return;
                }
                UnicastSubject<T> unicastSubjectD = UnicastSubject.d(this.j);
                this.q = unicastSubjectD;
                rVar.onNext(unicastSubjectD);
                RunnableC0000a runnableC0000a = new RunnableC0000a(this.o, this);
                if (this.k) {
                    fg.s.c cVar = this.m;
                    long j = this.g;
                    bVarE = cVar.d(runnableC0000a, j, j, this.h);
                } else {
                    fg.s sVar = this.i;
                    long j2 = this.g;
                    bVarE = sVar.e(runnableC0000a, j2, j2, this.h);
                }
                DisposableHelper.replace(this.s, bVarE);
            }
        }

        public void p() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) ((pg.j) this).c;
            fg.r rVar = ((pg.j) this).b;
            UnicastSubject<T> unicastSubjectD = this.q;
            int iC = 1;
            while (!this.r) {
                boolean z = ((pg.j) this).e;
                Object objPoll = mpscLinkedQueue.poll();
                boolean z2 = objPoll == null;
                boolean z3 = objPoll instanceof RunnableC0000a;
                if (z && (z2 || z3)) {
                    this.q = null;
                    mpscLinkedQueue.clear();
                    o();
                    Throwable th = ((pg.j) this).f;
                    if (th != null) {
                        unicastSubjectD.onError(th);
                        return;
                    } else {
                        unicastSubjectD.onComplete();
                        return;
                    }
                }
                if (z2) {
                    iC = c(-iC);
                    if (iC == 0) {
                        return;
                    }
                } else if (z3) {
                    RunnableC0000a runnableC0000a = (RunnableC0000a) objPoll;
                    if (this.k || this.o == runnableC0000a.a) {
                        unicastSubjectD.onComplete();
                        this.n = 0L;
                        unicastSubjectD = UnicastSubject.d(this.j);
                        this.q = unicastSubjectD;
                        rVar.onNext(unicastSubjectD);
                    }
                } else {
                    unicastSubjectD.onNext(NotificationLite.getValue(objPoll));
                    long j = this.n + 1;
                    if (j >= this.l) {
                        this.o++;
                        this.n = 0L;
                        unicastSubjectD.onComplete();
                        unicastSubjectD = UnicastSubject.d(this.j);
                        this.q = unicastSubjectD;
                        ((pg.j) this).b.onNext(unicastSubjectD);
                        if (this.k) {
                            jg.b bVar = this.s.get();
                            bVar.dispose();
                            fg.s.c cVar = this.m;
                            RunnableC0000a runnableC0000a2 = new RunnableC0000a(this.o, this);
                            long j2 = this.g;
                            jg.b bVarD = cVar.d(runnableC0000a2, j2, j2, this.h);
                            if (!androidx.lifecycle.e.a(this.s, bVar, bVarD)) {
                                bVarD.dispose();
                            }
                        }
                    } else {
                        this.n = j;
                    }
                }
            }
            this.p.dispose();
            mpscLinkedQueue.clear();
            o();
        }
    }

    /* JADX INFO: compiled from: ObservableWindowTimed.java */
    public static final class b<T> extends pg.j<T, Object, fg.k<T>> implements jg.b, Runnable {
        public static final Object o = new Object();
        public final long g;
        public final TimeUnit h;
        public final fg.s i;
        public final int j;
        public jg.b k;
        public UnicastSubject<T> l;
        public final AtomicReference<jg.b> m;
        public volatile boolean n;

        public void dispose() {
            ((pg.j) this).d = true;
        }

        public void onComplete() {
            ((pg.j) this).e = true;
            if (g()) {
                n();
            }
            m();
            ((pg.j) this).b.onComplete();
        }

        public b(fg.r<? super fg.k<T>> rVar, long j, TimeUnit timeUnit, fg.s sVar, int i) {
            super(rVar, new MpscLinkedQueue());
            this.m = new AtomicReference<>();
            this.g = j;
            this.h = timeUnit;
            this.i = sVar;
            this.j = i;
        }

        public boolean isDisposed() {
            return ((pg.j) this).d;
        }

        public void m() {
            DisposableHelper.dispose(this.m);
        }

        public void n() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) ((pg.j) this).c;
            fg.r rVar = ((pg.j) this).b;
            UnicastSubject<T> unicastSubjectD = this.l;
            int iC = 1;
            while (true) {
                boolean z = this.n;
                boolean z2 = ((pg.j) this).e;
                Object objPoll = mpscLinkedQueue.poll();
                if (z2 && (objPoll == null || objPoll == o)) {
                    break;
                }
                if (objPoll == null) {
                    iC = c(-iC);
                    if (iC == 0) {
                        return;
                    }
                } else if (objPoll == o) {
                    unicastSubjectD.onComplete();
                    if (z) {
                        this.k.dispose();
                    } else {
                        unicastSubjectD = UnicastSubject.d(this.j);
                        this.l = unicastSubjectD;
                        rVar.onNext(unicastSubjectD);
                    }
                } else {
                    unicastSubjectD.onNext(NotificationLite.getValue(objPoll));
                }
            }
            this.l = null;
            mpscLinkedQueue.clear();
            m();
            Throwable th = ((pg.j) this).f;
            if (th != null) {
                unicastSubjectD.onError(th);
            } else {
                unicastSubjectD.onComplete();
            }
        }

        public void onError(Throwable th) {
            ((pg.j) this).f = th;
            ((pg.j) this).e = true;
            if (g()) {
                n();
            }
            m();
            ((pg.j) this).b.onError(th);
        }

        public void onNext(T t) {
            if (this.n) {
                return;
            }
            if (h()) {
                this.l.onNext(t);
                if (c(-1) == 0) {
                    return;
                }
            } else {
                ((pg.j) this).c.offer(NotificationLite.next(t));
                if (!g()) {
                    return;
                }
            }
            n();
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.k, bVar)) {
                this.k = bVar;
                this.l = UnicastSubject.d(this.j);
                fg.r rVar = ((pg.j) this).b;
                rVar.onSubscribe(this);
                rVar.onNext(this.l);
                if (((pg.j) this).d) {
                    return;
                }
                fg.s sVar = this.i;
                long j = this.g;
                DisposableHelper.replace(this.m, sVar.e(this, j, j, this.h));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((pg.j) this).d) {
                this.n = true;
                m();
            }
            ((pg.j) this).c.offer(o);
            if (g()) {
                n();
            }
        }
    }

    /* JADX INFO: compiled from: ObservableWindowTimed.java */
    public static final class c<T> extends pg.j<T, Object, fg.k<T>> implements jg.b, Runnable {
        public final long g;
        public final long h;
        public final TimeUnit i;
        public final fg.s.c j;
        public final int k;
        public final List<UnicastSubject<T>> l;
        public jg.b m;
        public volatile boolean n;

        /* JADX INFO: compiled from: ObservableWindowTimed.java */
        public final class a implements Runnable {
            public final UnicastSubject<T> a;

            public a(UnicastSubject<T> unicastSubject) {
                this.a = unicastSubject;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.m(this.a);
            }
        }

        public void dispose() {
            ((pg.j) this).d = true;
        }

        public void onComplete() {
            ((pg.j) this).e = true;
            if (g()) {
                o();
            }
            ((pg.j) this).b.onComplete();
            n();
        }

        /* JADX INFO: compiled from: ObservableWindowTimed.java */
        public static final class b<T> {
            public final UnicastSubject<T> a;
            public final boolean b;

            public b(UnicastSubject<T> unicastSubject, boolean z) {
                this.a = unicastSubject;
                this.b = z;
            }
        }

        public c(fg.r<? super fg.k<T>> rVar, long j, long j2, TimeUnit timeUnit, fg.s.c cVar, int i) {
            super(rVar, new MpscLinkedQueue());
            this.g = j;
            this.h = j2;
            this.i = timeUnit;
            this.j = cVar;
            this.k = i;
            this.l = new LinkedList();
        }

        public boolean isDisposed() {
            return ((pg.j) this).d;
        }

        public void m(UnicastSubject<T> unicastSubject) {
            ((pg.j) this).c.offer(new b(unicastSubject, false));
            if (g()) {
                o();
            }
        }

        public void n() {
            this.j.dispose();
        }

        public void o() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) ((pg.j) this).c;
            fg.r rVar = ((pg.j) this).b;
            List<UnicastSubject<T>> list = this.l;
            int iC = 1;
            while (!this.n) {
                boolean z = ((pg.j) this).e;
                Object objPoll = mpscLinkedQueue.poll();
                boolean z2 = objPoll == null;
                boolean z3 = objPoll instanceof b;
                if (z && (z2 || z3)) {
                    mpscLinkedQueue.clear();
                    Throwable th = ((pg.j) this).f;
                    if (th != null) {
                        Iterator<UnicastSubject<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                    } else {
                        Iterator<UnicastSubject<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    n();
                    list.clear();
                    return;
                }
                if (z2) {
                    iC = c(-iC);
                    if (iC == 0) {
                        return;
                    }
                } else if (z3) {
                    b bVar = (b) objPoll;
                    if (!bVar.b) {
                        list.remove(bVar.a);
                        bVar.a.onComplete();
                        if (list.isEmpty() && ((pg.j) this).d) {
                            this.n = true;
                        }
                    } else if (!((pg.j) this).d) {
                        UnicastSubject<T> unicastSubjectD = UnicastSubject.d(this.k);
                        list.add(unicastSubjectD);
                        rVar.onNext(unicastSubjectD);
                        this.j.c(new a(unicastSubjectD), this.g, this.i);
                    }
                } else {
                    Iterator<UnicastSubject<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(objPoll);
                    }
                }
            }
            this.m.dispose();
            n();
            mpscLinkedQueue.clear();
            list.clear();
        }

        public void onError(Throwable th) {
            ((pg.j) this).f = th;
            ((pg.j) this).e = true;
            if (g()) {
                o();
            }
            ((pg.j) this).b.onError(th);
            n();
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.m, bVar)) {
                this.m = bVar;
                ((pg.j) this).b.onSubscribe(this);
                if (((pg.j) this).d) {
                    return;
                }
                UnicastSubject<T> unicastSubjectD = UnicastSubject.d(this.k);
                this.l.add(unicastSubjectD);
                ((pg.j) this).b.onNext(unicastSubjectD);
                this.j.c(new a(unicastSubjectD), this.g, this.i);
                fg.s.c cVar = this.j;
                long j = this.h;
                cVar.d(this, j, j, this.i);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = new b(UnicastSubject.d(this.k), true);
            if (!((pg.j) this).d) {
                ((pg.j) this).c.offer(bVar);
            }
            if (g()) {
                o();
            }
        }

        public void onNext(T t) {
            if (h()) {
                Iterator<UnicastSubject<T>> it = this.l.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t);
                }
                if (c(-1) == 0) {
                    return;
                }
            } else {
                ((pg.j) this).c.offer(t);
                if (!g()) {
                    return;
                }
            }
            o();
        }
    }

    public void subscribeActual(fg.r<? super fg.k<T>> rVar) {
        ah.e eVar = new ah.e(rVar);
        long j = this.b;
        long j2 = this.c;
        if (j != j2) {
            ((ug.a) this).a.subscribe(new c(eVar, j, j2, this.d, this.e.a(), this.g));
            return;
        }
        long j3 = this.f;
        if (j3 == Long.MAX_VALUE) {
            ((ug.a) this).a.subscribe(new b(eVar, this.b, this.d, this.e, this.g));
        } else {
            ((ug.a) this).a.subscribe(new a(eVar, j, this.d, this.e, this.g, j3, this.h));
        }
    }

    public w1(fg.p<T> pVar, long j, long j2, TimeUnit timeUnit, fg.s sVar, long j3, int i, boolean z) {
        super(pVar);
        this.b = j;
        this.c = j2;
        this.d = timeUnit;
        this.e = sVar;
        this.f = j3;
        this.g = i;
        this.h = z;
    }
}
