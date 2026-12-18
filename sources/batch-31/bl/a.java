package bl;

import il.g;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;
import javax.enterprise.inject.Alternative;
import jm.i;
import jm.o;
import jm.p;
import jm.q;
import jm.r;
import lm.e;
import lm.f;
import lm.h;
import lm.l;
import ql.j;
import ql.k;
import ul.s;

/* JADX INFO: compiled from: DefaultUpnpServiceConfiguration.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@Alternative
public class a implements c {
    public static Logger i = Logger.getLogger(a.class.getName());
    public final int a;
    public final ExecutorService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final lm.d f35c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f36d;
    public final e e;
    public final gl.a f;
    public final gl.c g;
    public final g h;

    /* JADX INFO: renamed from: bl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultUpnpServiceConfiguration.java */
    public static class C0003a extends ThreadPoolExecutor {
        public C0003a() {
            this(new b(), new C0004a());
        }

        /* JADX INFO: renamed from: bl.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DefaultUpnpServiceConfiguration.java */
        public class C0004a extends ThreadPoolExecutor.DiscardPolicy {
            @Override // java.util.concurrent.ThreadPoolExecutor.DiscardPolicy, java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                a.i.info("Thread pool rejected execution of " + runnable.getClass());
                super.rejectedExecution(runnable, threadPoolExecutor);
            }
        }

        public C0003a(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
            super(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory, rejectedExecutionHandler);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(Runnable runnable, Throwable th) {
            super.afterExecute(runnable, th);
            if (th != null) {
                Throwable thA = om.a.a(th);
                if (!(thA instanceof InterruptedException)) {
                    a.i.warning("Thread terminated " + runnable + " abruptly with exception: " + th);
                    Logger logger = a.i;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Root cause: ");
                    sb.append(thA);
                    logger.warning(sb.toString());
                }
            }
        }
    }

    /* JADX INFO: compiled from: DefaultUpnpServiceConfiguration.java */
    public static class b implements ThreadFactory {
        public final ThreadGroup a;
        public final AtomicInteger b = new AtomicInteger(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f37c = "cling-";

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.a, runnable, "cling-" + this.b.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }

        public b() {
            ThreadGroup threadGroup;
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.a = threadGroup;
        }
    }

    public a() {
        this(0);
    }

    public int a() {
        return 1000;
    }

    public ll.c f(j jVar) {
        return null;
    }

    public ll.c g(k kVar) {
        return null;
    }

    public int m() {
        return 0;
    }

    public s[] q() {
        return new s[0];
    }

    public boolean u() {
        return false;
    }

    public Integer x() {
        return null;
    }

    public a(int i2) {
        this(i2, true);
    }

    public ExecutorService A() {
        return new C0003a();
    }

    public gl.a B() {
        return new gl.d();
    }

    public e C() {
        return new jm.g();
    }

    public g D() {
        return new g();
    }

    public lm.g E(int i2) {
        return new jm.j(i2);
    }

    public h F() {
        return new o();
    }

    public gl.c G() {
        return new gl.e();
    }

    public ExecutorService H() {
        return this.b;
    }

    public l b(lm.g gVar) {
        return new jm.s(new r(gVar.e()));
    }

    public lm.j c() {
        return new q(new p(j()));
    }

    public gl.c d() {
        return this.g;
    }

    public lm.g e() {
        return E(this.a);
    }

    public g getNamespace() {
        return this.h;
    }

    public h k() {
        return this.f36d;
    }

    public gl.a l() {
        return this.f;
    }

    public lm.d o() {
        return this.f35c;
    }

    public e r() {
        return this.e;
    }

    public f s(lm.g gVar) {
        return new i(new jm.h(gVar.d(), gVar.g()));
    }

    public void shutdown() {
        i.fine("Shutting down default executor service");
        H().shutdownNow();
    }

    public lm.c v(lm.g gVar) {
        return new jm.d(new jm.c());
    }

    public lm.d z() {
        return new jm.e();
    }

    public a(int i2, boolean z) {
        if (z && il.f.a) {
            throw new Error("Unsupported runtime environment, use org.fourthline.cling.android.AndroidUpnpServiceConfiguration");
        }
        this.a = i2;
        this.b = A();
        this.f35c = z();
        this.f36d = F();
        this.e = C();
        this.f = B();
        this.g = G();
        this.h = D();
    }

    public Executor h() {
        return H();
    }

    public Executor i() {
        return H();
    }

    public ExecutorService j() {
        return H();
    }

    public Executor n() {
        return H();
    }

    public Executor p() {
        return H();
    }

    public Executor t() {
        return H();
    }

    public ExecutorService w() {
        return H();
    }
}
