package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.MY.DmF;
import com.bytedance.sdk.openadsdk.component.reward.view.lEW;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.kBB;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.utils.bWL;
import com.bytedance.sdk.openadsdk.utils.ea;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class tV extends IlO {
    public int Cc;
    private boolean vCE;

    public void EO(Activity activity) {
        super.EO(activity);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((IlO) this).EO;
        if (ilO == null || !MY(ilO.MY) || IlO(((IlO) this).EO.MY)) {
            return;
        }
        if (this.vCE) {
            this.vCE = false;
            OOq();
        } else if (((IlO) this).EO.lMM.nvX()) {
            OOq();
        }
    }

    public void IlO(Bundle bundle) {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019 */
    public void MY() {
        if (oeT.Cc(((IlO) this).EO.MY)) {
            ((IlO) this).EO.YA.IlO(null, TTAdDislikeToast.getSkipText());
        } else {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((IlO) this).EO;
            if (ilO.EO) {
                ((IlO) this).EO.YA.IlO(null, TTAdDislikeToast.getSkipText());
            } else {
                ilO.YA.IlO(null, "X");
            }
        }
        ((IlO) this).EO.YA.Cc(true);
    }

    public boolean a_() {
        return false;
    }

    public String b_() {
        return "fullscreen_interstitial_ad";
    }

    public void d_() {
    }

    private boolean IlO(oeT oet) {
        return oet == null || oet.La() == 100.0f;
    }

    public void c_() {
        if (((IlO) this).EO.MY.La() != 100.0f) {
            this.vCE = true;
        }
        vSq();
    }

    public tV(MY my, oeT oet, int i, int i2) {
        super(my, oet, i, i2);
    }

    private void Cc(int i) {
        ((IlO) this).EO.YA.IlO(null, new SpannableStringBuilder(String.format(pP.IlO(cl.IlO(), "tt_skip_ad_time_text"), Integer.valueOf(i))));
    }

    public void Bc() {
        oc();
        if (((vCE) this).lEW.vCE()) {
            ((IlO) this).EO.tl.NV();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040 */
    public boolean IlO(long j, boolean z) {
        Bc bc;
        if (((vCE) this).lEW.vCE()) {
            lEW lew = ((IlO) this).EO.tl;
            if (lew != null && lew.IlO() != null) {
                bc = ((IlO) this).EO.tl.IlO().getAdShowTime();
            } else {
                bc = new Bc();
            }
            com.bytedance.sdk.openadsdk.component.reward.MY.MY my = ((IlO) this).MY;
            if (my == null || !(my instanceof DmF)) {
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((IlO) this).EO;
                ilO.vAh.IlO(ilO.tl.MY(), bc);
            } else {
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = ((IlO) this).EO;
                if (!ilO2.Dxv) {
                    ilO2.vAh.IlO(((DmF) my).oc(), bc);
                } else {
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = ((IlO) this).EO;
                    ilO3.vAh.IlO(ilO3.tl.MY(), bc);
                }
            }
            HashMap map = new HashMap();
            lEW lew2 = ((IlO) this).EO.tl;
            if (lew2 != null) {
                map.put("dynamic_show_type", Integer.valueOf(lew2.DmF()));
                JSONObject jSONObjectIlO = ((IlO) this).EO.tl.IlO(null);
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
            ((IlO) this).EO.vAh.IlO(new com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.tV.3
                public boolean IlO;

                public void IlO(long j2, int i) {
                    if (this.IlO) {
                        return;
                    }
                    this.IlO = true;
                    ((IlO) tV.this).IlO.removeMessages(300);
                    tV.this.hp();
                    ((IlO) tV.this).EO.vAh.IlO(j2, j2);
                    ((IlO) tV.this).EO.tl.MY(true);
                    if (((IlO) tV.this).EO.MY.vAh() == 36) {
                        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = ((IlO) tV.this).EO;
                        if (ilO4.EO) {
                            ilO4.kBB.EO().tV();
                            ea.MY();
                        }
                    }
                    if (((IlO) tV.this).EO.MY.vAh() == 21 && !((IlO) tV.this).EO.MY.NV()) {
                        ((IlO) tV.this).EO.MY.MY(true);
                        ((IlO) tV.this).EO.DM.cl();
                    }
                    tV tVVar = tV.this;
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO5 = ((IlO) tVVar).EO;
                    if (ilO5.BO) {
                        MY.Cc ccMY = tVVar.MY(5);
                        ccMY.Cc = true;
                        tV.this.pP().IlO(tV.this, ccMY);
                        return;
                    }
                    if (ilO5.EO) {
                        if (ilO5.MY.FNH()) {
                            if (((IlO) tV.this).EO.tl.DmF() == 1) {
                                ((IlO) tV.this).EO.YA.EO();
                                return;
                            }
                            return;
                        } else {
                            tV.this.IlO(false, 5);
                            if (oeT.Cc(((IlO) tV.this).EO.MY)) {
                                return;
                            }
                            ((IlO) tV.this).EO.vAh.IlO("skip", true);
                            return;
                        }
                    }
                    if (oeT.Cc(ilO5.MY)) {
                        tV.this.OOq();
                        return;
                    }
                    lEW lew3 = ((IlO) tV.this).EO.tl;
                    if (lew3 == null || lew3.IlO() == null) {
                        return;
                    }
                    ((IlO) tV.this).EO.tl.IlO().setTime("0", 0, 0, false);
                    if (((IlO) tV.this).EO.tl.lEW()) {
                        ((IlO) tV.this).EO.YA.IlO("0", "X");
                        ((IlO) tV.this).EO.YA.Cc(true);
                        ((IlO) tV.this).EO.YA.EO();
                    }
                }

                public void MY(long j2, int i) {
                    ((IlO) tV.this).IlO.removeMessages(300);
                    es esVar = ((IlO) tV.this).EO.DM.ea;
                    if (esVar != null) {
                        esVar.NV();
                    }
                    if (((IlO) tV.this).EO.vAh.vCE()) {
                        tV.this.Cc();
                        return;
                    }
                    ((IlO) tV.this).EO.vAh.cL();
                    ((IlO) tV.this).EO.tl.IlO(true);
                    MY myPP = tV.this.pP();
                    tV tVVar = tV.this;
                    myPP.IlO(tVVar, tVVar.MY(3));
                }

                public void IlO() {
                    ((IlO) tV.this).IlO.removeMessages(300);
                    tV.this.hp();
                    MY myPP = tV.this.pP();
                    tV tVVar = tV.this;
                    myPP.IlO(tVVar, tVVar.MY(6));
                }

                public void IlO(long j2, long j3) {
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = ((IlO) tV.this).EO;
                    if (!ilO4.KC && ilO4.vAh.vCE()) {
                        ((IlO) tV.this).EO.vAh.xF();
                    }
                    if (((IlO) tV.this).EO.NV.get()) {
                        return;
                    }
                    ((IlO) tV.this).IlO.removeMessages(300);
                    if (j2 != ((IlO) tV.this).EO.vAh.rp()) {
                        tV.this.hp();
                    }
                    if (((IlO) tV.this).EO.vAh.vCE()) {
                        ((IlO) tV.this).EO.vAh.IlO(j2, j3);
                        tV tVVar = tV.this;
                        long j4 = j2 / 1000;
                        tVVar.Cc = (int) (((IlO) tVVar).EO.vAh.YA() - j4);
                        int i = (int) j4;
                        if ((((IlO) tV.this).EO.xF.get() || ((IlO) tV.this).EO.EV.get()) && ((IlO) tV.this).EO.vAh.vCE()) {
                            ((IlO) tV.this).EO.vAh.xF();
                        }
                        lEW lew3 = ((IlO) tV.this).EO.tl;
                        if (lew3 != null && lew3.IlO() != null) {
                            ((IlO) tV.this).EO.tl.IlO().setTime(String.valueOf(tV.this.Cc), i, 0, false);
                        }
                        tV.this.IlO((j2 * 1.0f) / j3);
                        if (((IlO) tV.this).EO.tl.lEW() || ((IlO) tV.this).EO.MY.pS()) {
                            tV.this.EO(i);
                            tV tVVar2 = tV.this;
                            if (tVVar2.Cc >= 0) {
                                ((IlO) tVVar2).EO.YA.tV(true);
                                tV tVVar3 = tV.this;
                                ((IlO) tVVar3).EO.YA.IlO(String.valueOf(tVVar3.Cc), null);
                            }
                        }
                    }
                }
            });
            return ((IlO) this).EO.vAh.IlO(j, z, map, ((IlO) this).MY);
        }
        Bc bc2 = new Bc();
        bc2.IlO(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my2 = ((IlO) this).MY;
        if (my2 != null && (my2 instanceof DmF)) {
            ((IlO) this).EO.vAh.IlO(((DmF) my2).oc(), bc2);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = ((IlO) this).EO;
            ilO4.vAh.IlO(ilO4.DM.vCE(), bc2);
        }
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO ilO5 = new com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.tV.4
            public boolean IlO;

            public void IlO(long j2, int i) {
                bWL bwl;
                if (this.IlO) {
                    return;
                }
                this.IlO = true;
                ((IlO) tV.this).IlO.removeMessages(300);
                tV.this.hp();
                ((IlO) tV.this).EO.vAh.IlO(j2, j2);
                ((IlO) tV.this).EO.es.set(true);
                if (((IlO) tV.this).EO.MY.SU()) {
                    ((IlO) tV.this).EO.MY.zLG(1);
                    ((IlO) tV.this).EO.DM.cl();
                }
                if (((IlO) tV.this).EO.MY.vAh() == 21 && !((IlO) tV.this).EO.MY.NV()) {
                    ((IlO) tV.this).EO.MY.MY(true);
                    ((IlO) tV.this).EO.DM.cl();
                }
                tV tVVar = tV.this;
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO6 = ((IlO) tVVar).EO;
                if (ilO6.BO) {
                    MY.Cc ccMY = tVVar.MY(5);
                    ccMY.Cc = true;
                    tV.this.pP().IlO(tV.this, ccMY);
                    return;
                }
                if (!ilO6.EO) {
                    if (ilO6.MY.FNH()) {
                        ((IlO) tV.this).EO.YA.EO();
                        return;
                    }
                    if (!oeT.Cc(((IlO) tV.this).EO.MY)) {
                        ((IlO) tV.this).EO.vAh.IlO("skip", true);
                    }
                    tV.this.OOq();
                    return;
                }
                if (ilO6.MY.FNH()) {
                    ((IlO) tV.this).EO.YA.EO();
                    return;
                }
                tV.this.IlO(false, 5);
                if (es.MY(((IlO) tV.this).EO.MY) && (bwl = ((IlO) tV.this).EO.ts) != null) {
                    bwl.IlO(0L);
                }
                if (oeT.Cc(((IlO) tV.this).EO.MY)) {
                    return;
                }
                ((IlO) tV.this).EO.vAh.IlO("skip", true);
            }

            public void MY(long j2, int i) {
                ((IlO) tV.this).IlO.removeMessages(300);
                es esVar = ((IlO) tV.this).EO.DM.ea;
                if (esVar != null) {
                    esVar.NV();
                }
                if (((IlO) tV.this).EO.vAh.vCE()) {
                    tV.this.Cc();
                    return;
                }
                ((IlO) tV.this).EO.vAh.cL();
                MY myPP = tV.this.pP();
                tV tVVar = tV.this;
                myPP.IlO(tVVar, tVVar.MY(3));
            }

            public void IlO() {
                ((IlO) tV.this).IlO.removeMessages(300);
                tV.this.hp();
                MY myPP = tV.this.pP();
                tV tVVar = tV.this;
                myPP.IlO(tVVar, tVVar.MY(6));
            }

            public void IlO(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO6 = ((IlO) tV.this).EO;
                if (!ilO6.KC && ilO6.vAh.vCE()) {
                    ((IlO) tV.this).EO.vAh.xF();
                }
                if (((IlO) tV.this).EO.NV.get()) {
                    return;
                }
                ((IlO) tV.this).IlO.removeMessages(300);
                if (j2 != ((IlO) tV.this).EO.vAh.rp()) {
                    tV.this.hp();
                }
                ((IlO) tV.this).EO.vAh.IlO(j2, j3);
                tV tVVar = tV.this;
                long j4 = j2 / 1000;
                tVVar.Cc = (int) (((IlO) tVVar).EO.vAh.YA() - j4);
                int i = (int) j4;
                if ((((IlO) tV.this).EO.xF.get() || ((IlO) tV.this).EO.EV.get()) && ((IlO) tV.this).EO.vAh.vCE()) {
                    ((IlO) tV.this).EO.vAh.xF();
                }
                tV.this.EO(i);
                tV.this.IlO((j2 * 1.0f) / j3);
                tV tVVar2 = tV.this;
                int i2 = tVVar2.Cc;
                if (i2 >= 0) {
                    ((IlO) tVVar2).EO.YA.IlO(String.valueOf(i2), null);
                }
            }
        };
        ((IlO) this).EO.vAh.IlO(ilO5);
        es esVar = ((IlO) this).EO.DM.ea;
        if (esVar != null) {
            esVar.IlO(ilO5);
        }
        return ((IlO) this).EO.vAh.IlO(j, z, null, ((IlO) this).MY);
    }

    private boolean MY(oeT oet) {
        if (oet == null) {
            return false;
        }
        return cl.tV().es(String.valueOf(((IlO) this).EO.vCE));
    }

    public void EO() {
        final View viewNV = ((IlO) this).EO.DM.NV();
        if (viewNV != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.tV.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/tV$1;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                    safedk_tV$1_onClick_fd99b4731188b73aed94158395314f13(view);
                }

                public void safedk_tV$1_onClick_fd99b4731188b73aed94158395314f13(View p0) {
                    if (((IlO) tV.this).EO.lMM.tl() && ((IlO) tV.this).EO.NV.get()) {
                        boolean zHp = ((IlO) tV.this).EO.nvX.hp();
                        ((IlO) tV.this).EO.lMM.vCE(zHp);
                        ((IlO) tV.this).EO.DM.Cc(8);
                        ((IlO) tV.this).EO.HSR.sendEmptyMessageDelayed(600, 5000L);
                        if (!oeT.EO(((IlO) tV.this).EO.MY)) {
                            return;
                        }
                        if (oeT.EO(((IlO) tV.this).EO.MY) && zHp) {
                            return;
                        }
                    }
                    boolean zCc = false;
                    if (((IlO) tV.this).EO.MY.pbX()) {
                        if (((IlO) tV.this).EO.MY.xJ()) {
                            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((IlO) tV.this).EO;
                            if (ilO.mmj != null) {
                                ilO.MY.zLG(2);
                                zCc = ((IlO) tV.this).EO.mmj.Cc();
                            }
                        } else if (((IlO) tV.this).EO.MY.lQ() == 0 && !((IlO) tV.this).EO.lMM.cl()) {
                            ((IlO) tV.this).EO.MY.zLG(11);
                            if (((IlO) tV.this).EO.lMM.tV()) {
                                ((IlO) tV.this).EO.MY.zLG(12);
                            }
                            try {
                                ((IlO) tV.this).EO.DM.cl();
                                zCc = true;
                            } catch (Exception unused) {
                            }
                        }
                    }
                    if (zCc) {
                        return;
                    }
                    ((IlO) tV.this).EO.lMM.OOq();
                    ((IlO) tV.this).EO.nvX.EV();
                    ((IlO) tV.this).EO.wPn.vCE();
                    tV.this.OOq();
                }
            };
            viewNV.setOnClickListener(onClickListener);
            viewNV.setTag(viewNV.getId(), onClickListener);
        }
        ((IlO) this).EO.YA.IlO(new com.bytedance.sdk.openadsdk.component.reward.top.MY() { // from class: com.bytedance.sdk.openadsdk.activity.tV.2
            public void IlO(View view) {
                if (OOq.lEW(((IlO) tV.this).EO.MY) && (OOq.cL(((IlO) tV.this).EO.MY) || ((IlO) tV.this).EO.NV.get())) {
                    if (((IlO) tV.this).EO.pP.IlO()) {
                        ((IlO) tV.this).EO.pP.IlO(5);
                        return;
                    } else {
                        ((IlO) tV.this).EO.lMM.lEW();
                        return;
                    }
                }
                if (OOq.cL(((IlO) tV.this).EO.MY) || (es.IlO(((IlO) tV.this).EO.MY) && !((IlO) tV.this).EO.zPa.get())) {
                    if (!OOq.lEW(((IlO) tV.this).EO.MY) && ((IlO) tV.this).EO.pP.IlO()) {
                        ((IlO) tV.this).EO.pP.IlO(4);
                    }
                    tV.this.OOq();
                    return;
                }
                if (((IlO) tV.this).EO.MY.ey()) {
                    if (((IlO) tV.this).EO.DM.EV() != null) {
                        ((IlO) tV.this).EO.MY.zLG(2);
                        ((IlO) tV.this).EO.DM.cl();
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((IlO) tV.this).EO;
                if (!ilO.EO && ilO.MY.pbX() && !((IlO) tV.this).EO.MY.xJ()) {
                    ((IlO) tV.this).EO.MY.zLG(13);
                    try {
                        ((IlO) tV.this).EO.DM.cl();
                        return;
                    } catch (Exception unused) {
                    }
                }
                ((IlO) tV.this).EO.vAh.oc();
                com.bytedance.sdk.openadsdk.tV.Cc.MY.ea.IlO ilO2 = new com.bytedance.sdk.openadsdk.tV.Cc.MY.ea.IlO();
                ilO2.MY(((IlO) tV.this).EO.vAh.EV());
                ilO2.tV(((IlO) tV.this).EO.vAh.kBB());
                ilO2.EO(((IlO) tV.this).EO.vAh.ea());
                ilO2.EO(3);
                ilO2.tV(((IlO) tV.this).EO.vAh.vAh());
                ilO2.IlO(((IlO) tV.this).EO.vAh.MY());
                com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(((IlO) tV.this).EO.vAh.Bc(), ilO2, ((IlO) tV.this).EO.vAh.Cc());
                kBB.EO(((IlO) tV.this).EO.vCE);
                ((IlO) tV.this).EO.vAh.IlO("skip", false);
                ((IlO) tV.this).EO.YA.tV(false);
                tV tVVar = tV.this;
                if (((IlO) tVVar).EO.EO) {
                    tVVar.IlO(true, 4);
                } else {
                    tVVar.OOq();
                }
                oeT oet = ((IlO) tV.this).EO.MY;
                if (oet != null && oet.QfH() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = ((IlO) tV.this).EO;
                    if (ilO3.vAh != null) {
                        ilO3.MY.QfH().IlO().vCE(((IlO) tV.this).EO.vAh.EV());
                        ((IlO) tV.this).EO.MY.QfH().IlO().Cc(((IlO) tV.this).EO.vAh.EV());
                    }
                }
                com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(((IlO) tV.this).EO.MY, 5);
            }

            public void EO(View view) {
                View view2 = viewNV;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            public void MY(View view) {
                tV tVVar = tV.this;
                ((IlO) tVVar).EO.vSq.IlO(((IlO) tVVar).MY);
            }

            public void IlO(View view, String str) {
                tV tVVar = tV.this;
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((IlO) tVVar).EO;
                ilO.uvo = !ilO.uvo;
                com.bytedance.sdk.openadsdk.component.reward.MY.MY my = ((IlO) tVVar).MY;
                if (my != null && my.tV() != null) {
                    ((IlO) tV.this).MY.tV().IlO(((IlO) tV.this).EO.uvo);
                }
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = ((IlO) tV.this).EO;
                ilO2.vAh.IlO(ilO2.uvo, str);
                if (!OOq.es(((IlO) tV.this).EO.MY) || ((IlO) tV.this).EO.NV.get()) {
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = ((IlO) tV.this).EO;
                    ilO3.lMM.Cc(ilO3.uvo);
                    oeT oet = ((IlO) tV.this).EO.MY;
                    if (oet == null || oet.QfH() == null || ((IlO) tV.this).EO.MY.QfH().IlO() == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = ((IlO) tV.this).EO;
                    if (ilO4.vAh != null) {
                        if (ilO4.uvo) {
                            ilO4.MY.QfH().IlO().lEW(((IlO) tV.this).EO.vAh.EV());
                        } else {
                            ilO4.MY.QfH().IlO().DmF(((IlO) tV.this).EO.vAh.EV());
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EO(int i) {
        int iIlO = ((IlO) this).EO.MY.IlO();
        if (!cl.tV().Cc(String.valueOf(((IlO) this).EO.vCE)) || (!oeT.Cc(((IlO) this).EO.MY) && !((IlO) this).EO.EO)) {
            if (i >= iIlO) {
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((IlO) this).EO;
                if (!ilO.ii) {
                    ilO.IlO(true);
                }
                MY();
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = ((IlO) this).EO;
        if (!ilO2.ii) {
            ilO2.IlO(true);
        }
        if (i <= iIlO) {
            Cc(iIlO - i);
            ((IlO) this).EO.YA.Cc(false);
        } else {
            MY();
        }
    }
}
