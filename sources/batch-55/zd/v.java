package zd;

import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class v implements ListenerSet.Event {
    public final /* synthetic */ AnalyticsListener.EventTime a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Player.PositionInfo c;
    public final /* synthetic */ Player.PositionInfo d;

    public /* synthetic */ v(AnalyticsListener.EventTime eventTime, int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2) {
        this.a = eventTime;
        this.b = i;
        this.c = positionInfo;
        this.d = positionInfo2;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.x(this.a, this.b, this.c, this.d, (AnalyticsListener) obj);
    }
}
