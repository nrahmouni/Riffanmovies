package com.google.android.exoplayer2.ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import chuangyuan.ycj.videolibrary.R;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import e5.h0;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class DefaultTimeBar extends View implements com.google.android.exoplayer2.ui.a {
    public int[] A;
    public Point B;
    public boolean C;
    public long D;
    public long E;
    public long F;
    public long G;
    public int H;
    public long[] I;
    public boolean[] J;
    public final Rect a;
    public final Rect b;
    public final Rect c;
    public final Rect d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Drawable k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final StringBuilder t;
    public final Formatter u;
    public final Runnable v;
    public final CopyOnWriteArraySet<com.google.android.exoplayer2.ui.a.a> w;
    public int x;
    public long y;
    public int z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DefaultTimeBar.this.s(false);
        }
    }

    public static int d(DisplayMetrics displayMetrics, int i) {
        return (int) ((i * displayMetrics.density) + 0.5f);
    }

    public static int g(int i) {
        return (i & 16777215) | (-872415232);
    }

    public static int h(int i) {
        return (i & 16777215) | 855638016;
    }

    public static int i(int i) {
        return i | (-16777216);
    }

    public static int j(int i) {
        return (i & 16777215) | 855638016;
    }

    public boolean a() {
        return true;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.google.android.exoplayer", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = ((i4 - i2) - this.m) / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i3 - i) - getPaddingRight();
        int i6 = this.m;
        int i7 = ((i6 - this.l) / 2) + i5;
        this.a.set(paddingLeft, i5, paddingRight, i6 + i5);
        Rect rect = this.b;
        Rect rect2 = this.a;
        int i8 = rect2.left;
        int i9 = this.r;
        rect.set(i8 + i9, i7, rect2.right - i9, this.l + i7);
        update();
    }

    public final void r() {
        this.C = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<com.google.android.exoplayer2.ui.a.a> it = this.w.iterator();
        while (it.hasNext()) {
            it.next().e(this, getScrubberPosition());
        }
    }

    public final void s(boolean z) {
        this.C = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<com.google.android.exoplayer2.ui.a.a> it = this.w.iterator();
        while (it.hasNext()) {
            it.next().c(this, getScrubberPosition(), z);
        }
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        boolean z;
        super(context, attributeSet);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new Rect();
        this.d = new Rect();
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint();
        this.f = paint2;
        Paint paint3 = new Paint();
        this.g = paint3;
        Paint paint4 = new Paint();
        this.h = paint4;
        Paint paint5 = new Paint();
        this.i = paint5;
        Paint paint6 = new Paint();
        this.j = paint6;
        paint6.setAntiAlias(true);
        this.w = new CopyOnWriteArraySet<>();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.s = d(displayMetrics, -50);
        int iD = d(displayMetrics, 4);
        int iD2 = d(displayMetrics, 26);
        int iD3 = d(displayMetrics, 4);
        int iD4 = d(displayMetrics, 12);
        int iD5 = d(displayMetrics, 0);
        int iD6 = d(displayMetrics, 16);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.DefaultTimeBar, 0, 0);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.DefaultTimeBar_scrubber_drawable);
                this.k = drawable;
                if (drawable != null) {
                    p(drawable);
                    iD2 = Math.max(drawable.getMinimumHeight(), iD2);
                }
                this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_bar_height, iD);
                this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_touch_target_height, iD2);
                this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_ad_marker_width, iD3);
                this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_scrubber_enabled_size, iD4);
                this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_scrubber_disabled_size, iD5);
                this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_scrubber_dragged_size, iD6);
                int i = typedArrayObtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_played_color, -1);
                int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_scrubber_color, i(i));
                int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_buffered_color, g(i));
                int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_unplayed_color, j(i));
                int i5 = typedArrayObtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_ad_marker_color, -1291845888);
                int i6 = typedArrayObtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_played_ad_marker_color, h(i5));
                paint.setColor(i);
                paint6.setColor(i2);
                paint2.setColor(i3);
                paint3.setColor(i4);
                paint4.setColor(i5);
                paint5.setColor(i6);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            this.l = iD;
            this.m = iD2;
            this.n = iD3;
            this.o = iD4;
            this.p = iD5;
            this.q = iD6;
            paint.setColor(-1);
            paint6.setColor(i(-1));
            paint2.setColor(g(-1));
            paint3.setColor(j(-1));
            paint4.setColor(-1291845888);
            this.k = null;
        }
        StringBuilder sb = new StringBuilder();
        this.t = sb;
        this.u = new Formatter(sb, Locale.getDefault());
        this.v = new a();
        Drawable drawable2 = this.k;
        if (drawable2 != null) {
            z = true;
            this.r = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            z = true;
            this.r = (Math.max(this.p, Math.max(this.o, this.q)) + 1) / 2;
        }
        this.E = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.x = 20;
        setFocusable(z);
        if (h0.a >= 16) {
            l();
        }
    }

    private long getPositionIncrement() {
        long j = this.y;
        if (j != -9223372036854775807L) {
            return j;
        }
        long j2 = this.E;
        if (j2 == -9223372036854775807L) {
            return 0L;
        }
        return j2 / ((long) this.x);
    }

    private String getProgressText() {
        return h0.Q(this.t, this.u, this.F);
    }

    private long getScrubberPosition() {
        if (this.b.width() <= 0 || this.E == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.d.width()) * this.E) / ((long) this.b.width());
    }

    public static boolean q(Drawable drawable, int i) {
        return h0.a >= 23 && drawable.setLayoutDirection(i);
    }

    private void update() {
        this.c.set(this.b);
        this.d.set(this.b);
        long j = this.C ? this.D : this.F;
        if (this.E > 0) {
            int iWidth = (int) ((((long) this.b.width()) * this.G) / this.E);
            Rect rect = this.c;
            Rect rect2 = this.b;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.b.width()) * j) / this.E);
            Rect rect3 = this.d;
            Rect rect4 = this.b;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.c;
            int i = this.b.left;
            rect5.right = i;
            this.d.right = i;
        }
        invalidate(this.a);
    }

    public void b(com.google.android.exoplayer2.ui.a.a aVar) {
        this.w.add(aVar);
    }

    public final void e(Canvas canvas) {
        int i;
        if (this.E <= 0) {
            return;
        }
        Rect rect = this.d;
        int iQ = h0.q(rect.right, rect.left, this.b.right);
        int iCenterY = this.d.centerY();
        Drawable drawable = this.k;
        if (drawable == null) {
            if (this.C || isFocused()) {
                i = this.q;
            } else {
                i = isEnabled() ? this.o : this.p;
            }
            canvas.drawCircle(iQ, iCenterY, i / 2, this.j);
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
        int intrinsicHeight = this.k.getIntrinsicHeight() / 2;
        this.k.setBounds(iQ - intrinsicWidth, iCenterY - intrinsicHeight, iQ + intrinsicWidth, iCenterY + intrinsicHeight);
        this.k.draw(canvas);
    }

    public final void f(Canvas canvas) {
        int iHeight = this.b.height();
        int iCenterY = this.b.centerY() - (iHeight / 2);
        int i = iHeight + iCenterY;
        if (this.E <= 0) {
            Rect rect = this.b;
            canvas.drawRect(rect.left, iCenterY, rect.right, i, this.g);
            return;
        }
        Rect rect2 = this.c;
        int i2 = rect2.left;
        int i3 = rect2.right;
        int iMax = Math.max(Math.max(this.b.left, i3), this.d.right);
        int i4 = this.b.right;
        if (iMax < i4) {
            canvas.drawRect(iMax, iCenterY, i4, i, this.g);
        }
        int iMax2 = Math.max(i2, this.d.right);
        if (i3 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i3, i, this.f);
        }
        if (this.d.width() > 0) {
            Rect rect3 = this.d;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i, this.e);
        }
        int i5 = this.n / 2;
        for (int i6 = 0; i6 < this.H; i6++) {
            int iWidth = ((int) ((((long) this.b.width()) * h0.r(this.I[i6], 0L, this.E)) / this.E)) - i5;
            Rect rect4 = this.b;
            int iMin = rect4.left + Math.min(rect4.width() - this.n, Math.max(0, iWidth));
            canvas.drawRect(iMin, iCenterY, iMin + this.n, i, this.J[i6] ? this.i : this.h);
        }
    }

    public final boolean k(float f, float f2) {
        return this.a.contains((int) f, (int) f2);
    }

    public final void m(float f) {
        Rect rect = this.d;
        Rect rect2 = this.b;
        rect.right = h0.q((int) f, rect2.left, rect2.right);
    }

    public final Point n(MotionEvent motionEvent) {
        if (this.A == null) {
            this.A = new int[2];
            this.B = new Point();
        }
        getLocationOnScreen(this.A);
        this.B.set(((int) motionEvent.getRawX()) - this.A[0], ((int) motionEvent.getRawY()) - this.A[1]);
        return this.B;
    }

    public final boolean o(long j) {
        if (this.E <= 0) {
            return false;
        }
        long scrubberPosition = getScrubberPosition();
        long jR = h0.r(scrubberPosition + j, 0L, this.E);
        this.D = jR;
        if (jR == scrubberPosition) {
            return false;
        }
        if (!this.C) {
            r();
        }
        Iterator<com.google.android.exoplayer2.ui.a.a> it = this.w.iterator();
        while (it.hasNext()) {
            it.next().d(this, this.D);
        }
        update();
        return true;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.k;
        if (drawable == null || !q(drawable, i)) {
            return;
        }
        invalidate();
    }

    public final boolean p(Drawable drawable) {
        return h0.a >= 23 && q(drawable, getLayoutDirection());
    }

    public void setAdGroupTimesMs(@Nullable long[] jArr, @Nullable boolean[] zArr, int i) {
        e5.a.a(i == 0 || !(jArr == null || zArr == null));
        this.H = i;
        this.I = jArr;
        this.J = zArr;
        update();
    }

    public void setAdMarkerColor(@ColorInt int i) {
        this.h.setColor(i);
        invalidate(this.a);
    }

    public void setBufferedColor(@ColorInt int i) {
        this.f.setColor(i);
        invalidate(this.a);
    }

    public void setBufferedPosition(long j) {
        this.G = j;
        update();
    }

    public void setDuration(long j) {
        this.E = j;
        if (this.C && j == -9223372036854775807L) {
            s(true);
        }
        update();
    }

    public void setKeyCountIncrement(int i) {
        e5.a.a(i > 0);
        this.x = i;
        this.y = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j) {
        e5.a.a(j > 0);
        this.x = -1;
        this.y = j;
    }

    public void setPlayedAdMarkerColor(@ColorInt int i) {
        this.i.setColor(i);
        invalidate(this.a);
    }

    public void setPlayedColor(@ColorInt int i) {
        this.e.setColor(i);
        invalidate(this.a);
    }

    public void setPosition(long j) {
        this.F = j;
        setContentDescription(getProgressText());
        update();
    }

    public void setScrubberColor(@ColorInt int i) {
        this.j.setColor(i);
        invalidate(this.a);
    }

    public void setUnplayedColor(@ColorInt int i) {
        this.g.setColor(i);
        invalidate(this.a);
    }

    public final void t() {
        Drawable drawable = this.k;
        if (drawable != null && drawable.isStateful() && this.k.setState(getDrawableState())) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        t();
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @TargetApi(16)
    public final void l() {
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        f(canvas);
        e(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName(DefaultTimeBar.class.getName());
    }

    @Override // android.view.View
    @TargetApi(21)
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(DefaultTimeBar.class.getCanonicalName());
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.E <= 0) {
            return;
        }
        int i = h0.a;
        if (i >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        } else if (i >= 16) {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(8192);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001a */
    /* JADX WARN: Code duplicated, block: B:13:0x0027 */
    /* JADX WARN: Code duplicated, block: B:15:0x002b */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i != 66) {
                switch (i) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (o(positionIncrement)) {
                            removeCallbacks(this.v);
                            postDelayed(this.v, 1000L);
                            return true;
                        }
                        break;
                    case CommonStatusCodes.RECONNECTION_TIMED_OUT /* 22 */:
                        if (o(positionIncrement)) {
                            removeCallbacks(this.v);
                            postDelayed(this.v, 1000L);
                            return true;
                        }
                        break;
                    case 23:
                        if (this.C) {
                            removeCallbacks(this.v);
                            this.v.run();
                            return true;
                        }
                        break;
                }
            } else if (this.C) {
                removeCallbacks(this.v);
                this.v.run();
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.m;
        } else if (mode != 1073741824) {
            size = Math.min(this.m, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        t();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0066 */
    /* JADX WARN: Code duplicated, block: B:29:0x006a */
    /* JADX WARN: Code duplicated, block: B:31:0x0070 */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (isEnabled() && this.E > 0) {
            Point pointN = n(motionEvent);
            int i = pointN.x;
            int i2 = pointN.y;
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            if (this.C) {
                                if (motionEvent.getAction() == 3) {
                                    z = true;
                                }
                                s(z);
                                return true;
                            }
                        }
                    } else if (this.C) {
                        if (i2 < this.s) {
                            int i3 = this.z;
                            m(i3 + ((i - i3) / 3));
                        } else {
                            this.z = i;
                            m(i);
                        }
                        this.D = getScrubberPosition();
                        Iterator<com.google.android.exoplayer2.ui.a.a> it = this.w.iterator();
                        while (it.hasNext()) {
                            it.next().d(this, this.D);
                        }
                        update();
                        invalidate();
                        return true;
                    }
                } else if (this.C) {
                    if (motionEvent.getAction() == 3) {
                        z = true;
                    }
                    s(z);
                    return true;
                }
            } else {
                float f = i;
                if (k(f, i2)) {
                    m(f);
                    r();
                    this.D = getScrubberPosition();
                    update();
                    invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    @TargetApi(16)
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.E <= 0) {
            return false;
        }
        if (i == 8192) {
            if (o(-getPositionIncrement())) {
                s(false);
            }
        } else {
            if (i != 4096) {
                return false;
            }
            if (o(getPositionIncrement())) {
                s(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.C && !z) {
            s(true);
        }
    }
}
