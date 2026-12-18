package y4;

import java.util.Collections;
import java.util.List;
import r4.e;

/* JADX INFO: compiled from: Tx3gSubtitle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b implements e {
    public static final b b = new b();
    public final List<r4.b> a;

    public b(r4.b bVar) {
        this.a = Collections.singletonList(bVar);
    }

    public int getEventTimeCount() {
        return 1;
    }

    public int getNextEventTimeIndex(long j) {
        return j < 0 ? 0 : -1;
    }

    public List<r4.b> getCues(long j) {
        return j >= 0 ? this.a : Collections.emptyList();
    }

    public long getEventTime(int i) {
        e5.a.a(i == 0);
        return 0L;
    }

    public b() {
        this.a = Collections.emptyList();
    }
}
