package pl;

import org.fourthline.cling.model.message.header.InvalidHeaderException;

/* JADX INFO: compiled from: UDADeviceTypeHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a0 extends e {
    public a0() {
    }

    public a0(ul.j jVar) {
        super(jVar);
    }

    public void d(String str) throws InvalidHeaderException {
        try {
            e(ul.w.e(str));
        } catch (Exception e) {
            throw new InvalidHeaderException("Invalid UDA device type header value, " + e.getMessage());
        }
    }
}
