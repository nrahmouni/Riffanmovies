package h8;

import java.util.LinkedList;

/* JADX INFO: compiled from: ObjectPools.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a<T> {
    public final LinkedList<T> a = new LinkedList<>();

    public T a() {
        return this.a.poll();
    }

    public void b() {
        this.a.clear();
    }

    public final boolean c(T t) {
        return this.a.contains(t);
    }

    public boolean d(T t) {
        if (c(t)) {
            return false;
        }
        return this.a.add(t);
    }
}
