package ul;

import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: PragmaType.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class q {
    public String a;
    public boolean b;
    public String c;

    public String a() {
        String str;
        String str2 = "";
        if (this.a != null) {
            str2 = "" + this.a + "=";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        if (this.b) {
            str = "\"" + this.c + "\"";
        } else {
            str = this.c;
        }
        sb.append(str);
        return sb.toString();
    }

    public q(String str, String str2, boolean z) {
        this.a = str;
        this.c = str2;
        this.b = z;
    }

    public static q b(String str) throws InvalidValueException {
        if (str.length() != 0) {
            String str2 = null;
            String[] strArrSplit = str.split("=");
            boolean z = false;
            if (strArrSplit.length > 1) {
                str2 = strArrSplit[0];
                str = strArrSplit[1];
                if (str.startsWith("\"") && str.endsWith("\"")) {
                    str = str.substring(1, str.length() - 1);
                    z = true;
                }
            }
            return new q(str2, str, z);
        }
        throw new InvalidValueException("Can't parse Bytes Range: " + str);
    }
}
