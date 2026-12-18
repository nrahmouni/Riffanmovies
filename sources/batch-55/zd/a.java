package zd;

import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import io.bidmachine.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class a implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ MediaLoadData b;

    public /* synthetic */ a(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        this.a = eventTime;
        this.b = mediaLoadData;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.c0(this.a, this.b, (AnalyticsListener) obj);
    }
}
