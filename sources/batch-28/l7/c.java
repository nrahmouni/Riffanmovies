package l7;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;
import t7.f;

/* JADX INFO: compiled from: RemitDatabase.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class c implements l7.a {
    public Handler c;
    public volatile Thread g;
    public final List<Integer> e = new ArrayList();
    public AtomicInteger f = new AtomicInteger();
    public final b a = new b();
    public final d b = new d();
    public final long d = t7.e.a().b;

    /* JADX INFO: compiled from: RemitDatabase.java */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                if (c.this.g != null) {
                    LockSupport.unpark(c.this.g);
                    c.this.g = null;
                }
                return false;
            }
            try {
                c.this.f.set(i);
                c.this.x(i);
                c.this.e.add(Integer.valueOf(i));
                return false;
            } finally {
                c.this.f.set(0);
                if (c.this.g != null) {
                    LockSupport.unpark(c.this.g);
                    c.this.g = null;
                }
            }
        }
    }

    public void b(int i, String str, long j, long j2, int i2) {
        this.a.b(i, str, j, j2, i2);
        if (w(i)) {
            return;
        }
        this.b.b(i, str, j, j2, i2);
    }

    public void a(int i, Throwable th) {
        this.a.a(i, th);
        if (w(i)) {
            return;
        }
        this.b.a(i, th);
    }

    public void c(int i, int i2, long j) {
        this.a.c(i, i2, j);
        if (w(i)) {
            return;
        }
        this.b.c(i, i2, j);
    }

    public void clear() {
        this.a.clear();
        this.b.clear();
    }

    public void d(int i) {
        this.a.d(i);
        if (w(i)) {
            return;
        }
        this.b.d(i);
    }

    public void e(int i) {
        this.a.e(i);
        if (w(i)) {
            return;
        }
        this.b.e(i);
    }

    public l7.a.a f() {
        d dVar = this.b;
        b bVar = this.a;
        return dVar.t(bVar.a, bVar.b);
    }

    public void g(int i, long j) {
        this.a.g(i, j);
        if (w(i)) {
            this.c.removeMessages(i);
            if (this.f.get() == i) {
                this.g = Thread.currentThread();
                this.c.sendEmptyMessage(0);
                LockSupport.park();
                this.b.g(i, j);
            }
        } else {
            this.b.g(i, j);
        }
        this.e.remove(Integer.valueOf(i));
    }

    public void h(int i) {
        this.c.sendEmptyMessageDelayed(i, this.d);
    }

    public void i(int i, Throwable th, long j) {
        this.a.i(i, th, j);
        if (w(i)) {
            v(i);
        }
        this.b.i(i, th, j);
        this.e.remove(Integer.valueOf(i));
    }

    public void insert(FileDownloadModel fileDownloadModel) {
        this.a.insert(fileDownloadModel);
        if (w(fileDownloadModel.e())) {
            return;
        }
        this.b.insert(fileDownloadModel);
    }

    public void j(int i, long j) {
        this.a.j(i, j);
        if (w(i)) {
            return;
        }
        this.b.j(i, j);
    }

    public void k(int i, long j, String str, String str2) {
        this.a.k(i, j, str, str2);
        if (w(i)) {
            return;
        }
        this.b.k(i, j, str, str2);
    }

    public List<q7.a> l(int i) {
        return this.a.l(i);
    }

    public FileDownloadModel m(int i) {
        return this.a.m(i);
    }

    public void n(int i, int i2) {
        this.a.n(i, i2);
        if (w(i)) {
            return;
        }
        this.b.n(i, i2);
    }

    public void o(int i, long j) {
        this.a.o(i, j);
        if (w(i)) {
            v(i);
        }
        this.b.o(i, j);
        this.e.remove(Integer.valueOf(i));
    }

    public void p(q7.a aVar) {
        this.a.p(aVar);
        if (w(aVar.c())) {
            return;
        }
        this.b.p(aVar);
    }

    public boolean remove(int i) {
        this.b.remove(i);
        return this.a.remove(i);
    }

    public void update(FileDownloadModel fileDownloadModel) {
        this.a.update(fileDownloadModel);
        if (w(fileDownloadModel.e())) {
            return;
        }
        this.b.update(fileDownloadModel);
    }

    public final void v(int i) {
        this.c.removeMessages(i);
        if (this.f.get() != i) {
            x(i);
            return;
        }
        this.g = Thread.currentThread();
        this.c.sendEmptyMessage(0);
        LockSupport.park();
    }

    public final boolean w(int i) {
        return !this.e.contains(Integer.valueOf(i));
    }

    public final void x(int i) {
        if (t7.d.a) {
            t7.d.a(this, "sync cache to db %d", new Object[]{Integer.valueOf(i)});
        }
        this.b.update(this.a.m(i));
        List listL = this.a.l(i);
        this.b.d(i);
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            this.b.p((q7.a) it.next());
        }
    }

    public c() {
        HandlerThread handlerThread = new HandlerThread(f.D("RemitHandoverToDB"));
        handlerThread.start();
        this.c = new Handler(handlerThread.getLooper(), new a());
    }
}
