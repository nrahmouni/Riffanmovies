package zd;

import io.bidmachine.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class j0 implements Runnable {
    public final /* synthetic */ DefaultAnalyticsCollector a;

    public /* synthetic */ j0(DefaultAnalyticsCollector defaultAnalyticsCollector) {
        this.a = defaultAnalyticsCollector;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DefaultAnalyticsCollector.b(this.a);
    }
}
