package ul;

import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: ServiceId.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class r {
    public static final Logger c = Logger.getLogger(r.class.getName());
    public static final Pattern d = Pattern.compile("urn:([a-zA-Z0-9\\-\\.]+):serviceId:([a-zA-Z_0-9\\-:\\.]{1,64})");
    public static final Pattern e = Pattern.compile("urn:([a-zA-Z0-9\\-\\.]+):service:([a-zA-Z_0-9\\-:\\.]{1,64})");
    public String a;
    public String b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.b.equals(rVar.b) && this.a.equals(rVar.a);
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "urn:" + b() + ":serviceId:" + a();
    }

    public r(String str, String str2) {
        if (str != null && !str.matches("[a-zA-Z0-9\\-\\.]+")) {
            throw new IllegalArgumentException("Service ID namespace contains illegal characters");
        }
        this.a = str;
        if (str2 != null && !str2.matches("[a-zA-Z_0-9\\-:\\.]{1,64}")) {
            throw new IllegalArgumentException("Service ID suffix too long (64) or contains illegal characters");
        }
        this.b = str2;
    }

    public static r c(String str) throws InvalidValueException {
        x xVarD;
        try {
            xVarD = x.d(str);
        } catch (Exception unused) {
            xVarD = null;
        }
        if (xVarD != null) {
            return xVarD;
        }
        Matcher matcher = d.matcher(str);
        if (matcher.matches() && matcher.groupCount() >= 2) {
            return new r(matcher.group(1), matcher.group(2));
        }
        Matcher matcher2 = e.matcher(str);
        if (matcher2.matches() && matcher2.groupCount() >= 2) {
            return new r(matcher2.group(1), matcher2.group(2));
        }
        Matcher matcher3 = Pattern.compile("urn:([a-zA-Z0-9\\-\\.]+):serviceId:").matcher(str);
        if (matcher3.matches() && matcher3.groupCount() >= 1) {
            c.warning("UPnP specification violation, no service ID token, defaulting to UNKNOWN: " + str);
            return new r(matcher3.group(1), "UNKNOWN");
        }
        String[] strArrSplit = str.split("[:]");
        if (strArrSplit.length == 4) {
            c.warning("UPnP specification violation, trying a simple colon-split of: " + str);
            return new r(strArrSplit[1], strArrSplit[3]);
        }
        throw new InvalidValueException("Can't parse service ID string (namespace/id): " + str);
    }
}
