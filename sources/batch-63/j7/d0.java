package j7;

import android.os.Handler;
import android.util.SparseArray;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: QueuesHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class d0 implements x {
    public final SparseArray<Handler> a = new SparseArray<>();

    @Override // j7.x
    public void c() {
        for (int i = 0; i < this.a.size(); i++) {
            e(this.a.get(this.a.keyAt(i)));
        }
    }

    public final void e(Handler handler) {
        handler.sendEmptyMessage(2);
    }

    public final void f(Handler handler) {
        handler.sendEmptyMessage(3);
    }

    @Override // j7.x
    public boolean a(int i) {
        return this.a.get(i) != null;
    }

    @Override // j7.x
    public int b() {
        return this.a.size();
    }

    @Override // j7.x
    public void d(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            f(this.a.get(it.next().intValue()));
        }
    }
}
