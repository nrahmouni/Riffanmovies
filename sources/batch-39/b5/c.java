package b5;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.RelativeSizeSpan;
import e5.h0;
import e5.k;

/* JADX INFO: compiled from: SubtitlePainter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c {
    public float A;
    public int B;
    public int C;
    public int D;
    public int E;
    public StaticLayout F;
    public int G;
    public int H;
    public int I;
    public Rect J;
    public final float a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4c;
    public final float d;
    public final float e;
    public final TextPaint f;
    public final Paint g;
    public CharSequence h;
    public Layout.Alignment i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Bitmap f5j;
    public float k;
    public int l;
    public int m;
    public float n;
    public int o;
    public float p;
    public float q;
    public boolean r;
    public boolean s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public float y;
    public float z;

    public static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    public void b(r4.b bVar, boolean z, boolean z2, r4.a aVar, float f, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        boolean z3 = bVar.c == null;
        int i5 = -16777216;
        if (z3) {
            if (TextUtils.isEmpty(bVar.a)) {
                return;
            } else {
                i5 = (bVar.k && z) ? bVar.l : aVar.c;
            }
        }
        if (a(this.h, bVar.a) && h0.c(this.i, bVar.b) && this.f5j == bVar.c && this.k == bVar.d && this.l == bVar.e && h0.c(Integer.valueOf(this.m), Integer.valueOf(bVar.f)) && this.n == bVar.g && h0.c(Integer.valueOf(this.o), Integer.valueOf(bVar.h)) && this.p == bVar.i && this.q == bVar.j && this.r == z && this.s == z2 && this.t == aVar.a && this.u == aVar.b && this.v == i5 && this.x == aVar.d && this.w == aVar.e && h0.c(this.f.getTypeface(), aVar.f) && this.y == f && this.z == f2 && this.A == f3 && this.B == i && this.C == i2 && this.D == i3 && this.E == i4) {
            d(canvas, z3);
            return;
        }
        this.h = bVar.a;
        this.i = bVar.b;
        this.f5j = bVar.c;
        this.k = bVar.d;
        this.l = bVar.e;
        this.m = bVar.f;
        this.n = bVar.g;
        this.o = bVar.h;
        this.p = bVar.i;
        this.q = bVar.j;
        this.r = z;
        this.s = z2;
        this.t = aVar.a;
        this.u = aVar.b;
        this.v = i5;
        this.x = aVar.d;
        this.w = aVar.e;
        this.f.setTypeface(aVar.f);
        this.y = f;
        this.z = f2;
        this.A = f3;
        this.B = i;
        this.C = i2;
        this.D = i3;
        this.E = i4;
        if (z3) {
            g();
        } else {
            f();
        }
        d(canvas, z3);
    }

    public final void c(Canvas canvas) {
        canvas.drawBitmap(this.f5j, (Rect) null, this.J, (Paint) null);
    }

    public final void d(Canvas canvas, boolean z) {
        if (z) {
            e(canvas);
        } else {
            c(canvas);
        }
    }

    public final void e(Canvas canvas) {
        StaticLayout staticLayout = this.F;
        if (staticLayout == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.G, this.H);
        if (Color.alpha(this.v) > 0) {
            this.g.setColor(this.v);
            canvas.drawRect(-this.I, 0.0f, staticLayout.getWidth() + this.I, staticLayout.getHeight(), this.g);
        }
        int i = this.x;
        if (i == 1) {
            this.f.setStrokeJoin(Paint.Join.ROUND);
            this.f.setStrokeWidth(this.a);
            this.f.setColor(this.w);
            this.f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout.draw(canvas);
        } else if (i == 2) {
            TextPaint textPaint = this.f;
            float f = this.b;
            float f2 = this.f4c;
            textPaint.setShadowLayer(f, f2, f2, this.w);
        } else if (i == 3 || i == 4) {
            boolean z = i == 3;
            int i2 = z ? -1 : this.w;
            int i3 = z ? this.w : -1;
            float f3 = this.b / 2.0f;
            this.f.setColor(this.t);
            this.f.setStyle(Paint.Style.FILL);
            float f4 = -f3;
            this.f.setShadowLayer(this.b, f4, f4, i2);
            staticLayout.draw(canvas);
            this.f.setShadowLayer(this.b, f3, f3, i3);
        }
        this.f.setColor(this.t);
        this.f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas);
        this.f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0058 */
    /* JADX WARN: Code duplicated, block: B:16:0x005b */
    /* JADX WARN: Code duplicated, block: B:17:0x005d */
    public final void f() {
        float f;
        int i;
        float f2;
        int i2 = this.D;
        int i3 = this.B;
        int i4 = this.E;
        int i5 = this.C;
        float f3 = i2 - i3;
        float f4 = i3 + (this.n * f3);
        float f5 = i4 - i5;
        float f6 = i5 + (this.k * f5);
        int iRound = Math.round(f3 * this.p);
        float f7 = this.q;
        int iRound2 = f7 != -3.4028235E38f ? Math.round(f5 * f7) : Math.round(iRound * (this.f5j.getHeight() / this.f5j.getWidth()));
        int i6 = this.m;
        if (i6 != 2) {
            if (i6 == 1) {
                f = iRound / 2;
            }
            int iRound3 = Math.round(f4);
            i = this.o;
            if (i == 2) {
                if (i == 1) {
                    f2 = iRound2 / 2;
                }
                int iRound4 = Math.round(f6);
                this.J = new Rect(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
            }
            f2 = iRound2;
            f6 -= f2;
            int iRound5 = Math.round(f6);
            this.J = new Rect(iRound3, iRound5, iRound + iRound3, iRound2 + iRound5);
        }
        f = iRound;
        f4 -= f;
        int iRound6 = Math.round(f4);
        i = this.o;
        if (i == 2) {
            if (i == 1) {
                f2 = iRound2 / 2;
            }
            int iRound7 = Math.round(f6);
            this.J = new Rect(iRound6, iRound7, iRound + iRound6, iRound2 + iRound7);
        }
        f2 = iRound2;
        f6 -= f2;
        int iRound8 = Math.round(f6);
        this.J = new Rect(iRound6, iRound8, iRound + iRound6, iRound2 + iRound8);
    }

    public final void g() {
        SpannableStringBuilder spannableStringBuilder;
        CharSequence charSequence;
        int iMax;
        int iMin;
        int i;
        int iRound;
        int i2;
        int i3 = this.D - this.B;
        int i4 = this.E - this.C;
        this.f.setTextSize(this.y);
        int i5 = (int) ((this.y * 0.125f) + 0.5f);
        int i6 = i5 * 2;
        int i7 = i3 - i6;
        float f = this.p;
        if (f != -3.4028235E38f) {
            i7 = (int) (i7 * f);
        }
        if (i7 <= 0) {
            k.h("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        CharSequence string = this.h;
        if (this.r) {
            if (!this.s) {
                spannableStringBuilder = new SpannableStringBuilder(string);
                int length = spannableStringBuilder.length();
                AbsoluteSizeSpan[] absoluteSizeSpanArr = (AbsoluteSizeSpan[]) spannableStringBuilder.getSpans(0, length, AbsoluteSizeSpan.class);
                RelativeSizeSpan[] relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(0, length, RelativeSizeSpan.class);
                for (AbsoluteSizeSpan absoluteSizeSpan : absoluteSizeSpanArr) {
                    spannableStringBuilder.removeSpan(absoluteSizeSpan);
                }
                for (RelativeSizeSpan relativeSizeSpan : relativeSizeSpanArr) {
                    spannableStringBuilder.removeSpan(relativeSizeSpan);
                }
            } else if (this.z > 0.0f) {
                spannableStringBuilder = new SpannableStringBuilder(string);
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.z), 0, spannableStringBuilder.length(), 16711680);
            }
            string = spannableStringBuilder;
        } else {
            string = string.toString();
        }
        if (Color.alpha(this.u) > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string);
            spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.u), 0, spannableStringBuilder2.length(), 16711680);
            charSequence = spannableStringBuilder2;
        } else {
            charSequence = string;
        }
        Layout.Alignment alignment = this.i;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(charSequence, this.f, i7, alignment2, this.d, this.e, true);
        this.F = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.F.getLineCount();
        int iMax2 = 0;
        for (int i8 = 0; i8 < lineCount; i8++) {
            iMax2 = Math.max((int) Math.ceil(this.F.getLineWidth(i8)), iMax2);
        }
        if (this.p == -3.4028235E38f || iMax2 >= i7) {
            i7 = iMax2;
        }
        int i9 = i7 + i6;
        float f2 = this.n;
        if (f2 != -3.4028235E38f) {
            int iRound2 = Math.round(i3 * f2);
            int i10 = this.B;
            int i11 = iRound2 + i10;
            int i12 = this.o;
            if (i12 == 2) {
                i11 -= i9;
            } else if (i12 == 1) {
                i11 = ((i11 * 2) - i9) / 2;
            }
            iMax = Math.max(i11, i10);
            iMin = Math.min(i9 + iMax, this.D);
        } else {
            iMax = ((i3 - i9) / 2) + this.B;
            iMin = iMax + i9;
        }
        int i13 = iMin - iMax;
        if (i13 <= 0) {
            k.h("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f3 = this.k;
        if (f3 != -3.4028235E38f) {
            if (this.l == 0) {
                iRound = Math.round(i4 * f3);
                i2 = this.C;
            } else {
                int lineBottom = this.F.getLineBottom(0) - this.F.getLineTop(0);
                float f4 = this.k;
                if (f4 >= 0.0f) {
                    iRound = Math.round(f4 * lineBottom);
                    i2 = this.C;
                } else {
                    iRound = Math.round((f4 + 1.0f) * lineBottom);
                    i2 = this.E;
                }
            }
            i = iRound + i2;
            int i14 = this.m;
            if (i14 == 2) {
                i -= height;
            } else if (i14 == 1) {
                i = ((i * 2) - height) / 2;
            }
            int i15 = i + height;
            int i16 = this.E;
            if (i15 > i16) {
                i = i16 - height;
            } else {
                int i17 = this.C;
                if (i < i17) {
                    i = i17;
                }
            }
        } else {
            i = (this.E - height) - ((int) (i4 * this.A));
        }
        this.F = new StaticLayout(charSequence, this.f, i13, alignment2, this.d, this.e, true);
        this.G = iMax;
        this.H = i;
        this.I = i5;
    }

    public c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.a = fRound;
        this.b = fRound;
        this.f4c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
    }
}
