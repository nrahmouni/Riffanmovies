package n4;

import android.util.SparseArray;
import e5.d0;

/* JADX INFO: compiled from: TimestampAdjusterProvider.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class o {
    public final SparseArray<d0> a = new SparseArray<>();

    public d0 a(int i) {
        d0 d0Var = this.a.get(i);
        if (d0Var != null) {
            return d0Var;
        }
        d0 d0Var2 = new d0(Long.MAX_VALUE);
        this.a.put(i, d0Var2);
        return d0Var2;
    }

    public void b() {
        this.a.clear();
    }
}
