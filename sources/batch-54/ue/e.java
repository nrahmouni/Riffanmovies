package ue;

import android.graphics.SurfaceTexture;
import io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ SphericalGLSurfaceView a;
    public final /* synthetic */ SurfaceTexture b;

    public /* synthetic */ e(SphericalGLSurfaceView sphericalGLSurfaceView, SurfaceTexture surfaceTexture) {
        this.a = sphericalGLSurfaceView;
        this.b = surfaceTexture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SphericalGLSurfaceView.b(this.a, this.b);
    }
}
