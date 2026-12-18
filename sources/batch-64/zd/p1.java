package zd;

import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class p1 implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ p1(AnalyticsListener.EventTime eventTime, boolean z) {
        this.a = eventTime;
        this.b = z;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.C(this.a, this.b, (AnalyticsListener) obj);
    }
}
