package zd;

import io.bidmachine.media3.common.DeviceInfo;
import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class g implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ DeviceInfo b;

    public /* synthetic */ g(AnalyticsListener.EventTime eventTime, DeviceInfo deviceInfo) {
        this.a = eventTime;
        this.b = deviceInfo;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.j0(this.a, this.b, (AnalyticsListener) obj);
    }
}
