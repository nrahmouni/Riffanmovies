package nl;

import org.fourthline.cling.model.message.header.UpnpHeader;
import pl.v;
import pl.w;
import ul.s;

/* JADX INFO: compiled from: OutgoingSearchResponseServiceType.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class m extends j {
    public m(ll.b bVar, il.e eVar, ql.e eVar2, s sVar) {
        super(bVar, eVar, eVar2);
        j().m(UpnpHeader.Type.ST, new v(sVar));
        j().m(UpnpHeader.Type.USN, new w(eVar2.r().b(), sVar));
    }
}
