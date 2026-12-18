package ul;

import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: UnsignedIntegerOneByteDatatype.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class c0 extends org.fourthline.cling.model.types.a<org.fourthline.cling.model.types.c> {
    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public org.fourthline.cling.model.types.c c(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        try {
            return new org.fourthline.cling.model.types.c(str);
        } catch (NumberFormatException e) {
            throw new InvalidValueException("Can't convert string to number or not in range: " + str, e);
        }
    }
}
