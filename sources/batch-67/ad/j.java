package ad;

import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam.GAMLoader;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GAMLoader.b f6a;
    public final /* synthetic */ GAMLoader.c b;
    public final /* synthetic */ AdsFormat c;

    public /* synthetic */ j(GAMLoader.b bVar, GAMLoader.c cVar, AdsFormat adsFormat) {
        this.f6a = bVar;
        this.b = cVar;
        this.c = adsFormat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GAMLoader.b.a(this.f6a, this.b, this.c);
    }
}
