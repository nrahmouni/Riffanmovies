package x4;

import e5.h0;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TtmlSubtitle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class f implements r4.e {
    public final b a;
    public final long[] b;
    public final Map<String, e> c;
    public final Map<String, c> d;
    public final Map<String, String> e;

    public List<r4.b> getCues(long j) {
        return this.a.h(j, this.c, this.d, this.e);
    }

    public long getEventTime(int i) {
        return this.b[i];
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

    public f(b bVar, Map<String, e> map, Map<String, c> map2, Map<String, String> map3) {
        Map<String, e> mapEmptyMap;
        this.a = bVar;
        this.d = map2;
        this.e = map3;
        if (map != null) {
            mapEmptyMap = Collections.unmodifiableMap(map);
        } else {
            mapEmptyMap = Collections.emptyMap();
        }
        this.c = mapEmptyMap;
        this.b = bVar.j();
    }
}
