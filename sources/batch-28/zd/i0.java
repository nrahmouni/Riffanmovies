package zd;

import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.DecoderCounters;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class i0 implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ DecoderCounters b;

    public /* synthetic */ i0(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        this.a = eventTime;
        this.b = decoderCounters;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.I(this.a, this.b, (AnalyticsListener) obj);
    }
}
