package am;

import java.util.logging.Logger;
import jl.d;
import ql.l;

/* JADX INFO: compiled from: Stop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class c extends hl.a {
    public static Logger c = Logger.getLogger(c.class.getName());

    public c(l lVar) {
        this(new org.fourthline.cling.model.types.b(0L), lVar);
    }

    public c(org.fourthline.cling.model.types.b bVar, l lVar) {
        super(new d(lVar.a("Stop")));
        e().j("InstanceID", bVar);
    }

    @Override // hl.a
    public void h(d dVar) {
        c.fine("Execution successful");
    }
}
