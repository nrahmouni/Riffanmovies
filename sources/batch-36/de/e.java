package de;

import io.bidmachine.media3.common.util.Consumer;
import io.bidmachine.media3.exoplayer.drm.DefaultDrmSession;
import io.bidmachine.media3.exoplayer.drm.DrmSessionEventListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class e implements Consumer {
    public final /* synthetic */ int a;

    public /* synthetic */ e(int i) {
        this.a = i;
    }

    public final void accept(Object obj) {
        DefaultDrmSession.a(this.a, (DrmSessionEventListener.EventDispatcher) obj);
    }
}
