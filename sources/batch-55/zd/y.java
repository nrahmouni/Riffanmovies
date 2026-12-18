package zd;

import io.bidmachine.media3.common.TrackSelectionParameters;
import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class y implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ TrackSelectionParameters b;

    public /* synthetic */ y(AnalyticsListener.EventTime eventTime, TrackSelectionParameters trackSelectionParameters) {
        this.a = eventTime;
        this.b = trackSelectionParameters;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.p0(this.a, this.b, (AnalyticsListener) obj);
    }
}
