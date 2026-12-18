package ol;

import java.net.URL;
import java.util.List;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.header.UpnpHeader;
import pl.o;
import pl.z;

/* JADX INFO: compiled from: OutgoingSubscribeRequestMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class h extends org.fourthline.cling.model.message.b {
    public h(kl.c cVar, List<URL> list, ll.c cVar2) {
        super(UpnpRequest.Method.SUBSCRIBE, cVar.S());
        j().m(UpnpHeader.Type.CALLBACK, new pl.b(list));
        j().m(UpnpHeader.Type.NT, new o());
        j().m(UpnpHeader.Type.TIMEOUT, new z(cVar.G()));
        if (cVar2 != null) {
            j().putAll(cVar2);
        }
    }

    public boolean y() {
        if (((List) ((pl.b) j().r(UpnpHeader.Type.CALLBACK, pl.b.class)).b()).size() > 0) {
            return true;
        }
        return false;
    }
}
