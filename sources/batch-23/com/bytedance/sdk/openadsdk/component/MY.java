package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.lEW.DmF;
import com.bytedance.sdk.openadsdk.core.lEW.lEW;
import com.bytedance.sdk.openadsdk.core.lEW.xF;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class MY extends EO {
    private com.bytedance.sdk.openadsdk.component.DmF.MY bWL;
    private boolean ea;
    private final com.bytedance.sdk.openadsdk.component.vCE.MY hp;
    private com.bytedance.sdk.openadsdk.component.DmF.Bc zPa;

    public void Cc() {
        com.bytedance.sdk.openadsdk.component.DmF.MY my = this.bWL;
        if (my != null) {
            my.hp();
        }
    }

    public void EO() {
        super.EO();
        com.bytedance.sdk.openadsdk.component.DmF.MY my = this.bWL;
        if (my != null) {
            my.zPa();
        }
    }

    public void MY() {
        this.bWL.bWL();
    }

    public int tV() {
        return this.bWL.getDynamicShowType();
    }

    public MY(Activity activity, oeT oet, FrameLayout frameLayout, IlO ilO, int i, boolean z, com.bytedance.sdk.openadsdk.component.lEW.IlO ilO2, com.bytedance.sdk.openadsdk.component.vCE.MY my) {
        super(activity, oet, frameLayout, ilO, i, z, ilO2);
        this.hp = my;
    }

    public void IlO(ViewGroup viewGroup) {
        Pair pairIlO = com.bytedance.sdk.openadsdk.core.lEW.IlO.IlO.IlO(((EO) this).IlO.getWindow(), ((EO) this).Bc);
        com.bytedance.sdk.openadsdk.component.DmF.MY my = new com.bytedance.sdk.openadsdk.component.DmF.MY(((EO) this).IlO, ((EO) this).MY, new AdSlot.Builder().setCodeId(String.valueOf(((EO) this).MY.hFV())).setExpressViewAcceptedSize(((Float) pairIlO.first).floatValue(), ((Float) pairIlO.second).floatValue()).build(), "open_ad", ((EO) this).Cc, this.hp, ((EO) this).rp);
        this.bWL = my;
        my.setTopListener(((EO) this).Cc);
        this.bWL.setExpressVideoListenerProxy(((EO) this).Cc);
        this.bWL.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.MY.1
            public void onAdClicked() {
            }

            public void onAdDismissed() {
            }

            public void onAdShow(View view, int i) {
            }

            public void onRenderFail(View view, String str, int i) {
                ((EO) MY.this).Cc.tV();
            }

            public void onRenderSuccess(View view, float f, float f2) {
                if (MY.this.bWL.cL()) {
                    MY.this.ea = true;
                    if (MY.this.zPa != null) {
                        MY my2 = MY.this;
                        if (((EO) my2).tV == my2.zPa.getParent()) {
                            MY my3 = MY.this;
                            ((EO) my3).tV.removeView(my3.zPa);
                        }
                    }
                    MY my4 = MY.this;
                    MY.super.IlO(((EO) my4).tV);
                    MY.super.IlO();
                    MY.super.MY();
                    return;
                }
                if (((EO) MY.this).MY.mV()) {
                    ((EO) MY.this).Cc.EO();
                    return;
                }
                MY my5 = MY.this;
                if (!((EO) my5).EO) {
                    ((EO) my5).Cc.EO();
                } else if (!my5.IlO(my5.bWL.getVideoFrameLayout())) {
                    ((EO) MY.this).Cc.tV();
                } else {
                    MY.this.bWL.setVideoManager(MY.this.Bc());
                    ((EO) MY.this).Cc.EO();
                }
            }
        });
        ((EO) this).MY.rp(1);
        ((EO) this).tV.addView(this.bWL, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.DmF.Bc bc = new com.bytedance.sdk.openadsdk.component.DmF.Bc(((EO) this).IlO);
        this.zPa = bc;
        ((EO) this).tV.addView(bc);
        ((EO) this).DmF = this.zPa.getTopDislike();
        ((EO) this).NV = this.zPa.getTopSkip();
        ((EO) this).EV = this.zPa.getTopCountDown();
    }

    public void IlO() {
        DmF dmFIlO = com.bytedance.sdk.openadsdk.component.IlO.MY.IlO(((EO) this).MY, ((EO) this).IlO, ((EO) this).rp, this.bWL);
        dmFIlO.IlO(new com.bytedance.sdk.openadsdk.core.MY.MY.IlO() { // from class: com.bytedance.sdk.openadsdk.component.MY.2
            public void IlO(View view, int i) {
                ((EO) MY.this).Cc.Cc();
            }
        });
        this.bWL.setClickListener(dmFIlO);
        lEW lewMY = com.bytedance.sdk.openadsdk.component.IlO.MY.MY(((EO) this).MY, ((EO) this).IlO, ((EO) this).rp, this.bWL);
        this.bWL.setClickCreativeListener(lewMY);
        lewMY.IlO(new com.bytedance.sdk.openadsdk.core.MY.MY.IlO() { // from class: com.bytedance.sdk.openadsdk.component.MY.3
            public void IlO(View view, int i) {
                ((EO) MY.this).Cc.Cc();
            }
        });
        super.vCE();
        this.bWL.setBackupListener(new com.bytedance.sdk.component.adexpress.MY.EO() { // from class: com.bytedance.sdk.openadsdk.component.MY.4
            public boolean IlO(ViewGroup viewGroup, int i) {
                StringBuilder sb = new StringBuilder("isUseBackup() called with: view = [");
                sb.append(viewGroup);
                sb.append("], errCode = [");
                sb.append(i);
                sb.append("]");
                try {
                    ((xF) viewGroup).cl();
                    new com.bytedance.sdk.openadsdk.component.DmF.IlO(((EO) MY.this).IlO).IlO((xF) MY.this.bWL);
                    return true;
                } catch (Exception e) {
                    Log.e("AppOpenAdExpressManager", "", e);
                    return false;
                }
            }
        });
    }

    public void IlO(int i, boolean z) {
        super.IlO(i, z);
    }

    public JSONObject IlO(JSONObject jSONObject) {
        return this.bWL.IlO(jSONObject, ((EO) this).MY);
    }
}
