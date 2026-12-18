package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class cl extends vCE {
    private TextView AXM;
    private TextView IlO;
    private TextView MY;
    private TextView oeT;
    private LinearLayout vAh;
    private TextView xF;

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

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    public boolean DmF() {
        this.xF.setText("Function");
        this.MY.setText("Permission list");
        this.AXM.setText(" | ");
        this.oeT.setText(" | ");
        this.IlO.setText("Privacy policy");
        com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc = ((Cc) this).rp;
        if (bc != null) {
            this.xF.setTextColor(bc.Bc());
            this.xF.setTextSize(((Cc) this).rp.Cc());
            this.MY.setTextColor(((Cc) this).rp.Bc());
            this.MY.setTextSize(((Cc) this).rp.Cc());
            this.AXM.setTextColor(((Cc) this).rp.Bc());
            this.oeT.setTextColor(((Cc) this).rp.Bc());
            this.IlO.setTextColor(((Cc) this).rp.Bc());
            this.IlO.setTextSize(((Cc) this).rp.Cc());
            return false;
        }
        this.xF.setTextColor(-1);
        this.xF.setTextSize(12.0f);
        this.MY.setTextColor(-1);
        this.MY.setTextSize(12.0f);
        this.AXM.setTextColor(-1);
        this.oeT.setTextColor(-1);
        this.IlO.setTextColor(-1);
        this.IlO.setTextSize(12.0f);
        return false;
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(((Cc) this).Bc, ((Cc) this).lEW);
    }

    public boolean tV() {
        this.IlO.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.IlO.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.MY.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.MY.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.xF.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.xF.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        return true;
    }

    public cl(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        this.IlO = new TextView(((Cc) this).EV);
        this.MY = new TextView(((Cc) this).EV);
        this.xF = new TextView(((Cc) this).EV);
        this.vAh = new LinearLayout(((Cc) this).EV);
        this.AXM = new TextView(((Cc) this).EV);
        this.oeT = new TextView(((Cc) this).EV);
        this.IlO.setTag(9);
        this.MY.setTag(10);
        this.xF.setTag(12);
        this.vAh.addView(this.xF);
        this.vAh.addView(this.oeT);
        this.vAh.addView(this.MY);
        this.vAh.addView(this.AXM);
        this.vAh.addView(this.IlO);
        addView(this.vAh, getWidgetLayoutParams());
    }
}
