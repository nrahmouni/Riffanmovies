package androidx.core.location;

import android.location.GnssStatus;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class l0 implements Runnable {
    public final /* synthetic */ LocationManagerCompat.PreRGnssStatusTransport a;
    public final /* synthetic */ Executor b;
    public final /* synthetic */ GnssStatus c;

    public /* synthetic */ l0(LocationManagerCompat.PreRGnssStatusTransport preRGnssStatusTransport, Executor executor, GnssStatus gnssStatus) {
        this.a = preRGnssStatusTransport;
        this.b = executor;
        this.c = gnssStatus;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocationManagerCompat.PreRGnssStatusTransport.b(this.a, this.b, this.c);
    }
}
