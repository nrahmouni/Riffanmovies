package pl;

import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: DeviceUSNHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class f extends UpnpHeader<ul.o> {
    public f() {
    }

    public f(ul.z zVar, ul.j jVar) {
        e(new ul.o(zVar, jVar));
    }

    public String a() {
        return ((ul.o) b()).toString();
    }

    public void d(String str) throws InvalidHeaderException {
        try {
            e(ul.o.c(str));
        } catch (Exception e) {
            throw new InvalidHeaderException("Invalid device USN header value, " + e.getMessage());
        }
    }
}
