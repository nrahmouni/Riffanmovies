package com.bytedance.sdk.openadsdk.EO;

import android.content.Context;
import android.graphics.Color;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class Bc extends LinearLayout {
    private final NV EO;
    private final FilterWord IlO;
    private lEW MY;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void EO() {
        String name = this.IlO.getName();
        com.bytedance.sdk.openadsdk.core.Cc.lEW lew = new com.bytedance.sdk.openadsdk.core.Cc.lEW(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = BS.MY(getContext(), 12.0f);
        layoutParams.gravity = 17;
        lew.setGravity(17);
        lew.setText(name);
        lew.setTextColor(Color.argb(85, 22, 24, 35));
        lew.setTextSize(this.EO.DmF() ? 14 : 10);
        addView(lew, layoutParams);
    }

    private void MY() {
        this.MY = new lEW(getContext(), this.EO);
        new LinearLayout.LayoutParams(-1, -2);
        this.MY.IlO(this.IlO.getOptions());
        addView(this.MY);
    }

    public Bc(Context context, FilterWord filterWord, NV nv) {
        super(context);
        setOrientation(1);
        this.IlO = filterWord;
        this.EO = nv;
        IlO();
    }

    private void IlO() {
        EO();
        MY();
    }
}
