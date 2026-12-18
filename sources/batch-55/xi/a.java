package xi;

import java.util.ArrayList;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: AbstractJsonLexer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class a {
    public int a;
    public String c;
    public final x b = new x();
    public StringBuilder d = new StringBuilder();

    public abstract CharSequence C();

    public final boolean D(char c) {
        return !(((c == '}' || c == ']') || c == ':') || c == ',');
    }

    public abstract int G(int i);

    public abstract int I();

    public abstract boolean L();

    public abstract boolean f();

    public abstract String k();

    public abstract String l(String str, boolean z2);

    public abstract byte m();

    public abstract void o(char c);

    public void v() {
    }

    public final Void z(byte b) {
        String str;
        if (b == 1) {
            str = "quotation mark '\"'";
        } else if (b == 4) {
            str = "comma ','";
        } else if (b == 5) {
            str = "colon ':'";
        } else if (b == 6) {
            str = "start of the object '{'";
        } else if (b == 7) {
            str = "end of the object '}'";
        } else if (b == 8) {
            str = "start of the array '['";
        } else {
            str = b == 9 ? "end of the array ']'" : "valid token";
        }
        y(this, "Expected " + str + ", but had '" + ((this.a == C().length() || this.a <= 0) ? "EOF" : String.valueOf(C().charAt(this.a - 1))) + "' instead", this.a - 1, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ Void y(a aVar, String str, int i, String str2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i2 & 2) != 0) {
            i = aVar.a;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        return aVar.x(str, i, str2);
    }

    public final void A(String str) {
        wh.p.g(str, "key");
        x("Encountered an unknown key '" + str + '\'', fi.b0.o0(J(0, this.a), str, 0, false, 6, null), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new KotlinNothingValueException();
    }

    public final void H(boolean z2) {
        ArrayList arrayList = new ArrayList();
        byte bE = E();
        if (bE != 8 && bE != 6) {
            s();
            return;
        }
        while (true) {
            byte bE2 = E();
            boolean z3 = true;
            if (bE2 != 1) {
                if (bE2 != 8 && bE2 != 6) {
                    z3 = false;
                }
                if (z3) {
                    arrayList.add(Byte.valueOf(bE2));
                } else if (bE2 == 9) {
                    if (((Number) jh.b0.h0(arrayList)).byteValue() != 8) {
                        throw w.f(this.a, "found ] instead of } at path: " + this.b, C());
                    }
                    jh.x.D(arrayList);
                } else if (bE2 == 7) {
                    if (((Number) jh.b0.h0(arrayList)).byteValue() != 6) {
                        throw w.f(this.a, "found } instead of ] at path: " + this.b, C());
                    }
                    jh.x.D(arrayList);
                } else if (bE2 == 10) {
                    y(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                m();
                if (arrayList.size() == 0) {
                    return;
                }
            } else if (z2) {
                s();
            } else {
                k();
            }
        }
    }

    public final String K() {
        String str = this.c;
        wh.p.d(str);
        this.c = null;
        return str;
    }

    public final void N(char c) {
        int i = this.a - 1;
        this.a = i;
        if (i >= 0 && c == '\"' && wh.p.b(s(), "null")) {
            x("Expected string literal but 'null' literal was found", this.a - 4, "Use 'coerceInputValues = true' in 'Json {}` builder to coerce nulls to default values.");
            throw new KotlinNothingValueException();
        }
        z(b.a(c));
        throw new KotlinNothingValueException();
    }

    public final int d(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            this.d.append((char) ((B(charSequence, i) << 12) + (B(charSequence, i + 1) << 8) + (B(charSequence, i + 2) << 4) + B(charSequence, i + 3)));
            return i2;
        }
        this.a = i;
        v();
        if (this.a + 4 < charSequence.length()) {
            return d(charSequence, this.a);
        }
        y(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public void e(int i, int i2) {
        this.d.append(C(), i, i2);
    }

    public final long p() {
        boolean z2;
        int iG = G(I());
        if (iG >= C().length() || iG == -1) {
            y(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (C().charAt(iG) == '\"') {
            iG++;
            if (iG == C().length()) {
                y(this, "EOF", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            z2 = true;
        } else {
            z2 = false;
        }
        int i = iG;
        long j = 0;
        boolean z3 = true;
        boolean z4 = false;
        while (z3) {
            char cCharAt = C().charAt(i);
            if (cCharAt != '-') {
                if (b.a(cCharAt) != 0) {
                    break;
                }
                i++;
                z3 = i != C().length();
                int i2 = cCharAt - '0';
                if (!(i2 >= 0 && i2 < 10)) {
                    y(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                j = (j * ((long) 10)) - ((long) i2);
                if (j > 0) {
                    y(this, "Numeric value overflow", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                if (i != iG) {
                    y(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                i++;
                z4 = true;
            }
        }
        if (iG == i || (z4 && iG == i - 1)) {
            y(this, "Expected numeric literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (z2) {
            if (!z3) {
                y(this, "EOF", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            if (C().charAt(i) != '\"') {
                y(this, "Expected closing quotation mark", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            i++;
        }
        this.a = i;
        if (z4) {
            return j;
        }
        if (j != Long.MIN_VALUE) {
            return -j;
        }
        y(this, "Numeric value overflow", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final String q() {
        return this.c != null ? K() : k();
    }

    public final String r(CharSequence charSequence, int i, int i2) {
        int iG;
        wh.p.g(charSequence, "source");
        char cCharAt = charSequence.charAt(i2);
        boolean z2 = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                iG = G(c(i, i2));
                if (iG == -1) {
                    y(this, "EOF", iG, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                i2++;
                if (i2 >= charSequence.length()) {
                    e(i, i2);
                    iG = G(i2);
                    if (iG == -1) {
                        y(this, "EOF", iG, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                } else {
                    continue;
                }
                cCharAt = charSequence.charAt(i2);
            }
            z2 = true;
            i = iG;
            i2 = i;
            cCharAt = charSequence.charAt(i2);
        }
        String strJ = !z2 ? J(i, i2) : u(i, i2);
        this.a = i2 + 1;
        return strJ;
    }

    public final String s() {
        if (this.c != null) {
            return K();
        }
        int I = I();
        if (I >= C().length() || I == -1) {
            y(this, "EOF", I, null, 4, null);
            throw new KotlinNothingValueException();
        }
        byte bA = b.a(C().charAt(I));
        if (bA == 1) {
            return q();
        }
        if (bA != 0) {
            y(this, "Expected beginning of the string, but got " + C().charAt(I), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        boolean z2 = false;
        while (b.a(C().charAt(I)) == 0) {
            I++;
            if (I >= C().length()) {
                e(this.a, I);
                int iG = G(I);
                if (iG == -1) {
                    this.a = I;
                    return u(0, 0);
                }
                I = iG;
                z2 = true;
            }
        }
        String strJ = !z2 ? J(this.a, I) : u(this.a, I);
        this.a = I;
        return strJ;
    }

    public String toString() {
        return "JsonReader(source='" + ((Object) C()) + "', currentPosition=" + this.a + ')';
    }

    public final Void x(String str, int i, String str2) {
        String str3;
        wh.p.g(str, "message");
        wh.p.g(str2, "hint");
        if (str2.length() == 0) {
            str3 = "";
        } else {
            str3 = '\n' + str2;
        }
        throw w.f(i, str + " at path: " + this.b.a() + str3, C());
    }

    public final int B(CharSequence charSequence, int i) {
        boolean z2;
        boolean z3;
        char cCharAt = charSequence.charAt(i);
        boolean z4 = true;
        if ('0' <= cCharAt && cCharAt < ':') {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return cCharAt - '0';
        }
        char c = 'a';
        if ('a' <= cCharAt && cCharAt < 'g') {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            c = 'A';
            if ('A' > cCharAt || cCharAt >= 'G') {
                z4 = false;
            }
            if (!z4) {
                y(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        }
        return (cCharAt - c) + 10;
    }

    public final byte E() {
        CharSequence charSequenceC = C();
        int i = this.a;
        while (true) {
            int iG = G(i);
            if (iG != -1) {
                char cCharAt = charSequenceC.charAt(iG);
                if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                    this.a = iG;
                    return b.a(cCharAt);
                }
                i = iG + 1;
            } else {
                this.a = iG;
                return (byte) 10;
            }
        }
    }

    public final String F(boolean z2) {
        String strQ;
        byte bE = E();
        if (z2) {
            if (bE != 1 && bE != 0) {
                return null;
            }
            strQ = s();
        } else {
            if (bE != 1) {
                return null;
            }
            strQ = q();
        }
        this.c = strQ;
        return strQ;
    }

    public String J(int i, int i2) {
        return C().subSequence(i, i2).toString();
    }

    public final boolean M() {
        int iG = G(I());
        int length = C().length() - iG;
        if (length < 4 || iG == -1) {
            return true;
        }
        for (int i = 0; i < 4; i++) {
            if ("null".charAt(i) != C().charAt(iG + i)) {
                return true;
            }
        }
        if (length > 4 && b.a(C().charAt(iG + 4)) == 0) {
            return true;
        }
        this.a = iG + 4;
        return false;
    }

    public final boolean O() {
        if (C().charAt(this.a - 1) != '\"') {
            return true;
        }
        return false;
    }

    public final int b(int i) {
        int iG = G(i);
        if (iG != -1) {
            int i2 = iG + 1;
            char cCharAt = C().charAt(iG);
            if (cCharAt == 'u') {
                return d(C(), i2);
            }
            char cB = b.b(cCharAt);
            if (cB != 0) {
                this.d.append(cB);
                return i2;
            }
            y(this, "Invalid escaped char '" + cCharAt + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        y(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final int c(int i, int i2) {
        e(i, i2);
        return b(i2 + 1);
    }

    public final boolean g() {
        return h(I());
    }

    public final boolean h(int i) {
        int iG = G(i);
        if (iG < C().length() && iG != -1) {
            int i2 = iG + 1;
            int iCharAt = C().charAt(iG) | ' ';
            if (iCharAt != 102) {
                if (iCharAt == 116) {
                    j("rue", i2);
                    return true;
                }
                y(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            j("alse", i2);
            return false;
        }
        y(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final boolean i() {
        boolean z2;
        int I = I();
        if (I != C().length()) {
            if (C().charAt(I) == '\"') {
                I++;
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zH = h(I);
            if (z2) {
                if (this.a != C().length()) {
                    if (C().charAt(this.a) == '\"') {
                        this.a++;
                    } else {
                        y(this, "Expected closing quotation mark", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                } else {
                    y(this, "EOF", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
            return zH;
        }
        y(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final void j(String str, int i) {
        if (C().length() - i >= str.length()) {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                if (str.charAt(i2) != (C().charAt(i + i2) | ' ')) {
                    y(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
            this.a = i + str.length();
            return;
        }
        y(this, "Unexpected end of boolean literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final byte n(byte b) {
        byte bM = m();
        if (bM == b) {
            return bM;
        }
        z(b);
        throw new KotlinNothingValueException();
    }

    public final String t() {
        String strS = s();
        if (wh.p.b(strS, "null") && O()) {
            y(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        return strS;
    }

    public final String u(int i, int i2) {
        e(i, i2);
        String string = this.d.toString();
        wh.p.f(string, "escapedString.toString()");
        this.d.setLength(0);
        return string;
    }

    public final void w() {
        if (m() == 10) {
            return;
        }
        y(this, "Expected EOF after parsing, but had " + C().charAt(this.a - 1) + " instead", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }
}
