package ql;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.meta.ActionArgument;
import org.fourthline.cling.model.types.Datatype;
import ql.a;
import ql.l;
import ul.r;
import ul.s;

/* JADX INFO: compiled from: Service.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class l<D extends a, S extends l> {
    public static final Logger f = Logger.getLogger(l.class.getName());
    public final s a;
    public final r b;
    public final Map<String, org.fourthline.cling.model.meta.a> c = new HashMap();
    public final Map<String, m> d = new HashMap();
    public D e;

    public org.fourthline.cling.model.meta.a<S> a(String str) {
        Map<String, org.fourthline.cling.model.meta.a> map = this.c;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public org.fourthline.cling.model.meta.a<S>[] b() {
        Map<String, org.fourthline.cling.model.meta.a> map = this.c;
        if (map == null) {
            return null;
        }
        return (org.fourthline.cling.model.meta.a[]) map.values().toArray(new org.fourthline.cling.model.meta.a[this.c.values().size()]);
    }

    public D d() {
        return this.e;
    }

    public r f() {
        return this.b;
    }

    public s g() {
        return this.a;
    }

    public m<S> h(String str) {
        if ("VirtualQueryActionInput".equals(str)) {
            return new m<>("VirtualQueryActionInput", new p(Datatype.Builtin.STRING.getDatatype()));
        }
        if ("VirtualQueryActionOutput".equals(str)) {
            return new m<>("VirtualQueryActionOutput", new p(Datatype.Builtin.STRING.getDatatype()));
        }
        Map<String, m> map = this.d;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public m<S>[] i() {
        Map<String, m> map = this.d;
        if (map == null) {
            return null;
        }
        return (m[]) map.values().toArray(new m[this.d.values().size()]);
    }

    public void l(D d) {
        if (this.e != null) {
            throw new IllegalStateException("Final value has been set already, model is immutable");
        }
        this.e = d;
    }

    public List<il.k> m() {
        ArrayList arrayList = new ArrayList();
        if (g() == null) {
            arrayList.add(new il.k(getClass(), "serviceType", "Service type/info is required"));
        }
        if (f() == null) {
            arrayList.add(new il.k(getClass(), "serviceId", "Service ID is required"));
        }
        if (k()) {
            for (m<S> mVar : i()) {
                arrayList.addAll(mVar.g());
            }
        }
        if (j()) {
            for (org.fourthline.cling.model.meta.a<S> aVar : b()) {
                List listK = aVar.k();
                if (listK.size() > 0) {
                    this.c.remove(aVar.d());
                    f.warning("Discarding invalid action of service '" + f() + "': " + aVar.d());
                    Iterator it = listK.iterator();
                    while (it.hasNext()) {
                        f.warning("Invalid action '" + aVar.d() + "': " + ((il.k) it.next()));
                    }
                }
            }
        }
        return arrayList;
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ") ServiceId: " + f();
    }

    public l(s sVar, r rVar, org.fourthline.cling.model.meta.a<S>[] aVarArr, m<S>[] mVarArr) throws ValidationException {
        this.a = sVar;
        this.b = rVar;
        if (aVarArr != null) {
            for (org.fourthline.cling.model.meta.a<S> aVar : aVarArr) {
                this.c.put(aVar.d(), aVar);
                aVar.j(this);
            }
        }
        if (mVarArr != null) {
            for (m<S> mVar : mVarArr) {
                this.d.put(mVar.b(), mVar);
                mVar.f(this);
            }
        }
    }

    public Datatype<S> c(ActionArgument actionArgument) {
        return e(actionArgument).d().d();
    }

    public m<S> e(ActionArgument actionArgument) {
        return h(actionArgument.f());
    }

    public boolean j() {
        if (b() != null && b().length > 0) {
            return true;
        }
        return false;
    }

    public boolean k() {
        if (i() != null && i().length > 0) {
            return true;
        }
        return false;
    }
}
