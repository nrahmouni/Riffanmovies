package ql;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.ValidationException;
import ql.a;
import ql.c;
import ql.l;
import ul.r;
import ul.s;
import ul.z;

/* JADX INFO: compiled from: Device.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a<DI extends c, D extends a, S extends l> {
    public static final Logger i = Logger.getLogger(a.class.getName());
    public final DI a;
    public final q b;
    public final ul.j c;
    public final b d;
    public final d[] e;
    public final S[] f;
    public final D[] g;
    public D h;

    public a(DI di) throws ValidationException {
        this(di, null, null, null, null, null);
    }

    public abstract D B(z zVar, q qVar, ul.j jVar, b bVar, d[] dVarArr, S[] sArr, List<D> list) throws ValidationException;

    public abstract S C(s sVar, r rVar, URI uri, URI uri2, URI uri3, org.fourthline.cling.model.meta.a<S>[] aVarArr, m<S>[] mVarArr) throws ValidationException;

    public abstract S[] D(int i2);

    public abstract D[] F(Collection<D> collection);

    public abstract sl.c[] a(il.g gVar);

    public Collection<D> c(s sVar, D d) {
        Collection<S> collectionL = l(sVar, null, d);
        HashSet hashSet = new HashSet();
        Iterator<S> it = collectionL.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().d());
        }
        return hashSet;
    }

    public abstract D e(z zVar);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.a.equals(((a) obj).a);
    }

    public S j(s sVar) {
        Collection<S> collectionL = l(sVar, null, this);
        if (collectionL.size() > 0) {
            return collectionL.iterator().next();
        }
        return null;
    }

    public s[] k() {
        Collection<S> collectionL = l(null, null, this);
        HashSet hashSet = new HashSet();
        Iterator<S> it = collectionL.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().g());
        }
        return (s[]) hashSet.toArray(new s[hashSet.size()]);
    }

    public abstract D[] p();

    public abstract D t();

    public abstract S[] u();

    public final boolean z(l lVar, s sVar, r rVar) {
        return (sVar == null || lVar.g().c(sVar)) && (rVar == null || lVar.f().equals(rVar));
    }

    public a(DI di, ul.j jVar, b bVar, d[] dVarArr, S[] sArr) throws ValidationException {
        this(di, null, jVar, bVar, dVarArr, sArr, null);
    }

    public void E(D d) {
        if (this.h != null) {
            throw new IllegalStateException("Final value has been set already, model is immutable");
        }
        this.h = d;
    }

    public List<il.k> G() {
        ArrayList arrayList = new ArrayList();
        if (getType() != null) {
            arrayList.addAll(v().c());
            if (r() != null) {
                arrayList.addAll(r().c());
            }
            if (m() != null) {
                arrayList.addAll(m().k());
            }
            if (y()) {
                for (l lVar : u()) {
                    if (lVar != null) {
                        arrayList.addAll(lVar.m());
                    }
                }
            }
            if (w()) {
                for (a aVar : p()) {
                    if (aVar != null) {
                        arrayList.addAll(aVar.G());
                    }
                }
            }
        }
        return arrayList;
    }

    public Collection<D> b(ul.j jVar, D d) {
        HashSet hashSet = new HashSet();
        if (d.getType() != null && d.getType().c(jVar)) {
            hashSet.add(d);
        }
        if (d.w()) {
            for (a aVar : d.p()) {
                hashSet.addAll(b(jVar, aVar));
            }
        }
        return hashSet;
    }

    public ul.j getType() {
        return this.c;
    }

    public Collection<D> h(D d) {
        HashSet hashSet = new HashSet();
        if (!d.A() && d.r().b() != null) {
            hashSet.add(d);
        }
        if (d.w()) {
            for (a aVar : d.p()) {
                hashSet.addAll(h(aVar));
            }
        }
        return hashSet;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public Collection<S> l(s sVar, r rVar, D d) {
        HashSet hashSet = new HashSet();
        if (d.y()) {
            for (l lVar : d.u()) {
                if (z(lVar, sVar, rVar)) {
                    hashSet.add(lVar);
                }
            }
        }
        Collection<D> collectionH = h(d);
        if (collectionH != null) {
            for (D d2 : collectionH) {
                if (d2.y()) {
                    for (l lVar2 : d2.u()) {
                        if (z(lVar2, sVar, rVar)) {
                            hashSet.add(lVar2);
                        }
                    }
                }
            }
        }
        return hashSet;
    }

    public b m() {
        return this.d;
    }

    public d[] q() {
        return this.e;
    }

    public DI r() {
        return this.a;
    }

    public D s() {
        return this.h;
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ") Identity: " + r().toString() + ", Root: " + A();
    }

    public q v() {
        return this.b;
    }

    public a(DI di, ul.j jVar, b bVar, d[] dVarArr, S[] sArr, D[] dArr) throws ValidationException {
        this(di, null, jVar, bVar, dVarArr, sArr, dArr);
    }

    public boolean A() {
        if (s() == null) {
            return true;
        }
        return false;
    }

    public D d(z zVar, D d) {
        if (d.r() != null && d.r().b() != null && d.r().b().equals(zVar)) {
            return d;
        }
        if (d.w()) {
            for (a aVar : d.p()) {
                D d2 = (D) d(zVar, aVar);
                if (d2 != null) {
                    return d2;
                }
            }
            return null;
        }
        return null;
    }

    public D[] f(ul.j jVar) {
        return (D[]) F(b(jVar, this));
    }

    public D[] g(s sVar) {
        return (D[]) F(c(sVar, this));
    }

    public D[] i() {
        return (D[]) F(h(this));
    }

    public b n(rl.c cVar) {
        return m();
    }

    public String o() {
        String strC;
        String str;
        String strTrim = null;
        String str2 = "";
        if (m() != null && m().f() != null) {
            h hVarF = m().f();
            if (hVarF.b() != null) {
                if (hVarF.c() != null && hVarF.b().endsWith(hVarF.c())) {
                    strTrim = hVarF.b().substring(0, hVarF.b().length() - hVarF.c().length());
                } else {
                    strTrim = hVarF.b();
                }
            }
            if (strTrim != null) {
                if (hVarF.c() == null || strTrim.startsWith(hVarF.c())) {
                    strC = "";
                } else {
                    strC = hVarF.c();
                }
            } else {
                strC = hVarF.c();
            }
        } else {
            strC = null;
        }
        StringBuilder sb = new StringBuilder();
        if (m() != null && m().e() != null) {
            if (strTrim != null && m().e().a() != null) {
                if (strTrim.startsWith(m().e().a())) {
                    strTrim = strTrim.substring(m().e().a().length()).trim();
                } else {
                    strTrim = strTrim.trim();
                }
            }
            if (m().e().a() != null) {
                sb.append(m().e().a());
            }
        }
        if (strTrim == null || strTrim.length() <= 0) {
            str = "";
        } else {
            str = " " + strTrim;
        }
        sb.append(str);
        if (strC != null && strC.length() > 0) {
            str2 = " " + strC.trim();
        }
        sb.append(str2);
        return sb.toString();
    }

    public boolean w() {
        if (p() != null && p().length > 0) {
            return true;
        }
        return false;
    }

    public boolean x() {
        if (q() != null && q().length > 0) {
            return true;
        }
        return false;
    }

    public boolean y() {
        if (u() != null && u().length > 0) {
            return true;
        }
        return false;
    }

    public a(DI di, q qVar, ul.j jVar, b bVar, d[] dVarArr, S[] sArr, D[] dArr) throws ValidationException {
        boolean z;
        this.a = di;
        this.b = qVar == null ? new q() : qVar;
        this.c = jVar;
        this.d = bVar;
        ArrayList arrayList = new ArrayList();
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                if (dVar != null) {
                    dVar.i(this);
                    List<il.k> listJ = dVar.j();
                    if (listJ.isEmpty()) {
                        arrayList.add(dVar);
                    } else {
                        i.warning("Discarding invalid '" + dVar + "': " + listJ);
                    }
                }
            }
        }
        this.e = (d[]) arrayList.toArray(new d[arrayList.size()]);
        boolean z2 = true;
        if (sArr != null) {
            z = true;
            for (S s : sArr) {
                if (s != null) {
                    s.l(this);
                    z = false;
                }
            }
        } else {
            z = true;
        }
        this.f = (sArr == null || z) ? null : sArr;
        if (dArr != null) {
            for (D d : dArr) {
                if (d != null) {
                    d.E(this);
                    z2 = false;
                }
            }
        }
        this.g = (dArr == null || z2) ? null : dArr;
        List<il.k> listG = G();
        if (listG.size() > 0) {
            if (i.isLoggable(Level.FINEST)) {
                Iterator<il.k> it = listG.iterator();
                while (it.hasNext()) {
                    i.finest(it.next().toString());
                }
            }
            throw new ValidationException("Validation of device graph failed, call getErrors() on exception", listG);
        }
    }
}
