package com.bytedance.sdk.openadsdk.core.lEW;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class es extends xF implements com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.EO, com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.tV {
    public boolean Bc;
    public int Cc;
    private com.bytedance.sdk.openadsdk.core.rp.MY.vCE DM;
    public boolean EO;
    private ea IlO;
    public int MY;
    private com.bytedance.sdk.openadsdk.IlO.MY.EO YA;
    private com.bytedance.sdk.openadsdk.multipro.MY.IlO dY;
    public int lEW;
    private long lMM;
    private boolean mmj;
    private long nvX;
    public boolean tV;
    public boolean vCE;

    public es(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.oeT oet, AdSlot adSlot, String str, boolean z) {
        super(context, oet, adSlot, str, false, true);
        this.MY = 1;
        this.EO = false;
        this.tV = true;
        this.vCE = true;
        this.Bc = true;
        this.lEW = -1;
        this.mmj = z;
        DmF();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EO(@NonNull com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
        if (IlO(bwl, false)) {
            ((xF) this).hp.removeAllViews();
            if (this.IlO != null) {
                int i = this.lEW;
                if ((i == 7 || i == 10) && (bwl instanceof com.bytedance.sdk.openadsdk.core.NV.Cc.MY)) {
                    FrameLayout frameLayoutZPa = ((com.bytedance.sdk.openadsdk.core.NV.Cc.MY) bwl).zPa();
                    if (frameLayoutZPa != null) {
                        frameLayoutZPa.removeAllViews();
                        frameLayoutZPa.addView(this.IlO, new FrameLayout.LayoutParams(-1, -1));
                    }
                } else if (bwl.IlO() == null) {
                    ((xF) this).hp.addView(this.IlO);
                } else if (this.Bc) {
                    bwl.IlO().setTag(com.bytedance.sdk.component.adexpress.dynamic.IlO.vCE, 1);
                    ((FrameLayout) bwl.IlO()).removeAllViews();
                    ((FrameLayout) bwl.IlO()).addView(this.IlO, new FrameLayout.LayoutParams(-1, -1));
                    this.Bc = false;
                }
                this.IlO.IlO(0L, true, false);
                tV(this.Cc);
                if (!com.bytedance.sdk.component.utils.xF.tV(((xF) this).DmF) && !this.tV && this.vCE) {
                    this.IlO.Cc();
                }
                if (TextUtils.equals("embeded_ad", ((xF) this).NV)) {
                    return;
                }
                setShowAdInteractionView(false);
            }
        }
    }

    public void IlO() {
    }

    public void MY() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    public void e_() {
        this.vCE = false;
        this.MY = 2;
        com.bytedance.sdk.openadsdk.IlO.MY.EO eo = this.YA;
        if (eo != null) {
            eo.IlO(null);
        }
    }

    public void f_() {
        this.vCE = false;
        ((xF) this).bWL = true;
        this.MY = 3;
        com.bytedance.sdk.openadsdk.IlO.MY.EO eo = this.YA;
        if (eo != null) {
            eo.MY(null);
        }
    }

    public void g_() {
        this.vCE = false;
        ((xF) this).bWL = false;
        this.MY = 2;
    }

    public void h_() {
        this.vCE = false;
        this.MY = 5;
        com.bytedance.sdk.component.adexpress.MY.MY my = ((xF) this).oc;
        if (my != null && my.MY() != null) {
            ((xF) this).oc.MY().onvideoComplate();
        }
        com.bytedance.sdk.openadsdk.IlO.MY.EO eo = this.YA;
        if (eo != null) {
            eo.EO(null);
        }
        com.bytedance.sdk.component.adexpress.MY.tV tVVar = ((xF) this).vSq;
        if (tVVar instanceof com.bytedance.sdk.openadsdk.core.NV.Cc.EO) {
            ((com.bytedance.sdk.openadsdk.core.NV.Cc.EO) tVVar).onvideoComplate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void tV(int i) {
        int iMY = com.bytedance.sdk.openadsdk.core.cl.tV().MY(i);
        if (3 == iMY) {
            this.EO = false;
            this.tV = false;
        } else if (4 == iMY) {
            this.EO = true;
        } else {
            int iEO = com.bytedance.sdk.component.utils.xF.EO(com.bytedance.sdk.openadsdk.core.cl.IlO());
            if (1 == iMY) {
                this.EO = false;
                this.tV = zLG.tV(iEO);
            } else if (2 == iMY) {
                if (zLG.Cc(iEO) || zLG.tV(iEO) || zLG.vCE(iEO)) {
                    this.EO = false;
                    this.tV = true;
                }
            } else if (5 == iMY && (zLG.tV(iEO) || zLG.vCE(iEO))) {
                this.EO = false;
                this.tV = true;
            }
        }
        if (this.tV) {
            return;
        }
        this.MY = 3;
    }

    public void vCE() {
    }

    private void MY(final com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
        if (bwl == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.lEW.es.3
            @Override // java.lang.Runnable
            public void run() {
                es.this.EO(bwl);
            }
        });
    }

    private void oeT() {
        try {
            this.dY = new com.bytedance.sdk.openadsdk.multipro.MY.IlO();
            ea eaVar = new ea(((xF) this).DmF, ((xF) this).rp, ((xF) this).NV, ((xF) this).OOq, this.mmj);
            this.IlO = eaVar;
            eaVar.setShouldCheckNetChange(false);
            this.IlO.setControllerStatusCallBack(new com.bytedance.sdk.openadsdk.core.rp.MY.vCE.MY() { // from class: com.bytedance.sdk.openadsdk.core.lEW.es.2
                public void IlO(boolean z, long j, long j2, long j3, boolean z2) {
                    es.this.dY.IlO = z;
                    es.this.dY.Cc = j;
                    es.this.dY.vCE = j2;
                    es.this.dY.Bc = j3;
                    es.this.dY.tV = z2;
                }
            });
            this.IlO.setVideoAdLoadListener(this);
            this.IlO.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(((xF) this).NV)) {
                this.IlO.setIsAutoPlay(this.EO ? ((xF) this).EV.isAutoPlay() : this.tV);
            } else if ("open_ad".equals(((xF) this).NV)) {
                this.IlO.setIsAutoPlay(true);
            } else {
                this.IlO.setIsAutoPlay(this.tV);
            }
            if ("open_ad".equals(((xF) this).NV)) {
                this.IlO.IlO(true, "initVideo");
            } else {
                boolean zMY = com.bytedance.sdk.openadsdk.core.cl.tV().MY(String.valueOf(this.Cc));
                ((xF) this).kBB = zMY;
                this.IlO.IlO(zMY, "initVideo");
            }
            this.IlO.tV();
        } catch (Exception unused) {
            this.IlO = null;
        }
    }

    private void setShowAdInteractionView(boolean z) {
        ea eaVar = this.IlO;
        if (eaVar != null) {
            eaVar.setShowAdInteractionView(z);
        }
    }

    public int Cc() {
        ea eaVar;
        if (this.MY == 3 && (eaVar = this.IlO) != null) {
            eaVar.tV();
        }
        ea eaVar2 = this.IlO;
        if (eaVar2 == null || !eaVar2.getNativeVideoController().hp()) {
            return this.MY;
        }
        return 1;
    }

    public void DmF() {
        ((xF) this).hp = new FrameLayout(((xF) this).DmF);
        com.bytedance.sdk.openadsdk.core.model.oeT oet = ((xF) this).rp;
        int iHFV = oet != null ? oet.hFV() : 0;
        this.Cc = iHFV;
        tV(iHFV);
        oeT();
        addView(((xF) this).hp, new FrameLayout.LayoutParams(-1, -1));
        if (getWebView() != null) {
            getWebView().setBackgroundColor(0);
        }
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.rp.Bc() { // from class: com.bytedance.sdk.openadsdk.core.lEW.es.1
            public void IlO(final com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
                mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.lEW.es.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        es.this.IlO(bwl, true);
                    }
                });
            }
        });
    }

    public void EV() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.DM;
        if (vce != null) {
            vce.ea();
            return;
        }
        ea eaVar = this.IlO;
        if (eaVar != null) {
            eaVar.ea();
        }
    }

    public void NV() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.DM;
        if (vce != null) {
            vce.hp();
            return;
        }
        ea eaVar = this.IlO;
        if (eaVar != null) {
            eaVar.hp();
        }
    }

    public ea getExpressVideoView() {
        return this.IlO;
    }

    public com.bytedance.sdk.openadsdk.IlO.MY.EO getVideoAdListener() {
        return this.YA;
    }

    @Nullable
    public com.bytedance.sdk.openadsdk.core.rp.MY.EO getVideoController() {
        ea eaVar = this.IlO;
        if (eaVar != null) {
            return eaVar.getNativeVideoController();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.multipro.MY.IlO getVideoModel() {
        return this.dY;
    }

    public boolean lEW() {
        return this.mmj;
    }

    public void setBackupVideoView(com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce) {
        this.DM = vce;
    }

    public void setVideoAdListener(com.bytedance.sdk.openadsdk.IlO.MY.EO eo) {
        this.YA = eo;
    }

    private void MY(long j, long j2) {
        int iAbs = (int) Math.abs(((long) ((xF) this).es) - j);
        int i = ((xF) this).es;
        if (i < 0 || iAbs > 500 || i > j2 || iAbs >= 500 || ((xF) this).AXM.contains(((xF) this).xF)) {
            return;
        }
        if (((xF) this).es > j) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.lEW.es.4
                @Override // java.lang.Runnable
                public void run() {
                    es.this.IlO.setCanInterruptVideoPlay(true);
                    es.this.IlO.performClick();
                    es esVar = es.this;
                    esVar.MY(((xF) esVar).es, ((xF) esVar).xF);
                }
            }, iAbs);
        } else {
            this.IlO.setCanInterruptVideoPlay(true);
            this.IlO.performClick();
            MY(((xF) this).es, ((xF) this).xF);
        }
        ((xF) this).AXM.add(((xF) this).xF);
    }

    public void rp() {
        com.bytedance.sdk.openadsdk.core.rp.MY.EO videoController = getVideoController();
        if (videoController instanceof com.bytedance.sdk.openadsdk.core.rp.MY.EO) {
            videoController.IlO(3, true);
        }
    }

    public void IlO(com.bytedance.sdk.component.adexpress.MY.tV<? extends View> tVVar, com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
        ((xF) this).vSq = tVVar;
        this.lEW = tVVar.EO();
        com.bytedance.sdk.component.adexpress.MY.tV tVVar2 = ((xF) this).vSq;
        if ((tVVar2 instanceof kBB) && ((kBB) tVVar2).zPa() != null) {
            ((kBB) ((xF) this).vSq).zPa().IlO(this);
        }
        if (bwl != null && bwl.EO()) {
            MY(bwl);
        }
        super.IlO(tVVar, bwl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean IlO(com.bytedance.sdk.component.adexpress.MY.bWL bwl, boolean z) {
        int i;
        double dVCE = bwl.vCE();
        double dBc = bwl.Bc();
        double dLEW = bwl.lEW();
        double dDmF = bwl.DmF();
        if ((dLEW == 0.0d || dDmF == 0.0d) && (i = this.lEW) != 7 && i != 10 && i != 9) {
            return false;
        }
        int iMY = BS.MY(((xF) this).DmF, (float) dVCE);
        int iMY2 = BS.MY(((xF) this).DmF, (float) dBc);
        int iMY3 = BS.MY(((xF) this).DmF, (float) dLEW);
        int iMY4 = BS.MY(((xF) this).DmF, (float) dDmF);
        float fMin = Math.min(Math.min(BS.MY(((xF) this).DmF, bwl.rp()), BS.MY(((xF) this).DmF, bwl.hp())), Math.min(BS.MY(((xF) this).DmF, bwl.bWL()), BS.MY(((xF) this).DmF, bwl.ea())));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((xF) this).hp.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(iMY3, iMY4);
        }
        layoutParams.width = iMY3;
        layoutParams.height = iMY4;
        layoutParams.topMargin = iMY2;
        layoutParams.leftMargin = iMY;
        layoutParams.setMarginStart(iMY);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        ((xF) this).hp.setLayoutParams(layoutParams);
        BS.MY(((xF) this).hp, fMin);
        ea eaVar = this.IlO;
        if (eaVar == null || !z) {
            return true;
        }
        eaVar.IlO(iMY3, iMY4);
        return true;
    }

    public long tV() {
        return this.lMM;
    }

    public long EO() {
        return this.lMM;
    }

    public void IlO(boolean z, String str) {
        ea eaVar;
        if (((xF) this).rp.Tgn() || (eaVar = this.IlO) == null) {
            return;
        }
        eaVar.IlO(z, str);
        setSoundMute(z);
    }

    public void IlO(int i) {
        ea eaVar = this.IlO;
        if (eaVar == null) {
            return;
        }
        if (i == 1) {
            eaVar.IlO(0L, true, false);
            return;
        }
        if (i == 2 || i == 3) {
            eaVar.setCanInterruptVideoPlay(true);
            this.IlO.performClick();
        } else if (i == 4) {
            eaVar.getNativeVideoController().tV();
        } else {
            if (i != 5) {
                return;
            }
            eaVar.IlO(0L, true, false);
        }
    }

    public void IlO(View view, int i, com.bytedance.sdk.component.adexpress.EO eo) {
        if (i == -1 || eo == null) {
            return;
        }
        if (i == 11) {
            try {
                ea eaVar = this.IlO;
                if (eaVar != null) {
                    eaVar.setCanInterruptVideoPlay(true);
                    this.IlO.performClick();
                    if (((xF) this).bWL) {
                        this.IlO.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.xJ).setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        super.IlO(view, i, eo);
    }

    public void IlO(long j, long j2) {
        this.vCE = false;
        int i = this.MY;
        if (i != 5 && i != 3 && j > this.lMM) {
            this.MY = 2;
        }
        this.lMM = j;
        this.nvX = j2;
        com.bytedance.sdk.component.adexpress.MY.MY my = ((xF) this).oc;
        if (my != null && my.MY() != null) {
            ((xF) this).oc.MY().setTimeUpdate(((int) (j2 - j)) / 1000);
        }
        com.bytedance.sdk.component.adexpress.MY.tV tVVar = ((xF) this).vSq;
        if (tVVar instanceof com.bytedance.sdk.openadsdk.core.NV.Cc.EO) {
            ((com.bytedance.sdk.openadsdk.core.NV.Cc.EO) tVVar).setTimeUpdate(((int) (j2 - j)) / 1000);
        }
        MY(j, j2);
    }

    public void IlO(int i, int i2) {
        this.lMM = this.nvX;
        this.MY = 4;
        com.bytedance.sdk.openadsdk.IlO.MY.EO eo = this.YA;
        if (eo != null) {
            eo.IlO(i, i2);
        }
    }

    public void IlO(int i, String str) {
        ((xF) this).es = i;
        ((xF) this).xF = str;
    }
}
