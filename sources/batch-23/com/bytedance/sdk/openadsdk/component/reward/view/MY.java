package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.lEW.bWL;
import com.bytedance.sdk.openadsdk.core.lEW.kBB;
import com.bytedance.sdk.openadsdk.core.lEW.xF;
import com.bytedance.sdk.openadsdk.core.lEW.zPa;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.model.vAh;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class MY extends xF {
    public static float IlO = 100.0f;
    private final com.bytedance.sdk.openadsdk.component.reward.IlO.IlO Cc;
    public zPa EO;
    public bWL MY;
    public int tV;
    private float vCE;

    /* JADX INFO: Access modifiers changed from: private */
    public void EO(com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
        if (bwl == null) {
            return;
        }
        double dVCE = bwl.vCE();
        double dBc = bwl.Bc();
        double dLEW = bwl.lEW();
        double dDmF = bwl.DmF();
        int iMY = BS.MY(((xF) this).DmF, (float) dVCE);
        int iMY2 = BS.MY(((xF) this).DmF, (float) dBc);
        int iMY3 = BS.MY(((xF) this).DmF, (float) dLEW);
        int iMY4 = BS.MY(((xF) this).DmF, (float) dDmF);
        if ((dDmF != 0.0d && dLEW != 0.0d) || ((xF) this).vSq.EO() == 7 || ((xF) this).vSq.EO() == 10) {
            if ((((xF) this).vSq.EO() == 7 || ((xF) this).vSq.EO() == 10) && (bwl instanceof com.bytedance.sdk.openadsdk.core.NV.Cc.MY)) {
                FrameLayout frameLayoutZPa = ((com.bytedance.sdk.openadsdk.core.NV.Cc.MY) bwl).zPa();
                if (frameLayoutZPa != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    frameLayoutZPa.addView(((xF) this).hp, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((xF) this).hp.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(iMY3, iMY4);
            }
            layoutParams2.width = iMY3;
            layoutParams2.height = iMY4;
            layoutParams2.topMargin = iMY2;
            layoutParams2.leftMargin = iMY;
            layoutParams2.setMarginStart(iMY);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            ((xF) this).hp.setLayoutParams(layoutParams2);
        }
    }

    public void Bc() {
        ((xF) this).ea = true;
        ((xF) this).hp = new FrameLayout(((xF) this).DmF);
        if (!com.bytedance.sdk.openadsdk.core.NV.tV.IlO(((xF) this).rp) && !com.bytedance.sdk.openadsdk.core.NV.tV.MY(((xF) this).rp)) {
            addView(((xF) this).hp, new FrameLayout.LayoutParams(-1, -1));
        }
        super.Bc();
        com.bytedance.sdk.component.DmF.vCE webView = getWebView();
        if (webView != null) {
            webView.setBackgroundColor(0);
        }
        lEW();
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.rp.Bc() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.MY.1
            public void IlO(com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
                MY.this.MY(bwl);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/view/MY;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, motionEvent);
        return safedk_MY_dispatchTouchEvent_77ab57c6bd83e34bb1391db86a3b85f9(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public MY(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO, AdSlot adSlot, String str) {
        super(ilO.BS, ilO.MY, adSlot, str, ilO.uvo, !ilO.BO);
        this.tV = 1;
        this.vCE = -1.0f;
        this.Cc = ilO;
        setVideoBusiness(ilO.ssS);
    }

    private void lEW() {
        setBackupListener(new com.bytedance.sdk.component.adexpress.MY.EO() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.MY.2
            public boolean IlO(ViewGroup viewGroup, int i) {
                try {
                    ((xF) viewGroup).cl();
                    MY.this.EO = new zPa(viewGroup.getContext());
                    MY my = MY.this;
                    my.EO.IlO(((xF) my).rp, (xF) viewGroup, MY.this.Cc.zLG);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
    }

    public int Cc() {
        bWL bwl = this.MY;
        if (bwl != null) {
            return bwl.Cc();
        }
        return 0;
    }

    public void MY(final com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
        if (bwl == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.MY.3
            @Override // java.lang.Runnable
            public void run() {
                MY.this.EO(bwl);
            }
        });
    }

    public boolean safedk_MY_dispatchTouchEvent_77ab57c6bd83e34bb1391db86a3b85f9(MotionEvent p0) {
        es esVar;
        NV nv = this.Cc.DM;
        if (nv != null && (esVar = nv.ea) != null && esVar.DmF()) {
            int action = p0.getAction();
            if (action == 0) {
                this.vCE = p0.getY();
            } else if (action == 1) {
            }
            if (BS.IlO(this.vCE, p0.getY(), ((xF) this).DmF)) {
                esVar.IlO(5);
            }
        }
        return super.dispatchTouchEvent(p0);
    }

    public void setExpressVideoListenerProxy(bWL bwl) {
        this.MY = bwl;
    }

    public long tV() {
        bWL bwl = this.MY;
        if (bwl != null) {
            return bwl.tV();
        }
        return 0L;
    }

    public void vCE() {
        bWL bwl = this.MY;
        if (bwl != null) {
            bwl.vCE();
        }
    }

    public void IlO(com.bytedance.sdk.component.adexpress.MY.tV<? extends View> tVVar, com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
        ((xF) this).vSq = tVVar;
        oeT oet = ((xF) this).rp;
        if (oet != null && oet.pS()) {
            super.IlO(tVVar, bwl);
            return;
        }
        if (tVVar instanceof kBB) {
            kBB kbb = (kBB) tVVar;
            if (kbb.zPa() != null) {
                kbb.zPa().IlO(this);
            }
        }
        if (bwl != null && bwl.EO()) {
            MY(bwl);
            this.tV = tVVar.EO();
        }
        super.IlO(tVVar, bwl);
    }

    public void MY() {
        bWL bwl = this.MY;
        if (bwl != null) {
            bwl.MY();
        }
    }

    public View getBackupContainerBackgroundView() {
        if (cL()) {
            return this.EO.getBackupContainerBackgroundView();
        }
        return null;
    }

    public FrameLayout getVideoFrameLayout() {
        if (cL()) {
            return this.EO.getVideoContainer();
        }
        return ((xF) this).hp;
    }

    public void MY(int i) {
        bWL bwl = this.MY;
        if (bwl != null) {
            bwl.MY(i);
        }
    }

    public boolean IlO(com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
        oeT oet = ((xF) this).rp;
        if ((oet instanceof vAh) && ((vAh) oet).dvD() && bwl.EO() && bwl.MY() == 1) {
            return false;
        }
        return super.IlO(bwl);
    }

    public void IlO(String str, JSONObject jSONObject) {
        super.IlO(str, jSONObject);
        bWL bwl = this.MY;
        if (bwl != null) {
            bwl.IlO(str, jSONObject);
        }
    }

    public void IlO(boolean z, String str) {
        bWL bwl = this.MY;
        if (bwl != null) {
            bwl.IlO(z, str);
        }
        setSoundMute(z);
    }

    public boolean IlO(JSONObject jSONObject) {
        Objects.toString(jSONObject);
        bWL bwl = this.MY;
        if (bwl != null) {
            return bwl.IlO(jSONObject);
        }
        return super.IlO(jSONObject);
    }

    public long EO() {
        bWL bwl = this.MY;
        if (bwl != null) {
            return bwl.EO();
        }
        return 0L;
    }

    public void IlO() {
        bWL bwl = this.MY;
        if (bwl != null) {
            bwl.IlO();
        }
    }

    public com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO EO(int i) {
        com.bytedance.sdk.openadsdk.activity.vCE vce;
        com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO ilOEO = super.EO(i);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.Cc;
        if (ilO.BO && (vce = ilO.ED) != null) {
            ilOEO.MY = vce.NV;
        }
        return ilOEO;
    }

    public void IlO(int i) {
        bWL bwl = this.MY;
        if (bwl != null) {
            bwl.IlO(i);
        }
    }

    public void IlO(int i, com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
        bWL bwl2 = this.MY;
        if (bwl2 != null) {
            bwl2.IlO(i, bwl);
        }
    }

    public void IlO(View view, int i, com.bytedance.sdk.component.adexpress.EO eo) {
        if (i != -1 && eo != null && i == 3) {
            vCE();
        } else {
            super.IlO(view, i, eo);
        }
    }

    public void IlO(int i, String str) {
        bWL bwl = this.MY;
        if (bwl != null) {
            bwl.IlO(i, str);
        }
    }
}
