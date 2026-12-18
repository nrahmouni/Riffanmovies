package pl;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: CallbackHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b extends UpnpHeader<List<URL>> {
    public static final Logger c = Logger.getLogger(b.class.getName());

    public b() {
        e(new ArrayList());
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder();
        for (URL url : (List) b()) {
            sb2.append("<");
            sb2.append(url.toString());
            sb2.append(">");
        }
        return sb2.toString();
    }

    public b(List<URL> list) {
        this();
        ((List) b()).addAll(list);
    }

    public void d(String str) throws InvalidHeaderException {
        if (str.length() == 0) {
            return;
        }
        if (str.contains("<") && str.contains(">")) {
            String strReplaceAll = str.replaceAll("<", "");
            String[] strArrSplit = strReplaceAll.split(">");
            try {
                ArrayList arrayList = new ArrayList();
                for (String str2 : strArrSplit) {
                    String strTrim = str2.trim();
                    if (!strTrim.startsWith("http://")) {
                        c.warning("Discarding non-http callback URL: " + strTrim);
                    } else {
                        URL url = new URL(strTrim);
                        try {
                            url.toURI();
                            arrayList.add(url);
                        } catch (URISyntaxException e) {
                            c.log(Level.WARNING, "Discarding callback URL, not a valid URI on this platform: " + url, (Throwable) e);
                        }
                    }
                }
                e(arrayList);
                return;
            } catch (MalformedURLException e2) {
                throw new InvalidHeaderException("Can't parse callback URLs from '" + strReplaceAll + "': " + e2);
            }
        }
        throw new InvalidHeaderException("URLs not in brackets: " + str);
    }
}
