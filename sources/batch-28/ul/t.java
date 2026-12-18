package ul;

import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: ShortDatatype.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class t extends org.fourthline.cling.model.types.a<Short> {
    public boolean d(Class cls) {
        return cls == Short.TYPE || Short.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public Short c(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        try {
            Short shValueOf = Short.valueOf(Short.parseShort(str.trim()));
            if (f(shValueOf)) {
                return shValueOf;
            }
            throw new InvalidValueException("Not a valid short: " + str);
        } catch (NumberFormatException e) {
            throw new InvalidValueException("Can't convert string to number: " + str, e);
        }
    }
}
