package hi;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: NonCancellable.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z1 extends kotlin.coroutines.a implements m1 {
    public static final z1 a = new z1();

    public void a(CancellationException cancellationException) {
    }

    public m1 getParent() {
        return null;
    }

    public boolean isActive() {
        return true;
    }

    public boolean isCancelled() {
        return false;
    }

    public boolean start() {
        return false;
    }

    public String toString() {
        return "NonCancellable";
    }

    public z1() {
        super(m1.X7);
    }

    public CancellationException D() {
        throw new IllegalStateException("This job is always active");
    }

    public t c(v vVar) {
        return a2.a;
    }

    public w0 f(boolean z, boolean z2, vh.l<? super Throwable, ih.s> lVar) {
        return a2.a;
    }

    public w0 s(vh.l<? super Throwable, ih.s> lVar) {
        return a2.a;
    }

    public Object u(mh.c<? super ih.s> cVar) {
        throw new UnsupportedOperationException("This job is always active");
    }
}
