package ol;

import java.util.ArrayList;
import java.util.List;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.types.NotificationSubtype;
import pl.o;
import pl.p;
import pl.y;
import ql.k;

/* JADX INFO: compiled from: IncomingEventRequestMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a extends org.fourthline.cling.model.message.b {
    public final List<tl.d> h;
    public final k i;

    public List<tl.d> A() {
        return this.h;
    }

    @Override // org.fourthline.cling.model.message.UpnpMessage
    public String toString() {
        return super.toString() + " SEQUENCE: " + y().c();
    }

    public k z() {
        return this.i;
    }

    public a(org.fourthline.cling.model.message.b bVar, k kVar) {
        super(bVar);
        this.h = new ArrayList();
        this.i = kVar;
    }

    public String B() {
        y yVar = (y) j().r(UpnpHeader.Type.SID, y.class);
        if (yVar != null) {
            return (String) yVar.b();
        }
        return null;
    }

    public boolean C() {
        o oVar = (o) j().r(UpnpHeader.Type.NT, o.class);
        p pVar = (p) j().r(UpnpHeader.Type.NTS, p.class);
        if (oVar != null && oVar.b() != null && pVar != null && ((NotificationSubtype) pVar.b()).equals(NotificationSubtype.PROPCHANGE)) {
            return true;
        }
        return false;
    }

    public org.fourthline.cling.model.types.b y() {
        pl.h hVar = (pl.h) j().r(UpnpHeader.Type.SEQ, pl.h.class);
        if (hVar != null) {
            return (org.fourthline.cling.model.types.b) hVar.b();
        }
        return null;
    }
}
