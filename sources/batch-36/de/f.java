package de;

import io.bidmachine.media3.common.util.Consumer;
import io.bidmachine.media3.exoplayer.drm.DefaultDrmSession;
import io.bidmachine.media3.exoplayer.drm.DrmSessionEventListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class f implements Consumer {
    public final /* synthetic */ Throwable a;

    public /* synthetic */ f(Throwable th) {
        this.a = th;
    }

    public final void accept(Object obj) {
        DefaultDrmSession.b(this.a, (DrmSessionEventListener.EventDispatcher) obj);
    }
}
