package ul;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: UDAServiceType.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class y extends s {
    public static final Pattern g = Pattern.compile("urn:schemas-upnp-org:service:([a-zA-Z_0-9\\-]{1,64}):([0-9]+).*");

    public y(String str) {
        this(str, 1);
    }

    public y(String str, int i) {
        super("schemas-upnp-org", str, i);
    }

    public static y e(String str) throws InvalidValueException {
        Matcher matcher = g.matcher(str);
        try {
            if (matcher.matches()) {
                return new y(matcher.group(1), Integer.valueOf(matcher.group(2)).intValue());
            }
            throw new InvalidValueException("Can't parse UDA service type string (namespace/type/version): " + str);
        } catch (RuntimeException e) {
            throw new InvalidValueException(String.format("Can't parse UDA service type string (namespace/type/version) '%s': %s", str, e.toString()));
        }
    }
}
