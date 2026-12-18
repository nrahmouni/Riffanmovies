package hi;

import io.bidmachine.media3.exoplayer.upstream.DefaultBandwidthMeter;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c1 {
    public static final mi.d0 a = new mi.d0("REMOVED_TASK");
    public static final mi.d0 b = new mi.d0("CLOSED_EMPTY");

    public static final long c(long j2) {
        if (j2 <= 0) {
            return 0L;
        }
        if (j2 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATE * j2;
    }
}
