package zd;

import io.bidmachine.media3.common.Metadata;
import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class o0 implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ Metadata b;

    public /* synthetic */ o0(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        this.a = eventTime;
        this.b = metadata;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.n(this.a, this.b, (AnalyticsListener) obj);
    }
}
