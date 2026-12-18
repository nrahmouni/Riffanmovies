package z0;

import h1.c;

/* JADX INFO: compiled from: DefaultBorderFormatter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b implements a {
    public static String b(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 10);
        String[] strArrSplit = str.split(c.a);
        int length = strArrSplit.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(c.a);
            }
            String str2 = strArrSplit[i];
            sb.append((char) 9553);
            sb.append(str2);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public String a(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return "";
        }
        String[] strArr2 = new String[strArr.length];
        int i = 0;
        for (String str : strArr) {
            if (str != null) {
                strArr2[i] = str;
                i++;
            }
        }
        if (i == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("╔═══════════════════════════════════════════════════════════════════════════════════════════════════");
        sb.append(c.a);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(b(strArr2[i2]));
            if (i2 != i - 1) {
                sb.append(c.a);
                sb.append("╟───────────────────────────────────────────────────────────────────────────────────────────────────");
                sb.append(c.a);
            } else {
                sb.append(c.a);
                sb.append("╚═══════════════════════════════════════════════════════════════════════════════════════════════════");
            }
        }
        return sb.toString();
    }
}
