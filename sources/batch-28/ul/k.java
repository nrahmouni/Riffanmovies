package ul;

import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: DoubleDatatype.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class k extends org.fourthline.cling.model.types.a<Double> {
    public boolean d(Class cls) {
        return cls == Double.TYPE || Double.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public Double c(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        try {
            return Double.valueOf(Double.parseDouble(str));
        } catch (NumberFormatException e) {
            throw new InvalidValueException("Can't convert string to number: " + str, e);
        }
    }
}
