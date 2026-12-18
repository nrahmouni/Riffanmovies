package ul;

import java.util.Locale;
import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: BooleanDatatype.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class c extends org.fourthline.cling.model.types.a<Boolean> {
    public boolean d(Class cls) {
        return cls == Boolean.TYPE || Boolean.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public String e(Boolean bool) throws InvalidValueException {
        if (bool == null) {
            return "";
        }
        return bool.booleanValue() ? "1" : "0";
    }

    /* JADX INFO: renamed from: j, reason: from bridge method before code generation */
    public Boolean c(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        if (!str.equals("1")) {
            Locale locale = Locale.ROOT;
            if (!str.toUpperCase(locale).equals("YES") && !str.toUpperCase(locale).equals("TRUE")) {
                if (str.equals("0") || str.toUpperCase(locale).equals("NO") || str.toUpperCase(locale).equals("FALSE")) {
                    return Boolean.FALSE;
                }
                throw new InvalidValueException("Invalid boolean value string: " + str);
            }
        }
        return Boolean.TRUE;
    }
}
