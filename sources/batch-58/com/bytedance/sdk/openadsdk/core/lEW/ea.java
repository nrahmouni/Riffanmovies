package com.bytedance.sdk.openadsdk.core.lEW;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ea extends com.bytedance.sdk.openadsdk.core.rp.MY.vCE implements View.OnClickListener {
    private boolean cl;

    public ea(@NonNull Context context, @NonNull com.bytedance.sdk.openadsdk.core.model.oeT oet, String str, com.bytedance.sdk.openadsdk.tV.Bc bc, boolean z) {
        super(context, oet, false, str, false, false, bc);
        this.cl = false;
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
        setNeedSelfManagerVideo(!z);
    }

    public void IlO(boolean z) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/lEW/ea;->onClick(Landroid/view/View;)V");
        CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
        safedk_ea_onClick_e82229e683d2720216c64a8012b408b4(view);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void cL() {
        BS.IlO(((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).Bc, 0);
        BS.IlO(((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).lEW, 0);
        BS.IlO(((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).NV, 8);
    }

    public void EO() {
        if (this.cl) {
            super.EO();
        }
    }

    public void IlO(int i, int i2) {
        com.bytedance.sdk.openadsdk.core.rp.MY.EO eo = ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).MY;
        if (eo != null) {
            eo.MY(i, i2);
        }
    }

    public void MY() {
        if (!((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).Cc || !kBB.MY(((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).rp)) {
            ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).tV = false;
        }
        super.MY();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        ImageView imageView = ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).DmF;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowFocusChanged(z);
        } else {
            es();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        ImageView imageView = ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).DmF;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowVisibilityChanged(i);
        } else {
            es();
        }
    }

    public void safedk_ea_onClick_e82229e683d2720216c64a8012b408b4(View p0) {
        View p1 = ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).DmF;
        if (p1 != null && p1.getVisibility() == 0) {
            View p2 = ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).Bc;
            BS.Cc(p2);
        }
        EO();
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.cl = z;
    }

    public void setShouldCheckNetChange(boolean z) {
        com.bytedance.sdk.openadsdk.core.rp.MY.EO eo = ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).MY;
        if (eo != null) {
            eo.Cc(z);
        }
    }

    public void setShowAdInteractionView(boolean z) {
        com.bytedance.sdk.openadsdk.core.rp.MY.Cc ccEV;
        com.bytedance.sdk.openadsdk.core.rp.MY.EO eo = ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).MY;
        if (eo == null || (ccEV = eo.EV()) == null) {
            return;
        }
        ccEV.IlO(z);
    }

    public void tV() {
        ImageView imageView = ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).NV;
        if (imageView != null) {
            BS.IlO(imageView, 8);
        }
    }

    private void es() {
        Bc();
        RelativeLayout relativeLayout = ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).Bc;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() == 0) {
                return;
            } else {
                com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).IlO.fdM().NV(), ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).IlO.fdM().EO(), ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).IlO.fdM().MY(), ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).lEW, ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).IlO);
            }
        }
        cL();
    }

    public void Cc() {
        Bc();
        BS.IlO(((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) this).Bc, 0);
    }
}
