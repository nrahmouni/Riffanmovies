package io.bidmachine.media3.exoplayer.drm;

import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@UnstableApi
public interface DrmSessionManagerProvider {
    DrmSessionManager get(MediaItem mediaItem);
}
