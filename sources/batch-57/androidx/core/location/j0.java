package androidx.core.location;

import android.os.Bundle;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class j0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.LocationListenerTransport f62a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Bundle d;

    public /* synthetic */ j0(LocationManagerCompat.LocationListenerTransport locationListenerTransport, String str, int i, Bundle bundle) {
        this.f62a = locationListenerTransport;
        this.b = str;
        this.c = i;
        this.d = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.LocationListenerTransport.b(this.f62a, this.b, this.c, this.d);
    }
}
