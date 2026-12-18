package kb;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ArrowDrawable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class a extends jb.a {
    public int b = 0;
    public int c = 0;
    public final Path d = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (this.b != iWidth || this.c != iHeight) {
            this.d.reset();
            float f = (iWidth * 30) / 225;
            float f2 = f * 0.70710677f;
            float f3 = f / 0.70710677f;
            float f4 = iWidth;
            float f5 = f4 / 2.0f;
            float f6 = iHeight;
            this.d.moveTo(f5, f6);
            float f8 = f6 / 2.0f;
            this.d.lineTo(0.0f, f8);
            float f9 = f8 - f2;
            this.d.lineTo(f2, f9);
            float f10 = f / 2.0f;
            float f11 = f5 - f10;
            float f12 = (f6 - f3) - f10;
            this.d.lineTo(f11, f12);
            this.d.lineTo(f11, 0.0f);
            float f13 = f5 + f10;
            this.d.lineTo(f13, 0.0f);
            this.d.lineTo(f13, f12);
            this.d.lineTo(f4 - f2, f9);
            this.d.lineTo(f4, f8);
            this.d.close();
            this.b = iWidth;
            this.c = iHeight;
        }
        canvas.drawPath(this.d, this.a);
    }
}
