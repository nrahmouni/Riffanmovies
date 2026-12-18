package com.bytedance.sdk.openadsdk.component.reward.MY;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.model.zPa;
import com.bytedance.sdk.openadsdk.utils.zLG;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class lEW extends MY {
    private String cL;
    private com.bytedance.sdk.openadsdk.component.reward.view.Cc cl;
    private final int ea;
    private ViewGroup zPa;

    private void IlO(ImageView imageView) {
        List listHg;
        zPa zpa;
        oeT oet = ((IlO) this).MY;
        if (oet == null || (listHg = oet.Hg()) == null || listHg.size() <= 0 || (zpa = (zPa) listHg.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.DmF.tV.IlO((zPa) listHg.get(0)).EO(1).IlO(com.bytedance.sdk.openadsdk.DmF.EO.IlO(((IlO) this).MY, zpa.IlO(), imageView));
    }

    private void MY(oeT oet) {
        if (oet == null || this.cl == null) {
            return;
        }
        dY();
        IlO((ImageView) this.cl);
    }

    private void dY() {
        zPa zpa;
        List listHg = ((IlO) this).MY.Hg();
        if (listHg == null || listHg.size() <= 0 || (zpa = (zPa) listHg.get(0)) == null) {
            return;
        }
        try {
            int iMY = zpa.MY();
            int iEO = zpa.EO();
            if (iMY != 0 && iEO != 0) {
                this.cl.setRatio(iMY / iEO);
                return;
            }
            int i = this.ea;
            if (i == 33) {
                this.cl.setRatio(1.0f);
            } else if (i == 3) {
                this.cl.setRatio(1.91f);
            } else {
                this.cl.setRatio(0.56f);
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAD.RFTI", e.getMessage());
        }
    }

    private boolean lMM() {
        oeT oet = ((IlO) this).MY;
        return oet != null && oet.oc() == 2;
    }

    private void oc() {
        FrameLayout frameLayout = new FrameLayout(((IlO) this).IlO.BS);
        this.zPa = frameLayout;
        frameLayout.setId(com.bytedance.sdk.openadsdk.utils.zPa.hjY);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.zPa.setLayoutParams(layoutParams);
        View viewEV = ((IlO) this).IlO.DM.EV();
        if (viewEV != null) {
            layoutParams.bottomMargin = viewEV.getHeight();
        }
        com.bytedance.sdk.openadsdk.component.reward.view.Cc cc2 = new com.bytedance.sdk.openadsdk.component.reward.view.Cc(((IlO) this).IlO.BS);
        this.cl = cc2;
        cc2.setId(com.bytedance.sdk.openadsdk.utils.zPa.tN);
        FrameLayout.LayoutParams layoutParams2 = ((IlO) this).IlO.MY.BES() == 1 ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        this.cl.setLayoutParams(layoutParams2);
        this.zPa.addView(this.cl);
        vSq();
    }

    private void vSq() {
        if (this.zPa == null) {
            return;
        }
        IlO((View) this.cl);
    }

    public void Bc() {
        if (es.MY(((IlO) this).MY)) {
            ((IlO) this).vCE.MY(8);
        }
        ((IlO) this).lEW.EO(false);
        ((IlO) this).lEW.tV(false);
        if (((IlO) this).MY.oc() == 2) {
            ((IlO) this).lEW.IlO(false);
            ((IlO) this).vCE.Cc(8);
            return;
        }
        ((IlO) this).lEW.IlO(((IlO) this).MY.uF());
        if (((IlO) this).IlO.qvT) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 900;
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((IlO) this).IlO;
            int iYA = (int) (ilO.vAh.YA() * 1000.0d);
            ilO.DmF = iYA;
            messageObtain.arg1 = iYA;
            ((IlO) this).IlO.HSR.sendMessage(messageObtain);
        }
    }

    public lEW(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        super(ilO);
        this.cL = "fullscreen_interstitial_ad";
        this.ea = ((IlO) this).MY.uI();
    }

    private com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE EO(oeT oet) {
        if (oet.Jz() == 4) {
            return new com.bytedance.sdk.openadsdk.es.IlO.IlO.tV(cl.IlO(), oet, this.cL);
        }
        return null;
    }

    public boolean Cc() {
        if (!lMM() && !OOq.Bc(((IlO) this).MY)) {
            return false;
        }
        return true;
    }

    public boolean vCE() {
        return lMM();
    }

    public void IlO(View view) {
        if (view == null || ((IlO) this).IlO.BS == null || ((IlO) this).MY == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.MY.MY ilO = ((MY) this).rp;
        if (ilO == null) {
            Activity activity = ((IlO) this).IlO.BS;
            oeT oet = ((IlO) this).MY;
            String str = this.cL;
            ilO = new com.bytedance.sdk.openadsdk.core.MY.IlO(activity, oet, str, zLG.IlO(str));
            ilO.IlO(EO(((IlO) this).MY));
            HashMap map = new HashMap();
            if (OOq.cL(((IlO) this).MY)) {
                map.put("click_scence", 3);
            } else {
                map.put("click_scence", 1);
            }
            ilO.IlO(map);
        }
        Activity activity2 = ((IlO) this).IlO.BS;
        if (activity2 != null) {
            ilO.IlO(activity2);
        }
        view.setOnTouchListener(ilO);
        view.setOnClickListener(ilO);
    }

    public void IlO(FrameLayout frameLayout) {
        try {
            oc();
            MY(((IlO) this).MY);
            frameLayout.addView(this.zPa);
        } catch (Exception e) {
            Log.e("TTAD.RFTI", "bindAd: ", e);
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.component.reward.view.Bc bc) {
        if (es.MY(((IlO) this).MY)) {
            tV.IlO(bc, ((IlO) this).MY);
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((IlO) this).IlO;
            ilO.ts.IlO((long) (ilO.vAh.YA() * 1000.0d));
        } else {
            if (!es.tV(((IlO) this).MY) && !es.Cc(((IlO) this).MY)) {
                super.IlO(bc);
                return;
            }
            tV.MY(bc, ((IlO) this).MY);
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = ((IlO) this).IlO;
            ilO2.ts.IlO((long) (ilO2.vAh.YA() * 1000.0d));
        }
    }

    public static boolean IlO(oeT oet) {
        return !oeT.Cc(oet) && oet.La() == 100.0f;
    }
}
