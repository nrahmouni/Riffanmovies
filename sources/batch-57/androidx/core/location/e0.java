package androidx.core.location;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class e0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.LocationListenerTransport f57a;
    public final /* synthetic */ String b;

    public /* synthetic */ e0(LocationManagerCompat.LocationListenerTransport locationListenerTransport, String str) {
        this.f57a = locationListenerTransport;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.LocationListenerTransport.a(this.f57a, this.b);
    }
}
