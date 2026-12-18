package le;

import com.google.common.collect.ImmutableMap;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ ServerSideAdInsertionMediaSource a;
    public final /* synthetic */ ImmutableMap b;
    public final /* synthetic */ Timeline c;

    public /* synthetic */ f(ServerSideAdInsertionMediaSource serverSideAdInsertionMediaSource, ImmutableMap immutableMap, Timeline timeline) {
        this.a = serverSideAdInsertionMediaSource;
        this.b = immutableMap;
        this.c = timeline;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ServerSideAdInsertionMediaSource.a(this.a, this.b, this.c);
    }
}
