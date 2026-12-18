package zd;

import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class c1 implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ MediaMetadata b;

    public /* synthetic */ c1(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        this.a = eventTime;
        this.b = mediaMetadata;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.y(this.a, this.b, (AnalyticsListener) obj);
    }
}
