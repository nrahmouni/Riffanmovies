package com.bytedance.sdk.openadsdk.core.EO;

import android.content.Context;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.view.GravityCompat;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.lEW.cl;
import com.bytedance.sdk.openadsdk.core.lEW.xF;
import com.bytedance.sdk.openadsdk.core.model.bWL;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.widget.EV;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class DmF extends com.bytedance.sdk.openadsdk.core.lEW.IlO implements com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.EO, com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.tV {
    public boolean IlO;
    private com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE bWL;
    private PAGBannerAdWrapperListener cL;
    private long cl;
    private com.bytedance.sdk.openadsdk.core.rp.MY.vCE ea;
    private xF hp;
    private String zPa;

    public static class IlO {
        public com.bytedance.sdk.openadsdk.core.Cc.tV Cc;
        public com.bytedance.sdk.openadsdk.core.Cc.tV EO;
        public FrameLayout IlO;
        public EV MY;
        public PAGLogoView tV;

        private IlO() {
        }
    }

    public void IlO(int i, int i2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    public void e_() {
    }

    public void f_() {
    }

    public void g_() {
    }

    public void h_() {
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void Cc() {
        cl clVarIlO = MY.IlO(this.hp.getExpectExpressWidth(), this.hp.getExpectExpressHeight());
        if (this.hp.getExpectExpressWidth() <= 0 || this.hp.getExpectExpressHeight() <= 0) {
            int iEO = BS.EO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY);
            ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).Bc = iEO;
            ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).lEW = Float.valueOf(iEO / clVarIlO.MY).intValue();
        } else {
            ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).Bc = BS.MY(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY, this.hp.getExpectExpressWidth());
            ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).lEW = BS.MY(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY, this.hp.getExpectExpressHeight());
        }
        int i = ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).Bc;
        if (i > 0 && i > BS.EO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY)) {
            float fEO = BS.EO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY) / ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).Bc;
            ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).Bc = BS.EO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY);
            ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).lEW = Float.valueOf(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).lEW * fEO).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).Bc, ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).lEW);
        }
        layoutParams.width = ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).Bc;
        layoutParams.height = ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).lEW;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        IlO(clVarIlO);
    }

    private IlO MY(cl clVar) {
        IlO ilO = new IlO();
        ilO.IlO = new FrameLayout(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        layoutParams.width = -1;
        layoutParams.height = -1;
        ilO.IlO.setLayoutParams(layoutParams);
        ilO.MY = new EV(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        ilO.MY.setLayoutParams(layoutParams2);
        ilO.IlO.addView(ilO.MY);
        int iMY = BS.MY(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY, 5.0f);
        if (clVar == null || clVar.IlO != 1) {
            ilO.EO = com.bytedance.sdk.openadsdk.core.widget.vCE.MY(getContext());
        } else {
            ilO.EO = com.bytedance.sdk.openadsdk.core.widget.vCE.IlO(getContext());
        }
        ilO.EO.setId(520093697);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = GravityCompat.END;
        layoutParams3.setMargins(iMY, iMY, iMY, iMY);
        ilO.EO.setLayoutParams(layoutParams3);
        ilO.IlO.addView(ilO.EO);
        ilO.tV = PAGLogoView.createPAGLogoViewByMaterial(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY, ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 8388691;
        layoutParams4.setMargins(iMY, iMY, iMY, iMY);
        ilO.tV.setLayoutParams(layoutParams4);
        ilO.IlO.addView(ilO.tV);
        ilO.Cc = new com.bytedance.sdk.openadsdk.core.Cc.tV(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY);
        int iMY2 = BS.MY(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY, 11.0f);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iMY2, iMY2);
        layoutParams5.gravity = 8388693;
        layoutParams5.rightMargin = iMY;
        layoutParams5.bottomMargin = iMY;
        ilO.Cc.setVisibility(8);
        ilO.Cc.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ilO.Cc.setLayoutParams(layoutParams5);
        ilO.IlO.addView(ilO.Cc);
        return ilO;
    }

    public void IlO(View view, int i, bWL bwl) {
        xF xFVar = this.hp;
        if (xFVar != null) {
            xFVar.IlO(view, i, bwl);
            com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.ea;
            if (vce == null || !(vce.getNativeVideoController() instanceof com.bytedance.sdk.openadsdk.core.rp.MY.EO)) {
                return;
            }
            this.ea.getNativeVideoController().mmj();
        }
    }

    public long getVideoProgress() {
        return this.cl;
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.cL = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.zPa = str;
    }

    public DmF(@NonNull Context context) {
        super(context);
        this.IlO = true;
        ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).MY = context;
    }

    public void IlO(oeT oet, xF xFVar, com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE vce) {
        setBackgroundColor(-16777216);
        ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO = oet;
        this.hp = xFVar;
        this.bWL = vce;
        ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).vCE = "banner_ad";
        xFVar.addView(this, new ViewGroup.LayoutParams(-2, -2));
        Cc();
    }

    private void IlO(cl clVar) {
        View view;
        oeT oet = ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO;
        if (oet != null) {
            int iUI = oet.uI();
            IlO ilOMY = MY(clVar);
            if (ilOMY == null || (view = ilOMY.IlO) == null) {
                return;
            }
            addView(view);
            com.bytedance.sdk.openadsdk.core.Cc.tV tVVar = ilOMY.EO;
            PAGLogoView pAGLogoView = ilOMY.tV;
            com.bytedance.sdk.openadsdk.core.Cc.tV tVVar2 = ilOMY.Cc;
            if (tVVar2 != null && ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO.bWL()) {
                BS.IlO(tVVar2, 0);
                com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO((int) BS.IlO(com.bytedance.sdk.openadsdk.core.cl.IlO(), 11.0f, true), tVVar2, ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO);
            }
            com.bytedance.sdk.openadsdk.core.rp.MY.vCE videoView = getVideoView();
            if (videoView instanceof com.bytedance.sdk.openadsdk.core.rp.MY.vCE) {
                this.ea = videoView;
                videoView.setVideoAdLoadListener(this);
                this.ea.setVideoAdInteractionListener(this);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Pair(tVVar, FriendlyObstructionPurpose.CLOSE_AD));
                FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                arrayList.add(new Pair(pAGLogoView, friendlyObstructionPurpose));
                arrayList.add(new Pair(tVVar2, friendlyObstructionPurpose));
                this.ea.IlO(arrayList);
                this.ea.setAdCreativeClickListener(new com.bytedance.sdk.openadsdk.core.rp.MY.vCE.IlO() { // from class: com.bytedance.sdk.openadsdk.core.EO.DmF.1
                    public void IlO(View view2, int i) {
                        if (DmF.this.cL != null) {
                            DmF.this.cL.onAdClicked();
                        }
                    }
                });
            }
            if (pAGLogoView != null) {
                pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.EO.DmF.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/EO/DmF$2;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked("com.bytedance.sdk", view2);
                        safedk_DmF$2_onClick_d97175b09ce15a261cb86534c1b375cf(view2);
                    }

                    public void safedk_DmF$2_onClick_d97175b09ce15a261cb86534c1b375cf(View p0) {
                        TTWebsiteActivity.IlO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) DmF.this).MY, ((com.bytedance.sdk.openadsdk.core.lEW.IlO) DmF.this).EO, ((com.bytedance.sdk.openadsdk.core.lEW.IlO) DmF.this).vCE);
                    }
                });
            }
            if (tVVar != null) {
                tVVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.EO.DmF.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/EO/DmF$3;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked("com.bytedance.sdk", view2);
                        safedk_DmF$3_onClick_31370d293178fa50ee5c2f64eef2e32e(view2);
                    }

                    public void safedk_DmF$3_onClick_31370d293178fa50ee5c2f64eef2e32e(View p0) {
                        DmF.this.IlO();
                    }
                });
                xF xFVar = this.hp;
                if (xFVar != null) {
                    if (xFVar.getClickListener() != null) {
                        this.hp.getClickListener().MY(tVVar);
                    }
                    if (this.hp.getClickCreativeListener() != null) {
                        this.hp.getClickCreativeListener().MY(tVVar);
                    }
                }
            }
            EV ev = ilOMY.MY;
            oeT oet2 = ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO;
            if (oet2 != null && oet2.QfH() != null && ev != null) {
                int iRp = ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO.QfH().rp();
                float fHp = ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO.QfH().hp();
                if (iRp > 0 && fHp > 0.0f) {
                    ev.setRatio(iRp / fHp);
                } else if (iUI == 15) {
                    ev.setRatio(0.5625f);
                } else if (iUI == 5) {
                    ev.setRatio(1.7777778f);
                } else {
                    ev.setRatio(1.0f);
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (videoView != null && ev != null) {
                ev.addView(videoView, layoutParams);
                videoView.setTag(520093762, Boolean.TRUE);
            }
            IlO((View) videoView, true);
            IlO((View) this, true);
            IlO(ev);
        }
    }

    public void IlO() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).Cc;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.EO.EO eo = ((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).tV;
        if (eo != null) {
            eo.IlO();
        } else {
            TTDelegateActivity.IlO(((com.bytedance.sdk.openadsdk.core.lEW.IlO) this).EO, this.zPa);
        }
    }

    public void IlO(long j2, long j3) {
        this.cl = j2;
    }
}
