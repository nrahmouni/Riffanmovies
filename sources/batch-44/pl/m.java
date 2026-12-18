package pl;

import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: MXHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class m extends UpnpHeader<Integer> {
    public static final Integer c = 3;

    public m() {
        e(c);
    }

    public m(Integer num) {
        e(num);
    }

    public String a() {
        return ((Integer) b()).toString();
    }

    public void d(String str) throws InvalidHeaderException {
        try {
            Integer numValueOf = Integer.valueOf(Integer.parseInt(str));
            if (numValueOf.intValue() >= 0 && numValueOf.intValue() <= 120) {
                e(numValueOf);
            } else {
                e(c);
            }
        } catch (Exception unused) {
            throw new InvalidHeaderException("Can't parse MX seconds integer from: " + str);
        }
    }
}
