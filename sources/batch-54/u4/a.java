package u4;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import e5.h0;
import e5.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;
import r4.c;
import r4.e;

/* JADX INFO: compiled from: PgsDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a extends c {
    public final r o;
    public final r p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0039a f89q;

    @Nullable
    public Inflater r;

    /* JADX INFO: renamed from: u4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PgsDecoder.java */
    public static final class C0039a {
        public final r a = new r();
        public final int[] b = new int[256];
        public boolean c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;

        public final void e(r rVar, int i) {
            int iB;
            if (i < 4) {
                return;
            }
            rVar.M(3);
            int i2 = i - 4;
            if ((rVar.y() & 128) != 0) {
                if (i2 < 7 || (iB = rVar.B()) < 4) {
                    return;
                }
                this.h = rVar.E();
                this.i = rVar.E();
                this.a.H(iB - 4);
                i2 -= 7;
            }
            int iC = this.a.c();
            int iD = this.a.d();
            if (iC >= iD || i2 <= 0) {
                return;
            }
            int iMin = Math.min(i2, iD - iC);
            rVar.h(this.a.a, iC, iMin);
            this.a.L(iC + iMin);
        }

        public void h() {
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.a.H(0);
            this.c = false;
        }

        @Nullable
        public r4.b d() {
            int iY;
            if (this.d == 0 || this.e == 0 || this.h == 0 || this.i == 0 || this.a.d() == 0 || this.a.c() != this.a.d() || !this.c) {
                return null;
            }
            this.a.L(0);
            int i = this.h * this.i;
            int[] iArr = new int[i];
            int i2 = 0;
            while (i2 < i) {
                int iY2 = this.a.y();
                if (iY2 != 0) {
                    iY = i2 + 1;
                    iArr[i2] = this.b[iY2];
                } else {
                    int iY3 = this.a.y();
                    if (iY3 != 0) {
                        iY = ((iY3 & 64) == 0 ? iY3 & 63 : ((iY3 & 63) << 8) | this.a.y()) + i2;
                        Arrays.fill(iArr, i2, iY, (iY3 & 128) == 0 ? 0 : this.b[this.a.y()]);
                    }
                }
                i2 = iY;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, this.h, this.i, Bitmap.Config.ARGB_8888);
            float f = this.f;
            int i3 = this.d;
            float f2 = f / i3;
            float f3 = this.g;
            int i4 = this.e;
            return new r4.b(bitmapCreateBitmap, f2, 0, f3 / i4, 0, this.h / i3, this.i / i4);
        }

        public final void f(r rVar, int i) {
            if (i < 19) {
                return;
            }
            this.d = rVar.E();
            this.e = rVar.E();
            rVar.M(11);
            this.f = rVar.E();
            this.g = rVar.E();
        }

        public final void g(r rVar, int i) {
            if (i % 5 != 2) {
                return;
            }
            rVar.M(2);
            Arrays.fill(this.b, 0);
            int i2 = i / 5;
            int i3 = 0;
            while (i3 < i2) {
                int iY = rVar.y();
                int iY2 = rVar.y();
                int iY3 = rVar.y();
                int iY4 = rVar.y();
                int iY5 = rVar.y();
                double d = iY2;
                double d2 = iY3 - 128;
                int i4 = (int) ((1.402d * d2) + d);
                int i5 = i3;
                double d3 = iY4 - 128;
                this.b[iY] = h0.q((int) (d + (d3 * 1.772d)), 0, 255) | (h0.q((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (iY5 << 24) | (h0.q(i4, 0, 255) << 16);
                i3 = i5 + 1;
            }
            this.c = true;
        }
    }

    public a() {
        super("PgsDecoder");
        this.o = new r();
        this.p = new r();
        this.f89q = new C0039a();
    }

    public e v(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.o.J(bArr, i);
        x(this.o);
        this.f89q.h();
        ArrayList arrayList = new ArrayList();
        while (this.o.a() >= 3) {
            r4.b bVarY = y(this.o, this.f89q);
            if (bVarY != null) {
                arrayList.add(bVarY);
            }
        }
        return new b(Collections.unmodifiableList(arrayList));
    }

    @Nullable
    public static r4.b y(r rVar, C0039a c0039a) {
        int iD = rVar.d();
        int iY = rVar.y();
        int iE = rVar.E();
        int iC = rVar.c() + iE;
        r4.b bVarD = null;
        if (iC > iD) {
            rVar.L(iD);
            return null;
        }
        if (iY != 128) {
            switch (iY) {
                case 20:
                    c0039a.g(rVar, iE);
                    break;
                case 21:
                    c0039a.e(rVar, iE);
                    break;
                case 22:
                    c0039a.f(rVar, iE);
                    break;
            }
        } else {
            bVarD = c0039a.d();
            c0039a.h();
        }
        rVar.L(iC);
        return bVarD;
    }

    public final void x(r rVar) {
        if (rVar.a() > 0 && rVar.f() == 120) {
            if (this.r == null) {
                this.r = new Inflater();
            }
            if (h0.X(rVar, this.p, this.r)) {
                r rVar2 = this.p;
                rVar.J(rVar2.a, rVar2.d());
            }
        }
    }
}
