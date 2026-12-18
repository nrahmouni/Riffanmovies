package androidx.core.location;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class f0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.LocationListenerTransport f58a;
    public final /* synthetic */ int b;

    public /* synthetic */ f0(LocationManagerCompat.LocationListenerTransport locationListenerTransport, int i) {
        this.f58a = locationListenerTransport;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.LocationListenerTransport.d(this.f58a, this.b);
    }
}
