package ql;

import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.fourthline.cling.model.ValidationException;
import ul.r;
import ul.s;
import ul.z;

/* JADX INFO: compiled from: LocalDevice.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e extends a<c, e, f> {
    public final rl.b j;

    public e(c cVar, ul.j jVar, b bVar, d[] dVarArr, f[] fVarArr) throws ValidationException {
        super(cVar, jVar, bVar, dVarArr, fVarArr);
        this.j = null;
    }

    @Override // ql.a
    public List<il.k> G() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(super.G());
        if (x()) {
            for (d dVar : q()) {
                if (dVar.g().isAbsolute()) {
                    arrayList.add(new il.k(getClass(), "icons", "Local icon URI can not be absolute: " + dVar.g()));
                }
                if (dVar.g().toString().contains("../")) {
                    arrayList.add(new il.k(getClass(), "icons", "Local icon URI must not contain '../': " + dVar.g()));
                }
                if (dVar.g().toString().startsWith("/")) {
                    arrayList.add(new il.k(getClass(), "icons", "Local icon URI must not start with '/': " + dVar.g()));
                }
            }
        }
        return arrayList;
    }

    public rl.b I() {
        return this.j;
    }

    @Override // ql.a
    /* JADX INFO: renamed from: J, reason: from bridge method before code generation */
    public e[] p() {
        D[] dArr = this.g;
        return dArr != 0 ? (e[]) dArr : new e[0];
    }

    @Override // ql.a
    /* JADX INFO: renamed from: L, reason: from bridge method before code generation */
    public f[] u() {
        S[] sArr = this.f;
        return sArr != 0 ? (f[]) sArr : new f[0];
    }

    @Override // ql.a
    /* JADX INFO: renamed from: M, reason: from bridge method before code generation */
    public e B(z zVar, q qVar, ul.j jVar, b bVar, d[] dVarArr, f[] fVarArr, List<e> list) throws ValidationException {
        return new e(new c(zVar, r().a()), qVar, jVar, bVar, dVarArr, fVarArr, list.size() > 0 ? (e[]) list.toArray(new e[list.size()]) : null);
    }

    @Override // ql.a
    /* JADX INFO: renamed from: N, reason: from bridge method before code generation */
    public f C(s sVar, r rVar, URI uri, URI uri2, URI uri3, org.fourthline.cling.model.meta.a<f>[] aVarArr, m<f>[] mVarArr) throws ValidationException {
        return new f(sVar, rVar, aVarArr, mVarArr);
    }

    @Override // ql.a
    /* JADX INFO: renamed from: O, reason: from bridge method before code generation */
    public f[] D(int i) {
        return new f[i];
    }

    @Override // ql.a
    public sl.c[] a(il.g gVar) {
        ArrayList arrayList = new ArrayList();
        if (A()) {
            arrayList.add(new sl.a(gVar.d(this), this));
        }
        for (f fVar : u()) {
            arrayList.add(new sl.e(gVar.e(fVar), fVar));
            arrayList.add(new sl.d(gVar.c(fVar), fVar));
            arrayList.add(new sl.g(gVar.j(fVar), fVar));
        }
        for (d dVar : q()) {
            arrayList.add(new sl.b(gVar.p(this, dVar.g()), dVar));
        }
        if (w()) {
            for (e eVar : p()) {
                arrayList.addAll(Arrays.asList(eVar.a(gVar)));
            }
        }
        return (sl.c[]) arrayList.toArray(new sl.c[arrayList.size()]);
    }

    public e(c cVar, q qVar, ul.j jVar, b bVar, d[] dVarArr, f[] fVarArr, e[] eVarArr) throws ValidationException {
        super(cVar, qVar, jVar, bVar, dVarArr, fVarArr, eVarArr);
        this.j = null;
    }

    @Override // ql.a
    /* JADX INFO: renamed from: H, reason: from bridge method before code generation */
    public e e(z zVar) {
        return d(zVar, this);
    }

    @Override // ql.a
    /* JADX INFO: renamed from: K, reason: from bridge method before code generation */
    public e t() {
        if (A()) {
            return this;
        }
        e eVarS = this;
        while (eVarS.s() != null) {
            eVarS = eVarS.s();
        }
        return eVarS;
    }

    @Override // ql.a
    /* JADX INFO: renamed from: P, reason: from bridge method before code generation */
    public e[] F(Collection<e> collection) {
        return (e[]) collection.toArray(new e[collection.size()]);
    }

    @Override // ql.a
    public b n(rl.c cVar) {
        if (I() != null) {
            return I().a(cVar);
        }
        return m();
    }
}
