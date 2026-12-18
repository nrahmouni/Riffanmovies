package pl;

import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: ServiceTypeHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class v extends UpnpHeader<ul.s> {
    public v() {
    }

    public v(ul.s sVar) {
        e(sVar);
    }

    public String a() {
        return ((ul.s) b()).toString();
    }

    public void d(String str) throws InvalidHeaderException {
        try {
            e(ul.s.d(str));
        } catch (RuntimeException e) {
            throw new InvalidHeaderException("Invalid service type header value, " + e.getMessage());
        }
    }
}
