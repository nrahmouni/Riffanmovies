package j7;

import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: LostServiceConnectedHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a0 extends e implements w {
    public final ArrayList<a.b> b = new ArrayList<>();

    @Override // j7.w
    public boolean b(a.b bVar) {
        return !this.b.isEmpty() && this.b.contains(bVar);
    }

    @Override // j7.w
    public void c(a.b bVar) {
        if (this.b.isEmpty()) {
            return;
        }
        synchronized (this.b) {
            this.b.remove(bVar);
        }
    }

    @Override // j7.w
    public boolean a(a.b bVar) {
        if (!r.c().f()) {
            synchronized (this.b) {
                if (!r.c().f()) {
                    if (t7.d.a) {
                        t7.d.a(this, "Waiting for connecting with the downloader service... %d", new Object[]{Integer.valueOf(bVar.t().getId())});
                    }
                    n.f().o(t7.c.a());
                    if (!this.b.contains(bVar)) {
                        bVar.free();
                        this.b.add(bVar);
                    }
                    return true;
                }
            }
        }
        c(bVar);
        return false;
    }

    public void e() {
        x xVarE = r.c().e();
        if (t7.d.a) {
            t7.d.a(this, "The downloader service is connected.", new Object[0]);
        }
        synchronized (this.b) {
            List<a.b> list = (List) this.b.clone();
            this.b.clear();
            ArrayList arrayList = new ArrayList(xVarE.b());
            for (a.b bVar : list) {
                int iE = bVar.e();
                if (xVarE.a(iE)) {
                    bVar.t().f().a();
                    if (!arrayList.contains(Integer.valueOf(iE))) {
                        arrayList.add(Integer.valueOf(iE));
                    }
                } else {
                    bVar.o();
                }
            }
            xVarE.d(arrayList);
        }
    }

    public void f() {
        if (g() == DownloadServiceConnectChangedEvent.ConnectStatus.lost) {
            x xVarE = r.c().e();
            if (t7.d.a) {
                t7.d.a(this, "lost the connection to the file download service, and current active task size is %d", new Object[]{Integer.valueOf(h.e().i())});
            }
            if (h.e().i() > 0) {
                synchronized (this.b) {
                    h.e().d(this.b);
                    Iterator<a.b> it = this.b.iterator();
                    while (it.hasNext()) {
                        it.next().free();
                    }
                    xVarE.c();
                }
                try {
                    r.c().bindService();
                    return;
                } catch (IllegalStateException unused) {
                    t7.d.i(this, "restart service failed, you may need to restart downloading manually when the app comes back to foreground", new Object[0]);
                    return;
                }
            }
            return;
        }
        if (h.e().i() > 0) {
            t7.d.i(this, "file download service has be unbound but the size of active tasks are not empty %d ", new Object[]{Integer.valueOf(h.e().i())});
        }
    }
}
