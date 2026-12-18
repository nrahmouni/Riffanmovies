package nl;

import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.types.NotificationSubtype;
import pl.c0;

/* JADX INFO: compiled from: OutgoingNotificationRequestUDN.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class h extends d {
    public h(il.e eVar, ql.e eVar2, NotificationSubtype notificationSubtype) {
        super(eVar, eVar2, notificationSubtype);
        j().m(UpnpHeader.Type.NT, new c0(eVar2.r().b()));
        j().m(UpnpHeader.Type.USN, new c0(eVar2.r().b()));
    }
}
