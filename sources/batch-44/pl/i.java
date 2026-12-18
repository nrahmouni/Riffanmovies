package pl;

import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: HostHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class i extends UpnpHeader<ul.m> {
    public int c = 1900;
    public String d = "239.255.255.250";

    public void d(String str) throws InvalidHeaderException {
        if (!str.contains(":")) {
            this.d = str;
            e(new ul.m(str, this.c));
            return;
        }
        try {
            this.c = Integer.valueOf(str.substring(str.indexOf(":") + 1)).intValue();
            String strSubstring = str.substring(0, str.indexOf(":"));
            this.d = strSubstring;
            e(new ul.m(strSubstring, this.c));
        } catch (NumberFormatException e) {
            throw new InvalidHeaderException("Invalid HOST header value, can't parse port: " + str + " - " + e.getMessage());
        }
    }

    public i() {
        e(new ul.m("239.255.255.250", 1900));
    }

    public String a() {
        return ((ul.m) b()).toString();
    }
}
