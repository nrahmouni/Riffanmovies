package n3;

import com.google.android.exoplayer2.drm.DefaultDrmSession;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class h implements DefaultDrmSession.b {
    public final /* synthetic */ DefaultDrmSessionManager a;

    public /* synthetic */ h(DefaultDrmSessionManager defaultDrmSessionManager) {
        this.a = defaultDrmSessionManager;
    }

    public final void a(DefaultDrmSession defaultDrmSession) {
        DefaultDrmSessionManager.f(this.a, defaultDrmSession);
    }
}
