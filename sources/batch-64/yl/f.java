package yl;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kl.a;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.registry.RegistrationException;
import ql.a;
import ul.j;
import ul.s;
import ul.z;

/* JADX INFO: compiled from: RegistryItems.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class f<D extends ql.a, S extends kl.a> {
    public final d a;
    public final Set<e<z, D>> b = new HashSet();
    public final Set<e<String, S>> c = new HashSet();

    public void a(S s) {
        this.c.add(new e<>(s.I(), s, s.k()));
    }

    public Collection<D> b() {
        HashSet hashSet = new HashSet();
        Iterator<e<z, D>> it = this.b.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().b());
        }
        return hashSet;
    }

    public Collection<D> c(j jVar) {
        HashSet hashSet = new HashSet();
        Iterator<e<z, D>> it = this.b.iterator();
        while (it.hasNext()) {
            ql.a[] aVarArrF = it.next().b().f(jVar);
            if (aVarArrF != null) {
                hashSet.addAll(Arrays.asList(aVarArrF));
            }
        }
        return hashSet;
    }

    public Collection<D> d(s sVar) {
        HashSet hashSet = new HashSet();
        Iterator<e<z, D>> it = this.b.iterator();
        while (it.hasNext()) {
            ql.a[] aVarArrG = it.next().b().g(sVar);
            if (aVarArrG != null) {
                hashSet.addAll(Arrays.asList(aVarArrG));
            }
        }
        return hashSet;
    }

    public D e(z zVar, boolean z) {
        D d;
        for (e<z, D> eVar : this.b) {
            D dB = eVar.b();
            if (dB.r().b().equals(zVar)) {
                return dB;
            }
            if (!z && (d = (D) eVar.b().e(zVar)) != null) {
                return d;
            }
        }
        return null;
    }

    public Set<e<z, D>> f() {
        return this.b;
    }

    public S g(String str) {
        for (e<String, S> eVar : this.c) {
            if (eVar.c().equals(str)) {
                return eVar.b();
            }
        }
        return null;
    }

    public sl.c[] getResources(ql.a aVar) throws RegistrationException {
        try {
            return this.a.I().getNamespace().getResources(aVar);
        } catch (ValidationException e) {
            throw new RegistrationException("Resource discover error: " + e.toString(), e);
        }
    }

    public Set<e<String, S>> h() {
        return this.c;
    }

    public boolean i(S s) {
        return this.c.remove(new e(s.I()));
    }

    public f(d dVar) {
        this.a = dVar;
    }

    public boolean j(S s) {
        if (i(s)) {
            a(s);
            return true;
        }
        return false;
    }
}
