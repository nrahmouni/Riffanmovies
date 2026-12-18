package z4;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Mp4WebvttSubtitle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c implements r4.e {
    public final List<r4.b> a;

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

    public c(List<r4.b> list) {
        this.a = Collections.unmodifiableList(list);
    }
}
