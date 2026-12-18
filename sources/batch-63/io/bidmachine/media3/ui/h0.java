package io.bidmachine.media3.ui;

import android.view.SurfaceView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class h0 implements Runnable {
    public final /* synthetic */ PlayerView.d a;
    public final /* synthetic */ SurfaceView b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ h0(PlayerView.d dVar, SurfaceView surfaceView, Runnable runnable) {
        this.a = dVar;
        this.b = surfaceView;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PlayerView.d.b(this.a, this.b, this.c);
    }
}
