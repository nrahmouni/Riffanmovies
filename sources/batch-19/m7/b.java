package m7;

import android.database.sqlite.SQLiteFullException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;
import t7.d;
import t7.e;
import t7.f;

/* JADX INFO: compiled from: DownloadStatusCallback.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class b implements Handler.Callback {
    public final FileDownloadModel a;
    public final a c;
    public final int d;
    public final int e;
    public final int f;
    public long g;
    public Handler h;
    public HandlerThread i;
    public volatile Thread k;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f41j = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile long f42l = 0L;
    public final AtomicLong m = new AtomicLong();
    public final AtomicBoolean n = new AtomicBoolean(false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AtomicBoolean f43o = new AtomicBoolean(false);
    public final AtomicBoolean p = new AtomicBoolean(true);
    public final l7.a b = m7.a.j().f();

    /* JADX INFO: compiled from: DownloadStatusCallback.java */
    public static class a {
        public boolean a;
        public Exception b;
        public int c;

        public Exception a() {
            return this.b;
        }

        public int b() {
            return this.c;
        }

        public boolean c() {
            return this.a;
        }

        public void d(Exception exc) {
            this.b = exc;
        }

        public void e(boolean z) {
            this.a = z;
        }

        public void f(int i) {
            this.c = i;
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        this.f41j = true;
        int i = message.what;
        try {
            if (i == 3) {
                g();
            } else if (i == 5) {
                h((Exception) message.obj, message.arg1);
            }
            this.f41j = false;
            if (this.k != null) {
                LockSupport.unpark(this.k);
            }
            return true;
        } catch (Throwable th) {
            this.f41j = false;
            if (this.k != null) {
                LockSupport.unpark(this.k);
            }
            throw th;
        }
    }

    public final void v(byte b) {
        if (b != -2) {
            p7.c.a().b(com.liulishuo.filedownloader.message.a.d(b, this.a, this.c));
        } else if (d.a) {
            d.a(this, "High concurrent cause, Already paused and we don't need to call-back to Task in here, %d", Integer.valueOf(this.a.e()));
        }
    }

    public final synchronized void x(Message message) {
        if (!this.i.isAlive()) {
            if (d.a) {
                d.a(this, "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.", Integer.valueOf(message.what));
            }
            return;
        }
        try {
            this.h.sendMessage(message);
        } catch (IllegalStateException e) {
            if (this.i.isAlive()) {
                throw e;
            }
            if (d.a) {
                d.a(this, "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.", Integer.valueOf(message.what));
            }
        }
    }

    public static long a(long j2, long j4) {
        if (j4 <= 0) {
            return -1L;
        }
        if (j2 == -1) {
            return 1L;
        }
        long j5 = j2 / j4;
        if (j5 <= 0) {
            return 1L;
        }
        return j5;
    }

    public void b() {
        Handler handler = this.h;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.i.quit();
            this.k = Thread.currentThread();
            while (this.f41j) {
                LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(100L));
            }
            this.k = null;
        }
    }

    public final Exception c(Exception exc) {
        long length;
        String strJ = this.a.j();
        if ((!this.a.n() && !e.a().f) || !(exc instanceof IOException) || !new File(strJ).exists()) {
            return exc;
        }
        long jX = f.x(strJ);
        if (jX > 4096) {
            return exc;
        }
        File file = new File(strJ);
        if (file.exists()) {
            length = file.length();
        } else {
            d.c(this, exc, "Exception with: free space isn't enough, and the target file not exist.", new Object[0]);
            length = 0;
        }
        return new FileDownloadOutOfSpaceException(jX, 4096L, length, exc);
    }

    public final void f() {
        this.a.y((byte) -2);
        this.b.o(this.a.e(), this.a.g());
        v((byte) -2);
    }

    public final void g() {
        if (this.a.g() == this.a.k()) {
            this.b.j(this.a.e(), this.a.g());
            return;
        }
        if (this.f43o.compareAndSet(true, false)) {
            if (d.a) {
                d.e(this, "handleProgress update model's status with progress", new Object[0]);
            }
            this.a.y((byte) 3);
        }
        if (this.n.compareAndSet(true, false)) {
            if (d.a) {
                d.e(this, "handleProgress notify user progress status", new Object[0]);
            }
            v((byte) 3);
        }
    }

    public final void i(SQLiteFullException sQLiteFullException) {
        int iE = this.a.e();
        if (d.a) {
            d.a(this, "the data of the task[%d] is dirty, because the SQLite full exception[%s], so remove it from the database directly.", Integer.valueOf(iE), sQLiteFullException.toString());
        }
        this.a.t(sQLiteFullException.toString());
        this.a.y((byte) -1);
        this.b.remove(iE);
        this.b.d(iE);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a */
    public final void j(long j2) {
        boolean z;
        if (this.p.compareAndSet(true, false)) {
            z = true;
        } else {
            long j4 = j2 - this.f42l;
            if (this.g == -1 || this.m.get() < this.g || j4 < this.e) {
                z = false;
            } else {
                z = true;
            }
        }
        if (z && this.n.compareAndSet(false, true)) {
            if (d.a) {
                d.e(this, "inspectNeedCallbackToUser need callback to user", new Object[0]);
            }
            this.f42l = j2;
            this.m.set(0L);
        }
    }

    public final boolean k() {
        if (this.a.n()) {
            FileDownloadModel fileDownloadModel = this.a;
            fileDownloadModel.z(fileDownloadModel.g());
        } else if (this.a.g() != this.a.k()) {
            o(new FileDownloadGiveUpRetryException(f.o("sofar[%d] not equal total[%d]", Long.valueOf(this.a.g()), Long.valueOf(this.a.k()))));
            return true;
        }
        return false;
    }

    public boolean l() {
        HandlerThread handlerThread = this.i;
        return handlerThread != null && handlerThread.isAlive();
    }

    public void n(boolean z, long j2, String str, String str2) throws IllegalArgumentException {
        String strB = this.a.b();
        if (strB != null && !strB.equals(str)) {
            throw new IllegalArgumentException(f.o("callback onConnected must with precondition succeed, but the etag is changes(%s != %s)", str, strB));
        }
        this.c.e(z);
        this.a.y((byte) 2);
        this.a.z(j2);
        this.a.s(str);
        this.a.u(str2);
        this.b.k(this.a.e(), j2, str, str2);
        v((byte) 2);
        this.g = a(j2, this.f);
        this.f43o.compareAndSet(false, true);
    }

    public void p() {
        HandlerThread handlerThread = new HandlerThread("source-status-callback");
        this.i = handlerThread;
        handlerThread.start();
        this.h = new Handler(this.i.getLooper(), this);
    }

    public void r() {
        this.a.y((byte) 1);
        this.b.e(this.a.e());
        v((byte) 1);
    }

    public void s(long j2) {
        this.m.addAndGet(j2);
        this.a.m(j2);
        j(SystemClock.elapsedRealtime());
        if (this.h == null) {
            g();
        } else if (this.n.get()) {
            x(this.h.obtainMessage(3));
        }
    }

    public void t(Exception exc, int i) {
        this.m.set(0L);
        Handler handler = this.h;
        if (handler == null) {
            h(exc, i);
        } else {
            x(handler.obtainMessage(5, i, 0, exc));
        }
    }

    public void u() {
        this.a.y((byte) 6);
        v((byte) 6);
        this.b.h(this.a.e());
    }

    public final void w() throws Throwable {
        Throwable th;
        boolean z;
        String strJ = this.a.j();
        String strI = this.a.i();
        File file = new File(strJ);
        try {
            File file2 = new File(strI);
            if (file2.exists()) {
                long length = file2.length();
                if (!file2.delete()) {
                    throw new IOException(f.o("Can't delete the old file([%s], [%d]), so can't replace it with the new downloaded one.", strI, Long.valueOf(length)));
                }
                d.i(this, "The target file([%s], [%d]) will be replaced with the new downloaded file[%d]", strI, Long.valueOf(length), Long.valueOf(file.length()));
            }
            z = !file.renameTo(file2);
            if (!z) {
                if (z && file.exists() && !file.delete()) {
                    d.i(this, "delete the temp file(%s) failed, on completed downloading.", strJ);
                    return;
                }
                return;
            }
            try {
                throw new IOException(f.o("Can't rename the  temp downloaded file(%s) to the target file(%s)", strJ, strI));
            } catch (Throwable th2) {
                th = th2;
                if (z && file.exists() && !file.delete()) {
                    d.i(this, "delete the temp file(%s) failed, on completed downloading.", strJ);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            z = true;
        }
    }

    public b(FileDownloadModel fileDownloadModel, int i, int i2, int i3) {
        this.a = fileDownloadModel;
        this.e = i2 < 5 ? 5 : i2;
        this.f = i3;
        this.c = new a();
        this.d = i;
    }

    public final void d() throws Throwable {
        w();
        this.a.y((byte) -3);
        this.b.g(this.a.e(), this.a.k());
        this.b.d(this.a.e());
        v((byte) -3);
        if (e.a().g) {
            r7.f.a(this.a);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class c5g5rj.w888ba$agw53h
    	at c5g5rj.w888ba.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:17)
    	at usa6cy.vk34n7.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
    	at rk6g8a.aq9rv5.ur5k65(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
    	at hxx7mf.aq9rv5.apply(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:32)
     */
    public final void e(Exception exc) {
        SQLiteFullException sQLiteFullException;
        Exception excC = c(exc);
        if (excC instanceof SQLiteFullException) {
            i((SQLiteFullException) excC);
            sQLiteFullException = excC;
        } else {
            try {
                this.a.y((byte) -1);
                this.a.t(exc.toString());
                this.b.i(this.a.e(), excC, this.a.g());
                sQLiteFullException = excC;
            } catch (SQLiteFullException e) {
                SQLiteFullException sQLiteFullException2 = e;
                i(sQLiteFullException2);
                sQLiteFullException = sQLiteFullException2;
            }
        }
        this.c.d(sQLiteFullException);
        v((byte) -1);
    }

    public final void h(Exception exc, int i) {
        Exception excC = c(exc);
        this.c.d(excC);
        this.c.f(this.d - i);
        this.a.y((byte) 5);
        this.a.t(excC.toString());
        this.b.a(this.a.e(), excC);
        v((byte) 5);
    }

    public void m() throws Throwable {
        if (k()) {
            return;
        }
        d();
    }

    public void o(Exception exc) {
        e(exc);
    }

    public void q() {
        f();
    }
}
