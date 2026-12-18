package zd;

import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class m1 implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ m1(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
        this.a = eventTime;
        this.b = i;
        this.c = j;
        this.d = j2;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.o(this.a, this.b, this.c, this.d, (AnalyticsListener) obj);
    }
}
