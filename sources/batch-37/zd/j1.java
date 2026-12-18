package zd;

import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class j1 implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ float b;

    public /* synthetic */ j1(AnalyticsListener.EventTime eventTime, float f) {
        this.a = eventTime;
        this.b = f;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.o0(this.a, this.b, (AnalyticsListener) obj);
    }
}
