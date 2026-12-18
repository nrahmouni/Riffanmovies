package nl;

import org.fourthline.cling.model.message.header.UpnpHeader;
import pl.d0;
import pl.s;

/* JADX INFO: compiled from: OutgoingSearchResponseRootDevice.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class l extends j {
    public l(ll.b bVar, il.e eVar, ql.e eVar2) {
        super(bVar, eVar, eVar2);
        j().m(UpnpHeader.Type.ST, new s());
        j().m(UpnpHeader.Type.USN, new d0(eVar2.r().b()));
    }
}
