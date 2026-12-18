package zd;

import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class u0 implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ Exception b;

    public /* synthetic */ u0(AnalyticsListener.EventTime eventTime, Exception exc) {
        this.a = eventTime;
        this.b = exc;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.i(this.a, this.b, (AnalyticsListener) obj);
    }
}
