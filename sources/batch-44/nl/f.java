package nl;

import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.types.NotificationSubtype;
import pl.d0;
import pl.s;

/* JADX INFO: compiled from: OutgoingNotificationRequestRootDevice.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class f extends d {
    public f(il.e eVar, ql.e eVar2, NotificationSubtype notificationSubtype) {
        super(eVar, eVar2, notificationSubtype);
        j().m(UpnpHeader.Type.NT, new s());
        j().m(UpnpHeader.Type.USN, new d0(eVar2.r().b()));
        if ("true".equals(System.getProperty("org.fourthline.cling.network.announceMACAddress")) && eVar.b().b() != null) {
            j().m(UpnpHeader.Type.EXT_IFACE_MAC, new pl.j(eVar.b().b()));
        }
    }
}
