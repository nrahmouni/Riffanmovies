package zd;

import io.bidmachine.media3.common.FlagSet;
import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class g0 implements ListenerSet.IterationFinishedEvent {
    public final void invoke(Object obj, FlagSet flagSet) {
        DefaultAnalyticsCollector.Y((AnalyticsListener) obj, flagSet);
    }
}
