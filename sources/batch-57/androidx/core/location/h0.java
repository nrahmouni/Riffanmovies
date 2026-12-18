package androidx.core.location;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class h0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.LocationListenerTransport f60a;
    public final /* synthetic */ String b;

    public /* synthetic */ h0(LocationManagerCompat.LocationListenerTransport locationListenerTransport, String str) {
        this.f60a = locationListenerTransport;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.LocationListenerTransport.e(this.f60a, this.b);
    }
}
