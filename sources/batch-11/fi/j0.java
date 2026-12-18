package fi;

import java.util.Locale;

/* JADX INFO: compiled from: _OneToManyTitlecaseMappings.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j0 {
    public static final String a(char c) {
        String strValueOf = String.valueOf(c);
        wh.p.e(strValueOf, "null cannot be cast to non-null type java.lang.String");
        Locale locale = Locale.ROOT;
        String upperCase = strValueOf.toUpperCase(locale);
        wh.p.f(upperCase, "toUpperCase(...)");
        if (upperCase.length() > 1) {
            if (c != 329) {
                char cCharAt = upperCase.charAt(0);
                wh.p.e(upperCase, "null cannot be cast to non-null type java.lang.String");
                String strSubstring = upperCase.substring(1);
                wh.p.f(strSubstring, "substring(...)");
                wh.p.e(strSubstring, "null cannot be cast to non-null type java.lang.String");
                String lowerCase = strSubstring.toLowerCase(locale);
                wh.p.f(lowerCase, "toLowerCase(...)");
                return cCharAt + lowerCase;
            }
            return upperCase;
        }
        return String.valueOf(Character.toTitleCase(c));
    }
}
