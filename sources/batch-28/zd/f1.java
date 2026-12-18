package zd;

import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class f1 implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ Player.Commands b;

    public /* synthetic */ f1(AnalyticsListener.EventTime eventTime, Player.Commands commands) {
        this.a = eventTime;
        this.b = commands;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.D(this.a, this.b, (AnalyticsListener) obj);
    }
}
