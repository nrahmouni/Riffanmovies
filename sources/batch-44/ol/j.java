package ol;

import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.header.UpnpHeader;
import pl.y;

/* JADX INFO: compiled from: OutgoingUnsubscribeRequestMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class j extends org.fourthline.cling.model.message.b {
    public j(kl.c cVar, ll.c cVar2) {
        super(UpnpRequest.Method.UNSUBSCRIBE, cVar.S());
        j().m(UpnpHeader.Type.SID, new y(cVar.I()));
        if (cVar2 != null) {
            j().putAll(cVar2);
        }
    }
}
