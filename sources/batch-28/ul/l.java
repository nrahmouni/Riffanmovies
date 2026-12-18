package ul;

import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: FloatDatatype.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class l extends org.fourthline.cling.model.types.a<Float> {
    public boolean d(Class cls) {
        return cls == Float.TYPE || Float.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public Float c(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        try {
            return Float.valueOf(Float.parseFloat(str.trim()));
        } catch (NumberFormatException e) {
            throw new InvalidValueException("Can't convert string to number: " + str, e);
        }
    }
}
