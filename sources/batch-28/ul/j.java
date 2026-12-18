package ul;

import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: DeviceType.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class j {
    public static final Logger d = Logger.getLogger(j.class.getName());
    public static final Pattern e = Pattern.compile("urn:([a-zA-Z0-9\\-\\.]+):device:([a-zA-Z_0-9\\-]{1,64}):([0-9]+).*");
    public String a;
    public String b;
    public int c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.c == jVar.c && this.a.equals(jVar.a) && this.b.equals(jVar.b);
    }

    public static j d(String str) throws InvalidValueException {
        w wVarE;
        String strReplaceAll = str.replaceAll("\\s", "");
        try {
            wVarE = w.e(strReplaceAll);
        } catch (Exception unused) {
            wVarE = null;
        }
        if (wVarE != null) {
            return wVarE;
        }
        try {
            Matcher matcher = e.matcher(strReplaceAll);
            if (matcher.matches()) {
                return new j(matcher.group(1), matcher.group(2), Integer.valueOf(matcher.group(3)).intValue());
            }
            Matcher matcher2 = Pattern.compile("urn:([a-zA-Z0-9\\-\\.]+):device::([0-9]+).*").matcher(strReplaceAll);
            if (matcher2.matches() && matcher2.groupCount() >= 2) {
                d.warning("UPnP specification violation, no device type token, defaulting to UNKNOWN: " + strReplaceAll);
                return new j(matcher2.group(1), "UNKNOWN", Integer.valueOf(matcher2.group(2)).intValue());
            }
            Matcher matcher3 = Pattern.compile("urn:([a-zA-Z0-9\\-\\.]+):device:(.+?):([0-9]+).*").matcher(strReplaceAll);
            if (!matcher3.matches() || matcher3.groupCount() < 3) {
                throw new InvalidValueException("Can't parse device type string (namespace/type/version): " + strReplaceAll);
            }
            String strReplaceAll2 = matcher3.group(2).replaceAll("[^a-zA-Z_0-9\\-]", "-");
            d.warning("UPnP specification violation, replacing invalid device type token '" + matcher3.group(2) + "' with: " + strReplaceAll2);
            return new j(matcher3.group(1), strReplaceAll2, Integer.valueOf(matcher3.group(3)).intValue());
        } catch (RuntimeException e2) {
            throw new InvalidValueException(String.format("Can't parse device type string (namespace/type/version) '%s': %s", strReplaceAll, e2.toString()));
        }
    }

    public String a() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public boolean c(j jVar) {
        return this.a.equals(jVar.a) && this.b.equals(jVar.b) && this.c >= jVar.c;
    }

    public String getType() {
        return this.b;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c;
    }

    public String toString() {
        return "urn:" + a() + ":device:" + getType() + ":" + b();
    }

    public j(String str, String str2, int i) {
        this.c = 1;
        if (str != null && !str.matches("[a-zA-Z0-9\\-\\.]+")) {
            throw new IllegalArgumentException("Device type namespace contains illegal characters");
        }
        this.a = str;
        if (str2 != null && !str2.matches("[a-zA-Z_0-9\\-]{1,64}")) {
            throw new IllegalArgumentException("Device type suffix too long (64) or contains illegal characters");
        }
        this.b = str2;
        this.c = i;
    }
}
