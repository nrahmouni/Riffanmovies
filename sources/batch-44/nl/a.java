package nl;

import java.net.URL;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.types.NotificationSubtype;
import pl.c0;
import pl.d0;
import pl.w;
import ul.o;
import ul.p;
import ul.z;

/* JADX INFO: compiled from: IncomingNotificationRequest.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a extends ll.b<UpnpRequest> {
    public a(ll.b<UpnpRequest> bVar) {
        super(bVar);
    }

    public z A() {
        ll.c cVarJ = j();
        UpnpHeader.Type type = UpnpHeader.Type.USN;
        UpnpHeader upnpHeaderR = cVarJ.r(type, d0.class);
        if (upnpHeaderR != null) {
            return (z) upnpHeaderR.b();
        }
        UpnpHeader upnpHeaderR2 = j().r(type, c0.class);
        if (upnpHeaderR2 != null) {
            return (z) upnpHeaderR2.b();
        }
        UpnpHeader upnpHeaderR3 = j().r(type, pl.f.class);
        if (upnpHeaderR3 != null) {
            return ((o) upnpHeaderR3.b()).b();
        }
        UpnpHeader upnpHeaderR4 = j().r(type, w.class);
        if (upnpHeaderR4 != null) {
            return ((p) upnpHeaderR4.b()).b();
        }
        return null;
    }

    public boolean B() {
        pl.p pVar = (pl.p) j().r(UpnpHeader.Type.NTS, pl.p.class);
        if (pVar != null && ((NotificationSubtype) pVar.b()).equals(NotificationSubtype.ALIVE)) {
            return true;
        }
        return false;
    }

    public boolean C() {
        pl.p pVar = (pl.p) j().r(UpnpHeader.Type.NTS, pl.p.class);
        if (pVar != null && ((NotificationSubtype) pVar.b()).equals(NotificationSubtype.BYEBYE)) {
            return true;
        }
        return false;
    }

    public byte[] x() {
        pl.j jVar = (pl.j) j().r(UpnpHeader.Type.EXT_IFACE_MAC, pl.j.class);
        if (jVar != null) {
            return (byte[]) jVar.b();
        }
        return null;
    }

    public URL y() {
        pl.k kVar = (pl.k) j().r(UpnpHeader.Type.LOCATION, pl.k.class);
        if (kVar != null) {
            return (URL) kVar.b();
        }
        return null;
    }

    public Integer z() {
        pl.n nVar = (pl.n) j().r(UpnpHeader.Type.MAX_AGE, pl.n.class);
        if (nVar != null) {
            return (Integer) nVar.b();
        }
        return null;
    }
}
