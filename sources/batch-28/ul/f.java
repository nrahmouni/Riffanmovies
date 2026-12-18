package ul;

import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: CustomDatatype.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class f extends org.fourthline.cling.model.types.a<String> {
    public String b;

    public String i() {
        return this.b;
    }

    /* JADX INFO: renamed from: j, reason: from bridge method before code generation */
    public String c(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        return str;
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ") '" + i() + "'";
    }

    public f(String str) {
        this.b = str;
    }
}
