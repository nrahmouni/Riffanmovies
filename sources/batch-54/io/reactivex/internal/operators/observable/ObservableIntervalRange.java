package io.reactivex.internal.operators.observable;

import fg.k;
import fg.r;
import fg.s;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import jg.b;
import xg.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ObservableIntervalRange extends k<Long> {
    public final s a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public static final class IntervalRangeObserver extends AtomicReference<b> implements b, Runnable {
        private static final long serialVersionUID = 1891866368734007884L;
        public long count;
        public final r<? super Long> downstream;
        public final long end;

        public IntervalRangeObserver(r<? super Long> rVar, long j4, long j5) {
            this.downstream = rVar;
            this.count = j4;
            this.end = j5;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            if (get() == DisposableHelper.DISPOSED) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!isDisposed()) {
                long j4 = this.count;
                this.downstream.onNext(Long.valueOf(j4));
                if (j4 == this.end) {
                    DisposableHelper.dispose(this);
                    this.downstream.onComplete();
                } else {
                    this.count = j4 + 1;
                }
            }
        }

        public void setResource(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    public void subscribeActual(r<? super Long> rVar) {
        IntervalRangeObserver intervalRangeObserver = new IntervalRangeObserver(rVar, this.b, this.c);
        rVar.onSubscribe(intervalRangeObserver);
        s sVar = this.a;
        if (!(sVar instanceof g)) {
            intervalRangeObserver.setResource(sVar.e(intervalRangeObserver, this.d, this.e, this.f));
            return;
        }
        s.c cVarA = sVar.a();
        intervalRangeObserver.setResource(cVarA);
        cVarA.d(intervalRangeObserver, this.d, this.e, this.f);
    }

    public ObservableIntervalRange(long j4, long j5, long j6, long j8, TimeUnit timeUnit, s sVar) {
        this.d = j6;
        this.e = j8;
        this.f = timeUnit;
        this.a = sVar;
        this.b = j4;
        this.c = j5;
    }
}
