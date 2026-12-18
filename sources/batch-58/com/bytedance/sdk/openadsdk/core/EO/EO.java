package com.bytedance.sdk.openadsdk.core.EO;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.lEW.es;
import com.bytedance.sdk.openadsdk.core.lEW.xF;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class EO extends tV {
    private int DmF;
    private int NV;
    private com.bytedance.sdk.openadsdk.IlO.IlO.MY lEW;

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

    public void EO() {
        es esVar = new es(((tV) this).IlO, ((tV) this).EO, ((tV) this).tV, ((tV) this).vCE, ((tV) this).Bc) { // from class: com.bytedance.sdk.openadsdk.core.EO.EO.1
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
                return EO.this.IlO(super.EO(i));
            }
        };
        ((tV) this).MY = esVar;
        com.bytedance.sdk.openadsdk.core.rp.MY.EO videoController = esVar.getVideoController();
        if (videoController != null) {
            videoController.tV(this.DmF);
        }
        addView(((tV) this).MY, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = ((tV) this).Cc;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
        xF xFVar = ((tV) this).MY;
        if (xFVar != null) {
            ((es) xFVar).setVideoAdListener(new com.bytedance.sdk.openadsdk.IlO.MY.EO() { // from class: com.bytedance.sdk.openadsdk.core.EO.EO.2
                @Override // com.bytedance.sdk.openadsdk.IlO.MY.EO
                public void IlO(int i, int i2) {
                }

                @Override // com.bytedance.sdk.openadsdk.IlO.MY.EO
                public void MY(PAGNativeAd pAGNativeAd) {
                }

                @Override // com.bytedance.sdk.openadsdk.IlO.MY.EO
                public void EO(PAGNativeAd pAGNativeAd) {
                    if (EO.this.lEW != null) {
                        EO.this.lEW.IlO();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.IlO.MY.EO
                public void IlO(PAGNativeAd pAGNativeAd) {
                    if (EO.this.NV == 3) {
                        EO eo = EO.this;
                        eo.IlO(eo.lEW);
                    } else if (EO.this.NV == 2) {
                        EO.this.IlO();
                    }
                }
            });
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.IlO.IlO.MY my) {
        xF xFVar = ((tV) this).MY;
        if (xFVar != null) {
            ((es) xFVar).EV();
            this.lEW = my;
            this.NV = 3;
        }
    }

    public void MY() {
        xF xFVar = ((tV) this).MY;
        if (xFVar != null) {
            ((es) xFVar).rp();
        }
    }

    public com.bytedance.sdk.openadsdk.multipro.MY.IlO getVideoModel() {
        xF xFVar = ((tV) this).MY;
        if (xFVar != null) {
            return ((es) xFVar).getVideoModel();
        }
        return null;
    }

    public void tV() {
        com.bytedance.sdk.openadsdk.core.rp.MY.EO videoController;
        xF xFVar = ((tV) this).MY;
        if ((xFVar instanceof es) && (videoController = ((es) xFVar).getVideoController()) != null) {
            this.DmF = videoController.zLG();
        }
        super.tV();
    }

    public EO(@NonNull Context context, oeT oet, AdSlot adSlot, boolean z) {
        super(context, oet, adSlot, z);
        this.DmF = 1;
        this.NV = -1;
    }

    public void IlO() {
        xF xFVar = ((tV) this).MY;
        if (xFVar != null) {
            ((es) xFVar).NV();
            this.NV = 2;
        }
    }
}
