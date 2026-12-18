package io.reactivex.internal.operators.observable;

import fg.p;
import fg.r;
import fg.s;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import jg.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ObservableTakeLastTimed<T> extends ug.a<T, T> {
    public final long b;
    public final long c;
    public final TimeUnit d;
    public final s e;
    public final int f;
    public final boolean g;

    public static final class TakeLastTimedObserver<T> extends AtomicBoolean implements r<T>, b {
        private static final long serialVersionUID = -5677354903406201275L;
        public volatile boolean cancelled;
        public final long count;
        public final boolean delayError;
        public final r<? super T> downstream;
        public Throwable error;
        public final wg.a<Object> queue;
        public final s scheduler;
        public final long time;
        public final TimeUnit unit;
        public b upstream;

        public void drain() {
            Throwable th;
            if (compareAndSet(false, true)) {
                r<? super T> rVar = this.downstream;
                wg.a<Object> aVar = this.queue;
                boolean z = this.delayError;
                while (!this.cancelled) {
                    if (!z && (th = this.error) != null) {
                        aVar.clear();
                        rVar.onError(th);
                        return;
                    }
                    Object objPoll = aVar.poll();
                    if (objPoll == null) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            rVar.onError(th2);
                            return;
                        } else {
                            rVar.onComplete();
                            return;
                        }
                    }
                    Object objPoll2 = aVar.poll();
                    if (((Long) objPoll).longValue() >= this.scheduler.b(this.unit) - this.time) {
                        rVar.onNext(objPoll2);
                    }
                }
                aVar.clear();
            }
        }

        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.dispose();
            if (compareAndSet(false, true)) {
                this.queue.clear();
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onError(Throwable th) {
            this.error = th;
            drain();
        }

        public void onNext(T t) {
            wg.a<Object> aVar = this.queue;
            long jB = this.scheduler.b(this.unit);
            long j4 = this.time;
            long j5 = this.count;
            boolean z = j5 == Long.MAX_VALUE;
            aVar.l(Long.valueOf(jB), t);
            while (!aVar.isEmpty()) {
                if (((Long) aVar.m()).longValue() > jB - j4 && (z || (aVar.o() >> 1) <= j5)) {
                    return;
                }
                aVar.poll();
                aVar.poll();
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public TakeLastTimedObserver(r<? super T> rVar, long j4, long j5, TimeUnit timeUnit, s sVar, int i, boolean z) {
            this.downstream = rVar;
            this.count = j4;
            this.time = j5;
            this.unit = timeUnit;
            this.scheduler = sVar;
            this.queue = new wg.a<>(i);
            this.delayError = z;
        }

        public void onComplete() {
            drain();
        }
    }

    public void subscribeActual(r<? super T> rVar) {
        ((ug.a) this).a.subscribe(new TakeLastTimedObserver(rVar, this.b, this.c, this.d, this.e, this.f, this.g));
    }

    public ObservableTakeLastTimed(p<T> pVar, long j4, long j5, TimeUnit timeUnit, s sVar, int i, boolean z) {
        super(pVar);
        this.b = j4;
        this.c = j5;
        this.d = timeUnit;
        this.e = sVar;
        this.f = i;
        this.g = z;
    }
}
