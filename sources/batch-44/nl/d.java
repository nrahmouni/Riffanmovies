package nl;

import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.types.NotificationSubtype;
import pl.p;
import pl.u;

/* JADX INFO: compiled from: OutgoingNotificationRequest.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class d extends org.fourthline.cling.model.message.a<UpnpRequest> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public NotificationSubtype f18j;

    public d(il.e eVar, ql.e eVar2, NotificationSubtype notificationSubtype) {
        super(new UpnpRequest(UpnpRequest.Method.NOTIFY), il.f.d("239.255.255.250"), 1900);
        this.f18j = notificationSubtype;
        j().m(UpnpHeader.Type.MAX_AGE, new pl.n(eVar2.r().a()));
        j().m(UpnpHeader.Type.LOCATION, new pl.k(eVar.c()));
        j().m(UpnpHeader.Type.SERVER, new u());
        j().m(UpnpHeader.Type.HOST, new pl.i());
        j().m(UpnpHeader.Type.NTS, new p(notificationSubtype));
    }

    public NotificationSubtype getType() {
        return this.f18j;
    }
}
