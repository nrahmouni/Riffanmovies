package io.bidmachine.media3.common.util;

import io.bidmachine.media3.common.audio.SpeedProvider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@UnstableApi
public class SpeedProviderUtil {
    private SpeedProviderUtil() {
    }

    public static long getDurationAfterSpeedProviderApplied(SpeedProvider speedProvider, long j2) {
        long j3 = 0;
        double dMin = 0.0d;
        while (j3 < j2) {
            long nextSpeedChangeTimeUs = speedProvider.getNextSpeedChangeTimeUs(j3);
            if (nextSpeedChangeTimeUs == -9223372036854775807L) {
                nextSpeedChangeTimeUs = Long.MAX_VALUE;
            }
            dMin += (Math.min(nextSpeedChangeTimeUs, j2) - j3) / ((double) speedProvider.getSpeed(j3));
            j3 = nextSpeedChangeTimeUs;
        }
        return Math.round(dMin);
    }
}
