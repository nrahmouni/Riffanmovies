package com.bytedance.sdk.openadsdk.IlO.MY;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.zPa;
import com.bytedance.sdk.openadsdk.utils.zLG;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MY extends lEW implements com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.EO, com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.tV, com.bytedance.sdk.openadsdk.multipro.MY.IlO.IlO {
    private final com.bytedance.sdk.openadsdk.multipro.MY.IlO DmF;
    private boolean EV;
    private boolean NV;
    private long hp;
    private EO lEW;
    private AdSlot rp;

    public MY(@NonNull Context context, @NonNull oeT oet, int i, AdSlot adSlot) {
        super(context, oet, i, true);
        this.NV = false;
        this.EV = true;
        ((lEW) this).Cc = i;
        this.rp = adSlot;
        this.DmF = new com.bytedance.sdk.openadsdk.multipro.MY.IlO();
        IlO(((lEW) this).vCE);
        IlO("embeded_ad");
        ((lEW) this).tV.IlO(this);
    }

    public void g_() {
    }

    private void IlO(int i) {
        int iMY = cl.tV().MY(i);
        int iEO = xF.EO(cl.IlO());
        if (3 == iMY) {
            this.NV = false;
            this.EV = false;
        } else {
            if (1 == iMY && zLG.tV(iEO)) {
                this.NV = false;
            } else if (2 == iMY) {
                if (zLG.Cc(iEO) || zLG.tV(iEO) || zLG.vCE(iEO)) {
                    this.NV = false;
                }
            } else if (4 == iMY) {
                this.NV = true;
            } else if (5 == iMY && (zLG.tV(iEO) || zLG.vCE(iEO))) {
            }
            this.EV = true;
        }
        IlO ilO = ((lEW) this).tV;
        if (ilO != null) {
            ilO.IlO(this.NV);
        }
    }

    public View Cc() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce;
        oeT oet = ((lEW) this).MY;
        if (oet != null && ((lEW) this).EO != null) {
            if (oeT.Cc(oet)) {
                try {
                    vce = new com.bytedance.sdk.openadsdk.core.rp.MY.vCE(((lEW) this).EO, ((lEW) this).MY, ((lEW) this).IlO.IlO());
                    oeT oet2 = ((lEW) this).MY;
                    if (oet2 != null && oet2.xJ()) {
                        com.bytedance.sdk.openadsdk.core.EV.vCE vceIlO = vce.IlO(null);
                        IlO ilO = ((lEW) this).tV;
                        if (ilO != null) {
                            ilO.IlO(vceIlO);
                        }
                    }
                    ((lEW) this).IlO.IlO(vce.getNativeVideoController());
                    IlO ilO2 = ((lEW) this).tV;
                    if (ilO2 != null) {
                        ilO2.IlO(vce);
                    }
                    vce.setVideoAdClickListenerTTNativeAd(this);
                    vce.setAdCreativeClickListener(new com.bytedance.sdk.openadsdk.core.rp.MY.vCE.IlO() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.MY.1
                        public void IlO(View view, int i) {
                            zPa zpa = ((lEW) MY.this).IlO;
                            if (zpa != null) {
                                zpa.IlO(view, i);
                            }
                        }
                    });
                    vce.setControllerStatusCallBack(new com.bytedance.sdk.openadsdk.core.rp.MY.vCE.MY() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.MY.2
                        public void IlO(boolean z, long j, long j2, long j3, boolean z2) {
                            MY.this.DmF.IlO = z;
                            MY.this.DmF.Cc = j;
                            MY.this.DmF.vCE = j2;
                            MY.this.DmF.Bc = j3;
                            MY.this.DmF.tV = z2;
                        }
                    });
                    vce.setVideoAdLoadListener(this);
                    vce.setVideoAdInteractionListener(this);
                    if (5 == ((lEW) this).Cc) {
                        vce.setIsAutoPlay(this.NV ? this.rp.isAutoPlay() : this.EV);
                    } else {
                        vce.setIsAutoPlay(this.EV);
                    }
                    vce.IlO(cl.tV().MY(String.valueOf(((lEW) this).vCE)), "feedGetAdView");
                } catch (Exception e) {
                    ApmHelper.reportCustomError("", "getAdView null", e);
                    vce = null;
                }
            } else {
                vce = null;
            }
            if (oeT.Cc(((lEW) this).MY) && vce != null && vce.IlO(0L, true, false)) {
                return vce;
            }
            ApmHelper.reportCustomError(((lEW) this).MY.uI() + "," + vce, "getAdView null", new RuntimeException());
        }
        return null;
    }

    public void e_() {
        EO eo = this.lEW;
        if (eo != null) {
            eo.IlO(this);
        }
    }

    public void f_() {
        EO eo = this.lEW;
        if (eo != null) {
            eo.MY(this);
        }
    }

    public void h_() {
        EO eo = this.lEW;
        if (eo != null) {
            eo.EO(this);
        }
    }

    public void showPrivacyActivity() {
        IlO ilO = ((lEW) this).tV;
        if (ilO != null) {
            ilO.rp();
        }
    }

    public com.bytedance.sdk.openadsdk.multipro.MY.IlO vCE() {
        return this.DmF;
    }

    public MY(@NonNull Context context, @NonNull oeT oet, int i, AdSlot adSlot, IlO ilO, zPa zpa) {
        super(context, oet, i, false);
        this.NV = false;
        this.EV = true;
        ((lEW) this).tV = ilO;
        ((lEW) this).IlO = zpa;
        ((lEW) this).Cc = i;
        this.rp = adSlot;
        this.DmF = new com.bytedance.sdk.openadsdk.multipro.MY.IlO();
        IlO(((lEW) this).vCE);
        IlO("embeded_ad");
        ilO.IlO(this);
    }

    public void IlO(EO eo) {
        this.lEW = eo;
    }

    public void IlO(int i, int i2) {
        EO eo = this.lEW;
        if (eo != null) {
            eo.IlO(i, i2);
        }
    }

    public void IlO(long j, long j2) {
        this.hp = j;
    }

    public void IlO(String str) {
        super.IlO(str);
    }
}
