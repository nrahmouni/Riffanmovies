package com.bytedance.sdk.openadsdk.core.lEW;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class zPa extends IlO {
    private FrameLayout IlO;
    private FrameLayout bWL;
    private xF hp;

    public void IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet, xF xFVar, ViewGroup viewGroup) {
        if (oet == null) {
            return;
        }
        setBackgroundColor(-1);
        ((IlO) this).EO = oet;
        this.hp = xFVar;
        if (oet.OyN() == 7) {
            ((IlO) this).vCE = "rewarded_video";
        } else {
            ((IlO) this).vCE = "fullscreen_interstitial_ad";
        }
        MY();
        if (com.bytedance.sdk.openadsdk.core.model.es.EO(oet)) {
            this.hp.addView(this, new ViewGroup.LayoutParams(-1, -1));
        } else {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            this.hp.addView(this, layoutParams);
        }
        int i = com.bytedance.sdk.openadsdk.utils.zPa.VC;
        View viewFindViewById = viewGroup.findViewById(i);
        if (viewFindViewById != null) {
            Object tag = viewFindViewById.getTag(i);
            if (tag instanceof String) {
                String str = (String) tag;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(str, viewFindViewById);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Cc.EO, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.Cc.EO, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void EO() {
        com.bytedance.sdk.openadsdk.core.Cc.EO eo = new com.bytedance.sdk.openadsdk.core.Cc.EO(((IlO) this).MY);
        this.IlO = eo;
        addView(eo, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.Cc.EO eo2 = new com.bytedance.sdk.openadsdk.core.Cc.EO(((IlO) this).MY);
        this.bWL = eo2;
        this.IlO.addView(eo2, new FrameLayout.LayoutParams(-1, -1));
        this.bWL.removeAllViews();
    }

    private void MY() {
        ((IlO) this).Bc = BS.MY(((IlO) this).MY, this.hp.getExpectExpressWidth());
        ((IlO) this).lEW = BS.MY(((IlO) this).MY, this.hp.getExpectExpressWidth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(((IlO) this).Bc, ((IlO) this).lEW);
        }
        layoutParams.width = ((IlO) this).Bc;
        layoutParams.height = ((IlO) this).lEW;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        ((IlO) this).EO.zLG();
        EO();
    }

    public View getBackupContainerBackgroundView() {
        return this.IlO;
    }

    public FrameLayout getVideoContainer() {
        return this.bWL;
    }

    public zPa(@NonNull Context context) {
        super(context);
        ((IlO) this).MY = context;
    }

    public void IlO(View view, int i, com.bytedance.sdk.openadsdk.core.model.bWL bwl) {
        xF xFVar = this.hp;
        if (xFVar != null) {
            xFVar.IlO(view, i, bwl);
        }
    }
}
