package s4;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import e5.k;
import e5.q;
import e5.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import me.goldze.mvvmhabit.R$styleable;
import r4.h;
import r4.i;

/* JADX INFO: compiled from: Cea708Decoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c extends e {
    public final r g = new r();
    public final q h = new q();
    public final int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a[] f41j;
    public a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List<r4.b> f42l;
    public List<r4.b> m;
    public b n;
    public int o;

    /* JADX INFO: compiled from: Cea708Decoder.java */
    public static final class a {
        public static final int[] A;
        public static final int[] B;
        public static final boolean[] C;
        public static final int[] D;
        public static final int[] E;
        public static final int[] F;
        public static final int[] G;
        public static final int w = h(2, 2, 2, 0);
        public static final int x;
        public static final int y;
        public static final int[] z;
        public final List<SpannableString> a = new ArrayList();
        public final SpannableStringBuilder b = new SpannableStringBuilder();
        public boolean c;
        public boolean d;
        public int e;
        public boolean f;
        public int g;
        public int h;
        public int i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f43j;
        public boolean k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f44l;
        public int m;
        public int n;
        public int o;
        public int p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f45q;
        public int r;
        public int s;
        public int t;
        public int u;
        public int v;

        static {
            int iH = h(0, 0, 0, 0);
            x = iH;
            int iH2 = h(0, 0, 0, 3);
            y = iH2;
            z = new int[]{0, 0, 0, 0, 0, 2, 0};
            A = new int[]{0, 0, 0, 0, 0, 0, 2};
            B = new int[]{3, 3, 3, 3, 3, 3, 1};
            C = new boolean[]{false, false, false, true, true, true, false};
            D = new int[]{iH, iH2, iH, iH, iH2, iH, iH};
            E = new int[]{0, 1, 2, 3, 4, 3, 4};
            F = new int[]{0, 0, 0, 0, 0, 3, 3};
            G = new int[]{iH, iH, iH, iH, iH, iH2, iH2};
        }

        public static int g(int i, int i2, int i3) {
            return h(i, i2, i3, 0);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0021 */
        public static int h(int i, int i2, int i3, int i4) {
            int i5;
            e5.a.c(i, 0, 4);
            e5.a.c(i2, 0, 4);
            e5.a.c(i3, 0, 4);
            e5.a.c(i4, 0, 4);
            if (i4 == 0 || i4 == 1) {
                i5 = 255;
            } else if (i4 == 2) {
                i5 = 127;
            } else if (i4 != 3) {
                i5 = 255;
            } else {
                i5 = 0;
            }
            return Color.argb(i5, i > 1 ? 255 : 0, i2 > 1 ? 255 : 0, i3 > 1 ? 255 : 0);
        }

        public void f(boolean z2, boolean z3, boolean z4, int i, boolean z5, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.c = true;
            this.d = z2;
            this.k = z3;
            this.e = i;
            this.f = z5;
            this.g = i2;
            this.h = i3;
            this.i = i6;
            int i9 = i4 + 1;
            if (this.f43j != i9) {
                this.f43j = i9;
                while (true) {
                    if ((!z3 || this.a.size() < this.f43j) && this.a.size() < 15) {
                        break;
                    } else {
                        this.a.remove(0);
                    }
                }
            }
            if (i7 != 0 && this.m != i7) {
                this.m = i7;
                int i10 = i7 - 1;
                q(D[i10], y, C[i10], 0, A[i10], B[i10], z[i10]);
            }
            if (i8 == 0 || this.n == i8) {
                return;
            }
            this.n = i8;
            int i11 = i8 - 1;
            m(0, 1, 1, false, false, F[i11], E[i11]);
            n(w, G[i11], x);
        }

        public void a(char c) {
            if (c != '\n') {
                this.b.append(c);
                return;
            }
            this.a.add(d());
            this.b.clear();
            if (this.p != -1) {
                this.p = 0;
            }
            if (this.f45q != -1) {
                this.f45q = 0;
            }
            if (this.r != -1) {
                this.r = 0;
            }
            if (this.t != -1) {
                this.t = 0;
            }
            while (true) {
                if ((!this.k || this.a.size() < this.f43j) && this.a.size() < 15) {
                    return;
                } else {
                    this.a.remove(0);
                }
            }
        }

        public void b() {
            int length = this.b.length();
            if (length > 0) {
                this.b.delete(length - 1, length);
            }
        }

        public SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.p, length, 33);
                }
                if (this.f45q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f45q, length, 33);
                }
                if (this.r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.s), this.r, length, 33);
                }
                if (this.t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.u), this.t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void e() {
            this.a.clear();
            this.b.clear();
            this.p = -1;
            this.f45q = -1;
            this.r = -1;
            this.t = -1;
            this.v = 0;
        }

        public boolean i() {
            return this.c;
        }

        public boolean k() {
            return this.d;
        }

        public void m(int i, int i2, int i3, boolean z2, boolean z3, int i4, int i5) {
            if (this.p != -1) {
                if (!z2) {
                    this.b.setSpan(new StyleSpan(2), this.p, this.b.length(), 33);
                    this.p = -1;
                }
            } else if (z2) {
                this.p = this.b.length();
            }
            if (this.f45q == -1) {
                if (z3) {
                    this.f45q = this.b.length();
                }
            } else {
                if (z3) {
                    return;
                }
                this.b.setSpan(new UnderlineSpan(), this.f45q, this.b.length(), 33);
                this.f45q = -1;
            }
        }

        public void n(int i, int i2, int i3) {
            if (this.r != -1 && this.s != i) {
                this.b.setSpan(new ForegroundColorSpan(this.s), this.r, this.b.length(), 33);
            }
            if (i != w) {
                this.r = this.b.length();
                this.s = i;
            }
            if (this.t != -1 && this.u != i2) {
                this.b.setSpan(new BackgroundColorSpan(this.u), this.t, this.b.length(), 33);
            }
            if (i2 != x) {
                this.t = this.b.length();
                this.u = i2;
            }
        }

        public void o(int i, int i2) {
            if (this.v != i) {
                a('\n');
            }
            this.v = i;
        }

        public void p(boolean z2) {
            this.d = z2;
        }

        public void q(int i, int i2, boolean z2, int i3, int i4, int i5, int i6) {
            this.o = i;
            this.f44l = i6;
        }

        public a() {
            l();
        }

        public s4.b c() {
            Layout.Alignment alignment;
            float f;
            float f2;
            int i;
            int i2;
            if (j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z2 = false;
            for (int i3 = 0; i3 < this.a.size(); i3++) {
                spannableStringBuilder.append((CharSequence) this.a.get(i3));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) d());
            int i4 = this.f44l;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            throw new IllegalArgumentException("Unexpected justification value: " + this.f44l);
                        }
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                    } else {
                        alignment = Layout.Alignment.ALIGN_CENTER;
                    }
                } else {
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                }
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.f) {
                f = this.h / 99.0f;
                f2 = this.g / 99.0f;
            } else {
                f = this.h / 209.0f;
                f2 = this.g / 74.0f;
            }
            float f3 = (f * 0.9f) + 0.05f;
            float f4 = (f2 * 0.9f) + 0.05f;
            int i5 = this.i;
            if (i5 % 3 == 0) {
                i = 0;
            } else if (i5 % 3 == 1) {
                i = 1;
            } else {
                i = 2;
            }
            if (i5 / 3 == 0) {
                i2 = 0;
            } else if (i5 / 3 == 1) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            if (this.o != x) {
                z2 = true;
            }
            return new s4.b(spannableStringBuilder, alignment2, f4, 0, i, f3, i2, -3.4028235E38f, z2, this.o, this.e);
        }

        public boolean j() {
            if (i() && (!this.a.isEmpty() || this.b.length() != 0)) {
                return false;
            }
            return true;
        }

        public void l() {
            e();
            this.c = false;
            this.d = false;
            this.e = 4;
            this.f = false;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.f43j = 15;
            this.k = true;
            this.f44l = 0;
            this.m = 0;
            this.n = 0;
            int i = x;
            this.o = i;
            this.s = w;
            this.u = i;
        }
    }

    public final void m(int i) {
        if (i <= 7) {
            return;
        }
        if (i <= 15) {
            this.h.q(8);
        } else if (i <= 23) {
            this.h.q(16);
        } else if (i <= 31) {
            this.h.q(24);
        }
    }

    public final void y() {
        for (int i = 0; i < 8; i++) {
            this.f41j[i].l();
        }
    }

    /* JADX INFO: compiled from: Cea708Decoder.java */
    public static final class b {
        public final int a;
        public final int b;
        public final byte[] c;
        public int d = 0;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
            this.c = new byte[(i2 * 2) - 1];
        }
    }

    public r4.e a() {
        List<r4.b> list = this.f42l;
        this.m = list;
        return new f(list);
    }

    public void b(h hVar) {
        this.g.J(((m3.e) hVar).b.array(), ((m3.e) hVar).b.limit());
        while (this.g.a() >= 3) {
            int iY = this.g.y() & 7;
            int i = iY & 3;
            boolean z = (iY & 4) == 4;
            byte bY = (byte) this.g.y();
            byte bY2 = (byte) this.g.y();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        i();
                        int i2 = (bY & 192) >> 6;
                        int i3 = bY & 63;
                        if (i3 == 0) {
                            i3 = 64;
                        }
                        b bVar = new b(i2, i3);
                        this.n = bVar;
                        byte[] bArr = bVar.c;
                        int i4 = bVar.d;
                        bVar.d = i4 + 1;
                        bArr[i4] = bY2;
                    } else {
                        e5.a.a(i == 2);
                        b bVar2 = this.n;
                        if (bVar2 == null) {
                            k.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = bVar2.c;
                            int i5 = bVar2.d;
                            int i6 = i5 + 1;
                            bArr2[i5] = bY;
                            bVar2.d = i6 + 1;
                            bArr2[i6] = bY2;
                        }
                    }
                    b bVar3 = this.n;
                    if (bVar3.d == (bVar3.b * 2) - 1) {
                        i();
                    }
                }
            }
        }
    }

    public boolean e() {
        return this.f42l != this.m;
    }

    public final void i() {
        if (this.n == null) {
            return;
        }
        x();
        this.n = null;
    }

    public final List<r4.b> j() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.f41j[i].j() && this.f41j[i].k()) {
                arrayList.add(this.f41j[i].c());
            }
        }
        Collections.sort(arrayList);
        return Collections.unmodifiableList(arrayList);
    }

    public final void k(int i) {
        if (i != 0) {
            if (i == 3) {
                this.f42l = j();
            }
            if (i == 8) {
                this.k.b();
                return;
            }
            switch (i) {
                case 12:
                    y();
                    break;
                case 13:
                    this.k.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i >= 17 && i <= 23) {
                        k.h("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i);
                        this.h.q(8);
                    } else if (i >= 24 && i <= 31) {
                        k.h("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i);
                        this.h.q(16);
                    } else {
                        k.h("Cea708Decoder", "Invalid C0 command: " + i);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void l(int i) {
        int i2 = 1;
        switch (i) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i3 = i - 128;
                if (this.o != i3) {
                    this.o = i3;
                    this.k = this.f41j[i3];
                }
                break;
            case 136:
                while (i2 <= 8) {
                    if (this.h.g()) {
                        this.f41j[8 - i2].e();
                    }
                    i2++;
                }
                break;
            case 137:
                for (int i4 = 1; i4 <= 8; i4++) {
                    if (this.h.g()) {
                        this.f41j[8 - i4].p(true);
                    }
                }
                break;
            case 138:
                while (i2 <= 8) {
                    if (this.h.g()) {
                        this.f41j[8 - i2].p(false);
                    }
                    i2++;
                }
                break;
            case 139:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.h.g()) {
                        a aVar = this.f41j[8 - i5];
                        aVar.p(!aVar.k());
                    }
                }
                break;
            case 140:
                while (i2 <= 8) {
                    if (this.h.g()) {
                        this.f41j[8 - i2].l();
                    }
                    i2++;
                }
                break;
            case 141:
                this.h.q(8);
                break;
            case 142:
                break;
            case 143:
                y();
                break;
            case 144:
                if (this.k.i()) {
                    t();
                } else {
                    this.h.q(16);
                }
                break;
            case 145:
                if (this.k.i()) {
                    u();
                } else {
                    this.h.q(24);
                }
                break;
            case 146:
                if (this.k.i()) {
                    v();
                } else {
                    this.h.q(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                k.h("Cea708Decoder", "Invalid C1 command: " + i);
                break;
            case 151:
                if (this.k.i()) {
                    w();
                } else {
                    this.h.q(32);
                }
                break;
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i6 = i - 152;
                o(i6);
                if (this.o != i6) {
                    this.o = i6;
                    this.k = this.f41j[i6];
                }
                break;
        }
    }

    public final void n(int i) {
        if (i <= 135) {
            this.h.q(32);
            return;
        }
        if (i <= 143) {
            this.h.q(40);
        } else if (i <= 159) {
            this.h.q(2);
            this.h.q(this.h.h(6) * 8);
        }
    }

    public final void o(int i) {
        a aVar = this.f41j[i];
        this.h.q(2);
        boolean zG = this.h.g();
        boolean zG2 = this.h.g();
        boolean zG3 = this.h.g();
        int iH = this.h.h(3);
        boolean zG4 = this.h.g();
        int iH2 = this.h.h(7);
        int iH3 = this.h.h(8);
        int iH4 = this.h.h(4);
        int iH5 = this.h.h(4);
        this.h.q(2);
        int iH6 = this.h.h(6);
        this.h.q(2);
        aVar.f(zG, zG2, zG3, iH, zG4, iH2, iH3, iH5, iH6, iH4, this.h.h(3), this.h.h(3));
    }

    public final void p(int i) {
        if (i == 127) {
            this.k.a((char) 9835);
        } else {
            this.k.a((char) (i & 255));
        }
    }

    public final void q(int i) {
        this.k.a((char) (i & 255));
    }

    public final void r(int i) {
        if (i == 32) {
            this.k.a(' ');
        }
        if (i == 33) {
            this.k.a((char) 160);
            return;
        }
        if (i == 37) {
            this.k.a((char) 8230);
            return;
        }
        if (i == 42) {
            this.k.a((char) 352);
            return;
        }
        if (i == 44) {
            this.k.a((char) 338);
            return;
        }
        if (i == 63) {
            this.k.a((char) 376);
            return;
        }
        if (i == 57) {
            this.k.a((char) 8482);
            return;
        }
        if (i == 58) {
            this.k.a((char) 353);
            return;
        }
        if (i == 60) {
            this.k.a((char) 339);
            return;
        }
        if (i == 61) {
            this.k.a((char) 8480);
            return;
        }
        switch (i) {
            case 48:
                this.k.a((char) 9608);
                break;
            case 49:
                this.k.a((char) 8216);
                break;
            case 50:
                this.k.a((char) 8217);
                break;
            case 51:
                this.k.a((char) 8220);
                break;
            case 52:
                this.k.a((char) 8221);
                break;
            case 53:
                this.k.a((char) 8226);
                break;
            default:
                switch (i) {
                    case 118:
                        this.k.a((char) 8539);
                        break;
                    case 119:
                        this.k.a((char) 8540);
                        break;
                    case 120:
                        this.k.a((char) 8541);
                        break;
                    case 121:
                        this.k.a((char) 8542);
                        break;
                    case 122:
                        this.k.a((char) 9474);
                        break;
                    case 123:
                        this.k.a((char) 9488);
                        break;
                    case R$styleable.AppCompatTheme_windowMinWidthMajor /* 124 */:
                        this.k.a((char) 9492);
                        break;
                    case R$styleable.AppCompatTheme_windowMinWidthMinor /* 125 */:
                        this.k.a((char) 9472);
                        break;
                    case R$styleable.AppCompatTheme_windowNoTitle /* 126 */:
                        this.k.a((char) 9496);
                        break;
                    case 127:
                        this.k.a((char) 9484);
                        break;
                    default:
                        k.h("Cea708Decoder", "Invalid G2 character: " + i);
                        break;
                }
                break;
        }
    }

    public final void s(int i) {
        if (i == 160) {
            this.k.a((char) 13252);
            return;
        }
        k.h("Cea708Decoder", "Invalid G3 character: " + i);
        this.k.a('_');
    }

    public final void t() {
        this.k.m(this.h.h(4), this.h.h(2), this.h.h(2), this.h.g(), this.h.g(), this.h.h(3), this.h.h(3));
    }

    public final void u() {
        int iH = a.h(this.h.h(2), this.h.h(2), this.h.h(2), this.h.h(2));
        int iH2 = a.h(this.h.h(2), this.h.h(2), this.h.h(2), this.h.h(2));
        this.h.q(2);
        this.k.n(iH, iH2, a.g(this.h.h(2), this.h.h(2), this.h.h(2)));
    }

    public final void v() {
        this.h.q(4);
        int iH = this.h.h(4);
        this.h.q(2);
        this.k.o(iH, this.h.h(6));
    }

    public final void w() {
        int iH = a.h(this.h.h(2), this.h.h(2), this.h.h(2), this.h.h(2));
        int iH2 = this.h.h(2);
        int iG = a.g(this.h.h(2), this.h.h(2), this.h.h(2));
        if (this.h.g()) {
            iH2 |= 4;
        }
        boolean zG = this.h.g();
        int iH3 = this.h.h(2);
        int iH4 = this.h.h(2);
        int iH5 = this.h.h(2);
        this.h.q(8);
        this.k.q(iH, iG, zG, iH2, iH3, iH4, iH5);
    }

    public final void x() {
        b bVar = this.n;
        int i = bVar.d;
        if (i != (bVar.b * 2) - 1) {
            k.h("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.n.b * 2) - 1) + ", but current index is " + this.n.d + " (sequence number " + this.n.a + "); ignoring packet");
            return;
        }
        this.h.n(bVar.c, i);
        int iH = this.h.h(3);
        int iH2 = this.h.h(5);
        if (iH == 7) {
            this.h.q(2);
            iH = this.h.h(6);
            if (iH < 7) {
                k.h("Cea708Decoder", "Invalid extended service number: " + iH);
            }
        }
        if (iH2 == 0) {
            if (iH != 0) {
                k.h("Cea708Decoder", "serviceNumber is non-zero (" + iH + ") when blockSize is 0");
                return;
            }
            return;
        }
        if (iH != this.i) {
            return;
        }
        boolean z = false;
        while (this.h.b() > 0) {
            int iH3 = this.h.h(8);
            if (iH3 == 16) {
                int iH4 = this.h.h(8);
                if (iH4 <= 31) {
                    m(iH4);
                } else {
                    if (iH4 <= 127) {
                        r(iH4);
                    } else if (iH4 <= 159) {
                        n(iH4);
                    } else if (iH4 <= 255) {
                        s(iH4);
                    } else {
                        k.h("Cea708Decoder", "Invalid extended command: " + iH4);
                    }
                    z = true;
                }
            } else if (iH3 <= 31) {
                k(iH3);
            } else {
                if (iH3 <= 127) {
                    p(iH3);
                } else if (iH3 <= 159) {
                    l(iH3);
                } else if (iH3 <= 255) {
                    q(iH3);
                } else {
                    k.h("Cea708Decoder", "Invalid base command: " + iH3);
                }
                z = true;
            }
        }
        if (z) {
            this.f42l = j();
        }
    }

    public c(int i, @Nullable List<byte[]> list) {
        this.i = i == -1 ? 1 : i;
        this.f41j = new a[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.f41j[i2] = new a();
        }
        this.k = this.f41j[0];
        y();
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
        this.f42l = null;
        this.m = null;
        this.o = 0;
        this.k = this.f41j[0];
        y();
        this.n = null;
    }

    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    public /* bridge */ /* synthetic */ void setPositionUs(long j4) {
        super.setPositionUs(j4);
    }
}
