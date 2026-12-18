package io.reactivex.internal.operators.observable;

import fg.k;
import fg.p;
import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.subjects.UnicastSubject;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import jg.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ObservableWindow<T> extends ug.a<T, k<T>> {
    public final long b;
    public final long c;
    public final int d;

    public static final class WindowExactObserver<T> extends AtomicInteger implements r<T>, b, Runnable {
        private static final long serialVersionUID = -7481782523886138128L;
        public volatile boolean cancelled;
        public final int capacityHint;
        public final long count;
        public final r<? super k<T>> downstream;
        public long size;
        public b upstream;
        public UnicastSubject<T> window;

        public void dispose() {
            this.cancelled = true;
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onComplete() {
            UnicastSubject<T> unicastSubject = this.window;
            if (unicastSubject != null) {
                this.window = null;
                unicastSubject.onComplete();
            }
            this.downstream.onComplete();
        }

        public void onError(Throwable th) {
            UnicastSubject<T> unicastSubject = this.window;
            if (unicastSubject != null) {
                this.window = null;
                unicastSubject.onError(th);
            }
            this.downstream.onError(th);
        }

        public void onNext(T t) {
            UnicastSubject<T> unicastSubjectE = this.window;
            if (unicastSubjectE == null && !this.cancelled) {
                unicastSubjectE = UnicastSubject.e(this.capacityHint, this);
                this.window = unicastSubjectE;
                this.downstream.onNext(unicastSubjectE);
            }
            if (unicastSubjectE != null) {
                unicastSubjectE.onNext(t);
                long j2 = this.size + 1;
                this.size = j2;
                if (j2 >= this.count) {
                    this.size = 0L;
                    this.window = null;
                    unicastSubjectE.onComplete();
                    if (this.cancelled) {
                        this.upstream.dispose();
                    }
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.cancelled) {
                this.upstream.dispose();
            }
        }

        public WindowExactObserver(r<? super k<T>> rVar, long j2, int i) {
            this.downstream = rVar;
            this.count = j2;
            this.capacityHint = i;
        }
    }

    public static final class WindowSkipObserver<T> extends AtomicBoolean implements r<T>, b, Runnable {
        private static final long serialVersionUID = 3366976432059579510L;
        public volatile boolean cancelled;
        public final int capacityHint;
        public final long count;
        public final r<? super k<T>> downstream;
        public long firstEmission;
        public long index;
        public final long skip;
        public b upstream;
        public final AtomicInteger wip = new AtomicInteger();
        public final ArrayDeque<UnicastSubject<T>> windows = new ArrayDeque<>();

        public void dispose() {
            this.cancelled = true;
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onComplete() {
            ArrayDeque<UnicastSubject<T>> arrayDeque = this.windows;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onComplete();
            }
            this.downstream.onComplete();
        }

        public void onError(Throwable th) {
            ArrayDeque<UnicastSubject<T>> arrayDeque = this.windows;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onError(th);
            }
            this.downstream.onError(th);
        }

        public void onNext(T t) {
            ArrayDeque<UnicastSubject<T>> arrayDeque = this.windows;
            long j2 = this.index;
            long j4 = this.skip;
            if (j2 % j4 == 0 && !this.cancelled) {
                this.wip.getAndIncrement();
                UnicastSubject<T> unicastSubjectE = UnicastSubject.e(this.capacityHint, this);
                arrayDeque.offer(unicastSubjectE);
                this.downstream.onNext(unicastSubjectE);
            }
            long j5 = this.firstEmission + 1;
            Iterator<UnicastSubject<T>> it = arrayDeque.iterator();
            while (it.hasNext()) {
                it.next().onNext(t);
            }
            if (j5 >= this.count) {
                arrayDeque.poll().onComplete();
                if (arrayDeque.isEmpty() && this.cancelled) {
                    this.upstream.dispose();
                    return;
                }
                this.firstEmission = j5 - j4;
            } else {
                this.firstEmission = j5;
            }
            this.index = j2 + 1;
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.wip.decrementAndGet() == 0 && this.cancelled) {
                this.upstream.dispose();
            }
        }

        public WindowSkipObserver(r<? super k<T>> rVar, long j2, long j4, int i) {
            this.downstream = rVar;
            this.count = j2;
            this.skip = j4;
            this.capacityHint = i;
        }
    }

    public void subscribeActual(r<? super k<T>> rVar) {
        if (this.b == this.c) {
            ((ug.a) this).a.subscribe(new WindowExactObserver(rVar, this.b, this.d));
        } else {
            ((ug.a) this).a.subscribe(new WindowSkipObserver(rVar, this.b, this.c, this.d));
        }
    }

    public ObservableWindow(p<T> pVar, long j2, long j4, int i) {
        super(pVar);
        this.b = j2;
        this.c = j4;
        this.d = i;
    }
}
