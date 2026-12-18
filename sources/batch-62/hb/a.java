package hb;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import java.util.Arrays;

/* JADX INFO: compiled from: ShadowBitmapDrawable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a extends BitmapDrawable {
    public int a;
    public float b;
    public float[] c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61e;
    public RectF f = new RectF();

    public void c(int i2, float f, int i4, int i5, float[] fArr) {
        boolean z = (this.a == i2 && this.b == f && this.d == i4 && this.f61e == i5 && Arrays.equals(this.c, fArr)) ? false : true;
        this.a = i2;
        this.c = fArr;
        this.b = f;
        this.d = i4;
        this.f61e = i5;
        if (z) {
            ib.a.b(this, "setBitmap", new Class[]{Bitmap.class}, new Object[]{a((int) this.f.width(), (int) this.f.height(), this.b, this.d, this.f61e, this.a, this.c)});
        }
    }

    public Bitmap a(int i2, int i4, float f, float f3, float f4, int i5, float[] fArr) {
        if (i2 <= 0 || i4 <= 0) {
            return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_4444);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i4, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        RectF rectF = new RectF(f, f, i2 - f, i4 - f);
        rectF.top += Math.abs(f4);
        rectF.bottom -= Math.abs(f4);
        rectF.left += Math.abs(f3);
        rectF.right -= Math.abs(f3);
        Paint paint = new Paint(5);
        paint.setColor(i5);
        paint.setShadowLayer(f, f3, f4, i5);
        Path path = new Path();
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(path, paint);
        return bitmapCreateBitmap;
    }

    public final void b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f.set(rect.left + this.b + Math.abs(this.d), rect.top + this.b + Math.abs(this.f61e), (rect.right - this.b) - Math.abs(this.d), (rect.bottom - this.b) - Math.abs(this.f61e));
        ib.a.b(this, "setBitmap", new Class[]{Bitmap.class}, new Object[]{a((int) this.f.width(), (int) this.f.height(), this.b, this.d, this.f61e, this.a, this.c)});
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (rect.right - rect.left > 0 && rect.bottom - rect.top > 0) {
            b(rect);
        }
    }
}
