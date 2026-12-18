package androidx.core.location;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class k0 implements Runnable {
    public final /* synthetic */ LocationManagerCompat.PreRGnssStatusTransport a;
    public final /* synthetic */ Executor b;

    public /* synthetic */ k0(LocationManagerCompat.PreRGnssStatusTransport preRGnssStatusTransport, Executor executor) {
        this.a = preRGnssStatusTransport;
        this.b = executor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.PreRGnssStatusTransport.d(this.a, this.b);
    }
}
