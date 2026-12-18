package ul;

import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: Base64Datatype.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class a extends org.fourthline.cling.model.types.a<byte[]> {
    public Class<byte[]> g() {
        return byte[].class;
    }

    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public String e(byte[] bArr) throws InvalidValueException {
        if (bArr == null) {
            return "";
        }
        try {
            return new String(pm.a.h(bArr), "UTF-8");
        } catch (Exception e) {
            throw new InvalidValueException(e.getMessage(), e);
        }
    }

    /* JADX INFO: renamed from: j, reason: from bridge method before code generation */
    public byte[] c(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        try {
            return pm.a.d(str);
        } catch (Exception e) {
            throw new InvalidValueException(e.getMessage(), e);
        }
    }
}
