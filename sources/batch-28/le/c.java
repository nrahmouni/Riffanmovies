package le;

import io.bidmachine.media3.exoplayer.source.MediaSource;
import io.bidmachine.media3.exoplayer.source.ads.AdsMediaSource;
import java.io.IOException;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ AdsMediaSource.b a;
    public final /* synthetic */ MediaSource.MediaPeriodId b;
    public final /* synthetic */ IOException c;

    public /* synthetic */ c(AdsMediaSource.b bVar, MediaSource.MediaPeriodId mediaPeriodId, IOException iOException) {
        this.a = bVar;
        this.b = mediaPeriodId;
        this.c = iOException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdsMediaSource.b.b(this.a, this.b, this.c);
    }
}
