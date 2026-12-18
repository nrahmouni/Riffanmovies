package fd;

import com.google.android.gms.ads.admanager.AdManagerInterstitialAd;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ f.b a;
    public final /* synthetic */ AdManagerInterstitialAd b;

    public /* synthetic */ g(f.b bVar, AdManagerInterstitialAd adManagerInterstitialAd) {
        this.a = bVar;
        this.b = adManagerInterstitialAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.b.a(this.a, this.b);
    }
}
