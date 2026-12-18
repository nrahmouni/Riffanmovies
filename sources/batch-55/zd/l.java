package zd;

import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class l implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;

    public /* synthetic */ l(AnalyticsListener.EventTime eventTime, Object obj, long j) {
        this.a = eventTime;
        this.b = obj;
        this.c = j;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.b0(this.a, this.b, this.c, (AnalyticsListener) obj);
    }
}
