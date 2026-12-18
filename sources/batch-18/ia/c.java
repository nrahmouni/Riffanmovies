package ia;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ProgressDrawable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class c extends b implements Animatable, ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ValueAnimator f37e;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public Path f = new Path();

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f37e.isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f37e.isRunning()) {
            return;
        }
        this.f37e.addUpdateListener(this);
        this.f37e.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f37e.isRunning()) {
            this.f37e.removeAllListeners();
            this.f37e.removeAllUpdateListeners();
            this.f37e.cancel();
        }
    }

    public c() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(30, 3600);
        this.f37e = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(10000L);
        this.f37e.setInterpolator(null);
        this.f37e.setRepeatCount(-1);
        this.f37e.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        float f = iWidth;
        float fMax = Math.max(1.0f, f / 22.0f);
        if (this.b != iWidth || this.c != iHeight) {
            this.f.reset();
            float f2 = f - fMax;
            float f3 = iHeight / 2.0f;
            this.f.addCircle(f2, f3, fMax, Path.Direction.CW);
            float f4 = f - (5.0f * fMax);
            this.f.addRect(f4, f3 - fMax, f2, f3 + fMax, Path.Direction.CW);
            this.f.addCircle(f4, f3, fMax, Path.Direction.CW);
            this.b = iWidth;
            this.c = iHeight;
        }
        canvas.save();
        float f5 = f / 2.0f;
        float f6 = iHeight / 2.0f;
        canvas.rotate(this.d, f5, f6);
        for (int i = 0; i < 12; i++) {
            this.a.setAlpha((i + 5) * 17);
            canvas.rotate(30.0f, f5, f6);
            canvas.drawPath(this.f, this.a);
        }
        canvas.restore();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.d = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }
}
