package io.reactivex.internal.operators.observable;

import fg.p;
import fg.r;
import fg.s;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import jg.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ObservableSkipLastTimed<T> extends ug.a<T, T> {
    public final long b;
    public final TimeUnit c;
    public final s d;
    public final int e;
    public final boolean f;

    public static final class SkipLastTimedObserver<T> extends AtomicInteger implements r<T>, b {
        private static final long serialVersionUID = -5677354903406201275L;
        public volatile boolean cancelled;
        public final boolean delayError;
        public volatile boolean done;
        public final r<? super T> downstream;
        public Throwable error;
        public final wg.a<Object> queue;
        public final s scheduler;
        public final long time;
        public final TimeUnit unit;
        public b upstream;

        public void onComplete() {
            this.done = true;
            drain();
        }

        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            r<? super T> rVar = this.downstream;
            wg.a<Object> aVar = this.queue;
            boolean z = this.delayError;
            TimeUnit timeUnit = this.unit;
            s sVar = this.scheduler;
            long j4 = this.time;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                boolean z2 = this.done;
                Long l2 = (Long) aVar.m();
                boolean z3 = l2 == null;
                long jB = sVar.b(timeUnit);
                if (!z3 && l2.longValue() > jB - j4) {
                    z3 = true;
                }
                if (z2) {
                    if (!z) {
                        Throwable th = this.error;
                        if (th != null) {
                            this.queue.clear();
                            rVar.onError(th);
                            return;
                        } else if (z3) {
                            rVar.onComplete();
                            return;
                        }
                    } else if (z3) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            rVar.onError(th2);
                            return;
                        } else {
                            rVar.onComplete();
                            return;
                        }
                    }
                }
                if (z3) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    aVar.poll();
                    rVar.onNext(aVar.poll());
                }
            }
            this.queue.clear();
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        public void onNext(T t) {
            this.queue.l(Long.valueOf(this.scheduler.b(this.unit)), t);
            drain();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public SkipLastTimedObserver(r<? super T> rVar, long j4, TimeUnit timeUnit, s sVar, int i, boolean z) {
            this.downstream = rVar;
            this.time = j4;
            this.unit = timeUnit;
            this.scheduler = sVar;
            this.queue = new wg.a<>(i);
            this.delayError = z;
        }
    }

    public void subscribeActual(r<? super T> rVar) {
        ((ug.a) this).a.subscribe(new SkipLastTimedObserver(rVar, this.b, this.c, this.d, this.e, this.f));
    }

    public ObservableSkipLastTimed(p<T> pVar, long j4, TimeUnit timeUnit, s sVar, int i, boolean z) {
        super(pVar);
        this.b = j4;
        this.c = timeUnit;
        this.d = sVar;
        this.e = i;
        this.f = z;
    }
}
