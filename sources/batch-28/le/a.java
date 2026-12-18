package le;

import io.bidmachine.media3.exoplayer.source.ads.AdsMediaSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ AdsMediaSource a;
    public final /* synthetic */ AdsMediaSource.c b;

    public /* synthetic */ a(AdsMediaSource adsMediaSource, AdsMediaSource.c cVar) {
        this.a = adsMediaSource;
        this.b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdsMediaSource.c(this.a, this.b);
    }
}
