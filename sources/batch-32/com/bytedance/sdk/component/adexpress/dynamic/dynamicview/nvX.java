package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class nvX extends vCE implements com.bytedance.sdk.component.adexpress.dynamic.Cc {
    public TextView IlO;
    public FrameLayout MY;
    public boolean xF;

    public boolean Cc() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void EO(View view) {
        if (view == this.IlO || view == ((vCE) this).es) {
            return;
        }
        try {
            if (((Integer) view.getTag(com.bytedance.sdk.component.adexpress.dynamic.IlO.vCE)).intValue() == 1) {
                return;
            }
        } catch (Throwable unused) {
        }
        int i = 0;
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            EO(viewGroup.getChildAt(i));
            i++;
        }
    }

    public void IlO() {
        this.IlO.setVisibility(8);
    }

    public void setTimeUpdate(int i) {
        if (!((Cc) this).hp.NV().Cc().BC() || i <= 0 || this.xF) {
            this.xF = true;
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                EO(getChildAt(i2));
            }
            this.IlO.setVisibility(8);
            return;
        }
        String str = (i >= 60 ? "0" + (i / 60) : "00") + ":";
        int i3 = i % 60;
        this.IlO.setText(i3 > 9 ? str + i3 : str + "0" + i3);
        this.IlO.setVisibility(0);
    }

    public nvX(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        this.xF = false;
        View view = new View(context);
        ((Cc) this).ea = view;
        view.setTag(Integer.valueOf(getClickArea()));
        this.IlO = new TextView(context);
        this.MY = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(context, 40.0f), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(context, 15.0f));
        layoutParams.gravity = 8388693;
        layoutParams.rightMargin = 20;
        layoutParams.bottomMargin = 20;
        this.IlO.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(25.0f);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.IlO.setBackground(gradientDrawable);
        this.IlO.setTextSize(10.0f);
        this.IlO.setGravity(17);
        this.IlO.setTextColor(-1);
        this.IlO.setVisibility(8);
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            addView(this.MY, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(this.IlO);
        addView(((Cc) this).ea, getWidgetLayoutParams());
        if (!com.bytedance.sdk.component.adexpress.tV.MY()) {
            addView(this.MY, getWidgetLayoutParams());
        }
        dynamicRootView.videoView = this.MY;
        dynamicRootView.setVideoListener(this);
    }

    public boolean DmF() {
        super.DmF();
        double dCc = 0.0d;
        double dTV = 0.0d;
        for (com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lewRp = ((Cc) this).hp; lewRp != null; lewRp = lewRp.rp()) {
            double dVCE = dTV + ((double) lewRp.vCE());
            double dBc = dCc + ((double) lewRp.Bc());
            dTV = dVCE - ((double) lewRp.tV());
            dCc = dBc - ((double) lewRp.Cc());
        }
        try {
            float f = (float) dTV;
            int iIlO = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), f);
            int iIlO2 = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), f + ((Cc) this).Cc);
            if (com.bytedance.sdk.component.adexpress.tV.MY.IlO(getContext())) {
                int dynamicWidth = ((es) ((Cc) this).bWL.getChildAt(0)).getDynamicWidth();
                int i = dynamicWidth - iIlO2;
                iIlO2 = dynamicWidth - iIlO;
                iIlO = i;
            }
            if (!"open_ad".equals(((Cc) this).bWL.getRenderRequest().tV())) {
                float f2 = (float) dCc;
                ((es) ((Cc) this).bWL.getChildAt(0)).IlO.IlO(iIlO, (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), f2), iIlO2, (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), f2 + ((Cc) this).vCE));
            } else {
                ((Cc) this).bWL.videoView = this.MY;
            }
        } catch (Exception unused) {
        }
        ((Cc) this).bWL.updateRenderInfoForVideo(dTV, dCc, ((Cc) this).Cc, ((Cc) this).vCE, ((Cc) this).rp.ea());
        return true;
    }
}
