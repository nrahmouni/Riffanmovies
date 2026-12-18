package ul;

import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: UnsignedIntegerFourBytesDatatype.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class b0 extends org.fourthline.cling.model.types.a<org.fourthline.cling.model.types.b> {
    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public org.fourthline.cling.model.types.b c(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        try {
            return new org.fourthline.cling.model.types.b(str);
        } catch (NumberFormatException e) {
            throw new InvalidValueException("Can't convert string to number or not in range: " + str, e);
        }
    }
}
