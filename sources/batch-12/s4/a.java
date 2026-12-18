package s4;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import e5.k;
import e5.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import r4.h;
import r4.i;

/* JADX INFO: compiled from: Cea608Decoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends e {
    public final int h;
    public final int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f17j;
    public List<r4.b> m;
    public List<r4.b> n;
    public int o;
    public int p;
    public boolean q;
    public boolean r;
    public byte s;
    public byte t;
    public boolean v;
    public static final int[] w = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] x = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] y = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] z = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    public static final int[] A = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    public static final int[] B = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    public static final int[] C = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] D = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    public final r g = new r();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<C0011a> f18k = new ArrayList<>();
    public C0011a l = new C0011a(0, 4);
    public int u = 0;

    /* JADX INFO: renamed from: s4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cea608Decoder.java */
    public static class C0011a {
        public final List<C0012a> a = new ArrayList();
        public final List<SpannableString> b = new ArrayList();
        public final StringBuilder c = new StringBuilder();
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;

        public static void n(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
            if (i3 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
        }

        /* JADX INFO: renamed from: s4.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Cea608Decoder.java */
        public static class C0012a {
            public final int a;
            public final boolean b;
            public int c;

            public C0012a(int i, boolean z, int i2) {
                this.a = i;
                this.b = z;
                this.c = i2;
            }
        }

        public static void o(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
        }

        public static void q(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }

        public void e(char c) {
            this.c.append(c);
        }

        public void f() {
            int length = this.c.length();
            if (length > 0) {
                this.c.delete(length - 1, length);
                for (int size = this.a.size() - 1; size >= 0; size--) {
                    C0012a c0012a = this.a.get(size);
                    int i = c0012a.c;
                    if (i != length) {
                        return;
                    }
                    c0012a.c = i - 1;
                }
            }
        }

        public r4.b g(int i) {
            float f;
            int i2;
            int i3;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.b.size(); i4++) {
                spannableStringBuilder.append((CharSequence) this.b.get(i4));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) h());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i5 = this.e + this.f;
            int length = (32 - i5) - spannableStringBuilder.length();
            int i6 = i5 - length;
            if (i == Integer.MIN_VALUE) {
                i = (this.g != 2 || (Math.abs(i6) >= 3 && length >= 0)) ? (this.g != 2 || i6 <= 0) ? 0 : 2 : 1;
            }
            if (i != 1) {
                if (i == 2) {
                    i5 = 32 - length;
                }
                f = ((i5 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f = 0.5f;
            }
            float f2 = f;
            if (this.g == 1 || (i2 = this.d) > 7) {
                i2 = (this.d - 15) - 2;
                i3 = 2;
            } else {
                i3 = 0;
            }
            return new r4.b(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, i2, 1, i3, f2, i, -3.4028235E38f);
        }

        public final SpannableString h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.c);
            int length = spannableStringBuilder.length();
            int i = 0;
            int i2 = 0;
            boolean z = false;
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            while (i < this.a.size()) {
                C0012a c0012a = this.a.get(i);
                boolean z2 = c0012a.b;
                int i7 = c0012a.a;
                if (i7 != 8) {
                    boolean z3 = i7 == 7;
                    if (i7 != 7) {
                        i6 = a.y[i7];
                    }
                    z = z3;
                }
                int i8 = c0012a.c;
                i++;
                if (i8 != (i < this.a.size() ? this.a.get(i).c : length)) {
                    if (i3 != -1 && !z2) {
                        q(spannableStringBuilder, i3, i8);
                        i3 = -1;
                    } else if (i3 == -1 && z2) {
                        i3 = i8;
                    }
                    if (i4 != -1 && !z) {
                        o(spannableStringBuilder, i4, i8);
                        i4 = -1;
                    } else if (i4 == -1 && z) {
                        i4 = i8;
                    }
                    if (i6 != i5) {
                        n(spannableStringBuilder, i2, i8, i5);
                        i5 = i6;
                        i2 = i8;
                    }
                }
            }
            if (i3 != -1 && i3 != length) {
                q(spannableStringBuilder, i3, length);
            }
            if (i4 != -1 && i4 != length) {
                o(spannableStringBuilder, i4, length);
            }
            if (i2 != length) {
                n(spannableStringBuilder, i2, length, i5);
            }
            return new SpannableString(spannableStringBuilder);
        }

        public boolean i() {
            return this.a.isEmpty() && this.b.isEmpty() && this.c.length() == 0;
        }

        public void j(int i) {
            this.g = i;
            this.a.clear();
            this.b.clear();
            this.c.setLength(0);
            this.d = 15;
            this.e = 0;
            this.f = 0;
        }

        public void k() {
            this.b.add(h());
            this.c.setLength(0);
            this.a.clear();
            int iMin = Math.min(this.h, this.d);
            while (this.b.size() >= iMin) {
                this.b.remove(0);
            }
        }

        public void l(int i) {
            this.g = i;
        }

        public void m(int i) {
            this.h = i;
        }

        public void p(int i, boolean z) {
            this.a.add(new C0012a(i, z, this.c.length()));
        }

        public C0011a(int i, int i2) {
            j(i);
            m(i2);
        }
    }

    public static boolean A(byte b) {
        return (b & 247) == 20;
    }

    public static boolean B(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 48;
    }

    public static boolean C(byte b, byte b2) {
        return (b & 247) == 23 && b2 >= 33 && b2 <= 35;
    }

    public static boolean D(byte b) {
        return 1 <= b && b <= 15;
    }

    public static int k(byte b) {
        return (b >> 3) & 1;
    }

    public static boolean t(byte b) {
        return (b & 224) == 0;
    }

    public static boolean u(byte b, byte b2) {
        return (b & 246) == 18 && (b2 & 224) == 32;
    }

    public static boolean v(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 32;
    }

    public static boolean w(byte b, byte b2) {
        return (b & 246) == 20 && (b2 & 240) == 32;
    }

    public static boolean x(byte b, byte b2) {
        return (b & 240) == 16 && (b2 & 192) == 64;
    }

    public static boolean y(byte b) {
        return (b & 240) == 16;
    }

    public void release() {
    }

    public final boolean z(boolean z2, byte b, byte b2) {
        if (!z2 || !y(b)) {
            this.r = false;
        } else {
            if (this.r && this.s == b && this.t == b2) {
                this.r = false;
                return true;
            }
            this.r = true;
            this.s = b;
            this.t = b2;
        }
        return false;
    }

    public static char j(byte b) {
        return (char) z[(b & 127) - 32];
    }

    public static char m(byte b) {
        return (char) B[b & 31];
    }

    public static char n(byte b) {
        return (char) C[b & 31];
    }

    public static char o(byte b, byte b2) {
        return (b & 1) == 0 ? m(b2) : n(b2);
    }

    public static char p(byte b) {
        return (char) A[b & 15];
    }

    public final void F() {
        this.l.j(this.o);
        this.f18k.clear();
        this.f18k.add(this.l);
    }

    public final void G(int i) {
        int i2 = this.o;
        if (i2 == i) {
            return;
        }
        this.o = i;
        if (i == 3) {
            for (int i3 = 0; i3 < this.f18k.size(); i3++) {
                this.f18k.get(i3).l(i);
            }
            return;
        }
        F();
        if (i2 == 3 || i == 1 || i == 0) {
            this.m = Collections.emptyList();
        }
    }

    public final void H(int i) {
        this.p = i;
        this.l.m(i);
    }

    public r4.e a() {
        List<r4.b> list = this.m;
        this.n = list;
        return new f(list);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060 */
    public void b(h hVar) {
        boolean z2;
        this.g.J(((m3.e) hVar).b.array(), ((m3.e) hVar).b.limit());
        boolean z3 = false;
        while (true) {
            int iA = this.g.a();
            int i = this.h;
            if (iA < i) {
                break;
            }
            byte bY = i == 2 ? (byte) -4 : (byte) this.g.y();
            int iY = this.g.y();
            int iY2 = this.g.y();
            if ((bY & 2) == 0 && (bY & 1) == this.i) {
                byte b = (byte) (iY & 127);
                byte b2 = (byte) (iY2 & 127);
                if (b != 0 || b2 != 0) {
                    boolean z4 = this.q;
                    if ((bY & 4) == 4) {
                        boolean[] zArr = D;
                        if (zArr[iY] && zArr[iY2]) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    this.q = z2;
                    if (!z(z2, b, b2)) {
                        if (this.q) {
                            E(b, b2);
                            if (this.v && I(b)) {
                                if (!t(b)) {
                                    this.l.e(j(b));
                                    if ((b2 & 224) != 0) {
                                        this.l.e(j(b2));
                                    }
                                } else if (B(b, b2)) {
                                    this.l.e(p(b2));
                                } else if (u(b, b2)) {
                                    this.l.f();
                                    this.l.e(o(b, b2));
                                } else if (v(b, b2)) {
                                    q(b2);
                                } else if (x(b, b2)) {
                                    s(b, b2);
                                } else if (C(b, b2)) {
                                    this.l.f = b2 - 32;
                                } else if (w(b, b2)) {
                                    r(b2);
                                }
                                z3 = true;
                            }
                        } else if (z4) {
                            F();
                            z3 = true;
                        }
                    }
                }
            }
        }
        if (z3) {
            int i2 = this.o;
            if (i2 == 1 || i2 == 3) {
                this.m = l();
            }
        }
    }

    public boolean e() {
        return this.m != this.n;
    }

    public final List<r4.b> l() {
        int size = this.f18k.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i = 0; i < size; i++) {
            r4.b bVarG = this.f18k.get(i).g(Integer.MIN_VALUE);
            arrayList.add(bVarG);
            if (bVarG != null) {
                iMin = Math.min(iMin, bVarG.h);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            r4.b bVarG2 = (r4.b) arrayList.get(i2);
            if (bVarG2 != null) {
                if (bVarG2.h != iMin) {
                    bVarG2 = this.f18k.get(i2).g(iMin);
                }
                arrayList2.add(bVarG2);
            }
        }
        return arrayList2;
    }

    public final void q(byte b) {
        this.l.e(' ');
        this.l.p((b >> 1) & 7, (b & 1) == 1);
    }

    public final void r(byte b) {
        if (b == 32) {
            G(2);
            return;
        }
        if (b == 41) {
            G(3);
            return;
        }
        switch (b) {
            case 37:
                G(1);
                H(2);
                break;
            case 38:
                G(1);
                H(3);
                break;
            case 39:
                G(1);
                H(4);
                break;
            default:
                int i = this.o;
                if (i != 0) {
                    if (b != 33) {
                        switch (b) {
                            case 44:
                                this.m = Collections.emptyList();
                                int i2 = this.o;
                                if (i2 == 1 || i2 == 3) {
                                    F();
                                }
                                break;
                            case 45:
                                if (i == 1 && !this.l.i()) {
                                    this.l.k();
                                    break;
                                }
                                break;
                            case 46:
                                F();
                                break;
                            case 47:
                                this.m = l();
                                F();
                                break;
                        }
                    } else {
                        this.l.f();
                        break;
                    }
                }
                break;
        }
    }

    public final void s(byte b, byte b2) {
        int i = w[b & 7];
        if ((b2 & 32) != 0) {
            i++;
        }
        if (i != this.l.d) {
            if (this.o != 1 && !this.l.i()) {
                C0011a c0011a = new C0011a(this.o, this.p);
                this.l = c0011a;
                this.f18k.add(c0011a);
            }
            this.l.d = i;
        }
        boolean z2 = (b2 & 16) == 16;
        boolean z3 = (b2 & 1) == 1;
        int i2 = (b2 >> 1) & 7;
        this.l.p(z2 ? 8 : i2, z3);
        if (z2) {
            this.l.e = x[i2];
        }
    }

    public a(String str, int i) {
        int i2;
        if ("application/x-mp4-cea-608".equals(str)) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        this.h = i2;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        k.h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
                        this.f17j = 0;
                        this.i = 0;
                    } else {
                        this.f17j = 1;
                        this.i = 1;
                    }
                } else {
                    this.f17j = 0;
                    this.i = 1;
                }
            } else {
                this.f17j = 1;
                this.i = 0;
            }
        } else {
            this.f17j = 0;
            this.i = 0;
        }
        G(0);
        F();
        this.v = true;
    }

    public final void E(byte b, byte b2) {
        if (D(b)) {
            this.v = false;
            return;
        }
        if (A(b)) {
            if (b2 != 32 && b2 != 47) {
                switch (b2) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b2) {
                            case 42:
                            case 43:
                                this.v = false;
                                break;
                        }
                }
            }
            this.v = true;
        }
    }

    public final boolean I(byte b) {
        if (t(b)) {
            this.u = k(b);
        }
        if (this.u == this.f17j) {
            return true;
        }
        return false;
    }

    public /* bridge */ /* synthetic */ h c() throws SubtitleDecoderException {
        return super.c();
    }

    public /* bridge */ /* synthetic */ i d() throws SubtitleDecoderException {
        return super.d();
    }

    public /* bridge */ /* synthetic */ void f(h hVar) throws SubtitleDecoderException {
        super.f(hVar);
    }

    public void flush() {
        super.flush();
        this.m = null;
        this.n = null;
        G(0);
        H(4);
        F();
        this.q = false;
        this.r = false;
        this.s = (byte) 0;
        this.t = (byte) 0;
        this.u = 0;
        this.v = true;
    }

    public /* bridge */ /* synthetic */ void setPositionUs(long j2) {
        super.setPositionUs(j2);
    }
}
