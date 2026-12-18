package com.mbridge.msdk.thrid.okhttp;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: RealCall.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class v implements d {
    public final t a;
    public final com.mbridge.msdk.thrid.okhttp.internal.http.j b;
    public final com.mbridge.msdk.thrid.okio.a c;
    private n d;
    public final w e;
    public final boolean f;
    private boolean g;

    /* JADX INFO: compiled from: RealCall.java */
    public class a extends com.mbridge.msdk.thrid.okio.a {
        public a() {
        }

        public void j() {
            v.this.cancel();
        }
    }

    /* JADX INFO: compiled from: RealCall.java */
    public final class b extends com.mbridge.msdk.thrid.okhttp.internal.b {
        public static final /* synthetic */ boolean c = true;
        public final /* synthetic */ v b;

        public void a(ExecutorService executorService) {
            if (!c && Thread.holdsLock(this.b.a.j())) {
                throw new AssertionError();
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    this.b.d.callFailed(this.b, interruptedIOException);
                    throw null;
                }
            } catch (Throwable th) {
                this.b.a.j().a(this);
                throw th;
            }
        }

        public void b() {
            this.b.c.h();
            boolean z = false;
            try {
                try {
                    try {
                        this.b.c();
                        z = true;
                        throw null;
                    } catch (Throwable th) {
                        this.b.cancel();
                        if (z) {
                            throw th;
                        }
                        new IOException("canceled due to " + th);
                        throw null;
                    }
                } catch (IOException e) {
                    this.b.d.callFailed(this.b, this.b.a(e));
                    throw null;
                }
            } catch (Throwable th2) {
                this.b.a.j().a(this);
                throw th2;
            }
        }

        public v c() {
            return this.b;
        }

        public String d() {
            return this.b.e.g().g();
        }
    }

    public y d() throws IOException {
        synchronized (this) {
            if (this.g) {
                throw new IllegalStateException("Already Executed");
            }
            this.g = true;
        }
        a();
        this.c.h();
        this.d.callStart(this);
        try {
            try {
                this.a.j().a(this);
                y yVarC = c();
                if (yVarC == null) {
                    throw new IOException("Canceled");
                }
                this.a.j().b(this);
                return yVarC;
            } catch (IOException e) {
                IOException iOExceptionA = a(e);
                this.d.callFailed(this, iOExceptionA);
                throw iOExceptionA;
            }
        } catch (Throwable th) {
            this.a.j().b(this);
            throw th;
        }
        this.a.j().b(this);
        throw th;
    }

    public static v a(t tVar, w wVar, boolean z) {
        v vVar = new v(tVar, wVar, z);
        vVar.d = tVar.l().a(vVar);
        return vVar;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public v clone() {
        return a(this.a, this.e, this.f);
    }

    public y c() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.a.p());
        arrayList.add(this.b);
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.http.a(this.a.i()));
        this.a.q();
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.cache.a(null));
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.connection.a(this.a));
        if (!this.f) {
            arrayList.addAll(this.a.r());
        }
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.http.b(this.f));
        y yVarA = new com.mbridge.msdk.thrid.okhttp.internal.http.g(arrayList, null, null, null, 0, this.e, this, this.d, this.a.e(), this.a.y(), this.a.C()).a(this.e);
        if (!this.b.b()) {
            return yVarA;
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(yVarA);
        throw new IOException("Canceled");
    }

    public void cancel() {
        this.b.a();
    }

    public boolean h() {
        return this.b.b();
    }

    private v(t tVar, w wVar, boolean z) {
        this.a = tVar;
        this.e = wVar;
        this.f = z;
        this.b = new com.mbridge.msdk.thrid.okhttp.internal.http.j(tVar, z);
        a aVar = new a();
        this.c = aVar;
        aVar.a(tVar.b(), TimeUnit.MILLISECONDS);
    }

    public IOException a(IOException iOException) {
        if (!this.c.i()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    private void a() {
        this.b.a(com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a("response.body().close()"));
    }
}
