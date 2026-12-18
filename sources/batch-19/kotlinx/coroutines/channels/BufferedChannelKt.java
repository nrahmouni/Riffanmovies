package kotlinx.coroutines.channels;

import di.g;
import hi.n;
import ih.s;
import ji.f;
import mi.d0;
import mi.e0;
import vh.l;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class BufferedChannelKt {
    public static final f<Object> a = new f<>(-1L, null, null, 0);
    public static final int b = e0.g("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);
    public static final int c = e0.g("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);
    public static final d0 d = new d0("BUFFERED");
    public static final d0 e = new d0("SHOULD_BUFFER");
    public static final d0 f = new d0("S_RESUMING_BY_RCV");
    public static final d0 g = new d0("RESUMING_BY_EB");
    public static final d0 h = new d0("POISONED");
    public static final d0 i = new d0("DONE_RCV");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d0 f33j = new d0("INTERRUPTED_SEND");
    public static final d0 k = new d0("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d0 f34l = new d0("CHANNEL_CLOSED");
    public static final d0 m = new d0("SUSPEND");
    public static final d0 n = new d0("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d0 f35o = new d0("FAILED");
    public static final d0 p = new d0("NO_RECEIVE_RESULT");
    public static final d0 q = new d0("CLOSE_HANDLER_CLOSED");
    public static final d0 r = new d0("CLOSE_HANDLER_INVOKED");
    public static final d0 s = new d0("NO_CLOSE_CAUSE");

    public static final long A(int i2) {
        if (i2 == 0) {
            return 0L;
        }
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        return Long.MAX_VALUE;
    }

    public static final <T> boolean B(n<? super T> nVar, T t, l<? super Throwable, s> lVar) {
        Object objR = nVar.r(t, null, lVar);
        if (objR == null) {
            return false;
        }
        nVar.B(objR);
        return true;
    }

    public static final long v(long j2, boolean z) {
        return (z ? 4611686018427387904L : 0L) + j2;
    }

    public static final long w(long j2, int i2) {
        return (((long) i2) << 60) + j2;
    }

    public static /* synthetic */ boolean C(n nVar, Object obj, l lVar, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            lVar = null;
        }
        return B(nVar, obj, lVar);
    }

    public static final <E> f<E> x(long j2, f<E> fVar) {
        return new f<>(j2, fVar, fVar.u(), 0);
    }

    public static final <E> g<f<E>> y() {
        return BufferedChannelKt$createSegmentFunction$1.INSTANCE;
    }

    public static final d0 z() {
        return f34l;
    }
}
