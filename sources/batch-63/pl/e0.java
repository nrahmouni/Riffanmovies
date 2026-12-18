package pl;

import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: UserAgentHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class e0 extends UpnpHeader<String> {
    public e0() {
    }

    public e0(String str) {
        e(str);
    }

    public String a() {
        return (String) b();
    }

    public void d(String str) throws InvalidHeaderException {
        e(str);
    }
}
