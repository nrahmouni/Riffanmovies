package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.EV;
import com.bytedance.sdk.component.adexpress.dynamic.tV.Bc;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class EO {
    private int Cc;
    public Paint IlO;
    private int tV;
    private int vCE;
    public Path MY = new Path();
    public Path EO = new Path();

    public void IlO(Canvas canvas, IAnimation iAnimation, View view) {
        int iIntValue;
        int iIntValue2;
        String str;
        if (iAnimation.getRippleValue() != 0.0f) {
            if (com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO() != null) {
                float[] fArrMY = null;
                try {
                    str = (String) view.getTag(2097610712);
                    try {
                        fArrMY = Bc.MY(str);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    str = "";
                }
                if (str.startsWith("#")) {
                    this.IlO.setColor(Color.parseColor(str));
                    this.IlO.setAlpha(90);
                } else if (fArrMY != null) {
                    this.IlO.setColor(com.bytedance.sdk.component.adexpress.tV.Bc.IlO(fArrMY[3] * (1.0f - iAnimation.getRippleValue()), fArrMY[0] / 256.0f, fArrMY[1] / 256.0f, fArrMY[2] / 256.0f));
                }
            }
            ((ViewGroup) view.getParent()).setClipChildren(true);
            int i = this.tV;
            int i2 = this.Cc;
            canvas.drawCircle(i, i2, Math.min(i, i2) * 2 * iAnimation.getRippleValue(), this.IlO);
        }
        if (iAnimation.getShineValue() != 0.0f) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).setClipChildren(true);
            }
            if (view.getParent().getParent() != null) {
                ((ViewGroup) view.getParent().getParent()).setClipChildren(true);
            }
            this.MY.reset();
            try {
                iIntValue2 = ((Integer) view.getTag(2097610711)).intValue();
            } catch (Exception unused3) {
                iIntValue2 = 0;
            }
            if (iIntValue2 >= 0) {
                int shineValue = ((int) ((((this.tV * 4) + (iIntValue2 * 2)) + (this.Cc * 2)) * iAnimation.getShineValue())) - ((this.Cc * 2) + iIntValue2);
                float f = shineValue;
                int i3 = this.Cc;
                this.IlO.setShader(new LinearGradient(f, 0.0f, ((iIntValue2 + i3) / 2) + shineValue, i3 / 2, new int[]{Color.parseColor("#20ffffff"), Color.parseColor("#60ffffff"), Color.parseColor("#65ffffff")}, (float[]) null, Shader.TileMode.MIRROR));
                this.IlO.setStrokeWidth(this.tV * 2);
                Path path = this.EO;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                int i4 = shineValue + iIntValue2;
                int i5 = this.Cc;
                canvas.drawLine(f, 0.0f, i4 + i5, i5, this.IlO);
            }
        }
        if (iAnimation.getMarqueeValue() != 0.0f) {
            try {
                iIntValue = ((Integer) view.getTag(2097610709)).intValue();
            } catch (Exception unused4) {
                iIntValue = 0;
            }
            if (iIntValue >= 0) {
                this.MY.reset();
                this.MY.moveTo(0.0f, 0.0f);
                this.MY.lineTo(this.tV * 2, 0.0f);
                this.MY.lineTo(this.tV * 2, this.Cc * 2);
                this.MY.lineTo(0.0f, this.Cc * 2);
                this.MY.lineTo(0.0f, 0.0f);
                this.IlO.setShader(new LinearGradient(0.0f, 0.0f, this.tV * 2, this.Cc * 2, new int[]{(int) (iAnimation.getMarqueeValue() * (-65536.0f)), (int) ((1.0f - iAnimation.getMarqueeValue()) * (-65536.0f))}, (float[]) null, Shader.TileMode.CLAMP));
                this.IlO.setColor(-65536);
                this.IlO.setStyle(Paint.Style.STROKE);
                this.IlO.setStrokeWidth(iIntValue);
                canvas.drawPath(this.MY, this.IlO);
            }
        }
    }

    public EO() {
        Paint paint = new Paint();
        this.IlO = paint;
        paint.setAntiAlias(true);
    }

    public void IlO(View view, float f) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i = this.vCE;
        int i2 = (int) (i * f);
        layoutParams.width = i2;
        view.setTranslationX((i - i2) / 2);
        if (view instanceof EV) {
            int i3 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i3 >= viewGroup.getChildCount()) {
                    break;
                }
                viewGroup.getChildAt(i3).setTranslationX((-(this.vCE - layoutParams.width)) / 2);
                i3++;
            }
        }
        view.setLayoutParams(layoutParams);
    }

    public void IlO(View view, int i, int i2) {
        String str;
        this.tV = i / 2;
        this.Cc = i2 / 2;
        if (this.vCE == 0 && view.getLayoutParams().width > 0) {
            this.vCE = view.getLayoutParams().width;
        }
        try {
            str = (String) view.getTag(2097610710);
            try {
                this.EO.addRoundRect(new RectF(0.0f, 0.0f, i, i2), i2 / 2, i2 / 2, Path.Direction.CW);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = "";
        }
        if ("right".equals(str)) {
            view.setPivotX(this.tV * 2);
            view.setPivotY(this.Cc);
        } else if ("left".equals(str)) {
            view.setPivotX(0.0f);
            view.setPivotY(this.Cc);
        } else {
            view.setPivotX(this.tV);
            view.setPivotY(this.Cc);
        }
    }
}
