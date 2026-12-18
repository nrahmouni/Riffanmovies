package dm;

import dm.m;
import java.util.ArrayList;
import java.util.Collection;
import org.fourthline.cling.support.lastchange.LastChangeParser;

/* JADX INFO: compiled from: LastChangeAwareServiceManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class l<T extends m> extends il.b<T> {
    public final LastChangeParser g;

    public l(ql.f<T> fVar, LastChangeParser lastChangeParser) {
        this(fVar, null, lastChangeParser);
    }

    public l(ql.f<T> fVar, Class<T> cls, LastChangeParser lastChangeParser) {
        super(fVar, cls);
        this.g = lastChangeParser;
    }

    public Collection<tl.d> l() throws Exception {
        k kVar = new k(n());
        org.fourthline.cling.model.types.b[] bVarArrA = ((m) getImplementation()).a();
        if (bVarArrA.length > 0) {
            for (org.fourthline.cling.model.types.b bVar : bVarArrA) {
                ((m) getImplementation()).b(kVar, bVar);
            }
        } else {
            ((m) getImplementation()).b(kVar, new org.fourthline.cling.model.types.b(0L));
        }
        ql.m mVarH = i().h("LastChange");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new tl.d(mVarH, kVar.toString()));
        return arrayList;
    }

    public LastChangeParser n() {
        return this.g;
    }
}
