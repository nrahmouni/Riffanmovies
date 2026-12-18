package pl;

import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.types.NotificationSubtype;

/* JADX INFO: compiled from: NTSHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class p extends UpnpHeader<NotificationSubtype> {
    public p() {
    }

    public p(NotificationSubtype notificationSubtype) {
        e(notificationSubtype);
    }

    public String a() {
        return ((NotificationSubtype) b()).getHeaderString();
    }

    public void d(String str) throws InvalidHeaderException {
        for (NotificationSubtype notificationSubtype : NotificationSubtype.values()) {
            if (str.equals(notificationSubtype.getHeaderString())) {
                e(notificationSubtype);
                break;
            }
        }
        if (b() != null) {
            return;
        }
        throw new InvalidHeaderException("Invalid NTS header value: " + str);
    }
}
