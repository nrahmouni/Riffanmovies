package ol;

import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: OutgoingEventResponseMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class f extends org.fourthline.cling.model.message.c {
    public f() {
        super(new UpnpResponse(UpnpResponse.Status.OK));
        j().m(UpnpHeader.Type.CONTENT_TYPE, new pl.d());
    }

    public f(UpnpResponse upnpResponse) {
        super(upnpResponse);
        j().m(UpnpHeader.Type.CONTENT_TYPE, new pl.d());
    }
}
