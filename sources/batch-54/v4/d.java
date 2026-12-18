package v4;

import e5.h0;
import java.util.Collections;
import java.util.List;
import r4.e;

/* JADX INFO: compiled from: SsaSubtitle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d implements e {
    public final List<List<r4.b>> a;
    public final List<Long> b;

    public long getEventTime(int i) {
        e5.a.a(i >= 0);
        e5.a.a(i < this.b.size());
        return this.b.get(i).longValue();
    }

    public List<r4.b> getCues(long j4) {
        int iF = h0.f(this.b, Long.valueOf(j4), true, false);
        return iF == -1 ? Collections.emptyList() : this.a.get(iF);
    }

    public int getEventTimeCount() {
        return this.b.size();
    }

    public int getNextEventTimeIndex(long j4) {
        int iD = h0.d(this.b, Long.valueOf(j4), false, false);
        if (iD < this.b.size()) {
            return iD;
        }
        return -1;
    }

    public d(List<List<r4.b>> list, List<Long> list2) {
        this.a = list;
        this.b = list2;
    }
}
