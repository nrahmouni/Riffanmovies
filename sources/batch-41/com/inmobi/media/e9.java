package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class e9 {
    public static String a(String str) {
        wh.p.g(str, "valueTypeString");
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String strA = i7.a(length, 1, str, i);
        int iHashCode = strA.hashCode();
        if (iHashCode != -1900324833) {
            if (iHashCode != -835221992) {
                if (iHashCode != 116079) {
                    if (iHashCode == 3213227 && strA.equals("html")) {
                        return "HTML";
                    }
                } else if (strA.equals("url")) {
                    return "URL";
                }
            } else if (strA.equals("reference_iframe")) {
                return "REF_IFRAME";
            }
        } else if (strA.equals("reference_html")) {
            return "REF_HTML";
        }
        return "UNKNOWN";
    }
}
