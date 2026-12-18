package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.EV;
import com.bytedance.sdk.openadsdk.core.AXM;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.kBB;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.ea;
import com.bytedance.sdk.openadsdk.utils.bWL;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private static String cL;
    private static String cl;
    private static String ea;
    private static String es;
    private static com.bytedance.sdk.openadsdk.IlO.Cc.IlO oeT;
    private static String zPa;
    private String AXM;
    public com.bytedance.sdk.openadsdk.IlO.Cc.IlO bWL;
    public int hp;
    private boolean pP;
    public int rp;
    private String xF;
    private final AtomicBoolean vAh = new AtomicBoolean(false);
    private int kBB = -1;

    public void IlO(String str, JSONObject jSONObject) {
    }

    public void d_() {
        EO(2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.bytedance.sdk", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO;
        oeT oet;
        super.onCreate(bundle);
        try {
            if (ea == null) {
                ea = pP.IlO(this, "tt_reward_msg");
                zPa = pP.IlO(this, "tt_msgPlayable");
                cl = pP.IlO(this, "tt_negtiveBtnBtnText");
                cL = pP.IlO(this, "tt_postiveBtnText");
                es = pP.IlO(this, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAD.RVA", th.getMessage());
        }
        if (bundle == null || (ilO = ((TTBaseVideoActivity) this).MY) == null || (oet = ilO.MY) == null || !oet.AXI()) {
            return;
        }
        this.vAh.set(true);
    }

    public void vAh() {
        EO(0);
    }

    public boolean xF() {
        return true;
    }

    private void OOq() {
        EV ev;
        if (((TTBaseVideoActivity) this).lEW) {
            return;
        }
        ((TTBaseVideoActivity) this).lEW = true;
        com.bytedance.sdk.component.utils.oeT.IlO("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
        if (ilO != null && (ev = ilO.PTq) != null) {
            ev.tV();
        }
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdClose");
            return;
        }
        com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilO2 = this.bWL;
        if (ilO2 != null) {
            ilO2.MY();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x00a1 */
    public void kBB() {
        com.bytedance.sdk.openadsdk.component.reward.view.MY myIlO;
        ea.IlO ilO = new ea.IlO();
        ilO.MY(((TTBaseVideoActivity) this).MY.vAh.EV());
        ilO.tV(((TTBaseVideoActivity) this).MY.vAh.kBB());
        ilO.EO(((TTBaseVideoActivity) this).MY.vAh.ea());
        ilO.EO(3);
        ilO.tV(((TTBaseVideoActivity) this).MY.vAh.vAh());
        ilO.IlO(((TTBaseVideoActivity) this).MY.vAh.MY());
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(((TTBaseVideoActivity) this).MY.vAh.Bc(), ilO, ((TTBaseVideoActivity) this).MY.vAh.Cc());
        kBB.EO(((TTBaseVideoActivity) this).MY.vCE);
        ((TTBaseVideoActivity) this).MY.vAh.IlO("skip", false);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = ((TTBaseVideoActivity) this).MY;
        if (ilO2.EO) {
            if (es.EO(ilO2.MY) && (myIlO = ((TTBaseVideoActivity) this).MY.tl.IlO()) != null && myIlO.tV == 0) {
                finish();
            } else {
                IlO(true, 4);
            }
            if (es.IlO(((TTBaseVideoActivity) this).MY.MY) && !((TTBaseVideoActivity) this).MY.zPa.get()) {
                finish();
            }
        } else {
            finish();
        }
        com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = ((TTBaseVideoActivity) this).MY.MY.QfH();
        if (ilOQfH != null) {
            com.bytedance.sdk.openadsdk.core.EV.tV tVVarIlO = ilOQfH.IlO();
            long jEV = ((TTBaseVideoActivity) this).MY.vAh.EV();
            tVVarIlO.vCE(jEV);
            tVVarIlO.Cc(jEV);
        }
        com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(((TTBaseVideoActivity) this).MY.MY, 5);
    }

    private JSONObject tl() {
        JSONObject jSONObject = new JSONObject();
        int iPP = (int) ((TTBaseVideoActivity) this).MY.vAh.pP();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("reward_name", ((TTBaseVideoActivity) this).MY.MY.OOq());
            jSONObject.put("reward_amount", ((TTBaseVideoActivity) this).MY.MY.wPn());
            jSONObject.put("network", xF.EO(getApplicationContext()));
            jSONObject.put("sdk_version", "7.2.0.6");
            int iQuf = ((TTBaseVideoActivity) this).MY.MY.quf();
            String strEO = "unKnow";
            if (iQuf == 2) {
                strEO = zLG.MY();
            } else if (iQuf == 1) {
                strEO = zLG.EO();
            }
            jSONObject.put("user_agent", strEO);
            JSONObject jSONObjectDYs = ((TTBaseVideoActivity) this).MY.MY.DYs();
            jSONObjectDYs.put("gaid", com.bytedance.sdk.openadsdk.es.IlO.MY.IlO.IlO().MY());
            jSONObject.put("extra", jSONObjectDYs);
            jSONObject.put("media_extra", this.xF);
            jSONObject.put("video_duration", ((TTBaseVideoActivity) this).MY.MY.fdM().vCE());
            jSONObject.put("play_start_ts", this.rp);
            jSONObject.put("play_end_ts", this.hp);
            jSONObject.put("duration", iPP);
            jSONObject.put("user_id", this.AXM);
            jSONObject.put("trans_id", com.bytedance.sdk.openadsdk.utils.pP.IlO().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.RVA", "", th);
            return null;
        }
    }

    public void Cc() {
        ((TTBaseVideoActivity) this).MY.YA.IlO(null, TTAdDislikeToast.getSkipText());
        ((TTBaseVideoActivity) this).MY.YA.Cc(true);
    }

    public void EO(final int i) {
        if (this.vAh.get() || this.pP) {
            return;
        }
        this.vAh.set(true);
        EV ev = ((TTBaseVideoActivity) this).MY.PTq;
        if (ev != null) {
            ev.EO();
        }
        if (cl.tV().ea(String.valueOf(((TTBaseVideoActivity) this).MY.vCE))) {
            IlO(true, ((TTBaseVideoActivity) this).MY.MY.wPn(), ((TTBaseVideoActivity) this).MY.MY.OOq(), 0, "", i);
        } else {
            cl.EO().IlO(tl(), new com.bytedance.sdk.openadsdk.core.xF.MY() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.9
                @Override // com.bytedance.sdk.openadsdk.core.xF.MY
                public void IlO(int i2, String str) {
                    TTRewardVideoActivity.this.IlO(false, 0, "", i2, str, i);
                }

                @Override // com.bytedance.sdk.openadsdk.core.xF.MY
                public void IlO(AXM.MY my) {
                    boolean z = my.MY;
                    TTRewardVideoActivity.this.IlO(my.MY, my.EO.IlO(), my.EO.MY(), 0, "", i);
                }
            });
        }
    }

    public void MY(long j2, long j3) {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
        boolean z = false;
        if (ilO != null) {
            if (ilO.MY.vSq() >= 0 && ((TTBaseVideoActivity) this).MY.MY.EO() >= 0) {
                z = true;
            }
            if (z) {
                j3 = ((TTBaseVideoActivity) this).MY.MY.EO();
            }
        }
        long j4 = j2 + (((long) ((TTBaseVideoActivity) this).MY.Ea) * 1000);
        if (z) {
            IlO(j4, j3);
            return;
        }
        if (this.kBB == -1) {
            this.kBB = cl.tV().tl(String.valueOf(((TTBaseVideoActivity) this).MY.vCE)).vCE;
        }
        if (j3 <= 0) {
            return;
        }
        if (j3 >= 30000 && j4 >= 27000) {
            vAh();
        } else if ((j4 * 100) / j3 >= this.kBB) {
            vAh();
        }
    }

    public void es() {
        final View viewNV = ((TTBaseVideoActivity) this).MY.DM.NV();
        if (viewNV != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTRewardVideoActivity$4;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                    safedk_TTRewardVideoActivity$4_onClick_b4f8549108b88d2c1631344408dcaa1b(view);
                }

                public void safedk_TTRewardVideoActivity$4_onClick_b4f8549108b88d2c1631344408dcaa1b(View p0) {
                    if (((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.lMM.tl() && ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.NV.get()) {
                        boolean zHp = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.nvX.hp();
                        ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.lMM.vCE(zHp);
                        ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.DM.Cc(8);
                        View view = viewNV;
                        if (view instanceof com.bytedance.sdk.openadsdk.core.Cc.tV) {
                            ((com.bytedance.sdk.openadsdk.core.Cc.tV) view).setImageResource(pP.tV(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.gQ, "tt_close_btn"));
                        }
                        ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.HSR.sendEmptyMessageDelayed(600, 5000L);
                        if (!oeT.EO(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY)) {
                            return;
                        }
                        if (oeT.EO(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY) && zHp) {
                            return;
                        }
                    }
                    boolean zCc = false;
                    if (((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.pbX()) {
                        if (((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.xJ()) {
                            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY;
                            if (ilO.mmj != null) {
                                ilO.MY.zLG(2);
                                zCc = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.mmj.Cc();
                            }
                        } else if (((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.lQ() == 0 && !((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.lMM.cl()) {
                            ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.zLG(11);
                            if (((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.lMM.tV()) {
                                ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.zLG(12);
                            }
                            try {
                                ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.DM.cl();
                                zCc = true;
                            } catch (Exception unused) {
                            }
                        }
                    }
                    if (zCc) {
                        return;
                    }
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.lMM.OOq();
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.nvX.EV();
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.wPn.vCE();
                    if (OOq.tV(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY)) {
                        TTRewardVideoActivity.this.IlO(true, true);
                    } else {
                        TTRewardVideoActivity.this.finish();
                    }
                }
            };
            viewNV.setOnClickListener(onClickListener);
            viewNV.setTag(viewNV.getId(), onClickListener);
        }
        ((TTBaseVideoActivity) this).MY.YA.IlO(new com.bytedance.sdk.openadsdk.component.reward.top.MY() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.5
            public void IlO(View view) {
                if (((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.ey()) {
                    if (((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.DM.EV() != null) {
                        ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.zLG(2);
                        ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.DM.cl();
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY;
                if (!ilO.EO && ilO.MY.pbX() && !((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.xJ()) {
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.zLG(13);
                    try {
                        ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.DM.cl();
                        return;
                    } catch (Exception unused) {
                    }
                }
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.IlO(OOq.EO(((TTBaseVideoActivity) tTRewardVideoActivity).MY.MY), false);
            }

            public void EO(View view) {
                View view2 = viewNV;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            public void MY(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                ((TTBaseVideoActivity) tTRewardVideoActivity).MY.vSq.IlO(((TTBaseVideoActivity) tTRewardVideoActivity).EO);
            }

            public void IlO(View view, String str) {
                com.bytedance.sdk.openadsdk.component.reward.MY.MY my = ((TTBaseVideoActivity) TTRewardVideoActivity.this).EO;
                if (my != null && my.tV() != null) {
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).EO.tV().IlO(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.uvo);
                }
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY;
                ilO.uvo = !ilO.uvo;
                StringBuilder sb = new StringBuilder("will set is Mute ");
                sb.append(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.uvo);
                sb.append(" mLastVolume=");
                sb.append(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.dY.IlO());
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY;
                ilO2.vAh.IlO(ilO2.uvo, str);
                if (!OOq.es(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY) || ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.NV.get()) {
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY;
                    ilO3.lMM.Cc(ilO3.uvo);
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY;
                    ilO4.pP.vCE(ilO4.uvo);
                    oeT oet = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY;
                    if (oet == null || oet.QfH() == null || ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.QfH().IlO() == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO5 = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY;
                    if (ilO5.vAh != null) {
                        if (ilO5.uvo) {
                            ilO5.MY.QfH().IlO().lEW(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh.EV());
                        } else {
                            ilO5.MY.QfH().IlO().DmF(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh.EV());
                        }
                    }
                }
            }
        });
    }

    @Override // android.app.Activity
    public void finish() {
        if (((TTBaseVideoActivity) this).MY != null) {
            com.bytedance.sdk.openadsdk.vCE.MY.IlO().IlO("videoForceBreak", ((TTBaseVideoActivity) this).MY.MY);
        }
        OOq();
        super.finish();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO;
        if (bundle == null) {
            bundle = new Bundle();
        }
        oeT = this.bWL;
        if (this.vAh.get() && (ilO = ((TTBaseVideoActivity) this).MY) != null) {
            ilO.MY.SZ();
        }
        super.onSaveInstanceState(bundle);
    }

    public void tV() {
        pP();
        ((TTBaseVideoActivity) this).MY.MY.Ei();
        ((TTBaseVideoActivity) this).MY.MY.IlO(true);
        if (oeT.Cc(((TTBaseVideoActivity) this).MY.MY)) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
            oeT oet = ilO.MY;
            com.bytedance.sdk.openadsdk.tV.EO.MY(oet, ilO.Cc, oet.VC());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pP() {
        com.bytedance.sdk.component.utils.oeT.IlO("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilO = this.bWL;
        if (ilO != null) {
            ilO.onAdClicked();
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0035 */
    public void bWL() {
        boolean z;
        int i = cl.tV().tl(String.valueOf(((TTBaseVideoActivity) this).MY.vCE)).vCE;
        boolean z2 = false;
        if (OOq.es(((TTBaseVideoActivity) this).MY.MY)) {
            if ((1.0d - (((double) ((TTBaseVideoActivity) this).vCE) / ((TTBaseVideoActivity) this).MY.vAh.YA())) * 100.0d >= i) {
                z2 = true;
            }
        } else {
            if ((1.0f - (((TTBaseVideoActivity) this).MY.pP.MY() / ((TTBaseVideoActivity) this).MY.MY.XvI())) * 100.0f >= i) {
                z = true;
            } else {
                z = false;
            }
            int iIlO = cl.tV().IlO(String.valueOf(((TTBaseVideoActivity) this).MY.vCE));
            if (iIlO == 0) {
                boolean zVCE = ((TTBaseVideoActivity) this).MY.lMM.rp().vCE();
                if (((TTBaseVideoActivity) this).MY.pP.EO()) {
                    zVCE = true;
                }
                if (z && zVCE) {
                    z2 = true;
                }
            } else if (iIlO == 1) {
                z2 = z;
            }
        }
        if (z2) {
            vAh();
        }
    }

    public void c_() {
        pP();
    }

    public void finalize() throws Throwable {
        super.finalize();
        oeT = null;
    }

    public void hp() {
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilO = this.bWL;
            if (ilO != null) {
                ilO.IlO();
            }
        }
        if (AXM()) {
            ((TTBaseVideoActivity) this).MY.tl.NV();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        OOq();
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("recycleRes");
        }
        this.bWL = null;
    }

    @Override // android.app.Activity
    public void onPause() {
        EV ev;
        super.onPause();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
        if (ilO != null && (ev = ilO.PTq) != null) {
            ev.IlO();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        EV ev;
        super.onResume();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
        if (ilO != null && (ev = ilO.PTq) != null) {
            ev.MY();
        }
    }

    public void rp() {
        vAh();
    }

    public void zPa() {
        com.bytedance.sdk.openadsdk.component.reward.view.MY myIlO;
        super.zPa();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
        if (ilO != null && (myIlO = ilO.tl.IlO()) != null) {
            myIlO.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.Cc() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.2
                public void IlO() {
                    TTRewardVideoActivity.this.pP();
                }
            });
        }
    }

    public void IlO() {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO;
        super.IlO();
        if (this.vAh.get() || (ilO = ((TTBaseVideoActivity) this).MY) == null) {
            return;
        }
        ilO.PTq = new EV(new EV.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.1
            public void IlO() {
                if (TTRewardVideoActivity.this.vAh.get() || TTRewardVideoActivity.this.pP) {
                    return;
                }
                TTRewardVideoActivity.this.EO(1);
            }
        });
    }

    public void IlO(String str) {
        IlO(str, false, 0, "", 0, "");
    }

    private void IlO(final String str, final boolean z, final int i, final String str2, final int i2, final String str3) {
        mmj.EO(new lEW("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTRewardVideoActivity.this.MY(0).executeRewardVideoCallback(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.quf, str, z, i, str2, i2, str3);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.EO("TTAD.RVA", new Object[]{"rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th});
                }
            }
        }, 5);
    }

    public void IlO(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            this.bWL = com.bytedance.sdk.openadsdk.core.pP.IlO().EO();
        }
        if (this.bWL != null || bundle == null) {
            return;
        }
        this.bWL = oeT;
        oeT = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(final boolean z, boolean z2) {
        if (!z2 && this.pP && ((TTBaseVideoActivity) this).MY.NV.get()) {
            if (OOq.lEW(((TTBaseVideoActivity) this).MY.MY)) {
                ((TTBaseVideoActivity) this).MY.lMM.lEW();
                return;
            } else if (OOq.NV(((TTBaseVideoActivity) this).MY.MY)) {
                ((TTBaseVideoActivity) this).MY.pP.cl();
                return;
            }
        }
        if (!cl.tV().Bc(String.valueOf(((TTBaseVideoActivity) this).MY.vCE))) {
            if (!z2 && ((TTBaseVideoActivity) this).MY.NV.get()) {
                if (OOq.lEW(((TTBaseVideoActivity) this).MY.MY)) {
                    ((TTBaseVideoActivity) this).MY.lMM.lEW();
                    return;
                } else if (OOq.NV(((TTBaseVideoActivity) this).MY.MY)) {
                    ((TTBaseVideoActivity) this).MY.pP.cl();
                    return;
                }
            }
            if (z) {
                finish();
                return;
            } else {
                kBB();
                return;
            }
        }
        if (this.vAh.get()) {
            if (((TTBaseVideoActivity) this).MY.NV.get()) {
                if (OOq.lEW(((TTBaseVideoActivity) this).MY.MY)) {
                    ((TTBaseVideoActivity) this).MY.lMM.lEW();
                    return;
                } else if (OOq.NV(((TTBaseVideoActivity) this).MY.MY)) {
                    ((TTBaseVideoActivity) this).MY.pP.cl();
                    return;
                }
            }
            if (z) {
                finish();
                return;
            } else {
                kBB();
                return;
            }
        }
        if (OOq.lEW(((TTBaseVideoActivity) this).MY.MY) && ((TTBaseVideoActivity) this).MY.lMM.EV().getVisibility() == 0) {
            ((TTBaseVideoActivity) this).MY.lMM.lEW();
            return;
        }
        if (OOq.NV(((TTBaseVideoActivity) this).MY.MY) && ((TTBaseVideoActivity) this).MY.lMM.NV().getVisibility() == 0) {
            ((TTBaseVideoActivity) this).MY.pP.cl();
            return;
        }
        ((TTBaseVideoActivity) this).MY.xF.set(true);
        ((TTBaseVideoActivity) this).MY.vAh.xF();
        if (z) {
            ((TTBaseVideoActivity) this).MY.pP.bWL();
        }
        final com.bytedance.sdk.openadsdk.core.widget.MY my = new com.bytedance.sdk.openadsdk.core.widget.MY(this);
        ((TTBaseVideoActivity) this).EO.hp = my;
        if (z) {
            my.IlO(zPa).MY(es).EO(cl);
        } else {
            my.IlO(ea).MY(cL).EO(cl);
        }
        ((TTBaseVideoActivity) this).EO.hp.IlO(new com.bytedance.sdk.openadsdk.core.widget.MY.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.MY.IlO
            public void IlO() {
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh.es();
                if (z) {
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.pP.Cc(1000);
                }
                my.dismiss();
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.xF.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.MY.IlO
            public void MY() {
                my.dismiss();
                TTRewardVideoActivity.this.pP = true;
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.xF.set(false);
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.pP.vCE(Integer.MAX_VALUE);
                if (z) {
                    if (OOq.cL(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY)) {
                        if (OOq.lEW(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY)) {
                            if (((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.pP.IlO()) {
                                ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.pP.IlO(5);
                                return;
                            } else {
                                ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.lMM.lEW();
                                return;
                            }
                        }
                        ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.wPn.vCE();
                        if (((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.pP.IlO()) {
                            ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.pP.IlO(4);
                        }
                        TTRewardVideoActivity.this.finish();
                        return;
                    }
                    if (OOq.vCE(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY)) {
                        if (OOq.NV(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY)) {
                            ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.pP.cl();
                            return;
                        } else {
                            ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.wPn.vCE();
                            TTRewardVideoActivity.this.finish();
                            return;
                        }
                    }
                }
                TTRewardVideoActivity.this.kBB();
            }
        }).show();
    }

    public void IlO(@NonNull Intent intent) {
        super.IlO(intent);
        this.xF = intent.getStringExtra("media_extra");
        this.AXM = intent.getStringExtra("user_id");
    }

    public boolean IlO(long j2, boolean z) {
        Bc bc = new Bc();
        bc.IlO(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
        ilO.vAh.IlO(ilO.DM.vCE(), bc);
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO ilO2 = new com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.7
            public boolean IlO;

            public void IlO(long j3, int i) {
                bWL bwl;
                if (this.IlO) {
                    return;
                }
                this.IlO = true;
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).tV.removeMessages(300);
                TTRewardVideoActivity.this.cL();
                TTRewardVideoActivity.this.vAh();
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh.IlO(j3, j3);
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.es.set(true);
                if (((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.vAh() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY;
                    if (ilO3.EO) {
                        ilO3.kBB.EO().tV();
                        com.bytedance.sdk.openadsdk.utils.ea.MY();
                    }
                }
                if (((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.SU()) {
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.zLG(1);
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.DM.cl();
                }
                if (((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.vAh() == 21 && !((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.NV()) {
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.MY(true);
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.DM.cl();
                }
                TTRewardVideoActivity.this.hp = (int) (System.currentTimeMillis() / 1000);
                if (es.tV(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY) || es.MY(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY) || es.Cc(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY)) {
                    TTRewardVideoActivity.this.IlO(false, 5);
                    if (!es.MY(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY) || (bwl = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.ts) == null) {
                        return;
                    }
                    bwl.IlO(0L);
                    return;
                }
                if (es.IlO(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY) && !((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.zPa.get()) {
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.IlO(true);
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.YA.Cc(true);
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY;
                if (!ilO4.EO) {
                    if (ilO4.MY.FNH()) {
                        ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.YA.EO();
                        return;
                    }
                    if (!oeT.Cc(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY)) {
                        ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh.IlO("skip", true);
                    }
                    TTRewardVideoActivity.this.finish();
                    return;
                }
                if (ilO4.MY.FNH()) {
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.YA.EO();
                    return;
                }
                TTRewardVideoActivity.this.IlO(false, 5);
                if (oeT.Cc(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY)) {
                    return;
                }
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh.IlO("skip", true);
            }

            public void MY(long j3, int i) {
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).tV.removeMessages(300);
                es esVar = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.DM.ea;
                if (esVar != null) {
                    esVar.NV();
                }
                if (((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh.vCE()) {
                    TTRewardVideoActivity.this.cl();
                    return;
                }
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh.cL();
                TTRewardVideoActivity.this.vAh();
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                if (((TTBaseVideoActivity) tTRewardVideoActivity).MY.EO) {
                    tTRewardVideoActivity.IlO(false, true, 3);
                } else {
                    tTRewardVideoActivity.finish();
                }
                com.bytedance.sdk.openadsdk.component.reward.IlO.cl clVar = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh;
                clVar.IlO(!clVar.nvX() ? 1 : 0, 2);
            }

            public void IlO() {
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).tV.removeMessages(300);
                TTRewardVideoActivity.this.cL();
                TTRewardVideoActivity.this.vAh();
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                if (((TTBaseVideoActivity) tTRewardVideoActivity).MY.EO) {
                    tTRewardVideoActivity.IlO(false, true, 6);
                } else {
                    tTRewardVideoActivity.finish();
                }
                com.bytedance.sdk.openadsdk.component.reward.IlO.cl clVar = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh;
                clVar.IlO(!clVar.nvX() ? 1 : 0, 1 ^ (((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh.nvX() ? 1 : 0));
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh.cL();
            }

            public void IlO(long j3, long j4) {
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY;
                if (!ilO3.KC && ilO3.vAh.vCE()) {
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh.xF();
                }
                if (((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.NV.get()) {
                    return;
                }
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).tV.removeMessages(300);
                if (j3 != ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh.rp()) {
                    TTRewardVideoActivity.this.cL();
                }
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh.IlO(j3, j4);
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                long j5 = j3 / 1000;
                double d = j5;
                ((TTBaseVideoActivity) tTRewardVideoActivity).vCE = (int) (((TTBaseVideoActivity) tTRewardVideoActivity).MY.vAh.YA() - d);
                TTRewardVideoActivity tTRewardVideoActivity2 = TTRewardVideoActivity.this;
                int i = ((TTBaseVideoActivity) tTRewardVideoActivity2).vCE;
                if (i >= 0) {
                    ((TTBaseVideoActivity) tTRewardVideoActivity2).MY.YA.IlO(String.valueOf(i), null);
                }
                TTRewardVideoActivity tTRewardVideoActivity3 = TTRewardVideoActivity.this;
                ((TTBaseVideoActivity) tTRewardVideoActivity3).vCE = (int) (((TTBaseVideoActivity) tTRewardVideoActivity3).MY.vAh.YA() - d);
                int i2 = (int) j5;
                int iMY = ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY.MY();
                boolean z2 = iMY >= 0;
                if ((((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.xF.get() || ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.EV.get()) && ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh.vCE()) {
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.vAh.xF();
                }
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.DM.tV(i2);
                TTRewardVideoActivity.this.MY(j3, j4);
                TTRewardVideoActivity tTRewardVideoActivity4 = TTRewardVideoActivity.this;
                if (((TTBaseVideoActivity) tTRewardVideoActivity4).vCE > 0) {
                    ((TTBaseVideoActivity) tTRewardVideoActivity4).MY.YA.tV(true);
                    if (z2 && i2 >= iMY) {
                        ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.IlO(true);
                        TTRewardVideoActivity tTRewardVideoActivity5 = TTRewardVideoActivity.this;
                        ((TTBaseVideoActivity) tTRewardVideoActivity5).MY.YA.IlO(String.valueOf(((TTBaseVideoActivity) tTRewardVideoActivity5).vCE), TTAdDislikeToast.getSkipText());
                        ((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.YA.Cc(true);
                        return;
                    }
                    TTRewardVideoActivity tTRewardVideoActivity6 = TTRewardVideoActivity.this;
                    ((TTBaseVideoActivity) tTRewardVideoActivity6).MY.YA.IlO(String.valueOf(((TTBaseVideoActivity) tTRewardVideoActivity6).vCE), null);
                }
            }
        };
        ((TTBaseVideoActivity) this).MY.vAh.IlO(ilO2);
        es esVar = ((TTBaseVideoActivity) this).MY.DM.ea;
        if (esVar != null) {
            esVar.IlO(ilO2);
        }
        boolean zIlO = ((TTBaseVideoActivity) this).MY.vAh.IlO(j2, z, null, ((TTBaseVideoActivity) this).EO);
        if (zIlO && !z) {
            this.rp = (int) (System.currentTimeMillis() / 1000);
        }
        return zIlO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(final boolean z, final int i, final String str, final int i2, final String str2, final int i3) {
        com.bytedance.sdk.component.utils.oeT.IlO("BVA", "invoke callback onRewardVerify: " + z + ", " + i + ", " + str + ", " + i2 + ", " + str2 + "; " + this);
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onRewardVerify", z, i, str, i2, str2);
            EV.IlO(((TTBaseVideoActivity) this).MY.MY, z, i3);
        } else {
            mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.8
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilO = TTRewardVideoActivity.this.bWL;
                    if (ilO != null) {
                        ilO.IlO(z, i, str, i2, str2);
                        EV.IlO(((TTBaseVideoActivity) TTRewardVideoActivity.this).MY.MY, z, i3);
                    }
                }
            });
        }
    }

    public void IlO(int i) {
        if (i == 10000) {
            vAh();
        }
    }

    public void IlO(long j2, long j3) {
        if (j3 <= 0) {
            return;
        }
        if (this.kBB == -1) {
            this.kBB = Math.min(100, ((TTBaseVideoActivity) this).MY.MY.vSq());
        }
        if (((j2 / 1000.0f) / j3) * 100.0f >= this.kBB) {
            vAh();
        }
    }

    public void IlO(boolean z) {
        if (z) {
            vAh();
            return;
        }
        if ((1.0d - (((double) ((TTBaseVideoActivity) this).vCE) / ((TTBaseVideoActivity) this).MY.vAh.YA())) * 100.0d >= cl.tV().tl(String.valueOf(((TTBaseVideoActivity) this).MY.vCE)).vCE) {
            vAh();
        }
    }
}
