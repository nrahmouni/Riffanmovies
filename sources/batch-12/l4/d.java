package l4;

import m4.h;

/* JADX INFO: compiled from: DashWrappingSegmentIndex.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d implements c {
    public final o3.b a;
    public final long b;

    @Override // l4.c
    public long getFirstSegmentNum() {
        return 0L;
    }

    @Override // l4.c
    public boolean isExplicit() {
        return true;
    }

    @Override // l4.c
    public long getDurationUs(long j2, long j3) {
        return this.a.d[(int) j2];
    }

    @Override // l4.c
    public int getSegmentCount(long j2) {
        return this.a.a;
    }

    @Override // l4.c
    public long getSegmentNum(long j2, long j3) {
        return this.a.a(j2 + this.b);
    }

    @Override // l4.c
    public h getSegmentUrl(long j2) {
        o3.b bVar = this.a;
        int i = (int) j2;
        return new h(null, bVar.c[i], bVar.b[i]);
    }

    @Override // l4.c
    public long getTimeUs(long j2) {
        return this.a.e[(int) j2] - this.b;
    }

    public d(o3.b bVar, long j2) {
        this.a = bVar;
        this.b = j2;
    }
}
