package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class xF extends Drawable {
    private int EO;
    private Paint IlO;
    private int MY;
    private RectF tV;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        RectF rectF = this.tV;
        int i = this.EO;
        canvas.drawRoundRect(rectF, i, i, this.IlO);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.IlO.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.IlO.setColorFilter(colorFilter);
    }

    public xF(int i, int i2) {
        this.EO = i;
        this.MY = i2;
        Paint paint = new Paint();
        this.IlO = paint;
        paint.setColor(0);
        this.IlO.setAntiAlias(true);
        this.IlO.setShadowLayer(i2, 0.0f, 0.0f, -16777216);
        this.IlO.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        int i5 = this.MY;
        this.tV = new RectF(i + i5, i2 + i5, i3 - i5, i4 - i5);
    }
}
