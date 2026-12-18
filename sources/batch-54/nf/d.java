package nf;

import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.SeekMap;
import io.bidmachine.media3.extractor.SeekPoint;

/* JADX INFO: compiled from: WavSeekMap.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d implements SeekMap {
    private final long blockCount;
    private final long durationUs;
    private final long firstBlockPosition;
    private final int framesPerBlock;
    private final b wavFormat;

    public boolean isSeekable() {
        return true;
    }

    private long blockIndexToTimeUs(long j4) {
        return Util.scaleLargeTimestamp(j4 * ((long) this.framesPerBlock), 1000000L, this.wavFormat.frameRateHz);
    }

    public long getDurationUs() {
        return this.durationUs;
    }

    public SeekMap.SeekPoints getSeekPoints(long j4) {
        long jConstrainValue = Util.constrainValue((((long) this.wavFormat.frameRateHz) * j4) / (((long) this.framesPerBlock) * 1000000), 0L, this.blockCount - 1);
        long j5 = this.firstBlockPosition + (((long) this.wavFormat.blockSize) * jConstrainValue);
        long jBlockIndexToTimeUs = blockIndexToTimeUs(jConstrainValue);
        SeekPoint seekPoint = new SeekPoint(jBlockIndexToTimeUs, j5);
        if (jBlockIndexToTimeUs >= j4 || jConstrainValue == this.blockCount - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        long j6 = jConstrainValue + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(blockIndexToTimeUs(j6), this.firstBlockPosition + (((long) this.wavFormat.blockSize) * j6)));
    }

    public d(b bVar, int i, long j4, long j5) {
        this.wavFormat = bVar;
        this.framesPerBlock = i;
        this.firstBlockPosition = j4;
        long j6 = (j5 - j4) / ((long) bVar.blockSize);
        this.blockCount = j6;
        this.durationUs = blockIndexToTimeUs(j6);
    }
}
