package ul;

import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: ServiceType.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class s {
    public static final Logger d = Logger.getLogger(s.class.getName());
    public static final Pattern e = Pattern.compile("urn:([a-zA-Z0-9\\-\\.]+):service:([a-zA-Z_0-9\\-]{1,64}):([0-9]+).*");
    public static final Pattern f = Pattern.compile("urn:([a-zA-Z0-9\\-\\.]+):serviceId:([a-zA-Z_0-9\\-]{1,64}):([0-9]+).*");
    public String a;
    public String b;
    public int c;

    public boolean c(s sVar) {
        return sVar != null && this.a.equals(sVar.a) && this.b.equals(sVar.b) && this.c >= sVar.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.c == sVar.c && this.a.equals(sVar.a) && this.b.equals(sVar.b);
    }

    public static s d(String str) throws InvalidValueException {
        if (str == null) {
            throw new InvalidValueException("Can't parse null string");
        }
        y yVarE = null;
        String strReplaceAll = str.replaceAll("\\s", "");
        try {
            yVarE = y.e(strReplaceAll);
        } catch (Exception unused) {
        }
        if (yVarE != null) {
            return yVarE;
        }
        try {
            Matcher matcher = e.matcher(strReplaceAll);
            if (matcher.matches() && matcher.groupCount() >= 3) {
                return new s(matcher.group(1), matcher.group(2), Integer.valueOf(matcher.group(3)).intValue());
            }
            Matcher matcher2 = f.matcher(strReplaceAll);
            if (matcher2.matches() && matcher2.groupCount() >= 3) {
                return new s(matcher2.group(1), matcher2.group(2), Integer.valueOf(matcher2.group(3)).intValue());
            }
            Matcher matcher3 = Pattern.compile("urn:([a-zA-Z0-9\\-\\.]+):service:(.+?):([0-9]+).*").matcher(strReplaceAll);
            if (matcher3.matches() && matcher3.groupCount() >= 3) {
                String strReplaceAll2 = matcher3.group(2).replaceAll("[^a-zA-Z_0-9\\-]", "-");
                d.warning("UPnP specification violation, replacing invalid service type token '" + matcher3.group(2) + "' with: " + strReplaceAll2);
                return new s(matcher3.group(1), strReplaceAll2, Integer.valueOf(matcher3.group(3)).intValue());
            }
            Matcher matcher4 = Pattern.compile("urn:([a-zA-Z0-9\\-\\.]+):serviceId:(.+?):([0-9]+).*").matcher(strReplaceAll);
            if (!matcher4.matches() || matcher4.groupCount() < 3) {
                throw new InvalidValueException("Can't parse service type string (namespace/type/version): " + strReplaceAll);
            }
            String strReplaceAll3 = matcher4.group(2).replaceAll("[^a-zA-Z_0-9\\-]", "-");
            d.warning("UPnP specification violation, replacing invalid service type token '" + matcher4.group(2) + "' with: " + strReplaceAll3);
            return new s(matcher4.group(1), strReplaceAll3, Integer.valueOf(matcher4.group(3)).intValue());
        } catch (RuntimeException e2) {
            throw new InvalidValueException(String.format("Can't parse service type string (namespace/type/version) '%s': %s", strReplaceAll, e2.toString()));
        }
    }

    public String a() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public String getType() {
        return this.b;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c;
    }

    public String toString() {
        return "urn:" + a() + ":service:" + getType() + ":" + b();
    }

    public s(String str, String str2, int i) {
        this.c = 1;
        if (str != null && !str.matches("[a-zA-Z0-9\\-\\.]+")) {
            throw new IllegalArgumentException("Service type namespace contains illegal characters");
        }
        this.a = str;
        if (str2 != null && !str2.matches("[a-zA-Z_0-9\\-]{1,64}")) {
            throw new IllegalArgumentException("Service type suffix too long (64) or contains illegal characters");
        }
        this.b = str2;
        this.c = i;
    }
}
