package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Q3 extends RelativeLayout {
    public final Activity a;
    public int b;
    public Y3 c;
    public T3 d;
    public Vc e;
    public f5 f;
    public Pd g;

    public final void a(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        wh.p.f(context, "getContext(...)");
        t3 t3Var = new t3(context, (byte) 4, this.f);
        t3Var.setId(65503);
        t3Var.setOnTouchListener(new z6.i2(this));
        linearLayout.addView(t3Var, layoutParams);
    }

    public final void b(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        wh.p.f(context, "getContext(...)");
        t3 t3Var = new t3(context, (byte) 2, this.f);
        t3Var.setId(65516);
        t3Var.setOnTouchListener(new z6.h2(this));
        linearLayout.addView(t3Var, layoutParams);
    }

    public final void c(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        wh.p.f(context, "getContext(...)");
        t3 t3Var = new t3(context, (byte) 6, this.f);
        t3Var.setId(1048283);
        t3Var.setOnTouchListener(new z6.g2(this));
        linearLayout.addView(t3Var, layoutParams);
    }

    public final void d(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        wh.p.f(context, "getContext(...)");
        t3 t3Var = new t3(context, (byte) 3, this.f);
        t3Var.setId(65502);
        t3Var.setOnTouchListener(new z6.f2(this));
        linearLayout.addView(t3Var, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.inmobi", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q3(Activity activity) {
        super(activity);
        wh.p.g(activity, "activity");
        this.a = activity;
        this.b = -1;
    }

    public final Vc getUserLeftApplicationListener() {
        return this.e;
    }

    public final void setEmbeddedBrowserUpdateListener(T3 t3) {
        wh.p.g(t3, "browserUpdateListener");
        this.d = t3;
    }

    public final void setLogger(f5 f5Var) {
        wh.p.g(f5Var, "logger");
        this.f = f5Var;
    }

    public final void setUserLeftApplicationListener(Vc vc) {
        this.e = vc;
    }

    public static final boolean a(Q3 q3, View view, MotionEvent motionEvent) {
        wh.p.g(q3, "this$0");
        Y3 y3 = q3.c;
        if (y3 == null) {
            T3 t3 = q3.d;
            if (t3 != null) {
                P4.a(((O4) t3).a);
            }
            return true;
        }
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            if (y3.canGoBack()) {
                y3.goBack();
            } else {
                T3 t4 = q3.d;
                if (t4 != null) {
                    P4.a(((O4) t4).a);
                }
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean b(Q3 q3, View view, MotionEvent motionEvent) {
        U3 u3;
        wh.p.g(q3, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            Y3 y3 = q3.c;
            if (y3 != null && (u3 = y3.g) != null) {
                U3.a(u3, 5, true, null, 12);
            }
            T3 t3 = q3.d;
            if (t3 != null) {
                P4.a(((O4) t3).a);
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean c(Q3 q3, View view, MotionEvent motionEvent) {
        wh.p.g(q3, "this$0");
        Y3 y3 = q3.c;
        if (y3 == null) {
            return true;
        }
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            if (y3.canGoForward()) {
                y3.goForward();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean d(Q3 q3, View view, MotionEvent motionEvent) {
        U3 u3;
        wh.p.g(q3, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            Y3 y3 = q3.c;
            if (y3 != null && (u3 = y3.g) != null) {
                U3.a(u3, 6, true, null, 12);
            }
            Y3 y4 = q3.c;
            if (y4 != null) {
                y4.reload();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }
}
