package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class oeT extends Bc implements com.bytedance.sdk.component.adexpress.dynamic.EO {
    private int[] IlO;
    private int MY;
    private int xF;

    @SuppressLint({"SetTextI18n"})
    public void IlO(CharSequence charSequence, boolean z, int i, boolean z2) {
        String strIlO = com.bytedance.sdk.component.utils.pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_screen_skip_tx");
        if (i == 0) {
            ((Cc) this).ea.setVisibility(0);
            ((TextView) ((Cc) this).ea).setText("| ".concat(String.valueOf(strIlO)));
            ((Cc) this).ea.measure(-2, -2);
            this.IlO = new int[]{((Cc) this).ea.getMeasuredWidth() + 1, ((Cc) this).ea.getMeasuredHeight()};
            View view = ((Cc) this).ea;
            int[] iArr = this.IlO;
            view.setLayoutParams(new FrameLayout.LayoutParams(iArr[0], iArr[1]));
            ((TextView) ((Cc) this).ea).setGravity(17);
            ((TextView) ((Cc) this).ea).setIncludeFontPadding(false);
            IlO();
            ((Cc) this).ea.setPadding(((Cc) this).rp.EO(), this.MY, ((Cc) this).rp.tV(), this.xF);
        }
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    public void vCE() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(((Cc) this).Bc, ((Cc) this).lEW);
        layoutParams.gravity = 8388629;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public oeT(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        dynamicRootView.setTimeOutListener(this);
    }

    public boolean DmF() {
        super.DmF();
        ((TextView) ((Cc) this).ea).setText("");
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) ((Cc) this).ea).getText())) {
            setMeasuredDimension(0, ((Cc) this).lEW);
        } else {
            setMeasuredDimension(((Cc) this).Bc, ((Cc) this).lEW);
        }
    }

    private void IlO() {
        int iIlO = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(((Cc) this).EV, ((Cc) this).rp.Cc());
        this.MY = ((((Cc) this).lEW - iIlO) / 2) - ((Cc) this).rp.IlO();
        this.xF = 0;
    }
}
