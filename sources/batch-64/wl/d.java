package wl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import nl.h;
import org.fourthline.cling.model.types.NotificationSubtype;
import org.fourthline.cling.transport.RouterException;
import ul.s;

/* JADX INFO: compiled from: SendingNotification.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class d extends vl.f {
    public static final Logger d = Logger.getLogger(d.class.getName());
    public ql.e c;

    public int f() {
        return 150;
    }

    public int g() {
        return 3;
    }

    public abstract NotificationSubtype i();

    public List<nl.d> d(ql.e eVar, il.e eVar2) {
        ArrayList arrayList = new ArrayList();
        if (eVar.A()) {
            arrayList.add(new nl.f(eVar2, eVar, i()));
        }
        arrayList.add(new h(eVar2, eVar, i()));
        arrayList.add(new nl.e(eVar2, eVar, i()));
        return arrayList;
    }

    public List<nl.d> e(ql.e eVar, il.e eVar2) {
        ArrayList arrayList = new ArrayList();
        for (s sVar : eVar.k()) {
            arrayList.add(new nl.g(eVar2, eVar, i(), sVar));
        }
        return arrayList;
    }

    public ql.e h() {
        return this.c;
    }

    public void l(il.e eVar) throws RouterException {
        d.finer("Sending root device messages: " + h());
        Iterator<nl.d> it = d(h(), eVar).iterator();
        while (it.hasNext()) {
            c().c().b(it.next());
        }
        if (h().w()) {
            for (ql.e eVar2 : (ql.e[]) h().i()) {
                d.finer("Sending embedded device messages: " + eVar2);
                Iterator<nl.d> it2 = d(eVar2, eVar).iterator();
                while (it2.hasNext()) {
                    c().c().b(it2.next());
                }
            }
        }
        List<nl.d> listE = e(h(), eVar);
        if (listE.size() > 0) {
            d.finer("Sending service type messages");
            Iterator<nl.d> it3 = listE.iterator();
            while (it3.hasNext()) {
                c().c().b(it3.next());
            }
        }
    }

    public d(bl.b bVar, ql.e eVar) {
        super(bVar);
        this.c = eVar;
    }

    public void a() throws RouterException {
        List listD = c().c().d(null);
        if (listD.size() == 0) {
            d.fine("Aborting notifications, no active stream servers found (network disabled?)");
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(new il.e((il.h) it.next(), c().getConfiguration().getNamespace().f(h())));
        }
        for (int i = 0; i < g(); i++) {
            try {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    l((il.e) it2.next());
                }
                d.finer("Sleeping " + f() + " milliseconds");
                Thread.sleep((long) f());
            } catch (InterruptedException e) {
                d.warning("Advertisement thread was interrupted: " + e);
            }
        }
    }
}
