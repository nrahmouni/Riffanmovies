package io.reactivex.internal.operators.observable;

import fg.k;
import fg.r;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ObservableRange extends k<Integer> {
    public final int a;
    public final long b;

    public static final class RangeDisposable extends BasicIntQueueDisposable<Integer> {
        private static final long serialVersionUID = 396518478098735504L;
        public final r<? super Integer> downstream;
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
        public Integer m260poll() throws Exception {
            long j2 = this.index;
            if (j2 != this.end) {
                this.index = 1 + j2;
                return Integer.valueOf((int) j2);
            }
            lazySet(1);
            return null;
        }

        public void run() {
            if (this.fused) {
                return;
            }
            r<? super Integer> rVar = this.downstream;
            long j2 = this.end;
            for (long j4 = this.index; j4 != j2 && get() == 0; j4++) {
                rVar.onNext(Integer.valueOf((int) j4));
            }
            if (get() == 0) {
                lazySet(1);
                rVar.onComplete();
            }
        }

        public RangeDisposable(r<? super Integer> rVar, long j2, long j4) {
            this.downstream = rVar;
            this.index = j2;
            this.end = j4;
        }

        public boolean isDisposed() {
            if (get() != 0) {
                return true;
            }
            return false;
        }
    }

    public void subscribeActual(r<? super Integer> rVar) {
        RangeDisposable rangeDisposable = new RangeDisposable(rVar, this.a, this.b);
        rVar.onSubscribe(rangeDisposable);
        rangeDisposable.run();
    }

    public ObservableRange(int i, int i2) {
        this.a = i;
        this.b = ((long) i) + ((long) i2);
    }
}
