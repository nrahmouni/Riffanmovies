package ul;

import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: CharacterDatatype.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class e extends org.fourthline.cling.model.types.a<Character> {
    public boolean d(Class cls) {
        return cls == Character.TYPE || Character.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public Character c(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        return Character.valueOf(str.charAt(0));
    }
}
