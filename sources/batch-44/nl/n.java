package nl;

import org.fourthline.cling.model.message.header.UpnpHeader;
import pl.c0;

/* JADX INFO: compiled from: OutgoingSearchResponseUDN.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class n extends j {
    public n(ll.b bVar, il.e eVar, ql.e eVar2) {
        super(bVar, eVar, eVar2);
        j().m(UpnpHeader.Type.ST, new c0(eVar2.r().b()));
        j().m(UpnpHeader.Type.USN, new c0(eVar2.r().b()));
    }
}
