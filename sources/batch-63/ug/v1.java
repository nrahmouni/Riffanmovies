package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.subjects.UnicastSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableWindowBoundarySelector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class v1<T, B, V> extends ug.a<T, fg.k<T>> {
    public final fg.p<B> b;
    public final lg.o<? super B, ? extends fg.p<V>> c;
    public final int d;

    /* JADX INFO: compiled from: ObservableWindowBoundarySelector.java */
    public static final class a<T, V> extends ah.c<V> {
        public final c<T, ?, V> b;
        public final UnicastSubject<T> c;
        public boolean d;

        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.b.m(this);
        }

        public void onError(Throwable th) {
            if (this.d) {
                bh.a.s(th);
            } else {
                this.d = true;
                this.b.p(th);
            }
        }

        public a(c<T, ?, V> cVar, UnicastSubject<T> unicastSubject) {
            this.b = cVar;
            this.c = unicastSubject;
        }

        public void onNext(V v2) {
            dispose();
            onComplete();
        }
    }

    /* JADX INFO: compiled from: ObservableWindowBoundarySelector.java */
    public static final class b<T, B> extends ah.c<B> {
        public final c<T, B, ?> b;

        public void onComplete() {
            this.b.onComplete();
        }

        public void onError(Throwable th) {
            this.b.p(th);
        }

        public void onNext(B b) {
            this.b.q(b);
        }

        public b(c<T, B, ?> cVar) {
            this.b = cVar;
        }
    }

    /* JADX INFO: compiled from: ObservableWindowBoundarySelector.java */
    public static final class c<T, B, V> extends pg.j<T, Object, fg.k<T>> implements jg.b {
        public final fg.p<B> g;
        public final lg.o<? super B, ? extends fg.p<V>> h;
        public final int i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final jg.a f103j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public jg.b f104k;
        public final AtomicReference<jg.b> l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final List<UnicastSubject<T>> f105m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final AtomicLong f106n;

        public void d(fg.r<? super fg.k<T>> rVar, Object obj) {
        }

        public void dispose() {
            ((pg.j) this).d = true;
        }

        public c(fg.r<? super fg.k<T>> rVar, fg.p<B> pVar, lg.o<? super B, ? extends fg.p<V>> oVar, int i) {
            super(rVar, new MpscLinkedQueue());
            this.l = new AtomicReference<>();
            AtomicLong atomicLong = new AtomicLong();
            this.f106n = atomicLong;
            this.g = pVar;
            this.h = oVar;
            this.i = i;
            this.f103j = new jg.a();
            this.f105m = new ArrayList();
            atomicLong.lazySet(1L);
        }

        public boolean isDisposed() {
            return ((pg.j) this).d;
        }

        public void m(a<T, V> aVar) {
            this.f103j.delete(aVar);
            ((pg.j) this).c.offer(new d(aVar.c, null));
            if (g()) {
                o();
            }
        }

        public void n() {
            this.f103j.dispose();
            DisposableHelper.dispose(this.l);
        }

        public void o() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) ((pg.j) this).c;
            fg.r rVar = ((pg.j) this).b;
            List<UnicastSubject<T>> list = this.f105m;
            int iC = 1;
            while (true) {
                boolean z = ((pg.j) this).e;
                Object objPoll = mpscLinkedQueue.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    n();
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
                    list.clear();
                    return;
                }
                if (z2) {
                    iC = c(-iC);
                    if (iC == 0) {
                        return;
                    }
                } else if (objPoll instanceof d) {
                    d dVar = (d) objPoll;
                    UnicastSubject<T> unicastSubject = dVar.a;
                    if (unicastSubject != null) {
                        if (list.remove(unicastSubject)) {
                            dVar.a.onComplete();
                            if (this.f106n.decrementAndGet() == 0) {
                                n();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!((pg.j) this).d) {
                        UnicastSubject<T> unicastSubjectD = UnicastSubject.d(this.i);
                        list.add(unicastSubjectD);
                        rVar.onNext(unicastSubjectD);
                        try {
                            fg.p pVar = (fg.p) ng.a.e(this.h.apply(dVar.b), "The ObservableSource supplied is null");
                            a aVar = new a(this, unicastSubjectD);
                            if (this.f103j.b(aVar)) {
                                this.f106n.getAndIncrement();
                                pVar.subscribe(aVar);
                            }
                        } catch (Throwable th2) {
                            kg.a.b(th2);
                            ((pg.j) this).d = true;
                            rVar.onError(th2);
                        }
                    }
                } else {
                    Iterator<UnicastSubject<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(NotificationLite.getValue(objPoll));
                    }
                }
            }
        }

        public void onComplete() {
            if (((pg.j) this).e) {
                return;
            }
            ((pg.j) this).e = true;
            if (g()) {
                o();
            }
            if (this.f106n.decrementAndGet() == 0) {
                this.f103j.dispose();
            }
            ((pg.j) this).b.onComplete();
        }

        public void onError(Throwable th) {
            if (((pg.j) this).e) {
                bh.a.s(th);
                return;
            }
            ((pg.j) this).f = th;
            ((pg.j) this).e = true;
            if (g()) {
                o();
            }
            if (this.f106n.decrementAndGet() == 0) {
                this.f103j.dispose();
            }
            ((pg.j) this).b.onError(th);
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.f104k, bVar)) {
                this.f104k = bVar;
                ((pg.j) this).b.onSubscribe(this);
                if (((pg.j) this).d) {
                    return;
                }
                b bVar2 = new b(this);
                if (androidx.lifecycle.e.a(this.l, null, bVar2)) {
                    this.f106n.getAndIncrement();
                    this.g.subscribe(bVar2);
                }
            }
        }

        public void p(Throwable th) {
            this.f104k.dispose();
            this.f103j.dispose();
            onError(th);
        }

        public void q(B b) {
            ((pg.j) this).c.offer(new d(null, b));
            if (g()) {
                o();
            }
        }

        public void onNext(T t) {
            if (h()) {
                Iterator<UnicastSubject<T>> it = this.f105m.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t);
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
            o();
        }
    }

    /* JADX INFO: compiled from: ObservableWindowBoundarySelector.java */
    public static final class d<T, B> {
        public final UnicastSubject<T> a;
        public final B b;

        public d(UnicastSubject<T> unicastSubject, B b) {
            this.a = unicastSubject;
            this.b = b;
        }
    }

    public void subscribeActual(fg.r<? super fg.k<T>> rVar) {
        ((ug.a) this).a.subscribe(new c(new ah.e(rVar), this.b, this.c, this.d));
    }

    public v1(fg.p<T> pVar, fg.p<B> pVar2, lg.o<? super B, ? extends fg.p<V>> oVar, int i) {
        super(pVar);
        this.b = pVar2;
        this.c = oVar;
        this.d = i;
    }
}
