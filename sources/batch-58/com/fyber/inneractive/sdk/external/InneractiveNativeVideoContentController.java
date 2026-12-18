package com.fyber.inneractive.sdk.external;

import com.fyber.inneractive.sdk.flow.T;
import com.fyber.inneractive.sdk.util.t;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class InneractiveNativeVideoContentController extends T {
    public WeakReference a;

    public interface Renderer {
        void pauseVideo();

        void playVideo();
    }

    public void pauseVideo() {
        if (((Renderer) t.a(this.a)) != null) {
            ((Renderer) this.a.get()).pauseVideo();
        }
    }

    public void playVideo() {
        Renderer renderer = (Renderer) t.a(this.a);
        if (renderer != null) {
            renderer.playVideo();
        }
    }

    public void setControlledRenderer(Renderer renderer) {
        this.a = new WeakReference(renderer);
    }

    public boolean canControl(InneractiveAdSpot inneractiveAdSpot) {
        return inneractiveAdSpot.getAdContent().isVideoAd();
    }
}
