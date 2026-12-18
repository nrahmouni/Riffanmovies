package pl;

import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: ServiceUSNHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class w extends UpnpHeader<ul.p> {
    public w() {
    }

    public w(ul.z zVar, ul.s sVar) {
        e(new ul.p(zVar, sVar));
    }

    public String a() {
        return ((ul.p) b()).toString();
    }

    public void d(String str) throws InvalidHeaderException {
        try {
            e(ul.p.c(str));
        } catch (Exception e) {
            throw new InvalidHeaderException("Invalid service USN header value, " + e.getMessage());
        }
    }
}
