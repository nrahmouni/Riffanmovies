package sg.bigo.ads.common.view.a;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a extends sg.bigo.ads.common.i.a {
    public b b;

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        Drawable drawable = ((sg.bigo.ads.common.i.a) this).a;
        if (drawable == null) {
            return;
        }
        if (!(drawable instanceof d.a) || (!((d.a) drawable).a.e)) {
            if (this.b == null) {
                super.draw(canvas);
                return;
            }
            Path path = new Path();
            float[] fArr = new float[8];
            Rect rect = new Rect();
            this.b.a(fArr);
            this.b.a(rect);
            Rect bounds = getBounds();
            Rect rect2 = new Rect(rect.left, rect.top, bounds.width() - rect.right, bounds.height() - rect.bottom);
            path.addRoundRect(new RectF(rect2), fArr, Path.Direction.CW);
            canvas.clipPath(path);
            super.draw(canvas);
            Drawable drawableE = this.b.e();
            if (drawableE != null) {
                drawableE.setBounds(rect2);
                drawableE.draw(canvas);
            }
        }
    }
}
