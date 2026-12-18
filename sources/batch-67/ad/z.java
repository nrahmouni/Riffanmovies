package ad;

import android.app.Activity;
import io.bidmachine.ads.networks.gam.InternalGAMFullscreenAd;
import io.bidmachine.ads.networks.gam.InternalGAMFullscreenAdPresentListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InternalGAMFullscreenAd f17a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ InternalGAMFullscreenAdPresentListener c;

    public /* synthetic */ z(InternalGAMFullscreenAd internalGAMFullscreenAd, Activity activity, InternalGAMFullscreenAdPresentListener internalGAMFullscreenAdPresentListener) {
        this.f17a = internalGAMFullscreenAd;
        this.b = activity;
        this.c = internalGAMFullscreenAdPresentListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InternalGAMFullscreenAd.h(this.f17a, this.b, this.c);
    }
}
