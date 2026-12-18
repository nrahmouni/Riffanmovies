package dj;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;

/* JADX INFO: compiled from: DrawHelper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class d {
    public static Paint a = null;
    public static Paint b = null;
    public static RectF c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f77d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f78e = true;

    static {
        Paint paint = new Paint();
        a = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        a.setColor(0);
        c = new RectF();
    }

    public static void a(Canvas canvas) {
        if (!f77d) {
            c.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            c(canvas, c);
        } else if (f78e) {
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        } else {
            canvas.drawColor(0);
        }
    }

    public static void b(Canvas canvas, float f, float f2, float f4, float f5) {
        c.set(f, f2, f4, f5);
        c(canvas, c);
    }

    public static void d(Canvas canvas, String str) {
        if (b == null) {
            Paint paint = new Paint();
            b = paint;
            paint.setColor(-65536);
            b.setTextSize(30.0f);
        }
        int height = canvas.getHeight() - 50;
        b(canvas, 10.0f, height - 50, (int) (b.measureText(str) + 20.0f), canvas.getHeight());
        canvas.drawText(str, 10.0f, height, b);
    }

    public static void e(boolean z, boolean z2) {
        f77d = z;
        f78e = z2;
    }

    public static void c(Canvas canvas, RectF rectF) {
        if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
            canvas.drawRect(rectF, a);
        }
    }
}
