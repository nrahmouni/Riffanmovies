package g6;

/* JADX INFO: compiled from: EdifactEncoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f implements g {
    public static void e(h hVar, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length == 0) {
                hVar.o(0);
                return;
            }
            boolean z = true;
            if (length == 1) {
                hVar.p();
                int iA = hVar.g().a() - hVar.a();
                int iF = hVar.f();
                if (iF > iA) {
                    hVar.q(hVar.a() + 1);
                    iA = hVar.g().a() - hVar.a();
                }
                if (iF <= iA && iA <= 2) {
                    hVar.o(0);
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i2 = length - 1;
            String strC = c(charSequence);
            if (!(!hVar.i()) || i2 > 2) {
                z = false;
            }
            if (i2 <= 2) {
                hVar.q(hVar.a() + i2);
                if (hVar.g().a() - hVar.a() >= 3) {
                    hVar.q(hVar.a() + strC.length());
                    z = false;
                }
            }
            if (z) {
                hVar.k();
                hVar.f -= i2;
            } else {
                hVar.s(strC);
            }
            hVar.o(0);
        } catch (Throwable th) {
            hVar.o(0);
            throw th;
        }
    }

    public int d() {
        return 4;
    }

    public static void b(char c, StringBuilder sb) {
        if (c >= ' ' && c <= '?') {
            sb.append(c);
        } else if (c < '@' || c > '^') {
            j.e(c);
        } else {
            sb.append((char) (c - '@'));
        }
    }

    @Override // g6.g
    public void a(h hVar) {
        StringBuilder sb = new StringBuilder();
        while (hVar.i()) {
            b(hVar.c(), sb);
            hVar.f++;
            if (sb.length() >= 4) {
                hVar.s(c(sb));
                sb.delete(0, 4);
                if (j.n(hVar.d(), hVar.f, d()) != d()) {
                    hVar.o(0);
                    break;
                }
            }
        }
        sb.append((char) 31);
        e(hVar, sb);
    }

    public static String c(CharSequence charSequence) {
        char cCharAt;
        char cCharAt2;
        int length = charSequence.length();
        if (length != 0) {
            char cCharAt3 = 0;
            char cCharAt4 = charSequence.charAt(0);
            if (length >= 2) {
                cCharAt = charSequence.charAt(1);
            } else {
                cCharAt = 0;
            }
            if (length >= 3) {
                cCharAt2 = charSequence.charAt(2);
            } else {
                cCharAt2 = 0;
            }
            if (length >= 4) {
                cCharAt3 = charSequence.charAt(3);
            }
            int i2 = (cCharAt4 << 18) + (cCharAt << '\f') + (cCharAt2 << 6) + cCharAt3;
            char c = (char) ((i2 >> 16) & 255);
            char c2 = (char) ((i2 >> 8) & 255);
            char c3 = (char) (i2 & 255);
            StringBuilder sb = new StringBuilder(3);
            sb.append(c);
            if (length >= 2) {
                sb.append(c2);
            }
            if (length >= 3) {
                sb.append(c3);
            }
            return sb.toString();
        }
        throw new IllegalStateException("StringBuilder must not be empty");
    }
}
