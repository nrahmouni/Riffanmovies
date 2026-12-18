package io.reactivex.internal.operators.observable;

import fg.k;
import fg.r;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ObservableRangeLong extends k<Long> {
    public final long a;
    public final long b;

    public static final class RangeDisposable extends BasicIntQueueDisposable<Long> {
        private static final long serialVersionUID = 396518478098735504L;
        public final r<? super Long> downstream;
        public final long end;
        public boolean fused;
        public long index;

        public void dispose() {
            set(1);
        }

        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.fused = true;
            return 1;
        }

        public void clear() {
            this.index = this.end;
            lazySet(1);
        }

        public boolean isEmpty() {
            return this.index == this.end;
        }

        /* JADX INFO: renamed from: poll, reason: from bridge method before code generation */
        public Long m144poll() throws Exception {
            long j4 = this.index;
            if (j4 != this.end) {
                this.index = 1 + j4;
                return Long.valueOf(j4);
            }
            lazySet(1);
            return null;
        }

        public void run() {
            if (this.fused) {
                return;
            }
            r<? super Long> rVar = this.downstream;
            long j4 = this.end;
            for (long j5 = this.index; j5 != j4 && get() == 0; j5++) {
                rVar.onNext(Long.valueOf(j5));
            }
            if (get() == 0) {
                lazySet(1);
                rVar.onComplete();
            }
        }

        public RangeDisposable(r<? super Long> rVar, long j4, long j5) {
            this.downstream = rVar;
            this.index = j4;
            this.end = j5;
        }

        public boolean isDisposed() {
            if (get() != 0) {
                return true;
            }
            return false;
        }
    }

    public void subscribeActual(r<? super Long> rVar) {
        long j4 = this.a;
        RangeDisposable rangeDisposable = new RangeDisposable(rVar, j4, j4 + this.b);
        rVar.onSubscribe(rangeDisposable);
        rangeDisposable.run();
    }

    public ObservableRangeLong(long j4, long j5) {
        this.a = j4;
        this.b = j5;
    }
}
