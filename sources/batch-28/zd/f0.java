package zd;

import io.bidmachine.media3.common.FlagSet;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class f0 implements ListenerSet.IterationFinishedEvent {
    public final /* synthetic */ DefaultAnalyticsCollector a;
    public final /* synthetic */ Player b;

    public /* synthetic */ f0(DefaultAnalyticsCollector defaultAnalyticsCollector, Player player) {
        this.a = defaultAnalyticsCollector;
        this.b = player;
    }

    public final void invoke(Object obj, FlagSet flagSet) {
        DefaultAnalyticsCollector.l0(this.a, this.b, (AnalyticsListener) obj, flagSet);
    }
}
