package com.scwang.smart.refresh.classics;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.footer.classics.R;
import com.vungle.ads.internal.signals.SignalKey;
import jb.a;
import lb.e;
import lb.f;
import ob.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class ClassicsAbstract<T extends ClassicsAbstract<?>> extends b {
    public static final int q = R.id.srl_classics_title;
    public static final int r = R.id.srl_classics_arrow;
    public static final int s = R.id.srl_classics_progress;
    public TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView f38e;
    public ImageView f;
    public e g;
    public a h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f39i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;

    /* JADX WARN: Multi-variable type inference failed */
    public T r() {
        return this;
    }

    public T s(@ColorInt int i2) {
        this.j = true;
        this.d.setTextColor(i2);
        a aVar = this.h;
        if (aVar != null) {
            aVar.a(i2);
            this.f38e.invalidateDrawable(this.h);
        }
        a aVar2 = this.f39i;
        if (aVar2 != null) {
            aVar2.a(i2);
            this.f.invalidateDrawable(this.f39i);
        }
        return (T) r();
    }

    @Override // ob.b
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.k) {
                t(iArr[0]);
                this.k = false;
            }
            if (this.j) {
                return;
            }
            if (iArr.length > 1) {
                s(iArr[1]);
            }
            this.j = false;
        }
    }

    public T t(@ColorInt int i2) {
        this.k = true;
        this.l = i2;
        e eVar = this.g;
        if (eVar != null) {
            eVar.e(this, i2);
        }
        return (T) r();
    }

    @Override // ob.b
    public int c(@NonNull f fVar, boolean z) {
        ImageView imageView = this.f;
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        } else {
            imageView.animate().rotation(0.0f).setDuration(0L);
        }
        imageView.setVisibility(8);
        return this.m;
    }

    @Override // ob.b
    public void k(@NonNull e eVar, int i2, int i4) {
        this.g = eVar;
        eVar.e(this, this.l);
    }

    @Override // ob.b
    public void o(@NonNull f fVar, int i2, int i4) {
        ImageView imageView = this.f;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Object drawable = this.f.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i2, int i4) {
        if (this.p == 0) {
            this.n = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.o = paddingBottom;
            if (this.n == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int iC = this.n;
                if (iC == 0) {
                    iC = pb.b.c(20.0f);
                }
                this.n = iC;
                int iC2 = this.o;
                if (iC2 == 0) {
                    iC2 = pb.b.c(20.0f);
                }
                this.o = iC2;
                setPadding(paddingLeft, this.n, paddingRight, iC2);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i4) == 1073741824) {
            int size = View.MeasureSpec.getSize(i4);
            int i5 = this.p;
            if (size < i5) {
                int i7 = (size - i5) / 2;
                setPadding(getPaddingLeft(), i7, getPaddingRight(), i7);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.n, getPaddingRight(), this.o);
        }
        super.onMeasure(i2, i4);
        if (this.p == 0) {
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                int measuredHeight = getChildAt(i8).getMeasuredHeight();
                if (this.p < measuredHeight) {
                    this.p = measuredHeight;
                }
            }
        }
    }

    public T u(float f) {
        this.d.setTextSize(f);
        e eVar = this.g;
        if (eVar != null) {
            eVar.a(this);
        }
        return (T) r();
    }

    public ClassicsAbstract(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.m = SignalKey.TEMPLATE_SIGNAL;
        this.n = 20;
        this.o = 20;
        this.p = 0;
        this.b = mb.b.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.f38e;
        ImageView imageView2 = this.f;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Object drawable = this.f.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // ob.b
    public void q(@NonNull f fVar, int i2, int i4) {
        o(fVar, i2, i4);
    }
}
