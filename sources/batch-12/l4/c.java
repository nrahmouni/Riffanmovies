package l4;

import m4.h;

/* JADX INFO: compiled from: DashSegmentIndex.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface c {
    long getDurationUs(long j2, long j3);

    long getFirstSegmentNum();

    int getSegmentCount(long j2);

    long getSegmentNum(long j2, long j3);

    h getSegmentUrl(long j2);

    long getTimeUs(long j2);

    boolean isExplicit();
}
