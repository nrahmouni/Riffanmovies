package le;

import io.bidmachine.media3.common.AdPlaybackState;
import io.bidmachine.media3.exoplayer.source.ads.AdsMediaSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ AdsMediaSource.c a;
    public final /* synthetic */ AdPlaybackState b;

    public /* synthetic */ e(AdsMediaSource.c cVar, AdPlaybackState adPlaybackState) {
        this.a = cVar;
        this.b = adPlaybackState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdsMediaSource.c.a(this.a, this.b);
    }
}
