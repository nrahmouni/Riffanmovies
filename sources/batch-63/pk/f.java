package pk;

import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import javax.servlet.ServletException;
import nk.i;
import nk.n;
import nk.p;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.MultiException;

/* JADX INFO: compiled from: HandlerCollection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class f extends b {
    public final boolean o;
    public volatile i[] p;
    public boolean q;

    /* JADX INFO: compiled from: HandlerCollection.java */
    public class a implements Runnable {
        public final /* synthetic */ ClassLoader a;
        public final /* synthetic */ int b;
        public final /* synthetic */ MultiException c;
        public final /* synthetic */ CountDownLatch d;

        public a(ClassLoader classLoader, int i, MultiException multiException, CountDownLatch countDownLatch) {
            this.a = classLoader;
            this.b = i;
            this.c = multiException;
            this.d = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            try {
                Thread.currentThread().setContextClassLoader(this.a);
                f.this.p[this.b].start();
            } catch (Throwable th) {
                try {
                    this.c.add(th);
                } finally {
                    Thread.currentThread().setContextClassLoader(contextClassLoader);
                    this.d.countDown();
                }
            }
        }
    }

    public f() {
        this.q = false;
        this.o = false;
    }

    public void C0(i[] iVarArr) {
        if (!this.o && isStarted()) {
            throw new IllegalStateException("STARTED");
        }
        i[] iVarArr2 = this.p == null ? null : (i[]) this.p.clone();
        this.p = iVarArr;
        p pVarB = b();
        MultiException multiException = new MultiException();
        for (int i = 0; iVarArr != null && i < iVarArr.length; i++) {
            if (iVarArr[i].b() != pVarB) {
                iVarArr[i].d(pVarB);
            }
        }
        if (b() != null) {
            b().E0().update(this, iVarArr2, iVarArr, "handler");
        }
        for (int i2 = 0; iVarArr2 != null && i2 < iVarArr2.length; i2++) {
            i iVar = iVarArr2[i2];
            if (iVar != null) {
                try {
                    if (iVar.isStarted()) {
                        iVarArr2[i2].stop();
                    }
                } catch (Throwable th) {
                    multiException.add(th);
                }
            }
        }
        multiException.ifExceptionThrowRuntime();
    }

    public void L(String str, n nVar, hh.a aVar, hh.c cVar) throws ServletException, IOException {
        if (this.p == null || !isStarted()) {
            return;
        }
        MultiException multiException = null;
        for (int i = 0; i < this.p.length; i++) {
            try {
                this.p[i].L(str, nVar, aVar, cVar);
            } catch (IOException e) {
                throw e;
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception e3) {
                if (multiException == null) {
                    multiException = new MultiException();
                }
                multiException.add(e3);
            }
        }
        if (multiException != null) {
            if (multiException.size() != 1) {
                throw new ServletException(multiException);
            }
            throw new ServletException(multiException.getThrowable(0));
        }
    }

    @Override // nk.j
    public i[] P() {
        return this.p;
    }

    @Override // pk.a
    public void d0() throws Exception {
        MultiException multiException = new MultiException();
        if (this.p != null) {
            if (this.q) {
                CountDownLatch countDownLatch = new CountDownLatch(this.p.length);
                ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                for (int i = 0; i < this.p.length; i++) {
                    b().J0().a0(new a(contextClassLoader, i, multiException, countDownLatch));
                }
                countDownLatch.await();
            } else {
                for (int i2 = 0; i2 < this.p.length; i2++) {
                    try {
                        this.p[i2].start();
                    } catch (Throwable th) {
                        multiException.add(th);
                    }
                }
            }
        }
        super.d0();
        multiException.ifExceptionThrow();
    }

    @Override // pk.a
    public void e0() throws Exception {
        MultiException multiException = new MultiException();
        try {
            super.e0();
        } catch (Throwable th) {
            multiException.add(th);
        }
        if (this.p != null) {
            int length = this.p.length;
            while (true) {
                int i = length - 1;
                if (length <= 0) {
                    break;
                }
                try {
                    this.p[i].stop();
                } catch (Throwable th2) {
                    multiException.add(th2);
                }
                length = i;
            }
        }
        multiException.ifExceptionThrow();
    }

    public void B0(i iVar) {
        C0((i[]) LazyList.addToArray(P(), iVar, i.class));
    }

    @Override // pk.a, nk.i
    public void d(p pVar) {
        if (!isStarted()) {
            p pVarB = b();
            super.d(pVar);
            i[] iVarArrP = P();
            for (int i = 0; iVarArrP != null && i < iVarArrP.length; i++) {
                iVarArrP[i].d(pVar);
            }
            if (pVar != null && pVar != pVarB) {
                pVar.E0().update(this, null, this.p, "handler");
                return;
            }
            return;
        }
        throw new IllegalStateException("STARTED");
    }

    @Override // pk.a, nk.i
    public void destroy() {
        if (isStopped()) {
            i[] iVarArrP = p();
            C0(null);
            for (i iVar : iVarArrP) {
                iVar.destroy();
            }
            super.destroy();
            return;
        }
        throw new IllegalStateException("!STOPPED");
    }

    @Override // pk.b
    public Object x0(Object obj, Class cls) {
        i[] iVarArrP = P();
        for (int i = 0; iVarArrP != null && i < iVarArrP.length; i++) {
            obj = y0(iVarArrP[i], obj, cls);
        }
        return obj;
    }

    public f(boolean z) {
        this.q = false;
        this.o = z;
    }
}
