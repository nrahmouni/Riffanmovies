package ml;

import org.fourthline.cling.model.message.UpnpResponse;

/* JADX INFO: compiled from: IncomingActionResponseMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class e extends org.fourthline.cling.model.message.c implements c {
    public e(org.fourthline.cling.model.message.c cVar) {
        super(cVar);
    }

    @Override // ml.a
    public String a() {
        return null;
    }

    public e(UpnpResponse upnpResponse) {
        super(upnpResponse);
    }

    public boolean u() {
        int iD = ((UpnpResponse) k()).d();
        if (((UpnpResponse) k()).f() && iD != UpnpResponse.Status.METHOD_NOT_SUPPORTED.getStatusCode() && (iD != UpnpResponse.Status.INTERNAL_SERVER_ERROR.getStatusCode() || !n())) {
            return true;
        }
        return false;
    }

    public boolean v() {
        if (n() && ((UpnpResponse) k()).d() == UpnpResponse.Status.INTERNAL_SERVER_ERROR.getStatusCode()) {
            return true;
        }
        return false;
    }
}
