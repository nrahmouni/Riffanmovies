package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.component.reward.IlO.EV;
import com.bytedance.sdk.openadsdk.component.reward.IlO.lEW;
import com.bytedance.sdk.openadsdk.component.reward.MY.Bc;
import com.bytedance.sdk.openadsdk.component.reward.hp;
import com.bytedance.sdk.openadsdk.core.bWL;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oc;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.dY;
import com.bytedance.sdk.openadsdk.utils.ea;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class TTBaseVideoActivity extends TTBaseActivity implements vSq.IlO, com.bytedance.sdk.openadsdk.core.rp.tV.MY {
    public IListenerManager Cc;
    public dY DmF;

    @Nullable
    public com.bytedance.sdk.openadsdk.component.reward.MY.MY EO;
    public com.bytedance.sdk.openadsdk.rp.vCE EV;
    public final String IlO;
    public com.bytedance.sdk.openadsdk.component.reward.IlO.IlO MY;
    public int NV;
    private final AtomicBoolean bWL;
    private int hp;
    public boolean lEW;
    private boolean rp;
    public final vSq tV;
    public int vCE;

    public static class IlO implements Runnable {
        public boolean IlO;
        public AdSlot MY;

        @Override // java.lang.Runnable
        public void run() {
            if (this.IlO) {
                hp.IlO(cl.IlO()).IlO(this.MY);
            } else {
                com.bytedance.sdk.openadsdk.component.reward.Cc.IlO(cl.IlO()).IlO(this.MY);
            }
        }

        public IlO(boolean z, AdSlot adSlot) {
            this.IlO = z;
            this.MY = adSlot;
        }
    }

    private void IlO(oeT oet, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = new com.bytedance.sdk.openadsdk.component.reward.IlO.IlO(this, this.tV, oet, this, 0);
        this.MY = ilO;
        com.bytedance.sdk.openadsdk.component.reward.IlO.MY.IlO(ilO, getIntent(), bundle);
        Intent intent = getIntent();
        if (intent != null) {
            IlO(intent);
            oet.IlO(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.MY.ii) {
            Cc();
        }
        com.bytedance.sdk.openadsdk.component.reward.MY.MY myIlO = Bc.IlO(this.MY);
        this.EO = myIlO;
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.MY;
        ilO2.qz = myIlO;
        ea.IlO(ilO2);
        Objects.toString(this.EO);
    }

    public boolean AXM() {
        return false;
    }

    public abstract void Cc();

    public void EO(boolean z) {
    }

    public void IlO(@NonNull Intent intent) {
    }

    public void IlO(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.bytedance.sdk", me);
        return super.dispatchTouchEvent(me);
    }

    public abstract void es();

    public abstract void hp();

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO;
        super.onCreate(bundle);
        com.bytedance.sdk.component.utils.oeT.IlO("BVA", "onCreate ".concat(String.valueOf(this)));
        cl.MY(getApplicationContext());
        if (!bWL.Cc()) {
            finish();
            return;
        }
        oeT oetIlO = com.bytedance.sdk.openadsdk.component.reward.IlO.MY.IlO(getIntent(), bundle, this);
        if (oetIlO == null) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.utils.MY.IlO(oetIlO);
        this.NV = oetIlO.BES();
        IlO(oetIlO, bundle);
        if (bundle != null) {
            if (oetIlO.fnd()) {
                this.bWL.set(true);
            }
            if (oetIlO.vh() && (ilO = this.MY) != null) {
                ilO.hp.set(true);
            }
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.MY;
            if (ilO2 != null) {
                ilO2.wPn.Bc();
            }
        }
        try {
            IlO();
            vAh();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.BVA", "onCreate: ", th);
            com.bytedance.sdk.openadsdk.ea.EO.MY();
            finish();
        }
    }

    public void rp() {
    }

    public abstract boolean xF();

    public void zPa() {
    }

    private boolean kBB() {
        if (this.MY.NV.get() && this.MY.Bc) {
            return false;
        }
        if ((this instanceof TTFullScreenExpressVideoActivity) || (this instanceof TTRewardExpressVideoActivity)) {
            return this.MY.NV.get();
        }
        return true;
    }

    private void vAh() {
        this.EO.IlO(this.EV);
        this.vCE = (int) this.MY.vAh.YA();
        es();
        Bc();
        if (this.MY.MY.QfH() == null || this.MY.MY.QfH().IlO() == null) {
            return;
        }
        this.MY.MY.QfH().IlO().IlO(0L);
    }

    public void Bc() {
        if (OOq.EO(this.MY.MY)) {
            IlO(false, com.bytedance.sdk.openadsdk.tV.MY.MY.EO);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.EO;
        if (my != null) {
            my.IlO(this.MY.DM.vCE());
            this.EO.tl();
        }
    }

    public void DmF() {
        this.MY.vAh.mmj();
    }

    public void EV() {
        if (!this.MY.bWL.getAndSet(true) || OOq.EO(this.MY.MY)) {
            this.MY.wPn.IlO();
        }
    }

    public IListenerManager MY(int i) {
        if (this.Cc == null) {
            this.Cc = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.IlO.IlO().IlO(i));
        }
        return this.Cc;
    }

    public View NV() {
        return this.MY.vAh.DM();
    }

    public void cL() {
        this.tV.removeMessages(400);
    }

    public void cl() {
        Message message = new Message();
        message.what = 400;
        if (xF()) {
            IlO(10000);
        }
        this.tV.sendMessageDelayed(message, 2000L);
    }

    public void lEW() {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.EO;
        if (my == null) {
            return;
        }
        my.hp();
    }

    public void oeT() {
        oeT oet;
        oc ocVarEeU;
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        if (ilO == null || (oet = ilO.MY) == null || (ocVarEeU = oet.eeU()) == null) {
            return;
        }
        if (ocVarEeU.MY() == 1 || ocVarEeU.MY() == 2) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.MY;
            dY dYVar = new dY(ilO2, ilO2.MY);
            this.DmF = dYVar;
            com.bytedance.sdk.openadsdk.component.reward.IlO.cl clVar = this.MY.vAh;
            if (clVar != null) {
                clVar.IlO(dYVar);
            }
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my;
        if (this.MY == null || (my = this.EO) == null) {
            super.onBackPressed();
        } else {
            my.vAh();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        if (ilO == null) {
            super.onSaveInstanceState(bundle);
            return;
        }
        if (ilO.hp.get()) {
            this.MY.MY.lEW(true);
        }
        if (this.bWL.get()) {
            this.MY.MY.qX();
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.MY.IlO(this.MY, bundle);
        super.onSaveInstanceState(bundle);
    }

    public final void vCE() {
        if (this.bWL.compareAndSet(false, true)) {
            com.bytedance.sdk.component.utils.oeT.IlO("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
            hp();
        }
    }

    public TTBaseVideoActivity() {
        String str;
        if (xF()) {
            str = "rewarded_video";
        } else {
            str = "fullscreen_interstitial_ad";
        }
        this.IlO = str;
        this.tV = new vSq(Looper.getMainLooper(), this);
        this.rp = false;
        this.hp = 0;
        this.NV = 1;
        this.bWL = new AtomicBoolean(false);
        this.EV = new com.bytedance.sdk.openadsdk.rp.vCE() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.rp.vCE
            public void IlO() {
                TTBaseVideoActivity.this.bWL();
            }
        };
    }

    public void ea() {
        if (!AXM() || this.rp) {
            return;
        }
        this.rp = true;
        getWindow().getDecorView().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.2
            @Override // java.lang.Runnable
            public void run() {
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = tTBaseVideoActivity.MY;
                com.bytedance.sdk.openadsdk.component.reward.IlO.vCE vce = ilO.oc;
                float[] fArrIlO = ilO.OOq.IlO(tTBaseVideoActivity.NV);
                TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                vce.IlO(fArrIlO, tTBaseVideoActivity2, tTBaseVideoActivity2.EO);
                TTBaseVideoActivity.this.zPa();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (this.MY == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.utils.OOq.Cc()) {
            BS.MY(this);
        }
        if (OOq.Bc(this.MY.MY) && !this.MY.NV.get()) {
            ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
        } else if (OOq.Cc(this.MY.MY) && !this.MY.pP.lEW(lEW.MY)) {
            ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        if (ilO == null) {
            return;
        }
        ilO.OOq.IlO();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.bytedance.sdk.component.utils.oeT.IlO("BVA", "onDestroy ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        if (ilO != null && this.EO != null) {
            if (ilO.Tx > 0 && ilO.hp.get()) {
                String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.MY.Tx);
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.MY;
                com.bytedance.sdk.openadsdk.tV.EO.IlO(strValueOf, ilO2.MY, this.IlO, ilO2.vAh.Cc());
                this.MY.Tx = 0L;
            }
            this.MY.vSq.MY();
            this.tV.removeCallbacksAndMessages(null);
            this.EO.oeT();
            com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(this.MY.MY);
            com.bytedance.sdk.openadsdk.kBB.IlO.EO.MY(this.MY.MY);
            AdSlot adSlotSsS = this.MY.MY.ssS();
            if (!this.MY.vAh.vSq() && adSlotSsS != null && TextUtils.isEmpty(adSlotSsS.getBidAdm()) && !this.MY.MY.uAj()) {
                bWL.MY().post(new IlO(xF(), adSlotSsS));
            }
            ea.IlO();
            dY dYVar = this.DmF;
            if (dYVar != null) {
                dYVar.Cc();
                this.DmF = null;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.bytedance.sdk.component.utils.oeT.IlO("BVA", "onPause ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.EO;
        if (my == null) {
            return;
        }
        my.xF();
    }

    @Override // android.app.Activity
    public void onRestart() {
        oeT oet;
        super.onRestart();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        if (ilO != null && (oet = ilO.MY) != null) {
            if (this.Bc && !oet.ao() && !TextUtils.isEmpty(oeT.IlO(this, oet))) {
                finish();
            }
            if (oet.ao()) {
                oet.Cc(false);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my;
        boolean z;
        super.onResume();
        com.bytedance.sdk.component.utils.oeT.IlO("BVA", "onResume ".concat(String.valueOf(this)));
        if (this.MY != null && (my = this.EO) != null) {
            my.cl();
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
            ilO.KC = true;
            ilO.OOq.MY(this.tV);
            if (kBB()) {
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.MY;
                ilO2.YA.IlO(ilO2.MY.uF());
            }
            this.MY.DM.ea();
            this.MY.lMM.oeT();
            this.MY.pP.hp();
            if (this.EO.MY()) {
                this.MY.vAh.IlO(this.EO);
                com.bytedance.sdk.openadsdk.component.reward.IlO.cl clVar = this.MY.vAh;
                if (this.hp != 0) {
                    z = true;
                } else {
                    z = false;
                }
                clVar.IlO(false, this, z);
            }
            this.hp++;
            ea();
            com.bytedance.sdk.openadsdk.component.reward.view.lEW lew = this.MY.tl;
            if (lew != null) {
                lew.Bc();
            }
            this.MY.OOq.IlO(this.tV);
            this.EO.es();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        com.bytedance.sdk.component.utils.oeT.IlO("BVA", "onStart ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        if (ilO == null) {
            return;
        }
        ilO.lMM.lMM();
        com.bytedance.sdk.openadsdk.utils.tV.IlO(this, this.MY.MY);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.component.utils.oeT.IlO("BVA", "onStop ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.EO;
        if (my == null) {
            return;
        }
        my.AXM();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        EV ev;
        super.onWindowFocusChanged(z);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        if (ilO != null && (ev = ilO.wPn) != null) {
            ev.MY(z);
            this.MY.wPn.EO(z);
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.MY;
        if (ilO2 != null) {
            com.bytedance.sdk.openadsdk.component.reward.MY.MY my = ilO2.qz;
            if (my instanceof com.bytedance.sdk.openadsdk.component.reward.MY.vCE) {
                ((com.bytedance.sdk.openadsdk.component.reward.MY.vCE) my).MY(z);
            }
        }
    }

    public void IlO() {
        setContentView(this.MY.zLG);
        this.MY.zLG.IlO(this.EO);
        this.EO.IlO(this, this.tV);
        this.EO.EV();
    }

    public void IlO(boolean z, int i) {
        IlO(z, false, i);
    }

    public void IlO(boolean z, boolean z2, int i) {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.EO;
        if (my == null) {
            return;
        }
        my.IlO(z, z2, false, i);
    }

    public void IlO(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.EO;
        if (my == null) {
            return;
        }
        my.IlO(message);
    }
}
