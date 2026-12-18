package pl;

import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: EventSequenceHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class h extends UpnpHeader<org.fourthline.cling.model.types.b> {
    public h() {
    }

    public h(long j2) {
        e(new org.fourthline.cling.model.types.b(j2));
    }

    public void d(String str) throws InvalidHeaderException {
        if (!"0".equals(str)) {
            while (str.startsWith("0")) {
                str = str.substring(1);
            }
        }
        try {
            e(new org.fourthline.cling.model.types.b(str));
        } catch (NumberFormatException e) {
            throw new InvalidHeaderException("Invalid event sequence, " + e.getMessage());
        }
    }

    public String a() {
        return ((org.fourthline.cling.model.types.b) b()).toString();
    }
}
