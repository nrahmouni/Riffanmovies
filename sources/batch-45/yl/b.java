package yl;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.logging.Logger;
import org.fourthline.cling.model.gena.CancelReason;
import org.fourthline.cling.registry.RegistrationException;
import ul.z;

/* JADX INFO: compiled from: LocalItems.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b extends f<ql.e, kl.b> {
    public static Logger g = Logger.getLogger(yl.c.class.getName());
    public Map<z, il.c> d;
    public long e;
    public Random f;

    /* JADX INFO: compiled from: LocalItems.java */
    public class a implements Runnable {
        public final /* synthetic */ g a;
        public final /* synthetic */ ql.e b;

        public a(g gVar, ql.e eVar) {
            this.a = gVar;
            this.b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.h(((f) b.this).a, this.b);
        }
    }

    /* JADX INFO: renamed from: yl.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocalItems.java */
    public class RunnableC0004b implements Runnable {
        public final /* synthetic */ e a;

        public RunnableC0004b(e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((kl.b) this.a.b()).L(CancelReason.DEVICE_WAS_REMOVED);
        }
    }

    /* JADX INFO: compiled from: LocalItems.java */
    public class c implements Runnable {
        public final /* synthetic */ g a;
        public final /* synthetic */ ql.e b;

        public c(g gVar, ql.e eVar) {
            this.a = gVar;
            this.b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.e(((f) b.this).a, this.b);
        }
    }

    /* JADX INFO: compiled from: LocalItems.java */
    public class d implements Runnable {
        public final /* synthetic */ ql.e a;

        public d(ql.e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b.g.finer("Sleeping some milliseconds to avoid flooding the network with ALIVE msgs");
                Thread.sleep(b.this.f.nextInt(100));
            } catch (InterruptedException e) {
                b.g.severe("Background execution interrupted: " + e.getMessage());
            }
            ((f) b.this).a.J().d(this.a).run();
        }
    }

    public void l(ql.e eVar) throws RegistrationException {
        m(eVar, null);
    }

    public boolean t(ql.e eVar) throws RegistrationException {
        return u(eVar, false);
    }

    public Collection<ql.e> b() {
        HashSet hashSet = new HashSet();
        Iterator it = f().iterator();
        while (it.hasNext()) {
            hashSet.add(((e) it.next()).b());
        }
        return Collections.unmodifiableCollection(hashSet);
    }

    public void n(ql.e eVar) {
        ((f) this).a.H(new d(eVar));
    }

    public void o(ql.e eVar, boolean z) {
        wl.f fVarA = ((f) this).a.J().a(eVar);
        if (z) {
            ((f) this).a.H(fVarA);
        } else {
            fVarA.run();
        }
    }

    public il.c p(z zVar) {
        return this.d.get(zVar);
    }

    public void w(z zVar, il.c cVar) {
        if (cVar != null) {
            this.d.put(zVar, cVar);
        } else {
            this.d.remove(zVar);
        }
    }

    public void x() {
        g.fine("Clearing all registered subscriptions to local devices during shutdown");
        h().clear();
        g.fine("Removing all local devices from registry during shutdown");
        v(true);
    }

    public b(yl.d dVar) {
        super(dVar);
        this.d = new HashMap();
        this.e = 0L;
        this.f = new Random();
    }

    public void m(ql.e eVar, il.c cVar) throws RegistrationException {
        w(eVar.r().b(), cVar);
        if (((f) this).a.A(eVar.r().b(), false) != null) {
            g.fine("Ignoring addition, device already registered: " + eVar);
            return;
        }
        g.fine("Adding local device to registry: " + eVar);
        for (sl.c cVar2 : getResources(eVar)) {
            if (((f) this).a.d(cVar2.b()) == null) {
                ((f) this).a.E(cVar2);
                g.fine("Registered resource: " + cVar2);
            } else {
                throw new RegistrationException("URI namespace conflict with already registered resource: " + cVar2);
            }
        }
        g.fine("Adding item to registry with expiration in seconds: " + eVar.r().a());
        e eVar2 = new e(eVar.r().b(), eVar, eVar.r().a().intValue());
        f().add(eVar2);
        g.fine("Registered local device: " + eVar2);
        if (r((z) eVar2.c())) {
            o(eVar, true);
        }
        if (q((z) eVar2.c())) {
            n(eVar);
        }
        Iterator it = ((f) this).a.getListeners().iterator();
        while (it.hasNext()) {
            ((f) this).a.I().p().execute(new a((g) it.next(), eVar));
        }
    }

    public boolean q(z zVar) {
        if (p(zVar) != null && !p(zVar).a()) {
            return false;
        }
        return true;
    }

    public boolean r(z zVar) {
        if (p(zVar) != null && p(zVar).b()) {
            return true;
        }
        return false;
    }

    public void s() {
        if (f().isEmpty()) {
            return;
        }
        HashSet<e> hashSet = new HashSet();
        int iM = ((f) this).a.I().m();
        if (iM > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.e > iM) {
                this.e = jCurrentTimeMillis;
                for (e eVar : f()) {
                    if (q((z) eVar.c())) {
                        g.finer("Flooding advertisement of local item: " + eVar);
                        hashSet.add(eVar);
                    }
                }
            }
        } else {
            this.e = 0L;
            for (e eVar2 : f()) {
                if (q((z) eVar2.c()) && eVar2.a().e(true)) {
                    g.finer("Local item has expired: " + eVar2);
                    hashSet.add(eVar2);
                }
            }
        }
        for (e eVar3 : hashSet) {
            g.fine("Refreshing local device advertisement: " + eVar3.b());
            n((ql.e) eVar3.b());
            eVar3.a().g();
        }
        HashSet<e> hashSet2 = new HashSet();
        for (e eVar4 : h()) {
            if (eVar4.a().e(false)) {
                hashSet2.add(eVar4);
            }
        }
        for (e eVar5 : hashSet2) {
            g.fine("Removing expired: " + eVar5);
            i((kl.a) eVar5.b());
            ((kl.b) eVar5.b()).L(CancelReason.EXPIRED);
        }
    }

    public boolean u(ql.e eVar, boolean z) throws RegistrationException {
        ql.e eVar2 = (ql.e) e(eVar.r().b(), true);
        if (eVar2 == null) {
            return false;
        }
        g.fine("Removing local device from registry: " + eVar);
        w(eVar.r().b(), null);
        f().remove(new e(eVar.r().b()));
        for (sl.c cVar : getResources(eVar)) {
            if (((f) this).a.M(cVar)) {
                g.fine("Unregistered resource: " + cVar);
            }
        }
        Iterator it = h().iterator();
        while (it.hasNext()) {
            e eVar3 = (e) it.next();
            if (((ql.f) ((kl.b) eVar3.b()).H()).d().r().b().equals(eVar2.r().b())) {
                g.fine("Removing incoming subscription: " + ((String) eVar3.c()));
                it.remove();
                if (!z) {
                    ((f) this).a.I().p().execute(new RunnableC0004b(eVar3));
                }
            }
        }
        if (q(eVar.r().b())) {
            o(eVar, !z);
        }
        if (!z) {
            Iterator it2 = ((f) this).a.getListeners().iterator();
            while (it2.hasNext()) {
                ((f) this).a.I().p().execute(new c((g) it2.next(), eVar));
            }
        }
        return true;
    }

    public void v(boolean z) {
        for (ql.e eVar : (ql.e[]) b().toArray(new ql.e[b().size()])) {
            u(eVar, z);
        }
    }
}
