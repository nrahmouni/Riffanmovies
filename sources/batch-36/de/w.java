package de;

import io.bidmachine.media3.exoplayer.drm.ExoMediaDrm;
import io.bidmachine.media3.exoplayer.drm.FrameworkMediaDrm;
import java.util.UUID;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class w implements ExoMediaDrm.Provider {
    public final ExoMediaDrm acquireExoMediaDrm(UUID uuid) {
        return FrameworkMediaDrm.c(uuid);
    }
}
