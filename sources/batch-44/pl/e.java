package pl;

import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: DeviceTypeHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e extends UpnpHeader<ul.j> {
    public e() {
    }

    public e(ul.j jVar) {
        e(jVar);
    }

    public String a() {
        return ((ul.j) b()).toString();
    }

    public void d(String str) throws InvalidHeaderException {
        try {
            e(ul.j.d(str));
        } catch (RuntimeException e) {
            throw new InvalidHeaderException("Invalid device type header value, " + e.getMessage());
        }
    }
}
