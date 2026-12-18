package j7;

import com.liulishuo.filedownloader.message.MessageSnapshot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: FileDownloadList.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class h {
    public final ArrayList<j7.a.b> a;

    /* JADX INFO: compiled from: FileDownloadList.java */
    public static final class b {
        public static final h a = new h();
    }

    public h() {
        this.a = new ArrayList<>();
    }

    public int c(int i) {
        int i2;
        synchronized (this.a) {
            Iterator<j7.a.b> it = this.a.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (it.next().i(i)) {
                    i2++;
                }
            }
        }
        return i2;
    }

    public void d(List<j7.a.b> list) {
        synchronized (this.a) {
            for (j7.a.b bVar : this.a) {
                if (!list.contains(bVar)) {
                    list.add(bVar);
                }
            }
            this.a.clear();
        }
    }

    public List<j7.a.b> f(int i) {
        byte status;
        ArrayList arrayList = new ArrayList();
        synchronized (this.a) {
            for (j7.a.b bVar : this.a) {
                if (bVar.i(i) && !bVar.s() && (status = bVar.t().getStatus()) != 0 && status != 10) {
                    arrayList.add(bVar);
                }
            }
        }
        return arrayList;
    }

    public boolean g(j7.a.b bVar) {
        return this.a.isEmpty() || !this.a.contains(bVar);
    }

    public int i() {
        return this.a.size();
    }

    public static h e() {
        return b.a;
    }

    public void a(j7.a.b bVar) {
        if (!bVar.t().x()) {
            bVar.G();
        }
        if (bVar.F().b().k()) {
            b(bVar);
        }
    }

    public void b(j7.a.b bVar) {
        if (bVar.H()) {
            return;
        }
        synchronized (this.a) {
            if (this.a.contains(bVar)) {
                t7.d.i(this, "already has %s", new Object[]{bVar});
            } else {
                bVar.C();
                this.a.add(bVar);
                if (t7.d.a) {
                    t7.d.h(this, "add list in all %s %d %d", new Object[]{bVar, Byte.valueOf(bVar.t().getStatus()), Integer.valueOf(this.a.size())});
                }
            }
        }
    }

    public boolean h(j7.a.b bVar, MessageSnapshot messageSnapshot) {
        boolean zRemove;
        byte status = messageSnapshot.getStatus();
        synchronized (this.a) {
            zRemove = this.a.remove(bVar);
            if (zRemove && this.a.size() == 0 && n.f().m()) {
                r.c().h(true);
            }
        }
        if (t7.d.a && this.a.size() == 0) {
            t7.d.h(this, "remove %s left %d %d", new Object[]{bVar, Byte.valueOf(status), Integer.valueOf(this.a.size())});
        }
        if (zRemove) {
            u uVarB = bVar.F().b();
            if (status != -4) {
                if (status != -3) {
                    if (status != -2) {
                        if (status == -1) {
                            uVarB.h(messageSnapshot);
                        }
                    } else {
                        uVarB.c(messageSnapshot);
                    }
                } else {
                    uVarB.m(com.liulishuo.filedownloader.message.a.e(messageSnapshot));
                }
            } else {
                uVarB.l(messageSnapshot);
            }
        } else {
            t7.d.b(this, "remove error, not exist: %s %d", new Object[]{bVar, Byte.valueOf(status)});
        }
        return zRemove;
    }
}
