package androidx.core.location;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.CancellableLocationListener f23a;

    public /* synthetic */ y(LocationManagerCompat.CancellableLocationListener cancellableLocationListener) {
        this.f23a = cancellableLocationListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.CancellableLocationListener.b(this.f23a);
    }
}
