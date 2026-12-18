package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.MY.DmF;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.kBB;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.ea;
import com.bytedance.sdk.openadsdk.utils.bWL;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    private static com.bytedance.sdk.openadsdk.IlO.EO.MY hp;
    private boolean bWL;
    private com.bytedance.sdk.openadsdk.IlO.EO.MY rp;

    private void tV(int i) {
        ((TTBaseVideoActivity) this).MY.YA.IlO(null, String.format(pP.IlO(cl.IlO(), "tt_skip_ad_time_text"), Integer.valueOf(i)));
    }

    public void IlO(int i) {
    }

    public void IlO(String str, JSONObject jSONObject) {
    }

    public void IlO(boolean z) {
    }

    public void bWL() {
    }

    public void d_() {
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.bytedance.sdk", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
        if (ilO == null || oeT.Cc(ilO.MY)) {
            return;
        }
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myFdM = ((TTBaseVideoActivity) this).MY.MY.fdM();
        if (myFdM == null) {
            com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY my = new com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY();
            my.IlO(10.0d);
            ((TTBaseVideoActivity) this).MY.MY.IlO(my);
        } else if (myFdM.vCE() <= 0.0d) {
            myFdM.IlO(10.0d);
        }
    }

    public boolean xF() {
        return false;
    }

    private void IlO(final String str) {
        mmj.EO(new lEW("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTFullScreenVideoActivity.this.MY(1).executeFullVideoCallback(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.quf, str);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.EO("TTAD.FSVA", new Object[]{"fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th});
                }
            }
        }, 5);
    }

    private boolean MY(oeT oet) {
        if (oet == null) {
            return false;
        }
        return cl.tV().es(String.valueOf(((TTBaseVideoActivity) this).MY.vCE));
    }

    private void kBB() {
        if (((TTBaseVideoActivity) this).lEW) {
            return;
        }
        ((TTBaseVideoActivity) this).lEW = true;
        com.bytedance.sdk.component.utils.oeT.IlO("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdClose");
            return;
        }
        com.bytedance.sdk.openadsdk.IlO.EO.MY my = this.rp;
        if (my != null) {
            my.MY();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019 */
    public void Cc() {
        if (oeT.Cc(((TTBaseVideoActivity) this).MY.MY)) {
            ((TTBaseVideoActivity) this).MY.YA.IlO(null, TTAdDislikeToast.getSkipText());
        } else {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
            if (ilO.EO) {
                ((TTBaseVideoActivity) this).MY.YA.IlO(null, TTAdDislikeToast.getSkipText());
            } else {
                ilO.YA.IlO(null, "X");
            }
        }
        ((TTBaseVideoActivity) this).MY.YA.Cc(true);
    }

    public void EO(int i) {
        int iIlO = ((TTBaseVideoActivity) this).MY.MY.IlO();
        if (!cl.tV().Cc(String.valueOf(((TTBaseVideoActivity) this).MY.vCE)) || (!oeT.Cc(((TTBaseVideoActivity) this).MY.MY) && !((TTBaseVideoActivity) this).MY.EO)) {
            if (i >= iIlO) {
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
                if (!ilO.ii) {
                    ilO.IlO(true);
                }
                Cc();
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = ((TTBaseVideoActivity) this).MY;
        if (!ilO2.ii) {
            ilO2.IlO(true);
        }
        if (i > iIlO) {
            Cc();
        } else {
            tV(iIlO - i);
            ((TTBaseVideoActivity) this).MY.YA.Cc(false);
        }
    }

    public void c_() {
        if (((TTBaseVideoActivity) this).MY.MY.La() != 100.0f) {
            this.bWL = true;
        }
        vAh();
    }

    public void es() {
        final View viewNV = ((TTBaseVideoActivity) this).MY.DM.NV();
        if (viewNV != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTFullScreenVideoActivity$3;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                    safedk_TTFullScreenVideoActivity$3_onClick_2f865e131fb3fb8612e640b50ce81baa(view);
                }

                public void safedk_TTFullScreenVideoActivity$3_onClick_2f865e131fb3fb8612e640b50ce81baa(View p0) {
                    if (((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.lMM.tl() && ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.NV.get()) {
                        boolean zHp = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.nvX.hp();
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.lMM.vCE(zHp);
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.DM.Cc(8);
                        View view = viewNV;
                        if (view instanceof com.bytedance.sdk.openadsdk.core.Cc.tV) {
                            ((com.bytedance.sdk.openadsdk.core.Cc.tV) view).setImageResource(pP.tV(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.gQ, "tt_close_btn"));
                        }
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.HSR.sendEmptyMessageDelayed(600, 5000L);
                        if (!oeT.EO(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY)) {
                            return;
                        }
                        if (oeT.EO(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY) && zHp) {
                            return;
                        }
                    }
                    boolean zCc = false;
                    if (((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.pbX()) {
                        if (((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.xJ()) {
                            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY;
                            if (ilO.mmj != null) {
                                ilO.MY.zLG(2);
                                zCc = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.mmj.Cc();
                            }
                        } else if (((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.lQ() == 0 && !((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.lMM.cl()) {
                            ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.zLG(11);
                            if (((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.lMM.tV()) {
                                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.zLG(12);
                            }
                            try {
                                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.DM.cl();
                                zCc = true;
                            } catch (Exception unused) {
                            }
                        }
                    }
                    if (zCc) {
                        return;
                    }
                    ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.lMM.OOq();
                    ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.nvX.EV();
                    ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.wPn.vCE();
                    TTFullScreenVideoActivity.this.finish();
                }
            };
            viewNV.setOnClickListener(onClickListener);
            viewNV.setTag(viewNV.getId(), onClickListener);
        }
        ((TTBaseVideoActivity) this).MY.YA.IlO(new com.bytedance.sdk.openadsdk.component.reward.top.MY() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.4
            public void IlO(View view) {
                com.bytedance.sdk.openadsdk.component.reward.view.MY myIlO;
                if (OOq.vCE(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY) || (OOq.Cc(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY) && ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.pP.lEW(com.bytedance.sdk.openadsdk.component.reward.IlO.lEW.MY))) {
                    if (OOq.NV(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY)) {
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.pP.cl();
                        return;
                    }
                    View view2 = viewNV;
                    if (view2 != null) {
                        view2.performClick();
                        return;
                    } else {
                        TTFullScreenVideoActivity.this.finish();
                        return;
                    }
                }
                if (OOq.lEW(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY) && (OOq.cL(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY) || ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.NV.get())) {
                    if (((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.pP.IlO()) {
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.pP.IlO(5);
                        return;
                    } else {
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.lMM.lEW();
                        return;
                    }
                }
                if (OOq.cL(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY) || (es.IlO(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY) && !((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.zPa.get())) {
                    if (!OOq.lEW(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY) && ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.pP.IlO()) {
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.pP.IlO(4);
                    }
                    TTFullScreenVideoActivity.this.finish();
                    return;
                }
                if (((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.ey()) {
                    if (((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.DM.EV() != null) {
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.zLG(2);
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.DM.cl();
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY;
                if (!ilO.EO && ilO.MY.pbX() && !((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.xJ()) {
                    ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.zLG(13);
                    try {
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.DM.cl();
                        return;
                    } catch (Exception unused) {
                    }
                }
                ea.IlO ilO2 = new ea.IlO();
                ilO2.MY(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.EV());
                ilO2.tV(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.kBB());
                ilO2.EO(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.ea());
                ilO2.EO(3);
                ilO2.tV(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.vAh());
                ilO2.IlO(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.MY());
                com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.Bc(), ilO2, ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.Cc());
                kBB.EO(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vCE);
                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.IlO("skip", false);
                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.YA.tV(false);
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY;
                if (!ilO3.EO || (es.EO(ilO3.MY) && (myIlO = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.tl.IlO()) != null && myIlO.tV == 0)) {
                    TTFullScreenVideoActivity.this.finish();
                } else {
                    TTFullScreenVideoActivity.this.IlO(true, 4);
                }
                oeT oet = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY;
                if (oet != null && oet.QfH() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY;
                    if (ilO4.vAh != null) {
                        ilO4.MY.QfH().IlO().vCE(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.EV());
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.QfH().IlO().Cc(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.EV());
                    }
                }
                com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY, 5);
            }

            public void EO(View view) {
                View view2 = viewNV;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            public void MY(View view) {
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                ((TTBaseVideoActivity) tTFullScreenVideoActivity).MY.vSq.IlO(((TTBaseVideoActivity) tTFullScreenVideoActivity).EO);
            }

            public void IlO(View view, String str) {
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) tTFullScreenVideoActivity).MY;
                ilO.uvo = !ilO.uvo;
                com.bytedance.sdk.openadsdk.component.reward.MY.MY my = ((TTBaseVideoActivity) tTFullScreenVideoActivity).EO;
                if (my != null && my.tV() != null) {
                    ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).EO.tV().IlO(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.uvo);
                }
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY;
                ilO2.vAh.IlO(ilO2.uvo, str);
                if (!OOq.es(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY) || ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.NV.get()) {
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY;
                    ilO3.lMM.Cc(ilO3.uvo);
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY;
                    ilO4.pP.vCE(ilO4.uvo);
                    oeT oet = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY;
                    if (oet == null || oet.QfH() == null || ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.QfH().IlO() == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO5 = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY;
                    if (ilO5.vAh != null) {
                        if (ilO5.uvo) {
                            ilO5.MY.QfH().IlO().lEW(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.EV());
                        } else {
                            ilO5.MY.QfH().IlO().DmF(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.EV());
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
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
            ilO.pP.IlO(ilO.HTA);
        }
        try {
            kBB();
        } catch (Exception unused) {
        }
        super.finish();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        hp = this.rp;
        super.onSaveInstanceState(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vAh() {
        com.bytedance.sdk.component.utils.oeT.IlO("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.IlO.EO.MY my = this.rp;
        if (my != null) {
            my.onAdClicked();
        }
    }

    public void IlO(@NonNull Intent intent) {
        super.IlO(intent);
        ((TTBaseVideoActivity) this).MY.HTA = intent.getBooleanExtra("is_verity_playable", false);
    }

    public void finalize() throws Throwable {
        super.finalize();
        hp = null;
    }

    public void hp() {
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.IlO.EO.MY my = this.rp;
            if (my != null) {
                my.IlO();
            }
        }
        if (AXM()) {
            ((TTBaseVideoActivity) this).MY.tl.NV();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        kBB();
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("recycleRes");
        }
        this.rp = null;
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
        if (ilO != null && MY(ilO.MY) && !IlO(((TTBaseVideoActivity) this).MY.MY)) {
            if (this.bWL) {
                this.bWL = false;
                finish();
            } else if (((TTBaseVideoActivity) this).MY.lMM.nvX()) {
                finish();
            }
        }
    }

    public void tV() {
        vAh();
        ((TTBaseVideoActivity) this).MY.MY.Ei();
        ((TTBaseVideoActivity) this).MY.MY.IlO(true);
        if (oeT.Cc(((TTBaseVideoActivity) this).MY.MY)) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
            oeT oet = ilO.MY;
            com.bytedance.sdk.openadsdk.tV.EO.MY(oet, ilO.Cc, oet.VC());
        }
    }

    public void zPa() {
        com.bytedance.sdk.openadsdk.component.reward.view.MY myIlO;
        super.zPa();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
        if (ilO != null && (myIlO = ilO.tl.IlO()) != null) {
            myIlO.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.Cc() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.1
                public void IlO() {
                    TTFullScreenVideoActivity.this.vAh();
                }
            });
        }
    }

    public void IlO(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            this.rp = com.bytedance.sdk.openadsdk.core.pP.IlO().tV();
        }
        if (this.rp != null || bundle == null) {
            return;
        }
        this.rp = hp;
        hp = null;
    }

    public boolean IlO(long j, boolean z) {
        Bc bc = new Bc();
        bc.IlO(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = ((TTBaseVideoActivity) this).EO;
        if (my != null && (my instanceof DmF)) {
            ((TTBaseVideoActivity) this).MY.vAh.IlO(((DmF) my).oc(), bc);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
            ilO.vAh.IlO(ilO.DM.vCE(), bc);
        }
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO ilO2 = new com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.5
            public boolean IlO;

            public void IlO(long j2, int i) {
                bWL bwl;
                if (this.IlO) {
                    return;
                }
                this.IlO = true;
                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).tV.removeMessages(300);
                TTFullScreenVideoActivity.this.cL();
                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.IlO(j2, j2);
                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.es.set(true);
                if (((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.vAh() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY;
                    if (ilO3.EO) {
                        ilO3.kBB.EO().tV();
                        com.bytedance.sdk.openadsdk.utils.ea.MY();
                    }
                }
                if (((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.SU()) {
                    ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.zLG(1);
                    ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.DM.cl();
                }
                if (((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.vAh() == 21 && !((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.NV()) {
                    ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY.MY(true);
                    ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.DM.cl();
                }
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY;
                if (!ilO4.EO) {
                    if (ilO4.MY.FNH()) {
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.YA.EO();
                        return;
                    }
                    if (!oeT.Cc(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY)) {
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.IlO("skip", true);
                    }
                    TTFullScreenVideoActivity.this.finish();
                    return;
                }
                if (ilO4.MY.FNH()) {
                    ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.YA.EO();
                    return;
                }
                TTFullScreenVideoActivity.this.IlO(false, 5);
                if (es.MY(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY) && (bwl = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.ts) != null) {
                    bwl.IlO(0L);
                }
                if (oeT.Cc(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.MY)) {
                    return;
                }
                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.IlO("skip", true);
            }

            public void MY(long j2, int i) {
                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).tV.removeMessages(300);
                es esVar = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.DM.ea;
                if (esVar != null) {
                    esVar.NV();
                }
                if (((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.vCE()) {
                    TTFullScreenVideoActivity.this.cl();
                    return;
                }
                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.cL();
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                if (!((TTBaseVideoActivity) tTFullScreenVideoActivity).MY.EO) {
                    tTFullScreenVideoActivity.finish();
                    return;
                }
                tTFullScreenVideoActivity.IlO(false, true, 3);
                com.bytedance.sdk.openadsdk.component.reward.IlO.cl clVar = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh;
                clVar.IlO(!clVar.nvX() ? 1 : 0, 2);
            }

            public void IlO() {
                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).tV.removeMessages(300);
                TTFullScreenVideoActivity.this.cL();
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                if (((TTBaseVideoActivity) tTFullScreenVideoActivity).MY.EO) {
                    tTFullScreenVideoActivity.IlO(false, true, 6);
                } else {
                    tTFullScreenVideoActivity.finish();
                }
                com.bytedance.sdk.openadsdk.component.reward.IlO.cl clVar = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh;
                clVar.IlO(!clVar.nvX() ? 1 : 0, 1 ^ (((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.nvX() ? 1 : 0));
                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.cL();
            }

            public void IlO(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY;
                if (!ilO3.KC && ilO3.vAh.vCE()) {
                    ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.xF();
                }
                if (((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.NV.get()) {
                    return;
                }
                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).tV.removeMessages(300);
                if (j2 != ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.rp()) {
                    TTFullScreenVideoActivity.this.cL();
                }
                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.IlO(j2, j3);
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                long j4 = j2 / 1000;
                ((TTBaseVideoActivity) tTFullScreenVideoActivity).vCE = (int) (((TTBaseVideoActivity) tTFullScreenVideoActivity).MY.vAh.YA() - j4);
                int i = (int) j4;
                if ((((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.xF.get() || ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.EV.get()) && ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.vCE()) {
                    ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).MY.vAh.xF();
                }
                TTFullScreenVideoActivity.this.EO(i);
                TTFullScreenVideoActivity tTFullScreenVideoActivity2 = TTFullScreenVideoActivity.this;
                int i2 = ((TTBaseVideoActivity) tTFullScreenVideoActivity2).vCE;
                if (i2 >= 0) {
                    ((TTBaseVideoActivity) tTFullScreenVideoActivity2).MY.YA.IlO(String.valueOf(i2), null);
                }
            }
        };
        ((TTBaseVideoActivity) this).MY.vAh.IlO(ilO2);
        es esVar = ((TTBaseVideoActivity) this).MY.DM.ea;
        if (esVar != null) {
            esVar.IlO(ilO2);
        }
        return ((TTBaseVideoActivity) this).MY.vAh.IlO(j, z, null, ((TTBaseVideoActivity) this).EO);
    }

    private boolean IlO(oeT oet) {
        return oet == null || oet.La() == 100.0f;
    }
}
