package zd;

import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class e0 implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ e0(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        this.a = eventTime;
        this.b = str;
        this.c = j;
        this.d = j2;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.Q(this.a, this.b, this.c, this.d, (AnalyticsListener) obj);
    }
}
