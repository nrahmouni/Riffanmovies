package com.inmobi.media;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class M7 {
    public static byte a(String str) {
        wh.p.g(str, "referencedCreativeString");
        Locale locale = Locale.US;
        wh.p.f(locale, "US");
        String lowerCase = str.toLowerCase(locale);
        wh.p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int length = lowerCase.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(lowerCase.charAt(!z ? i : length), 32) <= 0;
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
        String strA = i7.a(length, 1, lowerCase, i);
        int iHashCode = strA.hashCode();
        if (iHashCode != -1412832500) {
            if (iHashCode != 0) {
                if (iHashCode == 112202875 && strA.equals("video")) {
                    return (byte) 1;
                }
            } else if (strA.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED)) {
                return (byte) 1;
            }
        } else if (strA.equals("companion")) {
            return (byte) 2;
        }
        return (byte) 0;
    }
}
