package pk;

import java.io.IOException;
import java.util.Collection;
import nk.i;
import nk.j;
import org.eclipse.jetty.util.LazyList;
import tk.p;

/* JADX INFO: compiled from: AbstractHandlerContainer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class b extends a implements j {
    @Override // nk.j
    public i[] V(Class<?> cls) {
        return (i[]) LazyList.toArray(x0(null, cls), cls);
    }

    @Override // nk.j
    public i[] p() {
        return (i[]) LazyList.toArray(x0(null, null), i.class);
    }

    public Object x0(Object obj, Class<?> cls) {
        return obj;
    }

    public <T extends i> T z0(Class<T> cls) {
        Object objX0 = x0(null, cls);
        if (objX0 == null) {
            return null;
        }
        return (T) LazyList.get(objX0, 0);
    }

    public Object y0(i iVar, Object obj, Class<i> cls) {
        if (iVar == null) {
            return obj;
        }
        if (cls == null || cls.isAssignableFrom(iVar.getClass())) {
            obj = LazyList.add(obj, iVar);
        }
        if (iVar instanceof b) {
            return ((b) iVar).x0(obj, cls);
        }
        if (!(iVar instanceof j)) {
            return obj;
        }
        j jVar = (j) iVar;
        return LazyList.addArray(obj, cls == null ? jVar.p() : jVar.V(cls));
    }

    public void z(Appendable appendable, String str) throws IOException {
        s0(appendable);
        uk.b.p0(appendable, str, new Collection[]{u0(), p.a(P())});
    }
}
