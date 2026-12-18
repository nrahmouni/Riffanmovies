package zd;

import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.DecoderCounters;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class s0 implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ DecoderCounters b;

    public /* synthetic */ s0(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        this.a = eventTime;
        this.b = decoderCounters;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.J(this.a, this.b, (AnalyticsListener) obj);
    }
}
