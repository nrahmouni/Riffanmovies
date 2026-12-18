package com.bytedance.sdk.openadsdk.core.EO;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.lEW.xF;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class tV extends com.bytedance.sdk.openadsdk.core.Cc.EO {
    public boolean Bc;
    public PAGBannerAdWrapperListener Cc;
    private boolean DmF;
    public oeT EO;
    public final Context IlO;
    public xF MY;
    private int lEW;
    public AdSlot tV;
    public String vCE;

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

    public void Cc() {
        xF xFVar = this.MY;
        if (xFVar != null) {
            xFVar.bWL();
        }
    }

    public void EO() {
        xF xFVar = new xF(this.IlO, this.EO, this.tV, this.vCE) { // from class: com.bytedance.sdk.openadsdk.core.EO.tV.1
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

            public com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO EO(int i) {
                return tV.this.IlO(super.EO(i));
            }
        };
        this.MY = xFVar;
        addView(xFVar, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.Cc;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
    }

    public com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO IlO(com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO ilO) {
        int i;
        if (this.Bc && (i = this.lEW) >= 0) {
            ilO.MY = i;
        }
        return ilO;
    }

    public xF getCurView() {
        return this.MY;
    }

    public void setCurrentIndex(int i) {
        this.lEW = i;
    }

    public void setExpressInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.Cc = pAGBannerAdWrapperListener;
        xF xFVar = this.MY;
        if (xFVar != null) {
            xFVar.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.Cc() { // from class: com.bytedance.sdk.openadsdk.core.EO.tV.2
                public void IlO() {
                    tV.this.Cc.onAdClicked();
                }
            });
            this.MY.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.core.EO.tV.3
                public void onAdDismissed() {
                }

                public void onAdShow(View view, int i) {
                }

                public void onAdClicked() {
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2;
                    oeT oet = tV.this.EO;
                    if (oet == null || !oet.Os() || (pAGBannerAdWrapperListener2 = tV.this.Cc) == null) {
                        return;
                    }
                    pAGBannerAdWrapperListener2.onAdClicked();
                }

                public void onRenderFail(View view, String str, int i) {
                    tV tVVar = tV.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = tVVar.Cc;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderFail(tVVar, str, i);
                    }
                }

                public void onRenderSuccess(View view, float f, float f2) {
                    xF xFVar2 = tV.this.MY;
                    if (xFVar2 != null) {
                        xFVar2.setSoundMute(true);
                    }
                    xF xFVar3 = tV.this.MY;
                    if (xFVar3 != null && !com.bytedance.sdk.openadsdk.core.NV.tV.IlO(xFVar3.getDynamicShowType())) {
                        tV.this.IlO(f, f2);
                    }
                    if (tV.this.DmF) {
                        tV.this.MY.hp();
                    }
                    tV tVVar = tV.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = tVVar.Cc;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderSuccess(tVVar, f, f2);
                    }
                }
            });
        }
    }

    public void setIsShow(boolean z) {
        this.DmF = z;
    }

    public void tV() {
        if (this.MY != null) {
            com.bytedance.sdk.openadsdk.core.DmF.MY().vCE(this.MY.getClosedListenerKey());
            removeView(this.MY);
            this.MY.zPa();
            this.MY = null;
        }
        com.bytedance.sdk.openadsdk.core.DmF.MY().vAh();
    }

    public tV(@NonNull Context context, oeT oet, AdSlot adSlot, boolean z) {
        super(context);
        this.vCE = "banner_ad";
        this.Bc = false;
        this.lEW = -1;
        this.DmF = false;
        if (oet != null && oet.oc() != 2) {
            oet.rp(1);
        }
        this.Bc = z;
        this.IlO = context;
        this.EO = oet;
        this.tV = adSlot;
        EO();
        AdSlot adSlot2 = this.tV;
        if (adSlot2 != null) {
            IlO(adSlot2.getExpressViewAcceptedWidth(), this.tV.getExpressViewAcceptedHeight());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.MY == null) {
            EO();
        }
        com.bytedance.sdk.openadsdk.utils.tV.IlO(this, this.EO);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void IlO(float f, float f2) {
        int iMY = BS.MY(this.IlO, f);
        int iMY2 = BS.MY(this.IlO, f2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iMY, iMY2);
        }
        layoutParams.width = iMY;
        layoutParams.height = iMY2;
        setLayoutParams(layoutParams);
    }
}
