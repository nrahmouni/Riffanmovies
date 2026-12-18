package xi;

import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: StringJsonLexer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class n0 extends a {
    public final String e;

    public n0(String str) {
        wh.p.g(str, "source");
        this.e = str;
    }

    @Override // xi.a
    public int I() {
        char cCharAt;
        int i = this.a;
        if (i == -1) {
            return i;
        }
        while (i < C().length() && ((cCharAt = C().charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i++;
        }
        this.a = i;
        return i;
    }

    @Override // xi.a
    /* JADX INFO: renamed from: P, reason: from bridge method before code generation */
    public String C() {
        return this.e;
    }

    @Override // xi.a
    public boolean f() {
        int i = this.a;
        if (i == -1) {
            return false;
        }
        while (i < C().length()) {
            char cCharAt = C().charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.a = i;
                return D(cCharAt);
            }
            i++;
        }
        this.a = i;
        return false;
    }

    @Override // xi.a
    public String k() {
        o('\"');
        int i = this.a;
        int iH0 = fi.b0.h0(C(), '\"', i, false, 4, null);
        if (iH0 == -1) {
            z((byte) 1);
            throw new KotlinNothingValueException();
        }
        for (int i2 = i; i2 < iH0; i2++) {
            if (C().charAt(i2) == '\\') {
                return r(C(), this.a, i2);
            }
        }
        this.a = iH0 + 1;
        String strSubstring = C().substring(i, iH0);
        wh.p.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @Override // xi.a
    public String l(String str, boolean z2) {
        wh.p.g(str, "keyToMatch");
        int i = this.a;
        try {
            if (m() != 6) {
                return null;
            }
            if (!wh.p.b(z2 ? k() : t(), str)) {
                return null;
            }
            if (m() != 5) {
                return null;
            }
            return z2 ? q() : t();
        } finally {
            this.a = i;
        }
    }

    @Override // xi.a
    public void o(char c) {
        if (this.a == -1) {
            N(c);
        }
        String strC = C();
        while (this.a < strC.length()) {
            int i = this.a;
            this.a = i + 1;
            char cCharAt = strC.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt == c) {
                    return;
                } else {
                    N(c);
                }
            }
        }
        N(c);
    }

    @Override // xi.a
    public int G(int i) {
        if (i >= C().length()) {
            return -1;
        }
        return i;
    }

    @Override // xi.a
    public boolean L() {
        int I = I();
        if (I == C().length() || I == -1 || C().charAt(I) != ',') {
            return false;
        }
        this.a++;
        return true;
    }

    @Override // xi.a
    public byte m() {
        byte bA;
        String strC = C();
        do {
            int i = this.a;
            if (i != -1 && i < strC.length()) {
                int i2 = this.a;
                this.a = i2 + 1;
                bA = b.a(strC.charAt(i2));
            } else {
                return (byte) 10;
            }
        } while (bA == 3);
        return bA;
    }
}
