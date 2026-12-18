package dm;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a {
    public List<j> a = new ArrayList();

    public List<j> a() {
        return this.a;
    }

    public boolean b() {
        Iterator<j> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().b().size() > 0) {
                return true;
            }
        }
        return false;
    }

    public void c(org.fourthline.cling.model.types.b bVar, b bVar2) {
        j jVar = null;
        for (j jVar2 : a()) {
            if (jVar2.a().equals(bVar)) {
                jVar = jVar2;
            }
        }
        if (jVar == null) {
            jVar = new j(bVar);
            a().add(jVar);
        }
        Iterator<b> it = jVar.b().iterator();
        while (it.hasNext()) {
            if (it.next().getClass().equals(bVar2.getClass())) {
                it.remove();
            }
        }
        jVar.b().add(bVar2);
    }
}
