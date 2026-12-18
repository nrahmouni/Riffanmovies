package nl;

import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.types.NotificationSubtype;

/* JADX INFO: compiled from: OutgoingSearchRequest.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class i extends org.fourthline.cling.model.message.a<UpnpRequest> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public UpnpHeader f19j;

    public i(UpnpHeader upnpHeader, int i) {
        super(new UpnpRequest(UpnpRequest.Method.MSEARCH), il.f.d("239.255.255.250"), 1900);
        this.f19j = upnpHeader;
        j().m(UpnpHeader.Type.MAN, new pl.l(NotificationSubtype.DISCOVER.getHeaderString()));
        j().m(UpnpHeader.Type.MX, new pl.m(Integer.valueOf(i)));
        j().m(UpnpHeader.Type.ST, upnpHeader);
        j().m(UpnpHeader.Type.HOST, new pl.i());
    }
}
