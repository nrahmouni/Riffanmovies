package com.inmobi.media;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.inmobi.ads.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class t3 extends ImageView {
    public final byte a;
    public final f5 b;

    public static Integer a(byte b) {
        if (b == 0) {
            return Integer.valueOf(R.drawable.im_close_button);
        }
        if (b == 1) {
            return Integer.valueOf(R.drawable.im_close_transparent);
        }
        if (b == 2) {
            return Integer.valueOf(R.drawable.im_close_icon);
        }
        if (b == 3) {
            return Integer.valueOf(R.drawable.im_refresh);
        }
        if (b == 4) {
            return Integer.valueOf(R.drawable.im_back);
        }
        if (b == 5) {
            return Integer.valueOf(R.drawable.im_forward_active);
        }
        if (b == 6) {
            return Integer.valueOf(R.drawable.im_forward_inactive);
        }
        if (b == 9) {
            return Integer.valueOf(R.drawable.im_mute);
        }
        if (b == 10) {
            return Integer.valueOf(R.drawable.im_unmute);
        }
        if (b == 7) {
            return Integer.valueOf(R.drawable.im_play);
        }
        if (b == 8) {
            return Integer.valueOf(R.drawable.im_pause);
        }
        return null;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.inmobi", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:34:0x0041 */
    /* JADX WARN: Code duplicated, block: B:36:0x0045 */
    public t3(Context context, byte b, f5 f5Var) {
        int i;
        super(context);
        wh.p.g(context, "context");
        this.a = b;
        this.b = f5Var;
        if (b == 0) {
            i = 15;
        } else if (b == 1) {
            i = 0;
        } else if (b == 2 || b == 3 || b == 4 || b == 5 || b == 6) {
            i = 30;
        } else if (b == 9 || b == 10 || b == 7 || b == 8) {
            i = 15;
        } else {
            i = 0;
        }
        int i2 = i;
        try {
            Integer numA = a(b);
            if (numA != null) {
                a(numA.intValue(), i2, i2, i2, i2);
                if (f5Var != null) {
                    ((g5) f5Var).c("CustomView", "new customView - " + ((int) b) + " created");
                }
            } else if (f5Var != null) {
                ((g5) f5Var).b("CustomView", "null drawable id while creating button - " + ((int) b));
            }
        } catch (Exception e) {
            f5 f5Var2 = this.b;
            if (f5Var2 != null) {
                ((g5) f5Var2).a("CustomView", "exception while building customView", e);
            }
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public final void a(int i, int i2, int i3, int i4, int i5) {
        if (E3.a.H()) {
            Icon.createWithResource(getContext(), i).loadDrawableAsync(getContext(), new z6.h6(this, i2, i3, i4, i5), ((P6) m4.d.getValue()).a);
        } else {
            ((ScheduledThreadPoolExecutor) m4.c.getValue()).execute(new z6.i6(this, i, i2, i3, i4, i5));
        }
    }

    public static final void a(t3 t3Var, int i, int i2, int i3, int i4, Drawable drawable) {
        wh.p.g(t3Var, "this$0");
        if (drawable == null) {
            f5 f5Var = t3Var.b;
            if (f5Var != null) {
                ((g5) f5Var).b("CustomView", "drawable for " + ((int) t3Var.a) + " is null");
                return;
            }
            return;
        }
        t3Var.setImageDrawable(drawable);
        t3Var.setPadding(i, i2, i3, i4);
    }

    public static final void a(t3 t3Var, int i, int i2, int i3, int i4, int i5) {
        wh.p.g(t3Var, "this$0");
        Drawable drawable = ContextCompat.getDrawable(t3Var.getContext(), i);
        if (drawable == null) {
            f5 f5Var = t3Var.b;
            if (f5Var != null) {
                ((g5) f5Var).b("CustomView", "CustomView drawable for " + ((int) t3Var.a) + " cannot be created");
                return;
            }
            return;
        }
        t3Var.a(drawable, i2, i3, i4, i5);
    }

    public final void a(Drawable drawable, int i, int i2, int i3, int i4) {
        post(new z6.g6(this, drawable, i, i2, i3, i4));
    }

    public static final void a(t3 t3Var, Drawable drawable, int i, int i2, int i3, int i4) {
        wh.p.g(t3Var, "this$0");
        wh.p.g(drawable, "$drawable");
        t3Var.setImageDrawable(drawable);
        t3Var.setPadding(i, i2, i3, i4);
    }
}
