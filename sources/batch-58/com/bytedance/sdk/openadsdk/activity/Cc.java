package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.view.lEW;
import com.bytedance.sdk.openadsdk.core.AXM;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.kBB;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.ea;
import com.bytedance.sdk.openadsdk.utils.bWL;
import com.bytedance.sdk.openadsdk.utils.pP;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class Cc extends IlO {
    private static String bWL;
    private static String cL;
    private static String cl;
    private static String ea;
    private static String zPa;
    private int AXM;
    public int Bc;
    public int Cc;
    private String es;
    public int vCE;
    private String xF;

    public void EO() {
        final View viewNV = ((IlO) this).EO.DM.NV();
        if (viewNV != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.Cc.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/Cc$1;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                    safedk_Cc$1_onClick_275934f30d3b8370db3de07aa9f96e19(view);
                }

                public void safedk_Cc$1_onClick_275934f30d3b8370db3de07aa9f96e19(View p0) {
                    if (((IlO) Cc.this).EO.lMM.tl() && ((IlO) Cc.this).EO.NV.get()) {
                        boolean zHp = ((IlO) Cc.this).EO.nvX.hp();
                        ((IlO) Cc.this).EO.lMM.vCE(zHp);
                        ((IlO) Cc.this).EO.DM.Cc(8);
                        ((IlO) Cc.this).EO.HSR.sendEmptyMessageDelayed(600, 5000L);
                        if (!oeT.EO(((IlO) Cc.this).EO.MY)) {
                            return;
                        }
                        if (oeT.EO(((IlO) Cc.this).EO.MY) && zHp) {
                            return;
                        }
                    }
                    boolean zCc = false;
                    if (((IlO) Cc.this).EO.MY.pbX()) {
                        if (((IlO) Cc.this).EO.MY.xJ()) {
                            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((IlO) Cc.this).EO;
                            if (ilO.mmj != null) {
                                ilO.MY.zLG(2);
                                zCc = ((IlO) Cc.this).EO.mmj.Cc();
                            }
                        } else if (((IlO) Cc.this).EO.MY.lQ() == 0 && !((IlO) Cc.this).EO.lMM.cl()) {
                            ((IlO) Cc.this).EO.MY.zLG(11);
                            if (((IlO) Cc.this).EO.lMM.tV()) {
                                ((IlO) Cc.this).EO.MY.zLG(12);
                            }
                            try {
                                ((IlO) Cc.this).EO.DM.cl();
                                zCc = true;
                            } catch (Exception unused) {
                            }
                        }
                    }
                    if (zCc) {
                        return;
                    }
                    ((IlO) Cc.this).EO.lMM.OOq();
                    ((IlO) Cc.this).EO.nvX.EV();
                    ((IlO) Cc.this).EO.wPn.vCE();
                    if (OOq.tV(((IlO) Cc.this).EO.MY)) {
                        Cc.this.IlO(true, true, (Runnable) null);
                    } else {
                        Cc.this.OOq();
                    }
                }
            };
            viewNV.setOnClickListener(onClickListener);
            viewNV.setTag(viewNV.getId(), onClickListener);
        }
        ((IlO) this).EO.YA.IlO(new com.bytedance.sdk.openadsdk.component.reward.top.MY() { // from class: com.bytedance.sdk.openadsdk.activity.Cc.2
            public void IlO(View view) {
                if (((IlO) Cc.this).EO.MY.ey()) {
                    if (((IlO) Cc.this).EO.DM.EV() != null) {
                        ((IlO) Cc.this).EO.MY.zLG(2);
                        ((IlO) Cc.this).EO.DM.cl();
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((IlO) Cc.this).EO;
                if (!ilO.EO && ilO.MY.pbX() && !((IlO) Cc.this).EO.MY.xJ()) {
                    ((IlO) Cc.this).EO.MY.zLG(13);
                    try {
                        ((IlO) Cc.this).EO.DM.cl();
                        return;
                    } catch (Exception unused) {
                    }
                }
                Cc cc = Cc.this;
                cc.IlO(OOq.EO(((IlO) cc).EO.MY), false, (Runnable) null);
            }

            public void EO(View view) {
                View view2 = viewNV;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            public void MY(View view) {
                Cc cc = Cc.this;
                ((IlO) cc).EO.vSq.IlO(((IlO) cc).MY);
            }

            public void IlO(View view, String str) {
                com.bytedance.sdk.openadsdk.component.reward.MY.MY my = ((IlO) Cc.this).MY;
                if (my != null && my.tV() != null) {
                    ((IlO) Cc.this).MY.tV().IlO(((IlO) Cc.this).EO.uvo);
                }
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((IlO) Cc.this).EO;
                ilO.uvo = !ilO.uvo;
                StringBuilder sb = new StringBuilder("will set is Mute ");
                sb.append(((IlO) Cc.this).EO.uvo);
                sb.append(" mLastVolume=");
                sb.append(((IlO) Cc.this).EO.dY.IlO());
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = ((IlO) Cc.this).EO;
                ilO2.vAh.IlO(ilO2.uvo, str);
                if (!OOq.es(((IlO) Cc.this).EO.MY) || ((IlO) Cc.this).EO.NV.get()) {
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = ((IlO) Cc.this).EO;
                    ilO3.lMM.Cc(ilO3.uvo);
                    oeT oet = ((IlO) Cc.this).EO.MY;
                    if (oet == null || oet.QfH() == null || ((IlO) Cc.this).EO.MY.QfH().IlO() == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = ((IlO) Cc.this).EO;
                    if (ilO4.vAh != null) {
                        if (ilO4.uvo) {
                            ilO4.MY.QfH().IlO().lEW(((IlO) Cc.this).EO.vAh.EV());
                        } else {
                            ilO4.MY.QfH().IlO().DmF(((IlO) Cc.this).EO.vAh.EV());
                        }
                    }
                }
            }
        });
    }

    public void IlO(Bundle bundle) {
    }

    public void IlO(boolean z) {
    }

    public void MY() {
        ((IlO) this).EO.YA.IlO(null, TTAdDislikeToast.getSkipText());
        ((IlO) this).EO.YA.Cc(true);
    }

    public boolean a_() {
        return true;
    }

    public String b_() {
        return "rewarded_video";
    }

    public void d_() {
        EO(2);
    }

    public void vAh() {
        EO(0);
    }

    private JSONObject dY() {
        JSONObject jSONObject = new JSONObject();
        int iPP = (int) ((IlO) this).EO.vAh.pP();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("reward_name", ((IlO) this).EO.MY.OOq());
            jSONObject.put("reward_amount", ((IlO) this).EO.MY.wPn());
            jSONObject.put("network", xF.EO(((IlO) this).EO.gQ));
            jSONObject.put("sdk_version", "7.2.0.6");
            int iQuf = ((IlO) this).EO.MY.quf();
            String strEO = "unKnow";
            if (iQuf == 2) {
                strEO = zLG.MY();
            } else if (iQuf == 1) {
                strEO = zLG.EO();
            }
            jSONObject.put("user_agent", strEO);
            JSONObject jSONObjectDYs = ((IlO) this).EO.MY.DYs();
            jSONObjectDYs.put("gaid", com.bytedance.sdk.openadsdk.es.IlO.MY.IlO.IlO().MY());
            jSONObject.put("extra", jSONObjectDYs);
            jSONObject.put("media_extra", this.xF);
            jSONObject.put("video_duration", ((IlO) this).EO.MY.fdM().vCE());
            jSONObject.put("play_start_ts", this.vCE);
            jSONObject.put("play_end_ts", this.Cc);
            jSONObject.put("duration", iPP);
            jSONObject.put("user_id", this.es);
            jSONObject.put("trans_id", pP.IlO().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.RewardAdScene", "", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x008a */
    public void lMM() {
        ((IlO) this).EO.vAh.oc();
        ea.IlO ilO = new ea.IlO();
        ilO.MY(((IlO) this).EO.vAh.EV());
        ilO.tV(((IlO) this).EO.vAh.kBB());
        ilO.EO(((IlO) this).EO.vAh.ea());
        ilO.EO(3);
        ilO.tV(((IlO) this).EO.vAh.vAh());
        ilO.IlO(((IlO) this).EO.vAh.MY());
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(((IlO) this).EO.vAh.Bc(), ilO, ((IlO) this).EO.vAh.Cc());
        kBB.EO(((IlO) this).EO.vCE);
        ((IlO) this).EO.vAh.IlO("skip", false);
        if (((IlO) this).EO.EO) {
            IlO(true, 4);
            if (es.IlO(((IlO) this).EO.MY) && !((IlO) this).EO.zPa.get()) {
                OOq();
            }
        } else {
            OOq();
        }
        com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = ((IlO) this).EO.MY.QfH();
        if (ilOQfH != null) {
            com.bytedance.sdk.openadsdk.core.EV.tV tVVarIlO = ilOQfH.IlO();
            long jEV = ((IlO) this).EO.vAh.EV();
            tVVarIlO.vCE(jEV);
            tVVarIlO.Cc(jEV);
        }
        com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(((IlO) this).EO.MY, 5);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003e */
    public void bWL() {
        if (((vCE) this).lEW.EJ()) {
            int i = cl.tV().tl(String.valueOf(((IlO) this).EO.vCE)).vCE;
            boolean z = false;
            if (OOq.es(((IlO) this).EO.MY)) {
                if ((1.0d - (((double) this.Bc) / ((IlO) this).EO.vAh.YA())) * 100.0d >= i) {
                    z = true;
                }
            } else {
                boolean z2 = (1.0f - (((IlO) this).EO.pP.MY() / ((float) ((IlO) this).EO.MY.XvI()))) * 100.0f >= ((float) i);
                int iIlO = cl.tV().IlO(String.valueOf(((IlO) this).EO.vCE));
                if (iIlO == 0) {
                    boolean zVCE = ((IlO) this).EO.lMM.rp().vCE();
                    if (((IlO) this).EO.pP.EO()) {
                        zVCE = true;
                    }
                    if (z2 && zVCE) {
                        z = true;
                    }
                } else if (iIlO == 1) {
                    z = z2;
                }
            }
            if (z) {
                vAh();
            }
        }
    }

    public Cc(MY my, oeT oet, int i, int i2) {
        super(my, oet, i, i2);
        this.AXM = -1;
    }

    public void Bc() {
        oc();
        if (((vCE) this).lEW.vCE()) {
            ((IlO) this).EO.tl.NV();
        }
    }

    public void MY(long j, long j2) {
        if (j2 <= 0) {
            return;
        }
        if (this.AXM == -1) {
            this.AXM = Math.min(100, ((vCE) this).lEW.vSq());
        }
        if (((j / 1000.0f) / j2) * 100.0f >= this.AXM) {
            vAh();
        }
    }

    public void c_() {
        vSq();
    }

    public void rp() {
        vAh();
    }

    public void IlO(Activity activity, MY.Cc cc) {
        super.IlO(activity, cc);
        if (activity.isFinishing()) {
            return;
        }
        Intent intent = activity.getIntent();
        this.xF = intent.getStringExtra("media_extra");
        this.es = intent.getStringExtra("user_id");
        try {
            if (cl == null) {
                cl = com.bytedance.sdk.component.utils.pP.IlO(((IlO) this).EO.gQ, "tt_reward_msg");
                bWL = com.bytedance.sdk.component.utils.pP.IlO(((IlO) this).EO.gQ, "tt_msgPlayable");
                zPa = com.bytedance.sdk.component.utils.pP.IlO(((IlO) this).EO.gQ, "tt_negtiveBtnBtnText");
                cL = com.bytedance.sdk.component.utils.pP.IlO(((IlO) this).EO.gQ, "tt_postiveBtnText");
                ea = com.bytedance.sdk.component.utils.pP.IlO(((IlO) this).EO.gQ, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAD.RewardAdScene", th.getMessage());
        }
        MY myPP = pP();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((IlO) this).EO;
        if (ilO == null || myPP == null) {
            return;
        }
        ilO.PTq = myPP.MY;
    }

    public void EO(final int i) {
        if (pP().EV().getBoolean("reward_verify", false) || pP().ea() || pP().EV().getBoolean("user_has_give_up_reward", false)) {
            return;
        }
        pP().EV().putBoolean("reward_verify", true);
        if (cl.tV().ea(String.valueOf(((IlO) this).EO.vCE))) {
            IlO(true, ((IlO) this).EO.MY.wPn(), ((IlO) this).EO.MY.OOq(), 0, "", i);
        } else {
            cl.EO().IlO(dY(), new com.bytedance.sdk.openadsdk.core.xF.MY() { // from class: com.bytedance.sdk.openadsdk.activity.Cc.6
                public void IlO(int i2, String str) {
                    Cc.this.IlO(false, 0, "", i2, str, i);
                }

                public void IlO(AXM.MY my) {
                    boolean z = my.MY;
                    Cc.this.IlO(my.MY, my.EO.IlO(), my.EO.MY(), 0, "", i);
                }
            });
        }
    }

    public void IlO(int i) {
        if (i == 10000) {
            vAh();
        }
    }

    public boolean IlO(long j, boolean z) {
        Bc bc;
        if (((vCE) this).lEW.vCE()) {
            lEW lew = ((IlO) this).EO.tl;
            if (lew != null && lew.IlO() != null) {
                bc = ((IlO) this).EO.tl.IlO().getAdShowTime();
            } else {
                bc = new Bc();
            }
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((IlO) this).EO;
            ilO.vAh.IlO(ilO.tl.MY(), bc);
            HashMap map = new HashMap();
            lEW lew2 = ((IlO) this).EO.tl;
            if (lew2 != null) {
                map.put("dynamic_show_type", Integer.valueOf(lew2.DmF()));
                JSONObject jSONObjectIlO = ((IlO) this).EO.tl.IlO((JSONObject) null);
                if (jSONObjectIlO != null) {
                    Iterator<String> itKeys = jSONObjectIlO.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        try {
                            map.put(next, jSONObjectIlO.get(next));
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
            ((IlO) this).EO.vAh.IlO(new com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.Cc.3
                public boolean IlO;

                public void IlO(long j2, int i) {
                    if (this.IlO) {
                        return;
                    }
                    this.IlO = true;
                    ((IlO) Cc.this).IlO.removeMessages(300);
                    Cc.this.hp();
                    ((IlO) Cc.this).EO.vAh.IlO(j2, j2);
                    ((IlO) Cc.this).EO.tl.MY(true);
                    if (((IlO) Cc.this).EO.MY.vAh() == 36) {
                        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = ((IlO) Cc.this).EO;
                        if (ilO2.EO) {
                            ilO2.kBB.EO().tV();
                            com.bytedance.sdk.openadsdk.utils.ea.MY();
                        }
                    }
                    if (((IlO) Cc.this).EO.MY.vAh() == 21 && !((IlO) Cc.this).EO.MY.NV()) {
                        ((IlO) Cc.this).EO.MY.MY(true);
                        ((IlO) Cc.this).EO.DM.cl();
                    }
                    Cc cc = Cc.this;
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = ((IlO) cc).EO;
                    if (ilO3.BO) {
                        MY myPP = cc.pP();
                        Cc cc2 = Cc.this;
                        myPP.IlO(cc2, cc2.MY(5));
                    } else if (ilO3.EO) {
                        if (!ilO3.MY.FNH()) {
                            Cc.this.IlO(false, 5);
                            if (!oeT.Cc(((IlO) Cc.this).EO.MY)) {
                                ((IlO) Cc.this).EO.vAh.IlO("skip", true);
                            }
                        } else if (((IlO) Cc.this).EO.tl.DmF() == 1) {
                            ((IlO) Cc.this).EO.YA.EO();
                        }
                    } else if (!ilO3.MY.FNH()) {
                        if (!oeT.Cc(((IlO) Cc.this).EO.MY)) {
                            ((IlO) Cc.this).EO.vAh.IlO("skip", true);
                        }
                        Cc.this.OOq();
                    } else if (((IlO) Cc.this).EO.tl.DmF() == 1) {
                        ((IlO) Cc.this).EO.YA.EO();
                    }
                    Cc.this.Cc = (int) (System.currentTimeMillis() / 1000);
                    Cc cc3 = Cc.this;
                    if (((IlO) cc3).EO.BO) {
                        return;
                    }
                    cc3.vAh();
                }

                public void MY(long j2, int i) {
                    ((IlO) Cc.this).IlO.removeMessages(300);
                    es esVar = ((IlO) Cc.this).EO.DM.ea;
                    if (esVar != null) {
                        esVar.NV();
                    }
                    if (((IlO) Cc.this).EO.vAh.vCE()) {
                        Cc.this.Cc();
                        return;
                    }
                    Cc.this.vAh();
                    ((IlO) Cc.this).EO.vAh.cL();
                    ((IlO) Cc.this).EO.tl.IlO(true);
                    MY myPP = Cc.this.pP();
                    Cc cc = Cc.this;
                    myPP.IlO(cc, cc.MY(3));
                }

                public void IlO() {
                    ((IlO) Cc.this).IlO.removeMessages(300);
                    Cc.this.hp();
                    Cc.this.vAh();
                    MY myPP = Cc.this.pP();
                    Cc cc = Cc.this;
                    myPP.IlO(cc, cc.MY(6));
                }

                public void IlO(long j2, long j3) {
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = ((IlO) Cc.this).EO;
                    if (!ilO2.KC && ilO2.vAh.vCE()) {
                        ((IlO) Cc.this).EO.vAh.xF();
                    }
                    if (((IlO) Cc.this).EO.NV.get()) {
                        return;
                    }
                    ((IlO) Cc.this).IlO.removeMessages(300);
                    if (j2 != ((IlO) Cc.this).EO.vAh.rp()) {
                        Cc.this.hp();
                    }
                    if (((IlO) Cc.this).EO.vAh.vCE()) {
                        ((IlO) Cc.this).EO.vAh.IlO(j2, j3);
                        int iMY = ((vCE) Cc.this).lEW.MY();
                        boolean z2 = ((IlO) Cc.this).EO.tl.lEW() && iMY != -1 && iMY >= 0;
                        Cc cc = Cc.this;
                        long j4 = j2 / 1000;
                        cc.Bc = (int) (((IlO) cc).EO.vAh.YA() - j4);
                        int i = (int) j4;
                        if ((((IlO) Cc.this).EO.xF.get() || ((IlO) Cc.this).EO.EV.get()) && ((IlO) Cc.this).EO.vAh.vCE()) {
                            ((IlO) Cc.this).EO.vAh.xF();
                        }
                        Cc cc2 = Cc.this;
                        int i2 = cc2.Bc;
                        if (i2 >= 0) {
                            ((IlO) cc2).EO.YA.IlO(String.valueOf(i2), null);
                        }
                        ((IlO) Cc.this).EO.DM.tV(i);
                        Cc.this.IlO(j2, j3);
                        lEW lew3 = ((IlO) Cc.this).EO.tl;
                        if (lew3 != null && lew3.IlO() != null) {
                            ((IlO) Cc.this).EO.tl.IlO().setTime(String.valueOf(Cc.this.Bc), i, 0, false);
                        }
                        Cc.this.IlO((j2 * 1.0f) / j3);
                        Cc cc3 = Cc.this;
                        if (cc3.Bc > 0) {
                            if (z2 && i >= iMY && ((IlO) cc3).EO.MY.vAh() != 5) {
                                ((IlO) Cc.this).EO.IlO(true);
                                Cc cc4 = Cc.this;
                                ((IlO) cc4).EO.YA.IlO(String.valueOf(cc4.Bc), TTAdDislikeToast.getSkipText());
                                ((IlO) Cc.this).EO.YA.Cc(true);
                                return;
                            }
                            Cc cc5 = Cc.this;
                            ((IlO) cc5).EO.YA.IlO(String.valueOf(cc5.Bc), null);
                        }
                    }
                }
            });
            boolean zIlO = ((IlO) this).EO.vAh.IlO(j, z, map, ((IlO) this).MY);
            if (zIlO && !z) {
                this.vCE = (int) (System.currentTimeMillis() / 1000);
            }
            return zIlO;
        }
        Bc bc2 = new Bc();
        bc2.IlO(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = ((IlO) this).EO;
        ilO2.vAh.IlO(ilO2.DM.vCE(), bc2);
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO ilO3 = new com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.Cc.4
            public boolean IlO;

            public void IlO(long j2, int i) {
                bWL bwl;
                if (this.IlO) {
                    return;
                }
                this.IlO = true;
                ((IlO) Cc.this).IlO.removeMessages(300);
                Cc.this.hp();
                Cc cc = Cc.this;
                if (!((IlO) cc).EO.BO) {
                    cc.vAh();
                }
                ((IlO) Cc.this).EO.vAh.IlO(j2, j2);
                ((IlO) Cc.this).EO.es.set(true);
                if (((IlO) Cc.this).EO.MY.SU()) {
                    ((IlO) Cc.this).EO.MY.zLG(1);
                    ((IlO) Cc.this).EO.DM.cl();
                }
                if (((IlO) Cc.this).EO.MY.vAh() == 21 && !((IlO) Cc.this).EO.MY.NV()) {
                    ((IlO) Cc.this).EO.MY.MY(true);
                    ((IlO) Cc.this).EO.DM.cl();
                }
                Cc.this.Cc = (int) (System.currentTimeMillis() / 1000);
                Cc cc2 = Cc.this;
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = ((IlO) cc2).EO;
                if (ilO4.BO) {
                    MY.Cc ccMY = cc2.MY(5);
                    ccMY.Cc = true;
                    Cc.this.pP().IlO(Cc.this, ccMY);
                    return;
                }
                if (es.tV(ilO4.MY) || es.MY(((IlO) Cc.this).EO.MY) || es.Cc(((IlO) Cc.this).EO.MY)) {
                    Cc.this.IlO(false, 5);
                    if (!es.MY(((IlO) Cc.this).EO.MY) || (bwl = ((IlO) Cc.this).EO.ts) == null) {
                        return;
                    }
                    bwl.IlO(0L);
                    return;
                }
                if (es.IlO(((IlO) Cc.this).EO.MY) && !((IlO) Cc.this).EO.zPa.get()) {
                    ((IlO) Cc.this).EO.IlO(true);
                    ((IlO) Cc.this).EO.YA.Cc(true);
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO5 = ((IlO) Cc.this).EO;
                if (!ilO5.EO) {
                    if (ilO5.MY.FNH()) {
                        ((IlO) Cc.this).EO.YA.EO();
                        return;
                    }
                    if (!oeT.Cc(((IlO) Cc.this).EO.MY)) {
                        ((IlO) Cc.this).EO.vAh.IlO("skip", true);
                    }
                    Cc.this.OOq();
                    return;
                }
                if (ilO5.MY.FNH()) {
                    ((IlO) Cc.this).EO.YA.EO();
                    return;
                }
                Cc.this.IlO(false, 5);
                if (oeT.Cc(((IlO) Cc.this).EO.MY)) {
                    return;
                }
                ((IlO) Cc.this).EO.vAh.IlO("skip", true);
            }

            public void MY(long j2, int i) {
                ((IlO) Cc.this).IlO.removeMessages(300);
                es esVar = ((IlO) Cc.this).EO.DM.ea;
                if (esVar != null) {
                    esVar.NV();
                }
                if (((IlO) Cc.this).EO.vAh.vCE()) {
                    Cc.this.Cc();
                    return;
                }
                ((IlO) Cc.this).EO.vAh.cL();
                Cc.this.vAh();
                MY myPP = Cc.this.pP();
                Cc cc = Cc.this;
                myPP.IlO(cc, cc.MY(3));
            }

            public void IlO() {
                ((IlO) Cc.this).IlO.removeMessages(300);
                Cc.this.hp();
                Cc.this.vAh();
                MY myPP = Cc.this.pP();
                Cc cc = Cc.this;
                myPP.IlO(cc, cc.MY(6));
            }

            public void IlO(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = ((IlO) Cc.this).EO;
                if (!ilO4.KC && ilO4.vAh.vCE()) {
                    ((IlO) Cc.this).EO.vAh.xF();
                }
                if (((IlO) Cc.this).EO.NV.get()) {
                    return;
                }
                ((IlO) Cc.this).IlO.removeMessages(300);
                if (j2 != ((IlO) Cc.this).EO.vAh.rp()) {
                    Cc.this.hp();
                }
                ((IlO) Cc.this).EO.vAh.IlO(j2, j3);
                Cc cc = Cc.this;
                long j4 = j2 / 1000;
                double d = j4;
                cc.Bc = (int) (((IlO) cc).EO.vAh.YA() - d);
                Cc cc2 = Cc.this;
                int i = cc2.Bc;
                if (i >= 0) {
                    ((IlO) cc2).EO.YA.IlO(String.valueOf(i), null);
                }
                Cc cc3 = Cc.this;
                cc3.Bc = (int) (((IlO) cc3).EO.vAh.YA() - d);
                int i2 = (int) j4;
                int iMY = ((vCE) Cc.this).lEW.MY();
                boolean z2 = iMY >= 0;
                if ((((IlO) Cc.this).EO.xF.get() || ((IlO) Cc.this).EO.EV.get()) && ((IlO) Cc.this).EO.vAh.vCE()) {
                    ((IlO) Cc.this).EO.vAh.xF();
                }
                ((IlO) Cc.this).EO.DM.tV(i2);
                Cc.this.IlO(j2, j3);
                Cc.this.IlO((j2 * 1.0f) / j3);
                Cc cc4 = Cc.this;
                if (cc4.Bc > 0) {
                    ((IlO) cc4).EO.YA.tV(true);
                    if (z2 && i2 >= iMY) {
                        ((IlO) Cc.this).EO.IlO(true);
                        Cc cc5 = Cc.this;
                        ((IlO) cc5).EO.YA.IlO(String.valueOf(cc5.Bc), TTAdDislikeToast.getSkipText());
                        ((IlO) Cc.this).EO.YA.Cc(true);
                        return;
                    }
                    Cc cc6 = Cc.this;
                    ((IlO) cc6).EO.YA.IlO(String.valueOf(cc6.Bc), null);
                }
            }
        };
        ((IlO) this).EO.vAh.IlO(ilO3);
        es esVar = ((IlO) this).EO.DM.ea;
        if (esVar != null) {
            esVar.IlO(ilO3);
        }
        boolean zIlO2 = ((IlO) this).EO.vAh.IlO(j, z, null, ((IlO) this).MY);
        if (zIlO2 && !z) {
            this.vCE = (int) (System.currentTimeMillis() / 1000);
        }
        return zIlO2;
    }

    public void IlO(long j, long j2) {
        if (((IlO) this).EO.BO) {
            return;
        }
        oeT oet = ((vCE) this).lEW;
        if (oet != null && oet.vSq() >= 0 && ((vCE) this).lEW.EO() >= 0) {
            MY(j, ((vCE) this).lEW.EO());
            return;
        }
        if (j2 <= 0) {
            return;
        }
        long j3 = j + (((long) ((IlO) this).EO.Ea) * 1000);
        if (this.AXM == -1) {
            this.AXM = cl.tV().tl(String.valueOf(((IlO) this).EO.vCE)).vCE;
        }
        if (j2 >= 30000 && j3 >= 27000) {
            vAh();
        } else if ((j3 * 100) / j2 >= this.AXM) {
            vAh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean IlO(final boolean z, boolean z2, final Runnable runnable) {
        if (!z2 && pP().EV().getBoolean("user_has_give_up_reward", false) && (OOq.lEW(((IlO) this).EO.MY) || runnable != null)) {
            if (runnable == null) {
                lMM();
            }
            return false;
        }
        if (!cl.tV().Bc(String.valueOf(((IlO) this).EO.vCE))) {
            if (runnable == null) {
                if (z) {
                    OOq();
                    return false;
                }
                lMM();
            }
            return false;
        }
        if (pP().EV().getBoolean("reward_verify", false)) {
            if (runnable == null) {
                if (OOq.lEW(((IlO) this).EO.MY)) {
                    lMM();
                    return false;
                }
                if (z) {
                    OOq();
                    return false;
                }
                lMM();
            }
            return false;
        }
        ((IlO) this).EO.xF.set(true);
        ((IlO) this).EO.vAh.xF();
        if (z) {
            ((IlO) this).EO.pP.bWL();
        }
        final com.bytedance.sdk.openadsdk.core.widget.MY my = new com.bytedance.sdk.openadsdk.core.widget.MY(tl());
        ((IlO) this).MY.hp = my;
        if (z) {
            my.IlO(bWL).MY(ea).EO(zPa);
        } else {
            my.IlO(cl).MY(cL).EO(zPa);
        }
        ((IlO) this).MY.hp.IlO(new com.bytedance.sdk.openadsdk.core.widget.MY.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.Cc.5
            public void IlO() {
                ((IlO) Cc.this).EO.vAh.es();
                if (z) {
                    ((IlO) Cc.this).EO.pP.Cc(1000);
                }
                my.dismiss();
                ((IlO) Cc.this).EO.xF.set(false);
            }

            public void MY() {
                my.dismiss();
                Cc.this.pP().EV().putBoolean("user_has_give_up_reward", true);
                ((IlO) Cc.this).EO.xF.set(false);
                ((IlO) Cc.this).EO.pP.vCE(Integer.MAX_VALUE);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                if (!z) {
                    Cc.this.lMM();
                    return;
                }
                if (OOq.lEW(((IlO) Cc.this).EO.MY)) {
                    if (((IlO) Cc.this).EO.pP.IlO()) {
                        ((IlO) Cc.this).EO.pP.IlO(5);
                        return;
                    } else {
                        Cc.this.lMM();
                        return;
                    }
                }
                ((IlO) Cc.this).EO.wPn.vCE();
                if (((IlO) Cc.this).EO.pP.IlO()) {
                    ((IlO) Cc.this).EO.pP.IlO(4);
                }
                Cc.this.OOq();
            }
        }).show();
        return true;
    }

    public void IlO(final String str, final JSONObject jSONObject) {
        if ("skipToNextAd".equals(str) && ((IlO) this).EO.ED != null && pP().lEW() == null && IlO(OOq.EO(((IlO) this).EO.MY), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.Cc.7
            @Override // java.lang.Runnable
            public void run() {
                Cc.super.IlO(str, jSONObject);
            }
        })) {
            return;
        }
        super.IlO(str, jSONObject);
    }
}
