package ya;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.media.SoundPool;
import android.widget.ImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import wh.p;

/* JADX INFO: compiled from: SVGADrawable.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d extends Drawable {
    public boolean a;
    public int b;
    public ImageView.ScaleType c;
    public final ab.b d;
    public final SVGAVideoEntity e;
    public final e f;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public d(SVGAVideoEntity sVGAVideoEntity, e eVar) {
        p.h(sVGAVideoEntity, "videoItem");
        p.h(eVar, "dynamicItem");
        this.e = sVGAVideoEntity;
        this.f = eVar;
        this.a = true;
        this.c = ImageView.ScaleType.MATRIX;
        this.d = new ab.b(sVGAVideoEntity, eVar);
    }

    public final void a() {
        for (bb.a aVar : this.e.k()) {
            Integer numB = aVar.b();
            if (numB != null) {
                int iIntValue = numB.intValue();
                SoundPool soundPoolO = this.e.o();
                if (soundPoolO != null) {
                    soundPoolO.stop(iIntValue);
                }
            }
            aVar.e(null);
        }
        this.e.a();
    }

    public final int b() {
        return this.b;
    }

    public final e c() {
        return this.f;
    }

    public final SVGAVideoEntity d() {
        return this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.a || canvas == null) {
            return;
        }
        this.d.a(canvas, this.b, this.c);
    }

    public final void e(boolean z) {
        if (this.a == z) {
            return;
        }
        this.a = z;
        invalidateSelf();
    }

    public final void f(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        invalidateSelf();
    }

    public final void g(ImageView.ScaleType scaleType) {
        p.h(scaleType, "<set-?>");
        this.c = scaleType;
    }
}
