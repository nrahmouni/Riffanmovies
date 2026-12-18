package ed;

import android.content.Context;
import io.bidmachine.ads.networks.gam_dynamic.InternalAd;
import io.bidmachine.ads.networks.gam_dynamic.InternalLoadListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class w implements Runnable {
    public final /* synthetic */ InternalAd a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ InternalLoadListener c;

    public /* synthetic */ w(InternalAd internalAd, Context context, InternalLoadListener internalLoadListener) {
        this.a = internalAd;
        this.b = context;
        this.c = internalLoadListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InternalAd.b(this.a, this.b, this.c);
    }
}
