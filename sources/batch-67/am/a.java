package am;

import java.util.logging.Logger;
import jl.d;
import ql.l;

/* JADX INFO: compiled from: Play.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class a extends hl.a {
    public static Logger c = Logger.getLogger(a.class.getName());

    public a(l lVar, String str) {
        this(new org.fourthline.cling.model.types.b(0L), lVar, str);
    }

    public a(org.fourthline.cling.model.types.b bVar, l lVar, String str) {
        super(new d(lVar.a("Play")));
        e().j("InstanceID", bVar);
        e().j("Speed", str);
    }

    public void h(d dVar) {
        c.fine("Execution successful");
    }
}
