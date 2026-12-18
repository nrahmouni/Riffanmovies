package ce;

import io.bidmachine.media3.exoplayer.dash.DashSegmentIndex;
import io.bidmachine.media3.exoplayer.dash.manifest.RangedUri;

/* JADX INFO: compiled from: SingleSegmentIndex.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a implements DashSegmentIndex {
    private final RangedUri uri;

    public long getAvailableSegmentCount(long j, long j2) {
        return 1L;
    }

    public long getDurationUs(long j, long j2) {
        return j2;
    }

    public long getFirstAvailableSegmentNum(long j, long j2) {
        return 0L;
    }

    public long getFirstSegmentNum() {
        return 0L;
    }

    public long getNextSegmentAvailableTimeUs(long j, long j2) {
        return -9223372036854775807L;
    }

    public long getSegmentCount(long j) {
        return 1L;
    }

    public long getSegmentNum(long j, long j2) {
        return 0L;
    }

    public long getTimeUs(long j) {
        return 0L;
    }

    public boolean isExplicit() {
        return true;
    }

    public RangedUri getSegmentUrl(long j) {
        return this.uri;
    }

    public a(RangedUri rangedUri) {
        this.uri = rangedUri;
    }
}
