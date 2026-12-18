package k5;

/* JADX INFO: compiled from: CharMatcher.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class b implements m<Character> {

    /* JADX INFO: compiled from: CharMatcher.java */
    public static abstract class a extends b {
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.b((Character) obj);
        }
    }

    /* JADX INFO: renamed from: k5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CharMatcher.java */
    public static final class C0005b extends a {
        public final char a;

        @Override // k5.b
        public boolean e(char c) {
            return c == this.a;
        }

        public String toString() {
            return "CharMatcher.is('" + b.g(this.a) + "')";
        }

        public C0005b(char c) {
            this.a = c;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    public static abstract class c extends a {
        public final String a;

        public final String toString() {
            return this.a;
        }

        public c(String str) {
            this.a = (String) l.m(str);
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    public static final class d extends c {
        public static final b b = new d();

        @Override // k5.b
        public boolean e(char c) {
            return false;
        }

        public d() {
            super("CharMatcher.none()");
        }

        @Override // k5.b
        public int c(CharSequence charSequence, int i) {
            l.o(i, charSequence.length());
            return -1;
        }
    }

    public static String g(char c2) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c2 & 15);
            c2 = (char) (c2 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public abstract boolean e(char c2);

    public static b d(char c2) {
        return new C0005b(c2);
    }

    public static b f() {
        return d.b;
    }

    @Deprecated
    public boolean b(Character ch) {
        return e(ch.charValue());
    }

    public int c(CharSequence charSequence, int i) {
        int length = charSequence.length();
        l.o(i, length);
        while (i < length) {
            if (e(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
