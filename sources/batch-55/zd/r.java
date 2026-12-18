package zd;

import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class r implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ CueGroup b;

    public /* synthetic */ r(AnalyticsListener.EventTime eventTime, CueGroup cueGroup) {
        this.a = eventTime;
        this.b = cueGroup;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.t(this.a, this.b, (AnalyticsListener) obj);
    }
}
