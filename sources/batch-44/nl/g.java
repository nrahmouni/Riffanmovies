package nl;

import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.types.NotificationSubtype;
import pl.v;
import pl.w;
import ul.s;

/* JADX INFO: compiled from: OutgoingNotificationRequestServiceType.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class g extends d {
    public g(il.e eVar, ql.e eVar2, NotificationSubtype notificationSubtype, s sVar) {
        super(eVar, eVar2, notificationSubtype);
        j().m(UpnpHeader.Type.NT, new v(sVar));
        j().m(UpnpHeader.Type.USN, new w(eVar2.r().b(), sVar));
    }
}
