package ul;

import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: BytesRange.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class d {
    public Long a;
    public Long b;
    public Long c;

    public static d c(String str) throws InvalidValueException {
        return d(str, null);
    }

    public String a() {
        return b(false, null);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0047 */
    /* JADX WARN: Code duplicated, block: B:25:0x0050 */
    /* JADX WARN: Code duplicated, block: B:26:0x005b */
    public static d d(String str, String str2) throws InvalidValueException {
        Long lValueOf;
        Long lValueOf2;
        if (str.startsWith(str2 != null ? str2 : "bytes=")) {
            if (str2 == null) {
                str2 = "bytes=";
            }
            String[] strArrSplit = str.substring(str2.length()).split("[-/]");
            int length = strArrSplit.length;
            if (length == 1) {
                lValueOf = null;
                lValueOf2 = null;
            } else if (length == 2) {
                lValueOf = null;
                if (strArrSplit[1].length() != 0) {
                    lValueOf2 = Long.valueOf(Long.parseLong(strArrSplit[1]));
                } else {
                    lValueOf2 = null;
                }
            } else if (length == 3) {
                if (strArrSplit[2].length() == 0 || strArrSplit[2].equals("*")) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(Long.parseLong(strArrSplit[2]));
                }
                if (strArrSplit[1].length() != 0) {
                    lValueOf2 = Long.valueOf(Long.parseLong(strArrSplit[1]));
                } else {
                    lValueOf2 = null;
                }
            }
            Long lValueOf3 = strArrSplit[0].length() != 0 ? Long.valueOf(Long.parseLong(strArrSplit[0])) : null;
            if (lValueOf3 != null || lValueOf2 != null) {
                return new d(lValueOf3, lValueOf2, lValueOf);
            }
        }
        throw new InvalidValueException("Can't parse Bytes Range: " + str);
    }

    public String b(boolean z, String str) {
        if (str == null) {
            str = "bytes=";
        }
        if (this.a != null) {
            str = str + this.a.toString();
        }
        String str2 = str + "-";
        if (this.b != null) {
            str2 = str2 + this.b.toString();
        }
        if (!z) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("/");
        Long l2 = this.c;
        sb.append(l2 != null ? l2.toString() : "*");
        return sb.toString();
    }

    public d(Long l2, Long l4, Long l5) {
        this.a = l2;
        this.b = l4;
        this.c = l5;
    }
}
