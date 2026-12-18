package zd;

import io.bidmachine.media3.common.Tracks;
import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class o implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ Tracks b;

    public /* synthetic */ o(AnalyticsListener.EventTime eventTime, Tracks tracks) {
        this.a = eventTime;
        this.b = tracks;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.h0(this.a, this.b, (AnalyticsListener) obj);
    }
}
