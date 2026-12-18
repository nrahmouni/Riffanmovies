package wm;

import java.util.ArrayDeque;
import java.util.Queue;
import wm.h;

/* JADX INFO: compiled from: BaseKeyPool.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class c<T extends h> {
    public final Queue<T> a = b(20);

    public abstract T a();

    public static <T> Queue<T> b(int i) {
        return new ArrayDeque(i);
    }

    public T c() {
        T tPoll = this.a.poll();
        return tPoll == null ? (T) a() : tPoll;
    }

    public void d(T t) {
        if (this.a.size() < 20) {
            this.a.offer(t);
        }
    }
}
