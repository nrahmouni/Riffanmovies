package nl;

import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.header.UpnpHeader;
import pl.u;

/* JADX INFO: compiled from: OutgoingSearchResponse.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class j extends org.fourthline.cling.model.message.a<UpnpResponse> {
    public j(ll.b bVar, il.e eVar, ql.e eVar2) {
        super(new UpnpResponse(UpnpResponse.Status.OK), bVar.v(), bVar.w());
        j().m(UpnpHeader.Type.MAX_AGE, new pl.n(eVar2.r().a()));
        j().m(UpnpHeader.Type.LOCATION, new pl.k(eVar.c()));
        j().m(UpnpHeader.Type.SERVER, new u());
        j().m(UpnpHeader.Type.EXT, new pl.g());
        if (!"true".equals(System.getProperty("org.fourthline.cling.network.announceMACAddress")) || eVar.b().b() == null) {
            return;
        }
        j().m(UpnpHeader.Type.EXT_IFACE_MAC, new pl.j(eVar.b().b()));
    }
}
