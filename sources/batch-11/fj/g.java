package fj;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.lang.reflect.Array;
import tv.cjump.jni.NativeBitmapFactory;

/* JADX INFO: compiled from: DrawingCacheHolder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class g {
    public Canvas a;
    public Bitmap b;
    public Bitmap[][] c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f57e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f58f;
    public int g;

    public void a(int i, int i2, int i3, boolean z, int i5) {
        Bitmap bitmap;
        boolean z2 = true;
        if (!z ? i > this.f57e || i2 > this.f58f : i != this.f57e || i2 != this.f58f) {
            z2 = false;
        }
        if (z2 && (bitmap = this.b) != null) {
            bitmap.eraseColor(0);
            this.a.setBitmap(this.b);
            d();
            return;
        }
        if (this.b != null) {
            c();
        }
        this.f57e = i;
        this.f58f = i2;
        Bitmap.Config config = Bitmap.Config.ARGB_4444;
        if (i5 == 32) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapA = NativeBitmapFactory.a(i, i2, config);
        this.b = bitmapA;
        if (i3 > 0) {
            this.g = i3;
            bitmapA.setDensity(i3);
        }
        Canvas canvas = this.a;
        if (canvas != null) {
            canvas.setBitmap(this.b);
            return;
        }
        Canvas canvas2 = new Canvas(this.b);
        this.a = canvas2;
        canvas2.setDensity(i3);
    }

    public final synchronized boolean b(Canvas canvas, float f2, float f3, Paint paint) {
        if (this.c == null) {
            Bitmap bitmap = this.b;
            if (bitmap == null) {
                return false;
            }
            canvas.drawBitmap(bitmap, f2, f3, paint);
            return true;
        }
        for (int i = 0; i < this.c.length; i++) {
            int i2 = 0;
            while (true) {
                Bitmap[] bitmapArr = this.c[i];
                if (i2 < bitmapArr.length) {
                    Bitmap bitmap2 = bitmapArr[i2];
                    if (bitmap2 != null) {
                        float width = (bitmap2.getWidth() * i2) + f2;
                        if (width <= canvas.getWidth() && bitmap2.getWidth() + width >= 0.0f) {
                            float height = (bitmap2.getHeight() * i) + f3;
                            if (height <= canvas.getHeight() && bitmap2.getHeight() + height >= 0.0f) {
                                canvas.drawBitmap(bitmap2, width, height, paint);
                            }
                        }
                    }
                    i2++;
                }
            }
        }
        return true;
    }

    public synchronized void c() {
        Bitmap bitmap = this.b;
        this.b = null;
        this.f58f = 0;
        this.f57e = 0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        d();
        this.d = null;
    }

    public final void d() {
        Bitmap[][] bitmapArr = this.c;
        this.c = null;
        if (bitmapArr != null) {
            for (int i = 0; i < bitmapArr.length; i++) {
                int i2 = 0;
                while (true) {
                    Bitmap[] bitmapArr2 = bitmapArr[i];
                    if (i2 < bitmapArr2.length) {
                        Bitmap bitmap = bitmapArr2[i2];
                        if (bitmap != null) {
                            bitmap.recycle();
                            bitmapArr[i][i2] = null;
                        }
                        i2++;
                    }
                }
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void e(int i, int i2, int i3, int i5) {
        int i6;
        int i7;
        int i8;
        d();
        int i10 = this.f57e;
        if (i10 > 0 && (i6 = this.f58f) > 0 && this.b != null) {
            if (i10 <= i3 && i6 <= i5) {
                return;
            }
            int iMin = Math.min(i3, i);
            int iMin2 = Math.min(i5, i2);
            int i11 = this.f57e;
            int i12 = i11 / iMin;
            if (i11 % iMin == 0) {
                i7 = 0;
            } else {
                i7 = 1;
            }
            int i13 = i12 + i7;
            int i14 = this.f58f;
            int i15 = i14 / iMin2;
            if (i14 % iMin2 == 0) {
                i8 = 0;
            } else {
                i8 = 1;
            }
            int i16 = i15 + i8;
            int i17 = i11 / i13;
            int i18 = i14 / i16;
            Bitmap[][] bitmapArr = (Bitmap[][]) Array.newInstance((Class<?>) Bitmap.class, i16, i13);
            if (this.a == null) {
                Canvas canvas = new Canvas();
                this.a = canvas;
                int i19 = this.g;
                if (i19 > 0) {
                    canvas.setDensity(i19);
                }
            }
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            for (int i20 = 0; i20 < i16; i20++) {
                for (int i21 = 0; i21 < i13; i21++) {
                    Bitmap[] bitmapArr2 = bitmapArr[i20];
                    Bitmap bitmapA = NativeBitmapFactory.a(i17, i18, Bitmap.Config.ARGB_8888);
                    bitmapArr2[i21] = bitmapA;
                    int i22 = this.g;
                    if (i22 > 0) {
                        bitmapA.setDensity(i22);
                    }
                    this.a.setBitmap(bitmapA);
                    int i23 = i21 * i17;
                    int i24 = i20 * i18;
                    rect.set(i23, i24, i23 + i17, i24 + i18);
                    rect2.set(0, 0, bitmapA.getWidth(), bitmapA.getHeight());
                    this.a.drawBitmap(this.b, rect, rect2, (Paint) null);
                }
            }
            this.a.setBitmap(this.b);
            this.c = bitmapArr;
        }
    }
}
