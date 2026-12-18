package fi;

import java.util.Locale;

/* JADX INFO: compiled from: CharJVM.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a {
    public static final int a(int i) {
        boolean z = false;
        if (2 <= i && i < 37) {
            z = true;
        }
        if (z) {
            return i;
        }
        throw new IllegalArgumentException("radix " + i + " was not in valid range " + new ci.g(2, 36));
    }

    public static final String d(char c, Locale locale) {
        wh.p.g(locale, "locale");
        String strValueOf = String.valueOf(c);
        wh.p.e(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strValueOf.toLowerCase(locale);
        wh.p.f(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static final int b(char c, int i) {
        return Character.digit((int) c, i);
    }

    public static final boolean c(char c) {
        if (!Character.isWhitespace(c) && !Character.isSpaceChar(c)) {
            return false;
        }
        return true;
    }
}
