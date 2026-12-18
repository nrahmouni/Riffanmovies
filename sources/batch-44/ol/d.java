package ol;

import org.fourthline.cling.model.message.header.UpnpHeader;
import pl.o;
import pl.y;

/* JADX INFO: compiled from: IncomingUnsubscribeRequestMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class d extends org.fourthline.cling.model.message.b {
    public final ql.f h;

    public d(org.fourthline.cling.model.message.b bVar, ql.f fVar) {
        super(bVar);
        this.h = fVar;
    }

    public boolean A() {
        if (j().r(UpnpHeader.Type.NT, o.class) != null) {
            return true;
        }
        return false;
    }

    public String y() {
        y yVar = (y) j().r(UpnpHeader.Type.SID, y.class);
        if (yVar != null) {
            return (String) yVar.b();
        }
        return null;
    }

    public boolean z() {
        if (j().r(UpnpHeader.Type.CALLBACK, pl.b.class) != null) {
            return true;
        }
        return false;
    }
}
