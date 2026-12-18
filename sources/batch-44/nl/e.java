package nl;

import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.types.NotificationSubtype;

/* JADX INFO: compiled from: OutgoingNotificationRequestDeviceType.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e extends d {
    public e(il.e eVar, ql.e eVar2, NotificationSubtype notificationSubtype) {
        super(eVar, eVar2, notificationSubtype);
        j().m(UpnpHeader.Type.NT, new pl.e(eVar2.getType()));
        j().m(UpnpHeader.Type.USN, new pl.f(eVar2.r().b(), eVar2.getType()));
    }
}
