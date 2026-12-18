package ef;

import io.bidmachine.media3.extractor.ConstantBitrateSeekMap;
import io.bidmachine.media3.extractor.MpegAudioUtil;
import io.bidmachine.media3.extractor.mp3.Seeker;

/* JADX INFO: compiled from: ConstantBitrateSeeker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a extends ConstantBitrateSeekMap implements Seeker {
    private final int bitrate;
    private final long dataEndPosition;

    public a(long j, long j2, MpegAudioUtil.Header header, boolean z) {
        this(j, j2, header.bitrate, header.frameSize, z);
    }

    public a(long j, long j2, int i, int i2, boolean z) {
        super(j, j2, i, i2, z);
        this.bitrate = i;
        this.dataEndPosition = j == -1 ? -1L : j;
    }

    public int getAverageBitrate() {
        return this.bitrate;
    }

    public long getDataEndPosition() {
        return this.dataEndPosition;
    }

    public long getTimeUs(long j) {
        return getTimeUsAtPosition(j);
    }
}
