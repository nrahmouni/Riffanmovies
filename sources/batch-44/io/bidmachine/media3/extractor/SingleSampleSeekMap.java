package io.bidmachine.media3.extractor;

import io.bidmachine.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@UnstableApi
public final class SingleSampleSeekMap implements SeekMap {
    private final long durationUs;
    private final long startPosition;

    public SingleSampleSeekMap(long j2) {
        this(j2, 0L);
    }

    public boolean isSeekable() {
        return true;
    }

    public SingleSampleSeekMap(long j2, long j5) {
        this.durationUs = j2;
        this.startPosition = j5;
    }

    public long getDurationUs() {
        return this.durationUs;
    }

    public SeekMap.SeekPoints getSeekPoints(long j2) {
        return new SeekMap.SeekPoints(new SeekPoint(j2, this.startPosition));
    }
}
