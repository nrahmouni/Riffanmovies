package yd;

import io.bidmachine.media3.common.util.Clock;
import io.bidmachine.media3.exoplayer.ExoPlayer;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class i implements k5.e {
    public final /* synthetic */ AnalyticsCollector a;

    public /* synthetic */ i(AnalyticsCollector analyticsCollector) {
        this.a = analyticsCollector;
    }

    public final Object apply(Object obj) {
        return ExoPlayer.Builder.f(this.a, (Clock) obj);
    }
}
