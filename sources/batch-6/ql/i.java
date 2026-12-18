package ql;

import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.fourthline.cling.model.ValidationException;
import org.seamless.util.URIUtil;
import ul.r;
import ul.s;
import ul.z;

/* JADX INFO: compiled from: RemoteDevice.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i extends a<j, i, k> {
    public i(j jVar) throws ValidationException {
        super(jVar);
    }

    public i(j jVar, q qVar, ul.j jVar2, b bVar, d[] dVarArr, k[] kVarArr, i[] iVarArr) throws ValidationException {
        super(jVar, qVar, jVar2, bVar, dVarArr, kVarArr, iVarArr);
    }

    @Override // ql.a
    /* JADX INFO: renamed from: I, reason: from bridge method before code generation */
    public i[] p() {
        D[] dArr = this.g;
        return dArr != 0 ? (i[]) dArr : new i[0];
    }

    @Override // ql.a
    /* JADX INFO: renamed from: K, reason: from bridge method before code generation */
    public k[] u() {
        S[] sArr = this.f;
        return sArr != 0 ? (k[]) sArr : new k[0];
    }

    @Override // ql.a
    /* JADX INFO: renamed from: L, reason: from bridge method before code generation */
    public i B(z zVar, q qVar, ul.j jVar, b bVar, d[] dVarArr, k[] kVarArr, List<i> list) throws ValidationException {
        return new i(new j(zVar, r()), qVar, jVar, bVar, dVarArr, kVarArr, list.size() > 0 ? (i[]) list.toArray(new i[list.size()]) : null);
    }

    @Override // ql.a
    /* JADX INFO: renamed from: M, reason: from bridge method before code generation */
    public k C(s sVar, r rVar, URI uri, URI uri2, URI uri3, org.fourthline.cling.model.meta.a<k>[] aVarArr, m<k>[] mVarArr) throws ValidationException {
        return new k(sVar, rVar, uri, uri2, uri3, aVarArr, mVarArr);
    }

    @Override // ql.a
    /* JADX INFO: renamed from: N, reason: from bridge method before code generation */
    public k[] D(int i) {
        return new k[i];
    }

    @Override // ql.a
    public sl.c[] a(il.g gVar) {
        ArrayList arrayList = new ArrayList();
        for (k kVar : u()) {
            if (kVar != null) {
                arrayList.add(new sl.f(gVar.h(kVar), kVar));
            }
        }
        if (w()) {
            for (i iVar : p()) {
                if (iVar != null) {
                    arrayList.addAll(Arrays.asList(iVar.a(gVar)));
                }
            }
        }
        return (sl.c[]) arrayList.toArray(new sl.c[arrayList.size()]);
    }

    @Override // ql.a
    /* JADX INFO: renamed from: H, reason: from bridge method before code generation */
    public i e(z zVar) {
        return d(zVar, this);
    }

    @Override // ql.a
    /* JADX INFO: renamed from: J, reason: from bridge method before code generation */
    public i t() {
        if (A()) {
            return this;
        }
        i iVarS = this;
        while (iVarS.s() != null) {
            iVarS = iVarS.s();
        }
        return iVarS;
    }

    public URL O(URI uri) {
        if (m() != null && m().a() != null) {
            return URIUtil.b(m().a(), uri);
        }
        return URIUtil.b(r().d(), uri);
    }

    @Override // ql.a
    /* JADX INFO: renamed from: P, reason: from bridge method before code generation */
    public i[] F(Collection<i> collection) {
        return (i[]) collection.toArray(new i[collection.size()]);
    }

    public k[] Q(Collection<k> collection) {
        return (k[]) collection.toArray(new k[collection.size()]);
    }
}
