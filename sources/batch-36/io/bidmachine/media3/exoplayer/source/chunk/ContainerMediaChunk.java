package io.bidmachine.media3.exoplayer.source.chunk;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.ParsableByteArray;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.datasource.DataSource;
import io.bidmachine.media3.datasource.DataSourceUtil;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.datasource.StatsDataSource;
import io.bidmachine.media3.extractor.DefaultExtractorInput;
import io.bidmachine.media3.extractor.TrackOutput;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@UnstableApi
public class ContainerMediaChunk extends BaseMediaChunk {
    private final int chunkCount;
    private final ChunkExtractor chunkExtractor;
    private volatile boolean loadCanceled;
    private boolean loadCompleted;
    private long nextLoadPosition;
    private final long sampleOffsetUs;

    public ContainerMediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i, @Nullable Object obj, long j2, long j4, long j5, long j6, long j9, int i2, long j10, ChunkExtractor chunkExtractor) {
        super(dataSource, dataSpec, format, i, obj, j2, j4, j5, j6, j9);
        this.chunkCount = i2;
        this.sampleOffsetUs = j10;
        this.chunkExtractor = chunkExtractor;
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.Loadable
    public final void cancelLoad() {
        this.loadCanceled = true;
    }

    public ChunkExtractor.TrackOutputProvider getTrackOutputProvider(BaseMediaChunkOutput baseMediaChunkOutput) {
        return baseMediaChunkOutput;
    }

    private void maybeWriteEmptySamples(BaseMediaChunkOutput baseMediaChunkOutput) {
        if (MimeTypes.isImage(((Chunk) this).trackFormat.containerMimeType)) {
            Format format = ((Chunk) this).trackFormat;
            int i = format.tileCountHorizontal;
            if ((i <= 1 && format.tileCountVertical <= 1) || i == -1 || format.tileCountVertical == -1) {
                return;
            }
            TrackOutput trackOutputTrack = baseMediaChunkOutput.track(0, 4);
            Format format2 = ((Chunk) this).trackFormat;
            int i2 = format2.tileCountVertical * format2.tileCountHorizontal;
            long j2 = (((Chunk) this).endTimeUs - ((Chunk) this).startTimeUs) / ((long) i2);
            for (int i3 = 1; i3 < i2; i3++) {
                trackOutputTrack.sampleData(new ParsableByteArray(), 0);
                trackOutputTrack.sampleMetadata(((long) i3) * j2, 0, 0, 0, null);
            }
        }
    }

    public long getNextChunkIndex() {
        return ((MediaChunk) this).chunkIndex + ((long) this.chunkCount);
    }

    public boolean isLoadCompleted() {
        return this.loadCompleted;
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.Loadable
    public final void load() throws IOException {
        long j2;
        long j4;
        BaseMediaChunkOutput output = getOutput();
        if (this.nextLoadPosition == 0) {
            output.setSampleOffsetUs(this.sampleOffsetUs);
            ChunkExtractor chunkExtractor = this.chunkExtractor;
            ChunkExtractor.TrackOutputProvider trackOutputProvider = getTrackOutputProvider(output);
            long j5 = ((BaseMediaChunk) this).clippedStartTimeUs;
            if (j5 == -9223372036854775807L) {
                j2 = -9223372036854775807L;
            } else {
                j2 = j5 - this.sampleOffsetUs;
            }
            long j6 = ((BaseMediaChunk) this).clippedEndTimeUs;
            if (j6 == -9223372036854775807L) {
                j4 = -9223372036854775807L;
            } else {
                j4 = j6 - this.sampleOffsetUs;
            }
            chunkExtractor.init(trackOutputProvider, j2, j4);
        }
        try {
            DataSpec dataSpecSubrange = ((Chunk) this).dataSpec.subrange(this.nextLoadPosition);
            StatsDataSource statsDataSource = ((Chunk) this).dataSource;
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(statsDataSource, dataSpecSubrange.position, statsDataSource.open(dataSpecSubrange));
            do {
                try {
                    if (this.loadCanceled) {
                        break;
                    }
                } catch (Throwable th) {
                    this.nextLoadPosition = defaultExtractorInput.getPosition() - ((Chunk) this).dataSpec.position;
                    throw th;
                }
            } while (this.chunkExtractor.read(defaultExtractorInput));
            maybeWriteEmptySamples(output);
            this.nextLoadPosition = defaultExtractorInput.getPosition() - ((Chunk) this).dataSpec.position;
            DataSourceUtil.closeQuietly(((Chunk) this).dataSource);
            this.loadCompleted = !this.loadCanceled;
        } catch (Throwable th2) {
            DataSourceUtil.closeQuietly(((Chunk) this).dataSource);
            throw th2;
        }
    }
}
