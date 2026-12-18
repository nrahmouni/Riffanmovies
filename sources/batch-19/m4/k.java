package m4;

/* JADX INFO: compiled from: SingleSegmentIndex.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class k implements l4.c {
    public final h a;

    public long getDurationUs(long j2, long j4) {
        return j4;
    }

    public long getFirstSegmentNum() {
        return 0L;
    }

    public int getSegmentCount(long j2) {
        return 1;
    }

    public long getSegmentNum(long j2, long j4) {
        return 0L;
    }

    public long getTimeUs(long j2) {
        return 0L;
    }

    public boolean isExplicit() {
        return true;
    }

    public h getSegmentUrl(long j2) {
        return this.a;
    }

    public k(h hVar) {
        this.a = hVar;
    }
}
