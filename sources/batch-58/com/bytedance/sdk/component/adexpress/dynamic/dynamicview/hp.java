package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class hp extends vCE {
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

    public void vCE() {
        com.bytedance.sdk.component.adexpress.MY.hp renderRequest = ((Cc) this).bWL.getRenderRequest();
        if (renderRequest == null || !TextUtils.isEmpty(renderRequest.tl())) {
            super.vCE();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(((Cc) this).Bc, ((Cc) this).lEW);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
    }

    public hp(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        TextView textView = new TextView(context);
        ((Cc) this).ea = textView;
        textView.setTag(Integer.valueOf(getClickArea()));
        addView(((Cc) this).ea, getWidgetLayoutParams());
    }

    private boolean IlO() {
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            return false;
        }
        if ((TextUtils.isEmpty(((Cc) this).rp.MY) || !((Cc) this).rp.MY.contains("adx:")) && !com.bytedance.sdk.component.adexpress.dynamic.Cc.EV.MY()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0082 */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    public boolean DmF() {
        com.bytedance.sdk.component.adexpress.MY.hp renderRequest;
        super.DmF();
        ((Cc) this).ea.setTextAlignment(((Cc) this).rp.lEW());
        ((TextView) ((Cc) this).ea).setTextColor(((Cc) this).rp.Bc());
        ((TextView) ((Cc) this).ea).setTextSize(((Cc) this).rp.Cc());
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            int i = 0;
            ((TextView) ((Cc) this).ea).setIncludeFontPadding(false);
            ((TextView) ((Cc) this).ea).setTextSize(Math.min(((com.bytedance.sdk.component.adexpress.tV.Bc.MY(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).lEW) - ((Cc) this).rp.MY()) - ((Cc) this).rp.IlO()) - 0.5f, ((Cc) this).rp.Cc()));
            DynamicRootView dynamicRootView = ((Cc) this).bWL;
            if (dynamicRootView != null && (renderRequest = dynamicRootView.getRenderRequest()) != null) {
                String strOOq = renderRequest.OOq();
                if (!TextUtils.isEmpty(strOOq)) {
                    ((TextView) ((Cc) this).ea).setText(strOOq);
                } else {
                    i = 8;
                }
            } else {
                i = 8;
            }
            ((TextView) ((Cc) this).ea).setVisibility(i);
            return true;
        }
        if (IlO()) {
            if (com.bytedance.sdk.component.adexpress.dynamic.Cc.EV.MY()) {
                ((TextView) ((Cc) this).ea).setText(com.bytedance.sdk.component.adexpress.dynamic.Cc.EV.IlO());
                return true;
            }
            ((TextView) ((Cc) this).ea).setText(com.bytedance.sdk.component.adexpress.dynamic.Cc.EV.IlO(((Cc) this).rp.MY));
            return true;
        }
        ((TextView) ((Cc) this).ea).setText(com.bytedance.sdk.component.utils.pP.MY(getContext(), "tt_logo_cn"));
        return true;
    }
}
