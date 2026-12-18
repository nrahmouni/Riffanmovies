package zd;

import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class t implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ MediaItem b;
    public final /* synthetic */ int c;

    public /* synthetic */ t(AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i) {
        this.a = eventTime;
        this.b = mediaItem;
        this.c = i;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.a0(this.a, this.b, this.c, (AnalyticsListener) obj);
    }
}
