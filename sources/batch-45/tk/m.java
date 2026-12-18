package tk;

import java.io.IOException;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: QuotedStringTokenizer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class m extends StringTokenizer {
    public static final char[] k;
    public String a;
    public String b;
    public boolean c;
    public boolean d;
    public StringBuffer e;
    public boolean f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;

    public m(String str, String str2, boolean z, boolean z2) {
        super("");
        this.b = "\t\n\r";
        this.c = false;
        this.d = false;
        this.f = false;
        this.g = 0;
        this.h = 0;
        this.i = true;
        this.j = true;
        this.a = str;
        if (str2 != null) {
            this.b = str2;
        }
        this.d = z;
        this.c = z2;
        if (this.b.indexOf(39) < 0 && this.b.indexOf(34) < 0) {
            this.e = new StringBuffer(this.a.length() > 1024 ? 512 : this.a.length() / 2);
            return;
        }
        throw new Error("Can't use quotes as delimiters: " + this.b);
    }

    public static boolean a(char c) {
        return c == 'n' || c == 'r' || c == 't' || c == 'f' || c == 'b' || c == '\\' || c == '/' || c == '\"' || c == 'u';
    }

    public static boolean d(Appendable appendable, String str, String str2) {
        for (int i = 0; i < str.length(); i++) {
            if (str2.indexOf(str.charAt(i)) >= 0) {
                b(appendable, str);
                return true;
            }
        }
        try {
            appendable.append(str);
            return false;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String e(String str) {
        return f(str, false);
    }

    public static String g(String str) {
        return h(str, false);
    }

    @Override // java.util.StringTokenizer
    public int countTokens() {
        return -1;
    }

    @Override // java.util.StringTokenizer
    public String nextToken() throws NoSuchElementException {
        StringBuffer stringBuffer;
        if (!hasMoreTokens() || (stringBuffer = this.e) == null) {
            throw new NoSuchElementException();
        }
        String string = stringBuffer.toString();
        this.e.setLength(0);
        this.f = false;
        return string;
    }

    static {
        char[] cArr = new char[32];
        k = cArr;
        Arrays.fill(cArr, (char) 65535);
        cArr[8] = 'b';
        cArr[9] = 't';
        cArr[10] = 'n';
        cArr[12] = 'f';
        cArr[13] = 'r';
    }

    public static void b(Appendable appendable, String str) {
        try {
            appendable.append('\"');
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt >= ' ') {
                    if (cCharAt == '\"' || cCharAt == '\\') {
                        appendable.append('\\');
                    }
                    appendable.append(cCharAt);
                } else {
                    char c = k[cCharAt];
                    if (c == 65535) {
                        appendable.append('\\').append('u').append('0').append('0');
                        if (cCharAt < 16) {
                            appendable.append('0');
                        }
                        appendable.append(Integer.toString(cCharAt, 16));
                    } else {
                        appendable.append('\\').append(c);
                    }
                }
            }
            appendable.append('\"');
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String c(String str, String str2) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "\"\"";
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\\' || cCharAt == '\"' || cCharAt == '\'' || Character.isWhitespace(cCharAt) || str2.indexOf(cCharAt) >= 0) {
                StringBuffer stringBuffer = new StringBuffer(str.length() + 8);
                b(stringBuffer, str);
                return stringBuffer.toString();
            }
        }
        return str;
    }

    public static String f(String str, boolean z) {
        char cCharAt;
        if (str == null) {
            return null;
        }
        if (str.length() < 2 || (cCharAt = str.charAt(0)) != str.charAt(str.length() - 1)) {
            return str;
        }
        if (cCharAt != '\"' && cCharAt != '\'') {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length() - 2);
        boolean z2 = false;
        int i = 1;
        while (i < str.length() - 1) {
            char cCharAt2 = str.charAt(i);
            if (z2) {
                if (cCharAt2 == '\"') {
                    sb.append('\"');
                } else if (cCharAt2 == '/') {
                    sb.append('/');
                } else if (cCharAt2 == '\\') {
                    sb.append('\\');
                } else if (cCharAt2 == 'b') {
                    sb.append('\b');
                } else if (cCharAt2 == 'f') {
                    sb.append('\f');
                } else if (cCharAt2 == 'n') {
                    sb.append('\n');
                } else if (cCharAt2 == 'r') {
                    sb.append('\r');
                } else if (cCharAt2 == 't') {
                    sb.append('\t');
                } else if (cCharAt2 != 'u') {
                    if (z && !a(cCharAt2)) {
                        sb.append('\\');
                    }
                    sb.append(cCharAt2);
                } else {
                    int i2 = i + 1;
                    int i3 = i2 + 1;
                    int iB = (p.b((byte) str.charAt(i)) << 24) + (p.b((byte) str.charAt(i2)) << 16);
                    int i4 = i3 + 1;
                    int iB2 = iB + (p.b((byte) str.charAt(i3)) << 8);
                    int i5 = i4 + 1;
                    sb.append((char) (iB2 + p.b((byte) str.charAt(i4))));
                    z2 = false;
                    i = i5;
                }
                z2 = false;
            } else if (cCharAt2 == '\\') {
                z2 = true;
            } else {
                sb.append(cCharAt2);
            }
            i++;
        }
        return sb.toString();
    }

    public static String h(String str, boolean z) {
        char cCharAt;
        if (str == null) {
            return null;
        }
        if (str.length() < 2 || (cCharAt = str.charAt(0)) != str.charAt(str.length() - 1)) {
            return str;
        }
        if (cCharAt != '\"' && cCharAt != '\'') {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length() - 2);
        boolean z2 = false;
        for (int i = 1; i < str.length() - 1; i++) {
            char cCharAt2 = str.charAt(i);
            if (z2) {
                if (z && !a(cCharAt2)) {
                    sb.append('\\');
                }
                sb.append(cCharAt2);
                z2 = false;
            } else if (cCharAt2 == '\\') {
                z2 = true;
            } else {
                sb.append(cCharAt2);
            }
        }
        return sb.toString();
    }

    @Override // java.util.StringTokenizer
    public boolean hasMoreTokens() {
        if (this.f) {
            return true;
        }
        this.h = this.g;
        char c = 0;
        boolean z = false;
        while (this.g < this.a.length()) {
            String str = this.a;
            int i = this.g;
            this.g = i + 1;
            char cCharAt = str.charAt(i);
            if (c != 0) {
                if (c == 1) {
                    this.f = true;
                    if (this.b.indexOf(cCharAt) >= 0) {
                        if (this.d) {
                            this.g--;
                        }
                        return this.f;
                    }
                    if (cCharAt == '\'' && this.j) {
                        if (this.c) {
                            this.e.append(cCharAt);
                        }
                        c = 2;
                    } else if (cCharAt == '\"' && this.i) {
                        if (this.c) {
                            this.e.append(cCharAt);
                        }
                        c = 3;
                    } else {
                        this.e.append(cCharAt);
                    }
                } else if (c == 2) {
                    this.f = true;
                    if (z) {
                        this.e.append(cCharAt);
                        z = false;
                    } else if (cCharAt == '\'') {
                        if (this.c) {
                            this.e.append(cCharAt);
                        }
                        c = 1;
                    } else if (cCharAt == '\\') {
                        if (this.c) {
                            this.e.append(cCharAt);
                        }
                        z = true;
                    } else {
                        this.e.append(cCharAt);
                    }
                } else if (c == 3) {
                    this.f = true;
                    if (z) {
                        this.e.append(cCharAt);
                        z = false;
                    } else if (cCharAt == '\"') {
                        if (this.c) {
                            this.e.append(cCharAt);
                        }
                        c = 1;
                    } else if (cCharAt == '\\') {
                        if (this.c) {
                            this.e.append(cCharAt);
                        }
                        z = true;
                    } else {
                        this.e.append(cCharAt);
                    }
                }
            } else if (this.b.indexOf(cCharAt) >= 0) {
                if (this.d) {
                    this.e.append(cCharAt);
                    this.f = true;
                    return true;
                }
            } else if (cCharAt == '\'' && this.j) {
                if (this.c) {
                    this.e.append(cCharAt);
                }
                c = 2;
            } else if (cCharAt == '\"' && this.i) {
                if (this.c) {
                    this.e.append(cCharAt);
                }
                c = 3;
            } else {
                this.e.append(cCharAt);
                this.f = true;
                c = 1;
            }
        }
        return this.f;
    }

    @Override // java.util.StringTokenizer, java.util.Enumeration
    public boolean hasMoreElements() {
        return hasMoreTokens();
    }

    @Override // java.util.StringTokenizer, java.util.Enumeration
    public Object nextElement() throws NoSuchElementException {
        return nextToken();
    }

    @Override // java.util.StringTokenizer
    public String nextToken(String str) throws NoSuchElementException {
        this.b = str;
        this.g = this.h;
        this.e.setLength(0);
        this.f = false;
        return nextToken();
    }

    public m(String str, String str2) {
        this(str, str2, false, false);
    }
}
