package le;

import io.bidmachine.media3.exoplayer.source.MediaSource;
import io.bidmachine.media3.exoplayer.source.ads.AdsMediaSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ AdsMediaSource.b a;
    public final /* synthetic */ MediaSource.MediaPeriodId b;

    public /* synthetic */ d(AdsMediaSource.b bVar, MediaSource.MediaPeriodId mediaPeriodId) {
        this.a = bVar;
        this.b = mediaPeriodId;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdsMediaSource.b.a(this.a, this.b);
    }
}
