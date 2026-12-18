package ue;

import io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ SphericalGLSurfaceView a;

    public /* synthetic */ d(SphericalGLSurfaceView sphericalGLSurfaceView) {
        this.a = sphericalGLSurfaceView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SphericalGLSurfaceView.a(this.a);
    }
}
