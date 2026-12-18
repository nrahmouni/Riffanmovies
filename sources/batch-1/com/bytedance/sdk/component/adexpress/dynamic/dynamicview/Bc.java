package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Bc extends vCE {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public Bc(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.IlO ilO = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.IlO(context);
        this.ea = ilO;
        ilO.setTag(Integer.valueOf(getClickArea()));
        addView(this.ea, getWidgetLayoutParams());
    }

    public boolean DmF() {
        super.DmF();
        if (TextUtils.equals("download-progress-button", this.hp.NV().MY()) && TextUtils.isEmpty(this.rp.NV())) {
            this.ea.setVisibility(4);
            return true;
        }
        this.ea.setTextAlignment(this.rp.lEW());
        ((TextView) this.ea).setText(this.rp.NV());
        ((TextView) this.ea).setTextColor(this.rp.Bc());
        ((TextView) this.ea).setTextSize(this.rp.Cc());
        ((TextView) this.ea).setGravity(17);
        ((TextView) this.ea).setIncludeFontPadding(false);
        if ("fillButton".equals(this.hp.NV().MY())) {
            this.ea.setPadding(0, 0, 0, 0);
        } else {
            this.ea.setPadding(this.rp.EO(), this.rp.MY(), this.rp.tV(), this.rp.IlO());
        }
        return true;
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        if (com.bytedance.sdk.component.adexpress.tV.MY() && "fillButton".equals(this.hp.NV().MY())) {
            ((TextView) this.ea).setEllipsize(TextUtils.TruncateAt.END);
            ((TextView) this.ea).setMaxLines(1);
            FrameLayout.LayoutParams widgetLayoutParams = super.getWidgetLayoutParams();
            widgetLayoutParams.width -= this.rp.cL() * 2;
            widgetLayoutParams.height -= this.rp.cL() * 2;
            widgetLayoutParams.topMargin += this.rp.cL();
            int iCL = widgetLayoutParams.leftMargin + this.rp.cL();
            widgetLayoutParams.leftMargin = iCL;
            widgetLayoutParams.setMarginStart(iCL);
            widgetLayoutParams.setMarginEnd(widgetLayoutParams.rightMargin);
            return widgetLayoutParams;
        }
        return super.getWidgetLayoutParams();
    }
}
