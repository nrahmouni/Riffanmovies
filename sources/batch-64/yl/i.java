package yl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.gena.CancelReason;
import org.fourthline.cling.registry.RegistrationException;
import ql.j;
import ql.k;
import ul.z;

/* JADX INFO: compiled from: RemoteItems.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class i extends f<ql.i, kl.c> {
    public static Logger d = Logger.getLogger(yl.c.class.getName());

    /* JADX INFO: compiled from: RemoteItems.java */
    public class a implements Runnable {
        public final /* synthetic */ g a;
        public final /* synthetic */ ql.i b;

        public a(g gVar, ql.i iVar) {
            this.a = gVar;
            this.b = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.d(i.this.a, this.b);
        }
    }

    /* JADX INFO: compiled from: RemoteItems.java */
    public class b implements Runnable {
        public final /* synthetic */ g a;
        public final /* synthetic */ e b;

        public b(g gVar, e eVar) {
            this.a = gVar;
            this.b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.g(i.this.a, (ql.i) this.b.b());
        }
    }

    /* JADX INFO: compiled from: RemoteItems.java */
    public class c implements Runnable {
        public final /* synthetic */ e a;

        public c(e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((kl.c) this.a.b()).L(CancelReason.DEVICE_WAS_REMOVED, null);
        }
    }

    /* JADX INFO: compiled from: RemoteItems.java */
    public class d implements Runnable {
        public final /* synthetic */ g a;
        public final /* synthetic */ ql.i b;

        public d(g gVar, ql.i iVar) {
            this.a = gVar;
            this.b = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.i(i.this.a, this.b);
        }
    }

    public boolean m(ql.i iVar) {
        return n(iVar, false);
    }

    public void p(kl.c cVar) {
        yl.d dVar = this.a;
        dVar.H(dVar.J().g(cVar));
    }

    public void q() {
        d.fine("Cancelling all outgoing subscriptions to remote devices during shutdown");
        ArrayList arrayList = new ArrayList();
        Iterator<e<String, kl.c>> it = h().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().b());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            this.a.J().b((kl.c) it2.next()).run();
        }
        d.fine("Removing all remote devices from registry during shutdown");
        o(true);
    }

    public boolean update(j jVar) {
        Iterator<ql.e> it = this.a.w().iterator();
        while (it.hasNext()) {
            if (it.next().H(jVar.b()) != null) {
                d.fine("Ignoring update, a local device graph contains UDN");
                return true;
            }
        }
        ql.i iVarE = e(jVar.b(), false);
        if (iVarE == null) {
            return false;
        }
        if (!iVarE.A()) {
            d.fine("Updating root device of embedded: " + iVarE);
            iVarE = iVarE.J();
        }
        e<z, ql.i> eVar = new e<>(((j) iVarE.r()).b(), iVarE, (this.a.I().x() != null ? this.a.I().x() : jVar.a()).intValue());
        d.fine("Updating expiration of: " + iVarE);
        f().remove(eVar);
        f().add(eVar);
        d.fine("Remote device updated, calling listeners: " + iVarE);
        Iterator<g> it2 = this.a.getListeners().iterator();
        while (it2.hasNext()) {
            this.a.I().p().execute(new b(it2.next(), eVar));
        }
        return true;
    }

    public i(yl.d dVar) {
        super(dVar);
    }

    public void k(ql.i iVar) {
        Integer numA;
        if (update((j) iVar.r())) {
            d.fine("Ignoring addition, device already registered: " + iVar);
            return;
        }
        sl.c[] resources = getResources(iVar);
        for (sl.c cVar : resources) {
            d.fine("Validating remote device resource; " + cVar);
            if (this.a.d(cVar.b()) != null) {
                throw new RegistrationException("URI namespace conflict with already registered resource: " + cVar);
            }
        }
        for (sl.c cVar2 : resources) {
            this.a.E(cVar2);
            d.fine("Added remote device resource: " + cVar2);
        }
        z zVarB = ((j) iVar.r()).b();
        if (this.a.I().x() != null) {
            numA = this.a.I().x();
        } else {
            numA = ((j) iVar.r()).a();
        }
        e<z, ql.i> eVar = new e<>(zVarB, iVar, numA.intValue());
        d.fine("Adding hydrated remote device to registry with " + eVar.a().b() + " seconds expiration: " + iVar);
        f().add(eVar);
        if (d.isLoggable(Level.FINEST)) {
            StringBuilder sb = new StringBuilder();
            sb.append("\n");
            sb.append("-------------------------- START Registry Namespace -----------------------------------\n");
            Iterator<sl.c> it = this.a.getResources().iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append("\n");
            }
            sb.append("-------------------------- END Registry Namespace -----------------------------------");
            d.finest(sb.toString());
        }
        d.fine("Completely hydrated remote device graph available, calling listeners: " + iVar);
        Iterator<g> it2 = this.a.getListeners().iterator();
        while (it2.hasNext()) {
            this.a.I().p().execute(new a(it2.next(), iVar));
        }
    }

    public void l() {
        if (f().isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        for (e<z, ql.i> eVar : f()) {
            if (d.isLoggable(Level.FINEST)) {
                d.finest("Device '" + eVar.b() + "' expires in seconds: " + eVar.a().c());
            }
            if (eVar.a().e(false)) {
                map.put(eVar.c(), eVar.b());
            }
        }
        for (ql.i iVar : map.values()) {
            if (d.isLoggable(Level.FINE)) {
                d.fine("Removing expired: " + iVar);
            }
            m(iVar);
        }
        HashSet<kl.c> hashSet = new HashSet();
        for (e<String, kl.c> eVar2 : h()) {
            if (eVar2.a().e(true)) {
                hashSet.add(eVar2.b());
            }
        }
        for (kl.c cVar : hashSet) {
            if (d.isLoggable(Level.FINEST)) {
                d.fine("Renewing outgoing subscription: " + cVar);
            }
            p(cVar);
        }
    }

    public boolean n(ql.i iVar, boolean z) throws RegistrationException {
        ql.i iVar2 = (ql.i) e(((j) iVar.r()).b(), true);
        if (iVar2 == null) {
            return false;
        }
        d.fine("Removing remote device from registry: " + iVar);
        for (sl.c cVar : getResources(iVar2)) {
            if (this.a.M(cVar)) {
                d.fine("Unregistered resource: " + cVar);
            }
        }
        Iterator it = h().iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (((j) ((ql.i) ((k) ((kl.c) eVar.b()).H()).d()).r()).b().equals(((j) iVar2.r()).b())) {
                d.fine("Removing outgoing subscription: " + ((String) eVar.c()));
                it.remove();
                if (!z) {
                    this.a.I().p().execute(new c(eVar));
                }
            }
        }
        if (!z) {
            Iterator<g> it2 = this.a.getListeners().iterator();
            while (it2.hasNext()) {
                this.a.I().p().execute(new d(it2.next(), iVar2));
            }
        }
        f().remove(new e(((j) iVar2.r()).b()));
        return true;
    }

    public void o(boolean z) {
        for (ql.i iVar : (ql.i[]) b().toArray(new ql.i[b().size()])) {
            n(iVar, z);
        }
    }
}
