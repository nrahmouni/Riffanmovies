package ad;

import android.content.Context;
import io.bidmachine.ads.networks.gam.InternalGAMAd;
import io.bidmachine.ads.networks.gam.InternalLoadListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InternalGAMAd f13a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ InternalLoadListener c;

    public /* synthetic */ t(InternalGAMAd internalGAMAd, Context context, InternalLoadListener internalLoadListener) {
        this.f13a = internalGAMAd;
        this.b = context;
        this.c = internalLoadListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InternalGAMAd.b(this.f13a, this.b, this.c);
    }
}
