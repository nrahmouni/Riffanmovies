package nl;

import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: OutgoingSearchResponseDeviceType.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class k extends j {
    public k(ll.b bVar, il.e eVar, ql.e eVar2) {
        super(bVar, eVar, eVar2);
        j().m(UpnpHeader.Type.ST, new pl.e(eVar2.getType()));
        j().m(UpnpHeader.Type.USN, new pl.f(eVar2.r().b(), eVar2.getType()));
    }
}
