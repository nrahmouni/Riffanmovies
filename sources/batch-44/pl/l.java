package pl;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.message.header.UpnpHeader;

/* JADX INFO: compiled from: MANHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class l extends UpnpHeader<String> {
    public static final Pattern d = Pattern.compile("\"(.+?)\"(;.+?)??");
    public static final Pattern e = Pattern.compile(";\\s?ns\\s?=\\s?([0-9]{2})");
    public String c;

    public l() {
    }

    public l(String str) {
        e(str);
    }

    public void d(String str) throws InvalidHeaderException {
        Matcher matcher = d.matcher(str);
        if (!matcher.matches()) {
            throw new InvalidHeaderException("Invalid MAN header value: " + str);
        }
        e(matcher.group(1));
        if (matcher.group(2) != null) {
            Matcher matcher2 = e.matcher(matcher.group(2));
            if (matcher2.matches()) {
                g(matcher2.group(1));
                return;
            }
            throw new InvalidHeaderException("Invalid namespace in MAN header value: " + str);
        }
    }

    public String f() {
        return this.c;
    }

    public void g(String str) {
        this.c = str;
    }

    public String a() {
        if (b() == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\"");
        sb2.append((String) b());
        sb2.append("\"");
        if (f() != null) {
            sb2.append("; ns=");
            sb2.append(f());
        }
        return sb2.toString();
    }
}
