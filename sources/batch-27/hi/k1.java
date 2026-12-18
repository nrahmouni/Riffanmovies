package hi;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class k1 extends n1 {
    public static final AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(k1.class, "_invoked");
    private volatile int _invoked;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final vh.l<Throwable, ih.s> f56e;

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        q((Throwable) obj);
        return ih.s.a;
    }

    public void q(Throwable th) {
        if (f.compareAndSet(this, 0, 1)) {
            this.f56e.invoke(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k1(vh.l<? super Throwable, ih.s> lVar) {
        this.f56e = lVar;
    }
}
