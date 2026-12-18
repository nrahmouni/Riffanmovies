package ie;

import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.exoplayer.drm.DrmSessionManager;
import io.bidmachine.media3.exoplayer.drm.DrmSessionManagerProvider;
import io.bidmachine.media3.exoplayer.offline.DownloadHelper;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class d implements DrmSessionManagerProvider {
    public final /* synthetic */ DrmSessionManager a;

    public /* synthetic */ d(DrmSessionManager drmSessionManager) {
        this.a = drmSessionManager;
    }

    public final DrmSessionManager get(MediaItem mediaItem) {
        return DownloadHelper.e(this.a, mediaItem);
    }
}
