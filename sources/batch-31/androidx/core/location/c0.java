package androidx.core.location;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class c0 implements Runnable {
    public final /* synthetic */ LocationManagerCompat.GpsStatusTransport a;
    public final /* synthetic */ Executor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32c;

    public /* synthetic */ c0(LocationManagerCompat.GpsStatusTransport gpsStatusTransport, Executor executor, int i) {
        this.a = gpsStatusTransport;
        this.b = executor;
        this.f32c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.GpsStatusTransport.a(this.a, this.b, this.f32c);
    }
}
