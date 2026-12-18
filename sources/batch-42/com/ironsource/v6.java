package com.ironsource;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class v6 extends FrameLayout {
    private final wv a;

    public static final class a implements wv {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(View view) {
            wh.p.g(view, "$this_apply");
            view.setEnabled(false);
            view.setClickable(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(u2 u2Var, long j) {
            wh.p.g(u2Var, "$adTools");
            u2Var.e().h().a(false, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(v6 v6Var, View view, View view2) {
            wh.p.g(v6Var, "this$0");
            wh.p.g(view2, "$this_apply");
            v6Var.removeView(view);
            view2.setEnabled(true);
            view2.setClickable(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(u2 u2Var, long j) {
            wh.p.g(u2Var, "$adTools");
            u2Var.e().h().a(true, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(u2 u2Var, long j) {
            wh.p.g(u2Var, "$adTools");
            u2Var.d(new a20(u2Var, j));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(u2 u2Var, long j) {
            wh.p.g(u2Var, "$adTools");
            u2Var.e().h().a(j);
        }

        @Override // com.ironsource.wv
        public void a(View view, FrameLayout.LayoutParams layoutParams, u2 u2Var) {
            wh.p.g(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            wh.p.g(layoutParams, "layoutParams");
            wh.p.g(u2Var, "adTools");
            View childAt = v6.this.getChildAt(0);
            long jE = qm.r.d().d().e();
            if (jE <= 0) {
                v6.this.removeView(childAt);
                v6.this.addView(view, layoutParams);
                u2Var.d(new v10(u2Var, jE));
                return;
            }
            u2Var.d(new w10(u2Var, jE));
            view.setAlpha(0.0f);
            v6.this.addView(view, layoutParams);
            if (childAt != null) {
                childAt.animate().alpha(0.0f).setDuration(jE).withStartAction(new x10(childAt)).withEndAction(new y10(v6.this, childAt, childAt)).start();
            }
            view.animate().alpha(1.0f).setDuration(jE).withEndAction(new z10(u2Var, jE)).start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(Context context) {
        super(context);
        wh.p.g(context, "context");
        this.a = new a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.supersonicads", this, me);
        return super.dispatchTouchEvent(me);
    }

    public final wv getViewBinder() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }
}
