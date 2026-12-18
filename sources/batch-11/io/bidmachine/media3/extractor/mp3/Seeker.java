package io.bidmachine.media3.extractor.mp3;

import io.bidmachine.media3.common.C;
import io.bidmachine.media3.extractor.SeekMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface Seeker extends SeekMap {
    int getAverageBitrate();

    long getDataEndPosition();

    /* synthetic */ long getDurationUs();

    /* synthetic */ SeekMap.SeekPoints getSeekPoints(long j);

    long getTimeUs(long j);

    /* synthetic */ boolean isSeekable();

    public static class UnseekableSeeker extends SeekMap.Unseekable implements Seeker {
        @Override // io.bidmachine.media3.extractor.mp3.Seeker
        public int getAverageBitrate() {
            return C.RATE_UNSET_INT;
        }

        @Override // io.bidmachine.media3.extractor.mp3.Seeker
        public long getDataEndPosition() {
            return -1L;
        }

        @Override // io.bidmachine.media3.extractor.mp3.Seeker
        public long getTimeUs(long j) {
            return 0L;
        }

        public UnseekableSeeker() {
            super(C.TIME_UNSET);
        }
    }
}
