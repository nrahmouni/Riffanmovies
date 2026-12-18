package com.mgs.carparking.util;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.esmoviecine.movie_es.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class DotView extends View {
    public float a;
    public int b;
    public float c;
    public float d;
    public int e;
    public int f;
    public float g;
    public Paint h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f29j;

    public DotView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    public void b(int i, int i3) {
        this.e = i;
        this.f = i3;
        this.g = this.b - ((((i3 - 1) * this.d) + (i3 * this.c)) + 70.0f);
        postInvalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (int i = 0; i < this.f; i++) {
            if (this.e == i) {
                this.h.setColor(this.i);
            } else {
                this.h.setColor(this.f29j);
            }
            int i3 = this.e;
            if (i3 == i) {
                float f = this.g;
                float f2 = i;
                float f3 = this.d;
                float f4 = this.c;
                canvas.drawRect((f2 * f3) + f + (f2 * f4), 0.0f, f + (f3 * f2) + (f2 * f4) + (2.0f * f4), f4 + 0.0f, this.h);
            } else if (i3 > i) {
                float f5 = this.g;
                float f6 = i;
                float f8 = this.d;
                float f9 = this.c;
                canvas.drawRect((f6 * f8) + f5 + (f6 * f9), 0.0f, f5 + (f8 * f6) + (f6 * f9) + f9, f9 + 0.0f, this.h);
            } else if (i3 < i) {
                float f10 = this.g;
                float f11 = i;
                float f12 = this.d;
                float f13 = this.c;
                canvas.drawRect((f11 * f12) + f10 + (f11 * f13) + f13, 0.0f, f10 + (f12 * f11) + (f11 * f13) + (2.0f * f13), f13 + 0.0f, this.h);
            }
        }
    }

    public DotView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public final void a(Context context) {
        this.b = getResources().getDisplayMetrics().widthPixels;
        float f = getResources().getDisplayMetrics().density;
        this.a = f;
        this.c = 10.0f;
        this.d = f * 5.0f;
        this.h = new Paint();
        this.i = getResources().getColor(R.color.color_commen);
        this.f29j = getResources().getColor(R.color.color_e7e7e7);
    }
}
