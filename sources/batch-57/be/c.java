package be;

import io.bidmachine.media3.exoplayer.dash.DashMediaSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DashMediaSource f95a;

    public /* synthetic */ c(DashMediaSource dashMediaSource) {
        this.f95a = dashMediaSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DashMediaSource.b(this.f95a);
    }
}
