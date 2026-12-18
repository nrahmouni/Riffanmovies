package zd;

import io.bidmachine.media3.common.PlaybackParameters;
import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class n implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ PlaybackParameters b;

    public /* synthetic */ n(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        this.a = eventTime;
        this.b = playbackParameters;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.s0(this.a, this.b, (AnalyticsListener) obj);
    }
}
