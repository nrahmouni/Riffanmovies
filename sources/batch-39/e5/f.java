package e5;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: EventDispatcher.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f<T> {
    public final CopyOnWriteArrayList<b<T>> a = new CopyOnWriteArrayList<>();

    /* JADX INFO: compiled from: EventDispatcher.java */
    public interface a<T> {
        void a(T t);
    }

    /* JADX INFO: compiled from: EventDispatcher.java */
    public static final class b<T> {
        public final Handler a;
        public final T b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f58c;

        public void e() {
            this.f58c = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(a aVar) {
            if (this.f58c) {
                return;
            }
            aVar.a(this.b);
        }

        public void c(a<T> aVar) {
            this.a.post(new g(this, aVar));
        }

        public b(Handler handler, T t) {
            this.a = handler;
            this.b = t;
        }
    }

    public void a(Handler handler, T t) {
        e5.a.a((handler == null || t == null) ? false : true);
        c(t);
        this.a.add(new b<>(handler, t));
    }

    public void b(a<T> aVar) {
        Iterator<b<T>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().c(aVar);
        }
    }

    public void c(T t) {
        for (b<T> bVar : this.a) {
            if (bVar.b == t) {
                bVar.e();
                this.a.remove(bVar);
            }
        }
    }
}
