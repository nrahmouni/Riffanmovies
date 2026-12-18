package pl;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: MaxAgeHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class n extends UpnpHeader<Integer> {
    public static final Pattern c = Pattern.compile(".*max-age\\s*=\\s*([0-9]+).*");

    public n(Integer num) {
        e(num);
    }

    public String a() {
        return "max-age=" + ((Integer) b()).toString();
    }

    public void d(String str) throws InvalidHeaderException {
        Matcher matcher = c.matcher(str.toLowerCase(Locale.ROOT));
        if (matcher.matches()) {
            e(Integer.valueOf(Integer.parseInt(matcher.group(1))));
            return;
        }
        throw new InvalidHeaderException("Invalid cache-control value, can't parse max-age seconds: " + str);
    }

    public n() {
        e(1800);
    }
}
