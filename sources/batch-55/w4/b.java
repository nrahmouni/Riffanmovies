package w4;

import e5.h0;
import java.util.Collections;
import java.util.List;
import r4.e;

/* JADX INFO: compiled from: SubripSubtitle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b implements e {
    public final r4.b[] a;
    public final long[] b;

    public long getEventTime(int i) {
        e5.a.a(i >= 0);
        e5.a.a(i < this.b.length);
        return this.b[i];
    }

    public List<r4.b> getCues(long j) {
        r4.b bVar;
        int iH = h0.h(this.b, j, true, false);
        return (iH == -1 || (bVar = this.a[iH]) == r4.b.o) ? Collections.emptyList() : Collections.singletonList(bVar);
    }

    public int getEventTimeCount() {
        return this.b.length;
    }

    public int getNextEventTimeIndex(long j) {
        int iE = h0.e(this.b, j, false, false);
        if (iE < this.b.length) {
            return iE;
        }
        return -1;
    }

    public b(r4.b[] bVarArr, long[] jArr) {
        this.a = bVarArr;
        this.b = jArr;
    }
}
