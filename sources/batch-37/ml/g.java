package ml;

import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.header.UpnpHeader;
import pl.u;

/* JADX INFO: compiled from: OutgoingActionResponseMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class g extends org.fourthline.cling.model.message.c implements c {
    public String g;

    public g(org.fourthline.cling.model.meta.a aVar) {
        this(UpnpResponse.Status.OK, aVar);
    }

    public g(UpnpResponse.Status status) {
        this(status, null);
    }

    @Override // ml.a
    public String a() {
        return this.g;
    }

    public g(UpnpResponse.Status status, org.fourthline.cling.model.meta.a aVar) {
        super(new UpnpResponse(status));
        if (aVar != null) {
            if (aVar instanceof org.fourthline.cling.model.meta.b) {
                this.g = "urn:schemas-upnp-org:control-1-0";
            } else {
                this.g = aVar.g().g().toString();
            }
        }
        u();
    }

    public void u() {
        j().m(UpnpHeader.Type.CONTENT_TYPE, new pl.d(pl.d.d));
        j().m(UpnpHeader.Type.SERVER, new u());
        j().m(UpnpHeader.Type.EXT, new pl.g());
    }
}
