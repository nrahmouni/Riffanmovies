package com.inmobi.media;

import android.R;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class E8 extends FrameLayout {
    public final String a;
    public A8 b;
    public final D8 c;
    public L8 d;
    public boolean e;
    public final t3 f;
    public final t3 g;
    public final ProgressBar h;
    public final RelativeLayout i;
    public boolean j;
    public final float k;
    public final View.OnClickListener l;

    public final void a() {
        int i = (int) (30 * this.k);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
        layoutParams.addRule(9, -1);
        layoutParams.addRule(12, -1);
        this.i.addView(this.f, layoutParams);
        this.f.setOnClickListener(this.l);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me2) {
        DetectTouchUtils.viewOnTouch("com.inmobi", this, me2);
        return super.dispatchTouchEvent(me2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E8(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        wh.p.g(context, "context");
        this.a = E8.class.getSimpleName();
        this.k = N3.d().c;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.i = relativeLayout;
        this.f = new t3(context, (byte) 9, null);
        this.g = new t3(context, (byte) 10, null);
        ProgressBar progressBar = new ProgressBar(context, null, R.attr.progressBarStyleHorizontal);
        this.h = progressBar;
        progressBar.setScaleY(0.8f);
        addView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout.setPadding(0, 0, 0, 0);
        a();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12, -1);
        float f = N3.d().c;
        layoutParams.setMargins(0, (int) ((-6) * f), 0, (int) ((-8) * f));
        Drawable progressDrawable = progressBar.getProgressDrawable();
        LayerDrawable layerDrawable = progressDrawable instanceof LayerDrawable ? (LayerDrawable) progressDrawable : null;
        if (layerDrawable != null) {
            Drawable drawable = layerDrawable.getDrawable(0);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
            layerDrawable.getDrawable(2).setColorFilter(new PorterDuffColorFilter(-327674, mode));
        }
        relativeLayout.addView(progressBar, layoutParams);
        this.c = new D8(this);
        this.l = new z6.s(this);
    }

    public final void b() {
        int i = (int) (30 * this.k);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
        layoutParams.addRule(9, -1);
        layoutParams.addRule(12, -1);
        this.i.addView(this.g, layoutParams);
        this.g.setOnClickListener(this.l);
    }

    public final void c() {
        if (this.e) {
            try {
                D8 d8 = this.c;
                if (d8 != null) {
                    d8.removeMessages(2);
                }
                setVisibility(8);
            } catch (IllegalArgumentException e) {
                wh.p.f(this.a, "TAG");
                w5 w5Var = w5.a;
                d2 d2Var = new d2(e);
                wh.p.g(d2Var, "event");
                w5.d.a(d2Var);
            }
            this.e = false;
        }
    }

    public final void d() {
        if (!this.e) {
            L8 l8 = this.d;
            if (l8 != null) {
                int currentPosition = l8.getCurrentPosition();
                int duration = l8.getDuration();
                if (duration != 0) {
                    this.h.setProgress((currentPosition * 100) / duration);
                }
            }
            this.e = true;
            L8 l9 = this.d;
            Object tag = l9 != null ? l9.getTag() : null;
            C8 c8 = tag instanceof C8 ? (C8) tag : null;
            if (c8 != null) {
                this.f.setVisibility(c8.A ? 0 : 4);
                this.h.setVisibility(c8.C ? 0 : 4);
            }
            setVisibility(0);
        }
        D8 d8 = this.c;
        if (d8 != null) {
            d8.sendEmptyMessage(2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        L8 l8;
        L8 l9;
        wh.p.g(keyEvent, "event");
        int keyCode = keyEvent.getKeyCode();
        boolean z = keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 0;
        if (keyCode != 24 && keyCode != 25 && keyCode != 27) {
            if (keyCode != 62 && keyCode != 79) {
                if (keyCode != 164) {
                    if (keyCode != 85) {
                        if (keyCode != 86) {
                            if (keyCode == 126) {
                                if (z && (l9 = this.d) != null && !l9.isPlaying()) {
                                    L8 l10 = this.d;
                                    if (l10 != null) {
                                        l10.start();
                                    }
                                    d();
                                }
                                return true;
                            }
                            if (keyCode != 127) {
                                d();
                                return super.dispatchKeyEvent(keyEvent);
                            }
                        }
                        if (z && (l8 = this.d) != null && l8.isPlaying()) {
                            L8 l11 = this.d;
                            if (l11 != null) {
                                l11.pause();
                            }
                            d();
                        }
                        return true;
                    }
                }
            }
            if (z) {
                L8 l12 = this.d;
                if (l12 != null) {
                    if (l12.isPlaying()) {
                        l12.pause();
                    } else {
                        l12.start();
                    }
                }
                d();
            }
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final Map<View, FriendlyObstructionPurpose> getFriendlyViews() {
        ProgressBar progressBar = this.h;
        FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.VIDEO_CONTROLS;
        return kotlin.collections.a.j(new Pair[]{ih.i.a(progressBar, friendlyObstructionPurpose), ih.i.a(this.f, friendlyObstructionPurpose), ih.i.a(this.g, friendlyObstructionPurpose)});
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        wh.p.g(accessibilityEvent, "event");
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(E8.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        wh.p.g(accessibilityNodeInfo, "info");
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(E8.class.getName());
    }

    @Override // android.view.View
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        wh.p.g(motionEvent, "ev");
        L8 l8 = this.d;
        if (l8 == null || !l8.a()) {
            return false;
        }
        if (this.e) {
            c();
            return false;
        }
        d();
        return false;
    }

    public final void setMediaPlayer(L8 l8) {
        wh.p.g(l8, "videoView");
        this.d = l8;
        Object tag = l8 != null ? l8.getTag() : null;
        C8 c8 = tag instanceof C8 ? (C8) tag : null;
        if (c8 == null || !c8.A || c8.c()) {
            return;
        }
        this.j = true;
        this.i.removeView(this.g);
        this.i.removeView(this.f);
        b();
    }

    public final void setVideoAd(A8 a8) {
        this.b = a8;
    }

    public static final void a(E8 e8, View view) {
        A8 a8;
        A8 a9;
        wh.p.g(e8, "this$0");
        L8 l8 = e8.d;
        if (l8 != null) {
            Object tag = l8.getTag();
            C8 c8 = tag instanceof C8 ? (C8) tag : null;
            if (e8.j) {
                L8 l9 = e8.d;
                if (l9 != null) {
                    l9.k();
                }
                e8.j = false;
                e8.i.removeView(e8.g);
                e8.i.removeView(e8.f);
                e8.a();
                if (c8 == null || (a9 = e8.b) == null) {
                    return;
                }
                try {
                    a9.i(c8);
                    c8.z = true;
                    return;
                } catch (Exception e) {
                    wh.p.f(e8.a, "TAG");
                    w5 w5Var = w5.a;
                    w5.d.a(c5.a(e, "event"));
                    return;
                }
            }
            L8 l10 = e8.d;
            if (l10 != null) {
                l10.c();
            }
            e8.j = true;
            e8.i.removeView(e8.f);
            e8.i.removeView(e8.g);
            e8.b();
            if (c8 == null || (a8 = e8.b) == null) {
                return;
            }
            try {
                a8.e(c8);
                c8.z = false;
            } catch (Exception e2) {
                wh.p.f(e8.a, "TAG");
                w5 w5Var2 = w5.a;
                w5.d.a(c5.a(e2, "event"));
            }
        }
    }
}
