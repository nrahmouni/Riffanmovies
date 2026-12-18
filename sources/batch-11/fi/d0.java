package fi;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: _Strings.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d0 extends c0 {
    public static final String g1(String str, int i) {
        wh.p.g(str, "<this>");
        if (i >= 0) {
            String strSubstring = str.substring(ci.i.d(i, str.length()));
            wh.p.f(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    public static final char h1(CharSequence charSequence) {
        wh.p.g(charSequence, "<this>");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        return charSequence.charAt(b0.c0(charSequence));
    }

    public static final CharSequence i1(CharSequence charSequence) {
        wh.p.g(charSequence, "<this>");
        return new StringBuilder(charSequence).reverse();
    }

    public static final char j1(CharSequence charSequence) {
        wh.p.g(charSequence, "<this>");
        int length = charSequence.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (length == 1) {
            return charSequence.charAt(0);
        }
        throw new IllegalArgumentException("Char sequence has more than one element.");
    }

    public static final String k1(String str, int i) {
        wh.p.g(str, "<this>");
        if (i >= 0) {
            String strSubstring = str.substring(0, ci.i.d(i, str.length()));
            wh.p.f(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }
}
