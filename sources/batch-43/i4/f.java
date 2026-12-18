package i4;

/* JADX INFO: compiled from: CompositeSequenceableLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class f implements j0 {
    public final j0[] a;

    public boolean continueLoading(long j) {
        boolean zContinueLoading;
        boolean z = false;
        do {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                break;
            }
            zContinueLoading = false;
            for (j0 j0Var : this.a) {
                long nextLoadPositionUs2 = j0Var.getNextLoadPositionUs();
                boolean z2 = nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= j;
                if (nextLoadPositionUs2 == nextLoadPositionUs || z2) {
                    zContinueLoading |= j0Var.continueLoading(j);
                }
            }
            z |= zContinueLoading;
        } while (zContinueLoading);
        return z;
    }

    public final long getBufferedPositionUs() {
        long jMin = Long.MAX_VALUE;
        for (j0 j0Var : this.a) {
            long bufferedPositionUs = j0Var.getBufferedPositionUs();
            if (bufferedPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, bufferedPositionUs);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    public final long getNextLoadPositionUs() {
        long jMin = Long.MAX_VALUE;
        for (j0 j0Var : this.a) {
            long nextLoadPositionUs = j0Var.getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, nextLoadPositionUs);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    public boolean isLoading() {
        for (j0 j0Var : this.a) {
            if (j0Var.isLoading()) {
                return true;
            }
        }
        return false;
    }

    public final void reevaluateBuffer(long j) {
        for (j0 j0Var : this.a) {
            j0Var.reevaluateBuffer(j);
        }
    }

    public f(j0[] j0VarArr) {
        this.a = j0VarArr;
    }
}
