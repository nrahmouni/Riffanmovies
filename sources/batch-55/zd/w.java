package zd;

import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class w implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;

    public /* synthetic */ w(AnalyticsListener.EventTime eventTime, long j, int i) {
        this.a = eventTime;
        this.b = j;
        this.c = i;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.m0(this.a, this.b, this.c, (AnalyticsListener) obj);
    }
}
