package ql;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.fourthline.cling.model.ValidationException;
import ul.r;
import ul.s;

/* JADX INFO: compiled from: LocalService.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f<T> extends l<e, f> {
    public final Map<org.fourthline.cling.model.meta.a, jl.c> g;
    public final Map<m, tl.c> h;
    public final Set<Class> i;
    public final boolean j;
    public il.j k;

    public f(s sVar, r rVar, org.fourthline.cling.model.meta.a[] aVarArr, m[] mVarArr) throws ValidationException {
        super(sVar, rVar, aVarArr, mVarArr);
        this.k = null;
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new HashSet();
        this.j = true;
    }

    public synchronized il.j<T> q() {
        il.j<T> jVar;
        jVar = this.k;
        if (jVar == null) {
            throw new IllegalStateException("Unmanaged service, no implementation instance available");
        }
        return jVar;
    }

    public synchronized void v(il.j<T> jVar) {
        if (this.k != null) {
            throw new IllegalStateException("Manager is final");
        }
        this.k = jVar;
    }

    public tl.c o(m mVar) {
        return this.h.get(mVar);
    }

    public jl.c p(org.fourthline.cling.model.meta.a aVar) {
        return this.g.get(aVar);
    }

    public Set<Class> r() {
        return this.i;
    }

    public boolean t(Object obj) {
        return obj != null && s(obj.getClass());
    }

    @Override // ql.l
    public String toString() {
        return super.toString() + ", Manager: " + this.k;
    }

    public boolean u() {
        return this.j;
    }

    public tl.c n(String str) {
        m<f> mVarH = h(str);
        if (mVarH != null) {
            return o(mVarH);
        }
        return null;
    }

    public boolean s(Class cls) {
        return il.f.e(r(), cls);
    }

    public f(s sVar, r rVar, Map<org.fourthline.cling.model.meta.a, jl.c> map, Map<m, tl.c> map2, Set<Class> set, boolean z) throws ValidationException {
        super(sVar, rVar, (org.fourthline.cling.model.meta.a[]) map.keySet().toArray(new org.fourthline.cling.model.meta.a[map.size()]), (m[]) map2.keySet().toArray(new m[map2.size()]));
        this.j = z;
        this.i = set;
        this.h = map2;
        this.g = map;
    }
}
