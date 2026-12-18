package ol;

import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.header.UpnpHeader;
import pl.y;
import pl.z;

/* JADX INFO: compiled from: OutgoingRenewalRequestMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class g extends org.fourthline.cling.model.message.b {
    public g(kl.c cVar, ll.c cVar2) {
        super(UpnpRequest.Method.SUBSCRIBE, cVar.S());
        j().m(UpnpHeader.Type.SID, new y(cVar.I()));
        j().m(UpnpHeader.Type.TIMEOUT, new z(cVar.G()));
        if (cVar2 != null) {
            j().putAll(cVar2);
        }
    }
}
