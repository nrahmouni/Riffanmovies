package nl;

import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.types.NotificationSubtype;

/* JADX INFO: compiled from: IncomingSearchRequest.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b extends ll.b<UpnpRequest> {
    public b(ll.b<UpnpRequest> bVar) {
        super(bVar);
    }

    public Integer x() {
        pl.m mVar = (pl.m) j().r(UpnpHeader.Type.MX, pl.m.class);
        if (mVar != null) {
            return (Integer) mVar.b();
        }
        return null;
    }

    public UpnpHeader y() {
        return j().q(UpnpHeader.Type.ST);
    }

    public boolean z() {
        pl.l lVar = (pl.l) j().r(UpnpHeader.Type.MAN, pl.l.class);
        if (lVar != null && ((String) lVar.b()).equals(NotificationSubtype.DISCOVER.getHeaderString())) {
            return true;
        }
        return false;
    }
}
