package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.DefaultExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class SingleSampleMediaChunk extends BaseMediaChunk {
    private volatile int bytesLoaded;
    private volatile boolean loadCompleted;
    private final Format sampleFormat;
    private final int trackType;

    public SingleSampleMediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j4, int i2, Format format2) {
        super(dataSource, dataSpec, format, i, obj, j, j2, -9223372036854775807L, j4);
        this.trackType = i2;
        this.sampleFormat = format2;
    }

    public void cancelLoad() {
    }

    public long bytesLoaded() {
        return this.bytesLoaded;
    }

    public boolean isLoadCompleted() {
        return this.loadCompleted;
    }

    public void load() throws InterruptedException, IOException {
        try {
            long jOpen = ((Chunk) this).dataSource.open(((Chunk) this).dataSpec.subrange(this.bytesLoaded));
            if (jOpen != -1) {
                jOpen += (long) this.bytesLoaded;
            }
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(((Chunk) this).dataSource, this.bytesLoaded, jOpen);
            BaseMediaChunkOutput output = getOutput();
            output.setSampleOffsetUs(0L);
            TrackOutput trackOutputTrack = output.track(0, this.trackType);
            trackOutputTrack.format(this.sampleFormat);
            for (int iSampleData = 0; iSampleData != -1; iSampleData = trackOutputTrack.sampleData(defaultExtractorInput, Integer.MAX_VALUE, true)) {
                this.bytesLoaded += iSampleData;
            }
            trackOutputTrack.sampleMetadata(((Chunk) this).startTimeUs, 1, this.bytesLoaded, 0, null);
            Util.closeQuietly(((Chunk) this).dataSource);
            this.loadCompleted = true;
        } catch (Throwable th) {
            Util.closeQuietly(((Chunk) this).dataSource);
            throw th;
        }
    }
}
