package ol;

import org.fourthline.cling.model.message.header.UpnpHeader;
import pl.y;
import pl.z;

/* JADX INFO: compiled from: IncomingSubscribeResponseMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c extends org.fourthline.cling.model.message.c {
    public c(org.fourthline.cling.model.message.c cVar) {
        super(cVar);
    }

    public int u() {
        return ((Integer) ((z) j().r(UpnpHeader.Type.TIMEOUT, z.class)).b()).intValue();
    }

    public String v() {
        return (String) ((y) j().r(UpnpHeader.Type.SID, y.class)).b();
    }

    public boolean w() {
        if (j().r(UpnpHeader.Type.SID, y.class) != null && j().r(UpnpHeader.Type.TIMEOUT, z.class) != null) {
            return true;
        }
        return false;
    }
}
