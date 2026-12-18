package com.bytedance.sdk.openadsdk.component.DmF;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.ea;
import com.bytedance.sdk.openadsdk.core.widget.zPa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class EO extends com.bytedance.sdk.openadsdk.core.Cc.Bc {
    public com.bytedance.sdk.openadsdk.core.Cc.lEW Bc;
    public com.bytedance.sdk.openadsdk.core.Cc.lEW Cc;
    public zPa DmF;
    public com.bytedance.sdk.openadsdk.core.Cc.tV EO;
    public com.bytedance.sdk.openadsdk.core.Cc.lEW EV;
    public com.bytedance.sdk.openadsdk.core.Cc.tV IlO;
    public com.bytedance.sdk.openadsdk.core.Cc.EO MY;
    public com.bytedance.sdk.openadsdk.core.Cc.lEW NV;
    public final Bc lEW;
    public com.bytedance.sdk.openadsdk.core.widget.EO rp;
    public PAGLogoView tV;
    public zPa vCE;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    public abstract com.bytedance.sdk.openadsdk.core.Cc.tV getAdIconView();

    public abstract com.bytedance.sdk.openadsdk.core.Cc.lEW getAdTitleTextView();

    public com.bytedance.sdk.openadsdk.core.Cc.Cc getOverlayLayout() {
        return null;
    }

    public abstract ea getScoreBar();

    public abstract View getUserInfo();

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public PAGLogoView getAdLogo() {
        return this.tV;
    }

    public com.bytedance.sdk.openadsdk.core.Cc.tV getBackImage() {
        return this.IlO;
    }

    public com.bytedance.sdk.openadsdk.core.Cc.lEW getClickButton() {
        return this.Cc;
    }

    public com.bytedance.sdk.openadsdk.core.Cc.lEW getContent() {
        return this.EV;
    }

    public com.bytedance.sdk.openadsdk.core.widget.EO getDspAdChoice() {
        return this.rp;
    }

    public zPa getHostAppIcon() {
        return this.vCE;
    }

    public com.bytedance.sdk.openadsdk.core.Cc.lEW getHostAppName() {
        return this.Bc;
    }

    public zPa getIconOnlyView() {
        return this.DmF;
    }

    public com.bytedance.sdk.openadsdk.core.Cc.tV getImageView() {
        return this.EO;
    }

    public com.bytedance.sdk.openadsdk.core.Cc.lEW getTitle() {
        return this.NV;
    }

    public com.bytedance.sdk.openadsdk.core.Cc.lEW getTopCountDown() {
        Bc bc = this.lEW;
        if (bc != null) {
            return bc.getTopCountDown();
        }
        return null;
    }

    public View getTopDisLike() {
        Bc bc = this.lEW;
        if (bc != null) {
            return bc.getTopDislike();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.Cc.tV getTopSkip() {
        Bc bc = this.lEW;
        if (bc != null) {
            return bc.getTopSkip();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.Cc.EO getVideoContainer() {
        return this.MY;
    }

    public EO(Context context) {
        super(context);
        this.lEW = new Bc(context);
    }
}
