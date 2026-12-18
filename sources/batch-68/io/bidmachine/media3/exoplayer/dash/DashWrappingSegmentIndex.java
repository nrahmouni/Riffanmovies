package io.bidmachine.media3.exoplayer.dash;

import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.exoplayer.dash.manifest.RangedUri;
import io.bidmachine.media3.extractor.ChunkIndex;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@UnstableApi
public final class DashWrappingSegmentIndex implements DashSegmentIndex {
    private final ChunkIndex chunkIndex;
    private final long timeOffsetUs;

    public long getFirstAvailableSegmentNum(long j2, long j3) {
        return 0L;
    }

    public long getFirstSegmentNum() {
        return 0L;
    }

    public long getNextSegmentAvailableTimeUs(long j2, long j3) {
        return -9223372036854775807L;
    }

    public boolean isExplicit() {
        return true;
    }

    public long getAvailableSegmentCount(long j2, long j3) {
        return this.chunkIndex.length;
    }

    public long getDurationUs(long j2, long j3) {
        return this.chunkIndex.durationsUs[(int) j2];
    }

    public long getSegmentCount(long j2) {
        return this.chunkIndex.length;
    }

    public long getSegmentNum(long j2, long j3) {
        return this.chunkIndex.getChunkIndex(j2 + this.timeOffsetUs);
    }

    public RangedUri getSegmentUrl(long j2) {
        ChunkIndex chunkIndex = this.chunkIndex;
        int i = (int) j2;
        return new RangedUri(null, chunkIndex.offsets[i], chunkIndex.sizes[i]);
    }

    public long getTimeUs(long j2) {
        return this.chunkIndex.timesUs[(int) j2] - this.timeOffsetUs;
    }

    public DashWrappingSegmentIndex(ChunkIndex chunkIndex, long j2) {
        this.chunkIndex = chunkIndex;
        this.timeOffsetUs = j2;
    }
}
