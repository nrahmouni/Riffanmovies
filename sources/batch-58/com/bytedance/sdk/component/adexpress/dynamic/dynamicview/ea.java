package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ea extends vCE {
    public String IlO;
    public com.bytedance.sdk.component.adexpress.dynamic.tV.lEW MY;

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

    private com.bytedance.sdk.component.adexpress.vCE.NV getLottieView() {
        com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew = ((Cc) this).hp;
        if (lew == null || lew.NV() == null || ((Cc) this).EV == null || TextUtils.isEmpty(this.IlO)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc = ((Cc) this).hp.NV().Cc();
        String strQz = vceCc != null ? vceCc.qz() : "";
        if (TextUtils.isEmpty(strQz)) {
            return null;
        }
        String str = this.IlO + "static/lotties/" + strQz + ".json";
        com.bytedance.sdk.component.adexpress.vCE.NV nv = new com.bytedance.sdk.component.adexpress.vCE.NV(((Cc) this).EV);
        nv.setImageLottieTosPath(str);
        nv.lEW();
        return nv;
    }

    public ea(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, String str) {
        super(context, dynamicRootView, lew);
        this.IlO = str;
        this.MY = lew;
        com.bytedance.sdk.component.adexpress.vCE.NV lottieView = getLottieView();
        if (lottieView != null) {
            addView(lottieView, getWidgetLayoutParams());
        }
    }
}
