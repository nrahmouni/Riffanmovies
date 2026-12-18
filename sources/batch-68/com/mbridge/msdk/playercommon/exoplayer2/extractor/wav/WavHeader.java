package com.mbridge.msdk.playercommon.exoplayer2.extractor.wav;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekPoint;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
final class WavHeader implements SeekMap {
    private final int averageBytesPerSecond;
    private final int bitsPerSample;
    private final int blockAlignment;
    private long dataSize;
    private long dataStartPosition;
    private final int encoding;
    private final int numChannels;
    private final int sampleRateHz;

    public boolean isSeekable() {
        return true;
    }

    public int getBitrate() {
        return this.sampleRateHz * this.bitsPerSample * this.numChannels;
    }

    public int getBytesPerFrame() {
        return this.blockAlignment;
    }

    public long getDurationUs() {
        return ((this.dataSize / ((long) this.blockAlignment)) * 1000000) / ((long) this.sampleRateHz);
    }

    public int getEncoding() {
        return this.encoding;
    }

    public int getNumChannels() {
        return this.numChannels;
    }

    public int getSampleRateHz() {
        return this.sampleRateHz;
    }

    public SeekMap.SeekPoints getSeekPoints(long j2) {
        long j3 = (((long) this.averageBytesPerSecond) * j2) / 1000000;
        long j4 = this.blockAlignment;
        long jConstrainValue = Util.constrainValue((j3 / j4) * j4, 0L, this.dataSize - j4);
        long j5 = this.dataStartPosition + jConstrainValue;
        long timeUs = getTimeUs(j5);
        SeekPoint seekPoint = new SeekPoint(timeUs, j5);
        if (timeUs < j2) {
            long j7 = this.dataSize;
            long j8 = this.blockAlignment;
            if (jConstrainValue != j7 - j8) {
                long j9 = j5 + j8;
                return new SeekMap.SeekPoints(seekPoint, new SeekPoint(getTimeUs(j9), j9));
            }
        }
        return new SeekMap.SeekPoints(seekPoint);
    }

    public long getTimeUs(long j2) {
        return (Math.max(0L, j2 - this.dataStartPosition) * 1000000) / ((long) this.averageBytesPerSecond);
    }

    public boolean hasDataBounds() {
        return (this.dataStartPosition == 0 || this.dataSize == 0) ? false : true;
    }

    public void setDataBounds(long j2, long j3) {
        this.dataStartPosition = j2;
        this.dataSize = j3;
    }

    public WavHeader(int i, int i3, int i4, int i5, int i6, int i7) {
        this.numChannels = i;
        this.sampleRateHz = i3;
        this.averageBytesPerSecond = i4;
        this.blockAlignment = i5;
        this.bitsPerSample = i6;
        this.encoding = i7;
    }
}
