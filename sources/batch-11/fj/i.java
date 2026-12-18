package fj;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import ej.p;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: SimpleTextCacheStuffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class i extends b {
    public static final Map<Float, Float> a = new HashMap();

    @Override // fj.b
    public void d(ej.c cVar, TextPaint textPaint, boolean z) {
        float fMax = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        if (cVar.d == null) {
            CharSequence charSequence = cVar.c;
            if (charSequence != null) {
                fMax = textPaint.measureText(charSequence.toString());
                fValueOf = j(cVar, textPaint);
            }
            cVar.o = fMax;
            cVar.p = fValueOf.floatValue();
            return;
        }
        Float fJ = j(cVar, textPaint);
        for (String str : cVar.d) {
            if (str.length() > 0) {
                fMax = Math.max(textPaint.measureText(str), fMax);
            }
        }
        cVar.o = fMax;
        cVar.p = cVar.d.length * fJ.floatValue();
    }

    public void g(ej.c cVar, Canvas canvas, float f2, float f3) {
    }

    @Override // fj.b
    public void a() {
        a.clear();
    }

    @Override // fj.b
    public void c(ej.c cVar, Canvas canvas, float f2, float f3, boolean z, a.C0006a c0006a) {
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        int i = cVar.m;
        float f10 = f2 + i;
        float f11 = f3 + i;
        if (cVar.l != 0) {
            f10 += 4.0f;
            f11 += 4.0f;
        }
        float f12 = f11;
        float f13 = f10;
        c0006a.i(z);
        TextPaint textPaintK = c0006a.k(cVar, z);
        g(cVar, canvas, f2, f3);
        String[] strArr = cVar.d;
        boolean z2 = true;
        boolean z3 = false;
        if (strArr == null) {
            if (c0006a.n(cVar)) {
                c0006a.f(cVar, textPaintK, true);
                float fAscent = f12 - textPaintK.ascent();
                if (c0006a.s) {
                    float f14 = c0006a.k + f13;
                    f4 = fAscent + c0006a.l;
                    f5 = f14;
                } else {
                    f4 = fAscent;
                    f5 = f13;
                }
                h(cVar, null, canvas, f5, f4, textPaintK);
            }
            c0006a.f(cVar, textPaintK, false);
            i(cVar, null, canvas, f13, f12 - textPaintK.ascent(), textPaintK, z);
        } else if (strArr.length == 1) {
            if (c0006a.n(cVar)) {
                c0006a.f(cVar, textPaintK, true);
                float fAscent2 = f12 - textPaintK.ascent();
                if (c0006a.s) {
                    float f15 = c0006a.k + f13;
                    f8 = fAscent2 + c0006a.l;
                    f9 = f15;
                } else {
                    f8 = fAscent2;
                    f9 = f13;
                }
                h(cVar, strArr[0], canvas, f9, f8, textPaintK);
            }
            c0006a.f(cVar, textPaintK, false);
            i(cVar, strArr[0], canvas, f13, f12 - textPaintK.ascent(), textPaintK, z);
        } else {
            float length = (cVar.p - (cVar.m * 2)) / strArr.length;
            int i2 = 0;
            while (i2 < strArr.length) {
                String str = strArr[i2];
                if (str == null || str.length() == 0) {
                    i2 = i2;
                } else {
                    if (c0006a.n(cVar)) {
                        c0006a.f(cVar, textPaintK, z2);
                        float fAscent3 = ((i2 * length) + f12) - textPaintK.ascent();
                        if (c0006a.s) {
                            float f16 = c0006a.k + f13;
                            f6 = fAscent3 + c0006a.l;
                            f7 = f16;
                        } else {
                            f6 = fAscent3;
                            f7 = f13;
                        }
                        h(cVar, strArr[i2], canvas, f7, f6, textPaintK);
                    }
                    c0006a.f(cVar, textPaintK, z3);
                    i(cVar, strArr[i2], canvas, f13, ((i2 * length) + f12) - textPaintK.ascent(), textPaintK, z);
                }
                i2++;
                z3 = z3;
                z2 = true;
            }
        }
        if (cVar.j != 0) {
            Paint paintM = c0006a.m(cVar);
            float f17 = (f3 + cVar.p) - c0006a.h;
            canvas.drawLine(f2, f17, f2 + cVar.o, f17, paintM);
        }
        if (cVar.l != 0) {
            canvas.drawRect(f2, f3, f2 + cVar.o, f3 + cVar.p, c0006a.j(cVar));
        }
    }

    public void h(ej.c cVar, String str, Canvas canvas, float f2, float f3, Paint paint) {
        if (str != null) {
            canvas.drawText(str, f2, f3, paint);
        } else {
            canvas.drawText(cVar.c.toString(), f2, f3, paint);
        }
    }

    public void i(ej.c cVar, String str, Canvas canvas, float f2, float f3, TextPaint textPaint, boolean z) {
        if (z && (cVar instanceof p)) {
            textPaint.setAlpha(255);
        }
        if (str != null) {
            canvas.drawText(str, f2, f3, textPaint);
        } else {
            canvas.drawText(cVar.c.toString(), f2, f3, textPaint);
        }
    }

    public Float j(ej.c cVar, Paint paint) {
        Float fValueOf = Float.valueOf(paint.getTextSize());
        Map<Float, Float> map = a;
        Float f2 = map.get(fValueOf);
        if (f2 == null) {
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            Float fValueOf2 = Float.valueOf((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading);
            map.put(fValueOf, fValueOf2);
            return fValueOf2;
        }
        return f2;
    }
}
