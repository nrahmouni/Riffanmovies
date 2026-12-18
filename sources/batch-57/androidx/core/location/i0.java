package androidx.core.location;

import android.location.Location;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class i0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.LocationListenerTransport f61a;
    public final /* synthetic */ Location b;

    public /* synthetic */ i0(LocationManagerCompat.LocationListenerTransport locationListenerTransport, Location location) {
        this.f61a = locationListenerTransport;
        this.b = location;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.LocationListenerTransport.f(this.f61a, this.b);
    }
}
