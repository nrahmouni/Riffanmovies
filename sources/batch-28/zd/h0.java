package zd;

import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class h0 implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ List b;

    public /* synthetic */ h0(AnalyticsListener.EventTime eventTime, List list) {
        this.a = eventTime;
        this.b = list;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.l(this.a, this.b, (AnalyticsListener) obj);
    }
}
