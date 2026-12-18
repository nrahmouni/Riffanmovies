package eb;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: ClipHelper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class a {
    public final Paint a;
    public PorterDuffXfermode b;
    public PorterDuffXfermode c;
    public final Path d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f51e;
    public b f;
    public boolean g;
    public View h;
    public boolean i;

    public void g() {
        this.g = true;
        d().postInvalidate();
    }

    public final void a(int i, int i2) {
        this.f51e.reset();
        this.f51e.addRect(0.0f, 0.0f, d().getWidth() * 1.0f, d().getHeight() * 1.0f, Path.Direction.CW);
        if (i > 0 && i2 > 0) {
            this.f.c(i, i2);
            this.d.reset();
            this.d.set(this.f.a());
            if (Build.VERSION.SDK_INT > 27) {
                this.f51e.op(this.d, Path.Op.DIFFERENCE);
            }
            if (ViewCompat.getElevation(d()) > 0.0f) {
                try {
                    d().setOutlineProvider(d().getOutlineProvider());
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        d().postInvalidate();
    }

    public View d() {
        return this.h;
    }

    public void e(View view, boolean z, b.a aVar) {
        this.h = view;
        this.i = z;
        if (b()) {
            d().setDrawingCacheEnabled(true);
            d().setWillNotDraw(false);
            if (Build.VERSION.SDK_INT <= 27) {
                this.a.setXfermode(this.c);
                d().setLayerType(1, this.a);
            } else {
                this.a.setXfermode(this.b);
                d().setLayerType(1, null);
            }
            this.f.b(aVar);
            g();
        }
    }

    public a() {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.c = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        this.d = new Path();
        this.f51e = new Path();
        this.f = new b();
        this.g = true;
        paint.setAntiAlias(true);
        paint.setColor(-16776961);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(1.0f);
    }

    public boolean b() {
        if (d() != null && (d() instanceof ViewGroup) && this.i) {
            return true;
        }
        return false;
    }

    public void c(Canvas canvas) {
        if (!b()) {
            return;
        }
        if (this.g) {
            a(canvas.getWidth(), canvas.getHeight());
            this.g = false;
        }
        int i = Build.VERSION.SDK_INT;
        if (i <= 27) {
            canvas.drawPath(this.d, this.a);
        } else {
            canvas.drawPath(this.f51e, this.a);
        }
        if (i <= 27) {
            d().setLayerType(2, null);
        }
    }

    public void f(boolean z, int i, int i2, int i3, int i5) {
        if (b() && z) {
            g();
        }
    }
}
