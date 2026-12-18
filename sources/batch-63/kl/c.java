package kl;

import il.e;
import il.g;
import il.h;
import java.beans.PropertyChangeSupport;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.model.gena.CancelReason;
import org.fourthline.cling.model.message.UpnpResponse;
import ql.i;
import ql.k;
import tl.d;

/* JADX INFO: compiled from: RemoteGENASubscription.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class c extends a<k> {
    public PropertyChangeSupport g;

    public synchronized void L(CancelReason cancelReason, UpnpResponse upnpResponse) {
        M(cancelReason, upnpResponse);
    }

    public abstract void M(CancelReason cancelReason, UpnpResponse upnpResponse);

    public synchronized void N() {
        b();
    }

    public abstract void O(int i);

    public synchronized void P(UpnpResponse upnpResponse) {
        Q(upnpResponse);
    }

    public abstract void Q(UpnpResponse upnpResponse);

    public synchronized List<URL> R(List<h> list, g gVar) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<h> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new e(it.next(), gVar.i(H())).c());
        }
        return arrayList;
    }

    public synchronized URL S() {
        return ((i) H().d()).O(H().p());
    }

    public abstract void T(UnsupportedDataException unsupportedDataException);

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public synchronized void U(org.fourthline.cling.model.types.b bVar, Collection<d> collection) {
        org.fourthline.cling.model.types.b bVar2 = this.e;
        if (bVar2 != null) {
            if (bVar2.c().equals(Long.valueOf(this.e.a().getMaxValue())) && bVar.c().longValue() == 1) {
                System.err.println("TODO: HANDLE ROLLOVER");
                return;
            } else {
                if (this.e.c().longValue() >= bVar.c().longValue()) {
                    return;
                }
                int iLongValue = (int) (bVar.c().longValue() - (this.e.c().longValue() + 1));
                if (iLongValue != 0) {
                    O(iLongValue);
                }
            }
        }
        this.e = bVar;
        for (d dVar : collection) {
            this.f.put(dVar.d().b(), (d<S>) dVar);
        }
        j();
    }

    @Override // kl.a
    public String toString() {
        return "(SID: " + I() + ") " + H();
    }

    public c(k kVar, int i) {
        super(kVar, i);
        this.g = new PropertyChangeSupport(this);
    }
}
