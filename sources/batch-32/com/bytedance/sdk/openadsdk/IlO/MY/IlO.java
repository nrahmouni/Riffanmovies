package com.bytedance.sdk.openadsdk.IlO.MY;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.lEW.DmF;
import com.bytedance.sdk.openadsdk.core.lEW.es;
import com.bytedance.sdk.openadsdk.core.lEW.xF;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.model.zPa;
import com.bytedance.sdk.openadsdk.core.settings.hp;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class IlO {
    private com.bytedance.sdk.openadsdk.IlO.MY.IlO.EO Bc;
    private WeakReference<com.bytedance.sdk.openadsdk.core.rp.MY.vCE> Cc;
    private xF DmF;
    private final String EO;
    private com.bytedance.sdk.openadsdk.core.MY.IlO EV;
    public final oeT IlO;
    private final Context MY;
    private PAGMediaView NV;
    private WeakReference<com.bytedance.sdk.openadsdk.core.EV.vCE> bWL;
    private boolean hp = false;
    private PAGMediaView lEW;
    private com.bytedance.sdk.openadsdk.core.MY.MY rp;
    private boolean tV;
    private MY vCE;

    public void IlO(MY my) {
        this.vCE = my;
    }

    public xF MY() {
        return this.DmF;
    }

    private String MY(oeT oet) {
        if (TextUtils.isEmpty(oet.dm())) {
            return !TextUtils.isEmpty(oet.gm()) ? oet.gm() : "";
        }
        return oet.dm();
    }

    private PAGMediaView bWL() {
        if (!oeT.Cc(this.IlO)) {
            com.bytedance.sdk.openadsdk.IlO.MY.IlO.EO eo = this.Bc;
            if (eo == null) {
                return null;
            }
            xF xFVarTV = eo.tV();
            xFVarTV.setTag(520093762, Boolean.TRUE);
            if (!this.hp) {
                this.Bc.Cc();
            }
            this.hp = true;
            return IlO(xFVarTV);
        }
        com.bytedance.sdk.openadsdk.IlO.MY.IlO.EO eo2 = this.Bc;
        if (eo2 == null || !(eo2 instanceof com.bytedance.sdk.openadsdk.IlO.MY.IlO.MY)) {
            return null;
        }
        es esVar = (es) eo2.tV();
        esVar.setTag(520093762, Boolean.TRUE);
        if (!this.hp) {
            this.Bc.Cc();
        }
        this.hp = true;
        return IlO(esVar);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public PAGMediaView Bc() {
        PAGMediaView pAGMediaViewDmF;
        com.bytedance.sdk.openadsdk.utils.MY.IlO(this.IlO);
        if (this.IlO.oc() == 2) {
            pAGMediaViewDmF = bWL();
            IlO(pAGMediaViewDmF);
        } else {
            pAGMediaViewDmF = DmF();
        }
        if (pAGMediaViewDmF != null) {
            pAGMediaViewDmF.setMrcTrackerKey(com.bytedance.sdk.openadsdk.kBB.MY.Cc.MY(this.IlO));
        } else {
            pAGMediaViewDmF = new PAGMediaView(this.MY) { // from class: com.bytedance.sdk.openadsdk.IlO.MY.IlO.1
                @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView, android.view.ViewGroup, android.view.View
                public boolean dispatchTouchEvent(MotionEvent me) {
                    DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
                    return super.dispatchTouchEvent(me);
                }

                @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView, android.widget.FrameLayout, android.view.View
                protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                    if (1 == 0) {
                        setMeasuredDimension(0, 0);
                    } else {
                        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                    }
                }

                @Override // android.view.ViewGroup, android.view.View
                public void onAttachedToWindow() {
                    super.onAttachedToWindow();
                    com.bytedance.sdk.openadsdk.utils.tV.IlO(this, IlO.this.IlO);
                }
            };
        }
        if (pAGMediaViewDmF instanceof PAGVideoMediaView) {
            ((PAGVideoMediaView) pAGMediaViewDmF).setMaterialMeta(this.IlO);
        }
        this.NV = pAGMediaViewDmF;
        return pAGMediaViewDmF;
    }

    public String Cc() {
        oeT oet = this.IlO;
        if (oet != null) {
            return MY(oet);
        }
        return null;
    }

    public PAGMediaView DmF() {
        if (!oeT.Cc(this.IlO)) {
            List listHg = this.IlO.Hg();
            if (listHg == null || listHg.isEmpty()) {
                ApmHelper.reportCustomError("images empty", "getMediaView return null", new RuntimeException());
                return null;
            }
            ImageView imageView = new ImageView(this.MY);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            zPa zpa = (zPa) listHg.get(0);
            if (zpa != null) {
                com.bytedance.sdk.openadsdk.DmF.tV.IlO(zpa).EO(1).IlO(com.bytedance.sdk.openadsdk.DmF.EO.IlO(this.IlO, zpa.IlO(), imageView));
            }
            PAGMediaView pAGMediaViewIlO = IlO(imageView);
            if (this.EV == null || !hp.aP().EO(String.valueOf(this.IlO.hFV()))) {
                pAGMediaViewIlO.setOnClickListener(null);
                pAGMediaViewIlO.setOnTouchListener(null);
            } else {
                pAGMediaViewIlO.setOnClickListener(this.EV);
                pAGMediaViewIlO.setOnTouchListener(this.EV);
            }
            pAGMediaViewIlO.setTag(520093762, Boolean.TRUE);
            PAGMediaView pAGMediaView = this.lEW;
            if (pAGMediaView != null) {
                pAGMediaView.setOnClickListener(null);
                this.lEW.setOnTouchListener(null);
            }
            this.lEW = pAGMediaViewIlO;
            return pAGMediaViewIlO;
        }
        MY my = this.vCE;
        if (my == null) {
            ApmHelper.reportCustomError("mPAGFeedVideoAdImpl null", "getMediaView return null", new RuntimeException());
            return null;
        }
        View viewCc = my.Cc();
        if (viewCc == null) {
            ApmHelper.reportCustomError("adVideoView null", "getMediaView return null", new RuntimeException());
            return null;
        }
        if (viewCc.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewCc.getParent()).removeView(viewCc);
        }
        PAGMediaView pAGMediaView2 = this.lEW;
        if (pAGMediaView2 != null) {
            pAGMediaView2.setOnClickListener(null);
            this.lEW.setOnTouchListener(null);
        }
        PAGVideoMediaView pAGVideoMediaView = new PAGVideoMediaView(this.MY, viewCc, this);
        pAGVideoMediaView.setTag(520093762, Boolean.TRUE);
        if (this.EV == null || !hp.aP().EO(String.valueOf(this.IlO.hFV()))) {
            com.bytedance.sdk.openadsdk.core.MY.EO eo = new com.bytedance.sdk.openadsdk.core.MY.EO() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.IlO.2
                public void IlO(View view, float f, float f2, float f3, float f5, SparseArray<com.bytedance.sdk.openadsdk.core.MY.EO.IlO> sparseArray, boolean z) {
                    try {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    } catch (Exception unused) {
                    }
                }
            };
            pAGVideoMediaView.setOnClickListener(eo);
            pAGVideoMediaView.setOnTouchListener(eo);
        } else {
            pAGVideoMediaView.setOnClickListener(this.EV);
            pAGVideoMediaView.setOnTouchListener(this.EV);
        }
        this.lEW = pAGVideoMediaView;
        pAGVideoMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return pAGVideoMediaView;
    }

    public PAGImageItem EO() {
        oeT oet = this.IlO;
        if (oet == null || oet.HTA() == null) {
            return null;
        }
        return new PAGImageItem(this.IlO.HTA().EO(), this.IlO.HTA().MY(), this.IlO.HTA().IlO(), (float) this.IlO.HTA().tV());
    }

    public void IlO(com.bytedance.sdk.openadsdk.IlO.MY.IlO.EO eo) {
        this.Bc = eo;
    }

    public void hp() {
        com.bytedance.sdk.openadsdk.core.EV.vCE vce;
        WeakReference<com.bytedance.sdk.openadsdk.core.EV.vCE> weakReference = this.bWL;
        if (weakReference == null || (vce = weakReference.get()) == null) {
            return;
        }
        vce.IlO(13);
    }

    public PAGMediaView lEW() {
        return this.NV;
    }

    public void rp() {
        Context context = this.MY;
        if (context != null) {
            TTWebsiteActivity.IlO(context, this.IlO, this.EO);
        }
    }

    public String tV() {
        oeT oet = this.IlO;
        if (oet != null) {
            return IlO(oet);
        }
        return null;
    }

    public String vCE() {
        oeT oet = this.IlO;
        if (oet != null) {
            return oet.aa();
        }
        return null;
    }

    public IlO(Context context, oeT oet, String str) {
        this.MY = context;
        this.IlO = oet;
        this.EO = str;
    }

    public View EV() {
        oeT oet;
        if (cl.IlO() == null || (oet = this.IlO) == null || !oet.xJ() || !this.IlO.bWL()) {
            return null;
        }
        ImageView imageView = new ImageView(cl.IlO());
        com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO((int) BS.IlO(cl.IlO(), 14.0f, true), imageView, this.IlO);
        return imageView;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce) {
        this.Cc = new WeakReference<>(vce);
    }

    public View NV() {
        if (cl.IlO() == null) {
            return null;
        }
        PAGLogoView pAGLogoView = new PAGLogoView(cl.IlO()) { // from class: com.bytedance.sdk.openadsdk.IlO.MY.IlO.4
            public int IlO = 0;
            public int MY = 0;

            @Override // android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent me) {
                DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
                return super.dispatchTouchEvent(me);
            }

            @Override // android.widget.LinearLayout, android.view.View
            public void onMeasure(int i, int i2) {
                if (this.IlO == 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), i2);
                    this.IlO = getMeasuredWidth();
                    this.MY = ((PAGLogoView) this).containerHeight;
                }
                setMeasuredDimension(this.IlO, this.MY);
            }

            @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
            public void onLayout(boolean z, int i, int i2, int i3, int i4) {
                super.onLayout(z, i, i2, i3, i4);
                try {
                    Object parent = getParent();
                    if (parent != null && this.IlO != 0 && this.MY != 0) {
                        int width = ((View) parent).getWidth();
                        int height = ((View) parent).getHeight();
                        int i5 = this.IlO;
                        if (width >= i5 && height >= this.MY) {
                            return;
                        }
                        float fMin = Math.min(height / this.MY, width / i5);
                        int i6 = (width - this.IlO) / 2;
                        if (fMin != 1.0f) {
                            setScaleX(fMin);
                            setScaleY(fMin);
                            setTranslationX(i6);
                        }
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        };
        pAGLogoView.initData(this.IlO);
        pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.IlO.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/IlO/MY/IlO$5;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_IlO$5_onClick_9c535dd2d0203279759fcfe9f4719086(view);
            }

            public void safedk_IlO$5_onClick_9c535dd2d0203279759fcfe9f4719086(View p0) {
                IlO.this.rp();
            }
        });
        return pAGLogoView;
    }

    public void IlO(boolean z) {
        this.tV = z;
    }

    public PAGMediaView IlO() {
        return this.lEW;
    }

    private EO MY(final PAGVideoAdListener pAGVideoAdListener) {
        return new EO() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.IlO.6
            public void IlO(int i, int i2) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }

            public void EO(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            public void MY(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            public void IlO(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }
        };
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.MY.IlO ilO) {
        this.EV = ilO;
    }

    private String IlO(oeT oet) {
        if (oet.VH() != null && !TextUtils.isEmpty(oet.VH().MY())) {
            return oet.VH().MY();
        }
        if (TextUtils.isEmpty(oet.hL())) {
            return !TextUtils.isEmpty(oet.dm()) ? oet.dm() : "";
        }
        return oet.hL();
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.MY.MY my) {
        this.rp = my;
    }

    private void IlO(PAGMediaView pAGMediaView) {
        if (pAGMediaView == null) {
            return;
        }
        try {
            pAGMediaView.setBackgroundColor(-16777216);
        } catch (Exception unused) {
        }
    }

    private PAGMediaView IlO(final View view) {
        int i;
        if (view == null) {
            return null;
        }
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        xF xFVar = this.DmF;
        if (xFVar != null) {
            xFVar.setClickListener(null);
            this.DmF.setClickCreativeListener(null);
        }
        com.bytedance.sdk.openadsdk.core.MY.MY my = this.rp;
        if (my != null && (my instanceof DmF) && (view instanceof xF)) {
            ((xF) view).setClickListener((DmF) my);
        }
        com.bytedance.sdk.openadsdk.core.MY.IlO ilO = this.EV;
        if (ilO != null && (ilO instanceof com.bytedance.sdk.openadsdk.core.lEW.lEW) && (view instanceof xF)) {
            ((xF) view).setClickCreativeListener((com.bytedance.sdk.openadsdk.core.lEW.lEW) ilO);
        }
        PAGMediaView pAGMediaView = new PAGMediaView(this.MY) { // from class: com.bytedance.sdk.openadsdk.IlO.MY.IlO.3
            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView, android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent me) {
                DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
                return super.dispatchTouchEvent(me);
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView, android.widget.FrameLayout, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                if (1 == 0) {
                    setMeasuredDimension(0, 0);
                } else {
                    super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                }
            }

            private void IlO(boolean z) {
                Integer num = this.IlO;
                if (num != null) {
                    com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(num), z ? 4 : 8);
                }
                oeT oet = IlO.this.IlO;
                if (oet != null) {
                    com.bytedance.sdk.openadsdk.kBB.IlO.EO.IlO(oet, z);
                }
            }

            @Override // android.view.ViewGroup, android.view.View
            public void onAttachedToWindow() {
                super.onAttachedToWindow();
                com.bytedance.sdk.openadsdk.utils.tV.IlO(this, IlO.this.IlO);
            }

            @Override // android.view.View
            public void onWindowFocusChanged(boolean z) {
                super.onWindowFocusChanged(z);
                if (!(view instanceof xF)) {
                    IlO(z);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
            public void setVideoAdListener(PAGVideoAdListener pAGVideoAdListener) {
                super.setVideoAdListener(pAGVideoAdListener);
                IlO.this.IlO(pAGVideoAdListener);
            }
        };
        int i2 = -1;
        pAGMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            i2 = layoutParams.width;
            i = layoutParams.height;
        } else {
            i = -1;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i);
        layoutParams2.gravity = 17;
        pAGMediaView.addView(view, layoutParams2);
        if (view instanceof xF) {
            this.DmF = (xF) view;
        }
        return pAGMediaView;
    }

    public void IlO(PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.IlO.MY.IlO.EO eo;
        if (this.IlO.oc() == 2 && oeT.Cc(this.IlO) && (eo = this.Bc) != null && (eo instanceof com.bytedance.sdk.openadsdk.IlO.MY.IlO.MY)) {
            es esVar = (es) eo.tV();
            if (esVar != null) {
                esVar.setVideoAdListener(MY(pAGVideoAdListener));
                return;
            }
            return;
        }
        MY my = this.vCE;
        if (my != null) {
            my.IlO(MY(pAGVideoAdListener));
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.EV.vCE vce) {
        this.bWL = new WeakReference<>(vce);
    }
}
