package zd;

import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class p implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ AudioAttributes b;

    public /* synthetic */ p(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
        this.a = eventTime;
        this.b = audioAttributes;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.V(this.a, this.b, (AnalyticsListener) obj);
    }
}
