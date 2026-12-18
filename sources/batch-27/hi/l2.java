package hi;

import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: Timeout.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class l2<U, T extends U> extends mi.z<T> implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f58e;

    @Override // java.lang.Runnable
    public void run() {
        T(TimeoutKt.a(this.f58e, o0.c(getContext()), this));
    }

    public String x0() {
        return super.x0() + "(timeMillis=" + this.f58e + ')';
    }

    public l2(long j, mh.c<? super U> cVar) {
        super(cVar.getContext(), cVar);
        this.f58e = j;
    }
}
