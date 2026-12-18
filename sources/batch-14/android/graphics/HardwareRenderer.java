package android.graphics;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.view.Surface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public /* synthetic */ class HardwareRenderer {

    public final /* synthetic */ class FrameRenderRequest {
        static {
            throw new NoClassDefFoundError();
        }

        @NonNull
        public native /* synthetic */ FrameRenderRequest setWaitForPresent(boolean z);

        public native /* synthetic */ int syncAndDraw();
    }

    static {
        throw new NoClassDefFoundError();
    }

    @NonNull
    public native /* synthetic */ FrameRenderRequest createRenderRequest();

    public native /* synthetic */ void destroy();

    public native /* synthetic */ void setContentRoot(@Nullable RenderNode renderNode);

    public native /* synthetic */ void setSurface(@Nullable Surface surface);
}
