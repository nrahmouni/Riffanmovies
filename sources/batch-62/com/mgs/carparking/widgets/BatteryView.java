package com.mgs.carparking.widgets;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import da.j0;
import me.goldze.mvvmhabit.base.BaseApplication;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class BatteryView extends View {
    public int a;
    public int b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18e;
    public int f;
    public RectF g;
    public RectF h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f19i;
    public float j;
    public boolean k;
    public BroadcastReceiver l;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("status", -1);
            BatteryView.this.k = intExtra == 2 || intExtra == 5;
            BatteryView.this.setPower(intent.getIntExtra("level", -1) / intent.getIntExtra("scale", -1));
        }
    }

    public BatteryView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = 4;
        this.b = 3;
        this.c = j0.c(BaseApplication.getInstance()).f(65);
        this.d = j0.c(BaseApplication.getInstance()).b(30);
        this.f18e = 8;
        this.f = 10;
        this.f19i = 3.0f;
        this.l = new a();
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPower(float f) {
        this.j = f;
        invalidate();
    }

    public final void c() {
        int i2 = this.b;
        this.g = new RectF(i2, i2, this.c, this.d - i2);
        Log.i("lum", "mMainRect: " + this.g);
        this.h = new RectF(this.g.width() + ((float) (this.b * 2)), (float) ((this.d - this.f) / 2), this.g.width() + ((float) this.b) + ((float) this.f18e), (float) ((this.d + this.f) / 2));
        Log.i("lum", "mHeadRect: " + this.h);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        getContext().registerReceiver(this.l, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        getContext().unregisterReceiver(this.l);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setTextSize(28.0f);
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(this.b);
        paint2.setColor(-1);
        RectF rectF = this.g;
        float f = this.f19i;
        canvas.drawRoundRect(rectF, f, f, paint2);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-1);
        canvas.drawRect(this.h, paint2);
        Paint paint3 = new Paint();
        if (this.k) {
            paint3.setColor(-16711936);
        } else if (this.j < 0.2d) {
            paint3.setColor(-65536);
        } else {
            paint3.setColor(-1);
        }
        float f3 = this.j;
        float fWidth = this.g.width();
        int i2 = this.a;
        int i4 = (int) (f3 * (fWidth - (i2 * 2)));
        RectF rectF2 = this.g;
        float f4 = rectF2.left;
        canvas.drawRect(new Rect((int) (i2 + f4), (int) (rectF2.top + i2), (int) (f4 + i2 + i4), (int) (rectF2.bottom - i2)), paint3);
    }

    public BatteryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 4;
        this.b = 3;
        this.c = j0.c(BaseApplication.getInstance()).f(65);
        this.d = j0.c(BaseApplication.getInstance()).b(30);
        this.f18e = 8;
        this.f = 10;
        this.f19i = 3.0f;
        this.l = new a();
        c();
    }
}
