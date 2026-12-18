package com.mgs.carparking.widgets;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import ia.c;
import lb.d;
import lb.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class WaterDropHeader extends ob.b implements d {
    public RefreshState d;
    public ImageView e;
    public xa.b f;
    public c g;
    public ia.a h;

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.setVisibility(8);
            this.a.setAlpha(1.0f);
        }
    }

    public WaterDropHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        for (mb.b bVar : mb.b.i) {
            if (bVar.c) {
                ((ob.b) this).b = bVar;
                break;
            }
        }
        xa.b bVar2 = new xa.b(context);
        this.f = bVar2;
        bVar2.d(0);
        addView(this.f, -1, -1);
        c cVar = new c();
        this.g = cVar;
        cVar.setCallback(this);
        cVar.setBounds(0, 0, pb.b.c(20.0f), pb.b.c(20.0f));
        this.e = new ImageView(context);
        ia.a aVar = new ia.a(this.e);
        this.h = aVar;
        aVar.e(new int[]{-1, -16737844, -48060, -10053376, -5609780, -30720});
        this.e.setImageDrawable(this.h);
        addView(this.e, pb.b.c(30.0f), pb.b.c(30.0f));
    }

    @Override // lb.a
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.f.setIndicatorColor(iArr[0]);
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RefreshState.PullDownCanceled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RefreshState.ReleaseToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RefreshState.Refreshing.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RefreshState.RefreshFinish.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // lb.a
    public int c(@NonNull f fVar, boolean z) {
        this.g.stop();
        return 0;
    }

    @Override // nb.h
    public void g(@NonNull f fVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        xa.b bVar = this.f;
        ImageView imageView = this.e;
        this.d = refreshState2;
        int i = b.a[refreshState2.ordinal()];
        if (i == 1) {
            bVar.setVisibility(0);
            imageView.setVisibility(0);
            return;
        }
        if (i == 2) {
            bVar.setVisibility(0);
            imageView.setVisibility(0);
        } else if (i == 4) {
            bVar.setVisibility(0);
            imageView.setVisibility(0);
        } else {
            if (i != 6) {
                return;
            }
            bVar.setVisibility(8);
            imageView.setVisibility(8);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ImageView imageView = this.e;
        xa.b bVar = this.f;
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = bVar.getMeasuredWidth();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = i5 - i6;
        bVar.layout(i7, 0, i7 + measuredWidth2, bVar.getMeasuredHeight() + 0);
        int measuredWidth3 = imageView.getMeasuredWidth();
        int measuredHeight = imageView.getMeasuredHeight();
        int i8 = measuredWidth3 / 2;
        int i9 = i5 - i8;
        int bottom = i6 - i8;
        int i10 = (measuredWidth2 - measuredWidth3) / 2;
        if (bottom + measuredHeight > bVar.getBottom() - i10) {
            bottom = (bVar.getBottom() - i10) - measuredHeight;
        }
        imageView.layout(i9, bottom, measuredWidth3 + i9, measuredHeight + bottom);
    }

    @Override // lb.a
    public void p(boolean z, float f, int i, int i2, int i3) {
        RefreshState refreshState;
        if (z || ((refreshState = this.d) != RefreshState.Refreshing && refreshState != RefreshState.RefreshReleased)) {
            xa.b bVar = this.f;
            bVar.e(Math.max(i, 0), i3 + i2);
            bVar.postInvalidate();
        }
        if (z) {
            float f2 = i2;
            float fMax = (((float) Math.max(((double) Math.min(1.0f, Math.abs((i * 1.0f) / f2))) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
            double dMax = Math.max(0.0f, Math.min(Math.abs(i) - i2, f2 * 2.0f) / f2) / 4.0f;
            float fPow = (((0.4f * fMax) - 0.25f) + (((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f * 2.0f)) * 0.5f;
            this.h.k(true);
            this.h.i(0.0f, Math.min(0.8f, fMax * 0.8f));
            this.h.d(Math.min(1.0f, fMax));
            this.h.f(fPow);
        }
    }

    @Override // lb.a
    public void q(@NonNull f fVar, int i, int i2) {
        ImageView imageView = this.e;
        xa.b bVar = this.f;
        this.g.start();
        imageView.setVisibility(8);
        this.f.a().start();
        bVar.animate().setDuration(150L).alpha(0.0f).setListener(new a(bVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        xa.b bVar = this.f;
        c cVar = this.g;
        if (this.d == RefreshState.Refreshing) {
            canvas.save();
            canvas.translate((getWidth() / 2.0f) - (cVar.getBounds().width() / 2.0f), (this.f.getMaxCircleRadius() + bVar.getPaddingTop()) - (cVar.getBounds().height() / 2.0f));
            cVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        invalidate();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ImageView imageView = this.e;
        xa.b bVar = this.f;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        imageView.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824));
        bVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE), i2);
        super.setMeasuredDimension(View.resolveSize(Math.max(imageView.getMeasuredWidth(), bVar.getMeasuredWidth()), i), View.resolveSize(Math.max(imageView.getMeasuredHeight(), bVar.getMeasuredHeight()), i2));
    }
}
