package o3;

import e5.h0;

/* JADX INFO: compiled from: FlacSeekTableSeekMap.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class n implements s {
    public final e5.h a;
    public final long b;

    @Override // o3.s
    public boolean isSeekable() {
        return true;
    }

    @Override // o3.s
    public long getDurationUs() {
        return this.a.h();
    }

    @Override // o3.s
    public s.a getSeekPoints(long j4) {
        e5.a.e(this.a.k);
        e5.h hVar = this.a;
        e5.h.a aVar = hVar.k;
        long[] jArr = aVar.a;
        long[] jArr2 = aVar.b;
        int iH = h0.h(jArr, hVar.k(j4), true, false);
        t tVarA = a(iH == -1 ? 0L : jArr[iH], iH != -1 ? jArr2[iH] : 0L);
        if (tVarA.a == j4 || iH == jArr.length - 1) {
            return new s.a(tVarA);
        }
        int i = iH + 1;
        return new s.a(tVarA, a(jArr[i], jArr2[i]));
    }

    public n(e5.h hVar, long j4) {
        this.a = hVar;
        this.b = j4;
    }

    public final t a(long j4, long j5) {
        return new t((j4 * 1000000) / ((long) this.a.e), this.b + j5);
    }
}
