package sg.bigo.ads.common.g.a;

import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import sg.bigo.ads.common.n.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c {
    public final LinkedList<Runnable> a = new LinkedList<>();
    public final Object b = new Object();
    public final e c;

    /* JADX INFO: renamed from: sg.bigo.ads.common.g.a.c$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public final /* synthetic */ a a;
        public final /* synthetic */ Runnable b;

        public AnonymousClass1(a aVar, Runnable runnable) {
            this.a = aVar;
            this.b = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.run();
            this.b.run();
            synchronized (c.this.b) {
                c.this.a.remove(this.b);
            }
        }
    }

    public static class a implements Runnable {
        public final CountDownLatch a = new CountDownLatch(1);
        public Runnable b = new Runnable() { // from class: sg.bigo.ads.common.g.a.c.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    a.this.a.await();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        };
        private final Runnable c;

        public a(Runnable runnable) {
            this.c = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.c.run();
            this.a.countDown();
        }
    }

    public c() {
        e eVar = new e("Waitable", 1, 1);
        this.c = eVar;
        eVar.allowCoreThreadTimeOut(true);
    }
}
