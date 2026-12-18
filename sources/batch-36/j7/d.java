package j7;

import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import java.io.File;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;

/* JADX INFO: compiled from: DownloadTaskHunter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class d implements y, y.b, y.a, j7.a.d {
    public u a;
    public final Object b;
    public final a c;
    public final t f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f106h;
    public long i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f107j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f108k;
    public boolean l;
    public String m;
    public volatile byte d = (byte) 0;
    public Throwable e = null;
    public boolean n = false;

    /* JADX INFO: compiled from: DownloadTaskHunter.java */
    public interface a {
        FileDownloadHeader b();

        j7.a.b h();

        ArrayList<j7.a.a> q();

        void w(String str);
    }

    public MessageSnapshot e(Throwable th) {
        this.d = (byte) -1;
        this.e = th;
        return com.liulishuo.filedownloader.message.a.b(o(), j(), th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void update(MessageSnapshot messageSnapshot) {
        j7.a aVarT = this.c.h().t();
        byte status = messageSnapshot.getStatus();
        this.d = status;
        this.f108k = messageSnapshot.l();
        if (status == -4) {
            this.f.reset();
            int iC = h.e().c(aVarT.getId());
            if (iC + ((iC > 1 || !aVarT.B()) ? 0 : h.e().c(t7.f.r(aVarT.getUrl(), aVarT.E()))) <= 1) {
                byte bC = n.f().c(aVarT.getId());
                t7.d.i(this, "warn, but no mListener to receive, switch to pending %d %d", new Object[]{Integer.valueOf(aVarT.getId()), Integer.valueOf(bC)});
                if (q7.b.a(bC)) {
                    this.d = (byte) 1;
                    this.i = messageSnapshot.g();
                    long jF = messageSnapshot.f();
                    this.f106h = jF;
                    this.f.b(jF);
                    this.a.a(((MessageSnapshot.b) messageSnapshot).a());
                    return;
                }
            }
            h.e().h(this.c.h(), messageSnapshot);
            return;
        }
        if (status == -3) {
            this.n = messageSnapshot.n();
            this.f106h = messageSnapshot.g();
            this.i = messageSnapshot.g();
            h.e().h(this.c.h(), messageSnapshot);
            return;
        }
        if (status == -1) {
            this.e = messageSnapshot.k();
            this.f106h = messageSnapshot.f();
            h.e().h(this.c.h(), messageSnapshot);
            return;
        }
        if (status == 1) {
            this.f106h = messageSnapshot.f();
            this.i = messageSnapshot.g();
            this.a.a(messageSnapshot);
            return;
        }
        if (status == 2) {
            this.i = messageSnapshot.g();
            this.l = messageSnapshot.m();
            this.m = messageSnapshot.c();
            String strD = messageSnapshot.d();
            if (strD != null) {
                if (aVarT.n() != null) {
                    t7.d.i(this, "already has mFilename[%s], but assign mFilename[%s] again", new Object[]{aVarT.n(), strD});
                }
                this.c.w(strD);
            }
            this.f.b(this.f106h);
            this.a.j(messageSnapshot);
            return;
        }
        if (status == 3) {
            this.f106h = messageSnapshot.f();
            this.f.update(messageSnapshot.f());
            this.a.d(messageSnapshot);
        } else if (status != 5) {
            if (status != 6) {
                return;
            }
            this.a.b(messageSnapshot);
        } else {
            this.f106h = messageSnapshot.f();
            this.e = messageSnapshot.k();
            this.f107j = messageSnapshot.h();
            this.f.reset();
            this.a.i(messageSnapshot);
        }
    }

    public Throwable a() {
        return this.e;
    }

    public u b() {
        return this.a;
    }

    public void c(int i) {
        this.f105g.c(i);
    }

    public int d() {
        return this.f107j;
    }

    public void f() {
        boolean z;
        synchronized (this.b) {
            if (this.d != 0) {
                t7.d.i(this, "High concurrent cause, this task %d will not input to launch pool, because of the status isn't idle : %d", new Object[]{Integer.valueOf(o()), Byte.valueOf(this.d)});
                return;
            }
            this.d = (byte) 10;
            j7.a.b bVarH = this.c.h();
            j7.a aVarT = bVarH.t();
            if (l.b()) {
                l.a().d(aVarT);
            }
            if (t7.d.a) {
                t7.d.h(this, "call start Url[%s], Path[%s] Listener[%s], Tag[%s]", new Object[]{aVarT.getUrl(), aVarT.getPath(), aVarT.getListener(), aVarT.getTag()});
            }
            try {
                p();
                z = true;
            } catch (Throwable th) {
                h.e().a(bVarH);
                h.e().h(bVarH, e(th));
                z = false;
            }
            if (z) {
                q.a().b(this);
            }
            if (t7.d.a) {
                t7.d.h(this, "the task[%d] has been into the launch pool.", new Object[]{Integer.valueOf(o())});
            }
        }
    }

    public void free() {
        if (t7.d.a) {
            t7.d.a(this, "free the task %d, when the status is %d", new Object[]{Integer.valueOf(o()), Byte.valueOf(this.d)});
        }
        this.d = (byte) 0;
    }

    public byte getStatus() {
        return this.d;
    }

    public void h() {
        j7.a aVarT = this.c.h().t();
        if (l.b()) {
            l.a().c(aVarT);
        }
        if (t7.d.a) {
            t7.d.h(this, "filedownloader:lifecycle:over %s by %d ", new Object[]{toString(), Byte.valueOf(getStatus())});
        }
        this.f.e(this.f106h);
        if (this.c.q() != null) {
            ArrayList arrayList = (ArrayList) this.c.q().clone();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((j7.a.a) arrayList.get(i)).a(aVarT);
            }
        }
        r.c().d().c(this.c.h());
    }

    public long j() {
        return this.f106h;
    }

    public boolean l(MessageSnapshot messageSnapshot) {
        if (!this.c.h().t().B() || messageSnapshot.getStatus() != -4 || getStatus() != 2) {
            return false;
        }
        update(messageSnapshot);
        return true;
    }

    public long m() {
        return this.i;
    }

    public boolean n(MessageSnapshot messageSnapshot) {
        if (!q7.b.d(this.c.h().t())) {
            return false;
        }
        update(messageSnapshot);
        return true;
    }

    public final int o() {
        return this.c.h().t().getId();
    }

    public final void p() throws IOException {
        File file;
        j7.a aVarT = this.c.h().t();
        if (aVarT.getPath() == null) {
            aVarT.D(t7.f.v(aVarT.getUrl()));
            if (t7.d.a) {
                t7.d.a(this, "save Path is null to %s", new Object[]{aVarT.getPath()});
            }
        }
        if (aVarT.B()) {
            file = new File(aVarT.getPath());
        } else {
            String strA = t7.f.A(aVarT.getPath());
            if (strA == null) {
                throw new InvalidParameterException(t7.f.o("the provided mPath[%s] is invalid, can't find its directory", new Object[]{aVarT.getPath()}));
            }
            file = new File(strA);
        }
        if (!file.exists() && !file.mkdirs() && !file.exists()) {
            throw new IOException(t7.f.o("Create parent directory failed, please make sure you have permission to create file or directory on the path: %s", new Object[]{file.getAbsolutePath()}));
        }
    }

    public void start() {
        if (this.d != 10) {
            t7.d.i(this, "High concurrent cause, this task %d will not start, because the of status isn't toLaunchPool: %d", new Object[]{Integer.valueOf(o()), Byte.valueOf(this.d)});
            return;
        }
        j7.a.b bVarH = this.c.h();
        j7.a aVarT = bVarH.t();
        w wVarD = r.c().d();
        try {
            if (wVarD.a(bVarH)) {
                return;
            }
            synchronized (this.b) {
                if (this.d != 10) {
                    t7.d.i(this, "High concurrent cause, this task %d will not start, the status can't assign to toFileDownloadService, because the status isn't toLaunchPool: %d", new Object[]{Integer.valueOf(o()), Byte.valueOf(this.d)});
                    return;
                }
                this.d = (byte) 11;
                h.e().a(bVarH);
                if (t7.c.d(aVarT.getId(), aVarT.E(), aVarT.I(), true)) {
                    return;
                }
                boolean zD = n.f().d(aVarT.getUrl(), aVarT.getPath(), aVarT.B(), aVarT.l(), aVarT.g(), aVarT.j(), aVarT.I(), this.c.b(), aVarT.y());
                if (this.d == -2) {
                    t7.d.i(this, "High concurrent cause, this task %d will be paused,because of the status is paused, so the pause action must be applied", new Object[]{Integer.valueOf(o())});
                    if (zD) {
                        n.f().a(o());
                        return;
                    }
                    return;
                }
                if (zD) {
                    wVarD.c(bVarH);
                    return;
                }
                if (wVarD.a(bVarH)) {
                    return;
                }
                MessageSnapshot messageSnapshotE = e(new RuntimeException("Occur Unknown Error, when request to start maybe some problem in binder, maybe the process was killed in unexpected."));
                if (h.e().g(bVarH)) {
                    wVarD.c(bVarH);
                    h.e().a(bVarH);
                }
                h.e().h(bVarH, messageSnapshotE);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            h.e().h(bVarH, e(th));
        }
    }

    public d(a aVar, Object obj) {
        this.b = obj;
        this.c = aVar;
        b bVar = new b();
        this.f = bVar;
        this.f105g = bVar;
        this.a = new k(aVar.h(), this);
    }

    public void g() {
        if (l.b() && getStatus() == 6) {
            l.a().a(this.c.h().t());
        }
    }

    public boolean i(MessageSnapshot messageSnapshot) {
        if (!q7.b.b(getStatus(), messageSnapshot.getStatus())) {
            if (t7.d.a) {
                t7.d.a(this, "can't update mStatus change by keep ahead, %d, but the current mStatus is %d, %d", new Object[]{Byte.valueOf(this.d), Byte.valueOf(getStatus()), Integer.valueOf(o())});
            }
            return false;
        }
        update(messageSnapshot);
        return true;
    }

    public boolean k(MessageSnapshot messageSnapshot) {
        byte status = getStatus();
        byte status2 = messageSnapshot.getStatus();
        if (-2 == status && q7.b.a(status2)) {
            if (t7.d.a) {
                t7.d.a(this, "High concurrent cause, callback pending, but has already be paused %d", new Object[]{Integer.valueOf(o())});
            }
            return true;
        }
        if (!q7.b.c(status, status2)) {
            if (t7.d.a) {
                t7.d.a(this, "can't update mStatus change by keep flow, %d, but the current mStatus is %d, %d", new Object[]{Byte.valueOf(this.d), Byte.valueOf(getStatus()), Integer.valueOf(o())});
            }
            return false;
        }
        update(messageSnapshot);
        return true;
    }

    public void onBegin() {
        if (l.b()) {
            l.a().b(this.c.h().t());
        }
        if (t7.d.a) {
            t7.d.h(this, "filedownloader:lifecycle:start %s by %d ", new Object[]{toString(), Byte.valueOf(getStatus())});
        }
    }
}
