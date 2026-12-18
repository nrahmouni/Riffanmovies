package ol;

import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.header.UpnpHeader;
import pl.u;
import pl.y;
import pl.z;

/* JADX INFO: compiled from: OutgoingSubscribeResponseMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class i extends org.fourthline.cling.model.message.c {
    public i(UpnpResponse.Status status) {
        super(status);
    }

    public i(kl.b bVar) {
        super(new UpnpResponse(UpnpResponse.Status.OK));
        j().m(UpnpHeader.Type.SERVER, new u());
        j().m(UpnpHeader.Type.SID, new y(bVar.I()));
        j().m(UpnpHeader.Type.TIMEOUT, new z(bVar.k()));
    }
}
