package pg;

import fg.r;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: BlockingBaseObserver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class c<T> extends CountDownLatch implements r<T>, jg.b {
    public T a;
    public Throwable b;
    public jg.b c;
    public volatile boolean d;

    public c() {
        super(1);
    }

    public final void dispose() {
        this.d = true;
        jg.b bVar = this.c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public final boolean isDisposed() {
        return this.d;
    }

    public final void onSubscribe(jg.b bVar) {
        this.c = bVar;
        if (this.d) {
            bVar.dispose();
        }
    }

    public final T a() {
        if (getCount() != 0) {
            try {
                yg.c.b();
                await();
            } catch (InterruptedException e) {
                dispose();
                throw ExceptionHelper.d(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return this.a;
        }
        throw ExceptionHelper.d(th);
    }

    public final void onComplete() {
        countDown();
    }
}
