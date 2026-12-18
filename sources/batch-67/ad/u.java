package ad;

import io.bidmachine.ads.networks.gam.InternalGAMAd;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InternalGAMAd f14a;

    public /* synthetic */ u(InternalGAMAd internalGAMAd) {
        this.f14a = internalGAMAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InternalGAMAd.c(this.f14a);
    }
}
