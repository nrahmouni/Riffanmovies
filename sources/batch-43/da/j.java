package da;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: FlyAnimUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class j {
    public RelativeLayout a;
    public PathMeasure b;
    public float[] c = new float[2];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f110e;
    public int f;
    public Context g;

    /* JADX INFO: compiled from: FlyAnimUtil.java */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ ImageView a;

        public a(ImageView imageView) {
            this.a = imageView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            j.this.b.getPosTan(((Float) valueAnimator.getAnimatedValue()).floatValue(), j.this.c, null);
            this.a.setTranslationX(j.this.c[0]);
            this.a.setTranslationY(j.this.c[1]);
        }
    }

    /* JADX INFO: compiled from: FlyAnimUtil.java */
    public class b implements Animator.AnimatorListener {
        public final /* synthetic */ ImageView a;
        public final /* synthetic */ c b;

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        public b(ImageView imageView, c cVar) {
            this.a = imageView;
            this.b = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            j.this.a.removeView(this.a);
            c cVar = this.b;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: FlyAnimUtil.java */
    public interface c {
        void a();
    }

    public void d(c cVar) {
        if (this.f109d == null || this.f110e == null || this.g == null) {
            throw new NullPointerException("=====FlyAnim空指针异常============");
        }
        ImageView imageView = new ImageView(this.g);
        imageView.setImageResource(this.f);
        this.a.addView(imageView, new RelativeLayout.LayoutParams(30, 30));
        int[] iArr = new int[2];
        this.a.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        this.f109d.getLocationInWindow(iArr2);
        int[] iArr3 = new int[2];
        this.f110e.getLocationInWindow(iArr3);
        float width = (iArr2[0] - iArr[0]) + (this.f109d.getWidth() / 2);
        float height = (iArr2[1] - iArr[1]) + (this.f109d.getHeight() / 2);
        float width2 = (iArr3[0] - iArr[0]) + (this.f110e.getWidth() / 5);
        float f = iArr3[1] - iArr[1];
        Path path = new Path();
        path.moveTo(width, height);
        path.quadTo((width + width2) / 2.0f, height, width2, f);
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.b = pathMeasure;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, pathMeasure.getLength());
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new a(imageView));
        valueAnimatorOfFloat.start();
        valueAnimatorOfFloat.addListener(new b(imageView, cVar));
    }

    public j e(int i) {
        this.f = i;
        return this;
    }

    public j f(View view) {
        this.f109d = view;
        return this;
    }

    public j g(View view) {
        this.f110e = view;
        return this;
    }

    public j(Context context, RelativeLayout relativeLayout) {
        this.g = context;
        this.a = relativeLayout;
    }
}
