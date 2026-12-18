package s4;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CeaSubtitle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f implements r4.e {
    public final List<r4.b> a;

    @Override // r4.e
    public int getEventTimeCount() {
        return 1;
    }

    @Override // r4.e
    public int getNextEventTimeIndex(long j2) {
        return j2 < 0 ? 0 : -1;
    }

    @Override // r4.e
    public List<r4.b> getCues(long j2) {
        return j2 >= 0 ? this.a : Collections.emptyList();
    }

    @Override // r4.e
    public long getEventTime(int i) {
        e5.a.a(i == 0);
        return 0L;
    }

    public f(List<r4.b> list) {
        this.a = list;
    }
}
