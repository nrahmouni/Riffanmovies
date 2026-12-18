package io.bidmachine.media3.exoplayer.audio;

import io.bidmachine.media3.common.util.UnstableApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@UnstableApi
@Deprecated
public abstract class BaseAudioProcessor extends io.bidmachine.media3.common.audio.BaseAudioProcessor {
    public /* bridge */ /* synthetic */ long getDurationAfterProcessorApplied(long j) {
        return super.getDurationAfterProcessorApplied(j);
    }

    public abstract /* synthetic */ void queueInput(ByteBuffer byteBuffer);
}
