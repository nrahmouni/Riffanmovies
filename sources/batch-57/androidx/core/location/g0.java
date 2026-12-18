package androidx.core.location;

import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class g0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.LocationListenerTransport f59a;
    public final /* synthetic */ List b;

    public /* synthetic */ g0(LocationManagerCompat.LocationListenerTransport locationListenerTransport, List list) {
        this.f59a = locationListenerTransport;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.LocationListenerTransport.c(this.f59a, this.b);
    }
}
