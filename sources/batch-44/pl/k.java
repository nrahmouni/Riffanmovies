package pl;

import java.net.MalformedURLException;
import java.net.URL;
import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: LocationHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class k extends UpnpHeader<URL> {
    public k() {
    }

    public k(URL url) {
        e(url);
    }

    public void d(String str) throws InvalidHeaderException {
        try {
            e(new URL(str));
        } catch (MalformedURLException e) {
            throw new InvalidHeaderException("Invalid URI: " + e.getMessage());
        }
    }

    public String a() {
        return ((URL) b()).toString();
    }
}
