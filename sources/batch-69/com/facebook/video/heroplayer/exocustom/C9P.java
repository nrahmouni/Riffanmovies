package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.androidx.media3.exoplayer.drm.DrmSessionEventListener;
import com.facebook.ads.redexgen.X.mL;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9P, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C9P {
    public final int A00;
    public final mL A01;
    public final CopyOnWriteArrayList<DrmSessionEventListener.EventDispatcher.ListenerAndHandler> A02;

    public C9P() {
        this(new CopyOnWriteArrayList(), 0, null);
    }

    public C9P(CopyOnWriteArrayList<DrmSessionEventListener.EventDispatcher.ListenerAndHandler> listenerAndHandlers, int i, mL mLVar) {
        this.A02 = listenerAndHandlers;
        this.A00 = i;
        this.A01 = mLVar;
    }

    public final C9P A00(int i, mL mLVar) {
        return new C9P(this.A02, i, mLVar);
    }
}
