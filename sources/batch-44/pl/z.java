package pl;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: TimeoutHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class z extends UpnpHeader<Integer> {
    public static final Integer c = Integer.MAX_VALUE;
    public static final Pattern d = Pattern.compile("Second-(?:([0-9]+)|infinite)");

    public z() {
        e(1800);
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Second-");
        sb2.append(((Integer) b()).equals(c) ? "infinite" : (Serializable) b());
        return sb2.toString();
    }

    public void d(String str) throws InvalidHeaderException {
        Matcher matcher = d.matcher(str);
        if (!matcher.matches()) {
            throw new InvalidHeaderException("Can't parse timeout seconds integer from: " + str);
        }
        if (matcher.group(1) != null) {
            e(Integer.valueOf(Integer.parseInt(matcher.group(1))));
        } else {
            e(c);
        }
    }

    public z(int i) {
        e(Integer.valueOf(i));
    }
}
