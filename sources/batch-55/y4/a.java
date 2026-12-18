package y4;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import e5.h0;
import e5.r;
import java.nio.charset.Charset;
import java.util.List;
import r4.c;
import r4.e;

/* JADX INFO: compiled from: Tx3gDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a extends c {
    public final r o;
    public boolean p;
    public int q;
    public int r;
    public String s;
    public float t;
    public int u;

    public a(List<byte[]> list) {
        super("Tx3gDecoder");
        this.o = new r();
        if (list == null || list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.q = 0;
            this.r = -1;
            this.s = "sans-serif";
            this.p = false;
            this.t = 0.85f;
            return;
        }
        byte[] bArr = list.get(0);
        this.q = bArr[24];
        this.r = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.s = "Serif".equals(h0.A(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i = bArr[25] * 20;
        this.u = i;
        boolean z2 = (bArr[0] & 32) != 0;
        this.p = z2;
        if (!z2) {
            this.t = 0.85f;
            return;
        }
        float f = ((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i;
        this.t = f;
        this.t = h0.p(f, 0.0f, 0.95f);
    }

    public static void A(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z2 = (i & 1) != 0;
            boolean z3 = (i & 2) != 0;
            if (z2) {
                if (z3) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z3) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            boolean z4 = (i & 4) != 0;
            if (z4) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            }
            if (z4 || z2 || z3) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
        }
    }

    public static void B(SpannableStringBuilder spannableStringBuilder, String str, String str2, int i, int i2, int i3) {
        if (str != str2) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, i3 | 33);
        }
    }

    public static void y(boolean z2) throws SubtitleDecoderException {
        if (!z2) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
    }

    public static void z(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    public e v(byte[] bArr, int i, boolean z2) throws SubtitleDecoderException {
        this.o.J(bArr, i);
        String strC = C(this.o);
        if (strC.isEmpty()) {
            return b.b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strC);
        A(spannableStringBuilder, this.q, 0, 0, spannableStringBuilder.length(), 16711680);
        z(spannableStringBuilder, this.r, -1, 0, spannableStringBuilder.length(), 16711680);
        B(spannableStringBuilder, this.s, "sans-serif", 0, spannableStringBuilder.length(), 16711680);
        float fP = this.t;
        while (this.o.a() >= 8) {
            int iC = this.o.c();
            int iJ = this.o.j();
            int iJ2 = this.o.j();
            if (iJ2 == 1937013100) {
                y(this.o.a() >= 2);
                int iE = this.o.E();
                for (int i2 = 0; i2 < iE; i2++) {
                    x(this.o, spannableStringBuilder);
                }
            } else if (iJ2 == 1952608120 && this.p) {
                y(this.o.a() >= 2);
                fP = h0.p(this.o.E() / this.u, 0.0f, 0.95f);
            }
            this.o.L(iC + iJ);
        }
        return new b(new r4.b(spannableStringBuilder, null, fP, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f));
    }

    public static String C(r rVar) throws SubtitleDecoderException {
        boolean z2;
        char cE;
        if (rVar.a() >= 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        y(z2);
        int iE = rVar.E();
        if (iE == 0) {
            return "";
        }
        if (rVar.a() >= 2 && ((cE = rVar.e()) == 65279 || cE == 65534)) {
            return rVar.w(iE, Charset.forName("UTF-16"));
        }
        return rVar.w(iE, Charset.forName("UTF-8"));
    }

    public final void x(r rVar, SpannableStringBuilder spannableStringBuilder) throws SubtitleDecoderException {
        boolean z2;
        if (rVar.a() >= 12) {
            z2 = true;
        } else {
            z2 = false;
        }
        y(z2);
        int iE = rVar.E();
        int iE2 = rVar.E();
        rVar.M(2);
        int iY = rVar.y();
        rVar.M(1);
        int iJ = rVar.j();
        A(spannableStringBuilder, iY, this.q, iE, iE2, 0);
        z(spannableStringBuilder, iJ, this.r, iE, iE2, 0);
    }
}
