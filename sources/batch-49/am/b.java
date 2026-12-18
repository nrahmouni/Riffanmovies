package am;

import java.util.logging.Logger;
import jl.d;
import ql.l;

/* JADX INFO: compiled from: SetAVTransportURI.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class b extends hl.a {
    public static Logger c = Logger.getLogger(b.class.getName());

    public b(l lVar, String str, String str2) {
        this(new org.fourthline.cling.model.types.b(0L), lVar, str, str2);
    }

    public b(org.fourthline.cling.model.types.b bVar, l lVar, String str, String str2) {
        super(new d(lVar.a("SetAVTransportURI")));
        c.fine("Creating SetAVTransportURI action for URI: " + str);
        e().j("InstanceID", bVar);
        e().j("CurrentURI", str);
        e().j("CurrentURIMetaData", str2);
    }

    @Override // hl.a
    public void h(d dVar) {
        c.fine("Execution successful");
    }
}
