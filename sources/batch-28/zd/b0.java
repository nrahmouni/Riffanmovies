package zd;

import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class b0 implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;

    public /* synthetic */ b0(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        this.a = eventTime;
        this.b = z;
        this.c = i;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.R(this.a, this.b, this.c, (AnalyticsListener) obj);
    }
}
