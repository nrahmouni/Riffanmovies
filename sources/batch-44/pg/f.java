package pg;

import fg.u;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: BlockingMultiObserver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f<T> extends CountDownLatch implements u<T>, fg.b, fg.h<T> {
    public T a;
    public Throwable b;
    public jg.b c;
    public volatile boolean d;

    public f() {
        super(1);
    }

    public void b() {
        this.d = true;
        jg.b bVar = this.c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public void onError(Throwable th) {
        this.b = th;
        countDown();
    }

    public void onSubscribe(jg.b bVar) {
        this.c = bVar;
        if (this.d) {
            bVar.dispose();
        }
    }

    public void onSuccess(T t) {
        this.a = t;
        countDown();
    }

    public T a() {
        if (getCount() != 0) {
            try {
                yg.c.b();
                await();
            } catch (InterruptedException e) {
                b();
                throw ExceptionHelper.d(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return this.a;
        }
        throw ExceptionHelper.d(th);
    }

    public void onComplete() {
        countDown();
    }
}
