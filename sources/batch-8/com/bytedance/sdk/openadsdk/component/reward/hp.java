package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.wPn;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.model.pP;
import com.bytedance.sdk.openadsdk.core.xF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class hp {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile hp IlO;
    private com.bytedance.sdk.component.lEW.lEW Cc;
    private final Context MY;
    private final AtomicBoolean EO = new AtomicBoolean(false);
    private final List<MY> tV = Collections.synchronizedList(new ArrayList());
    private final wPn.IlO vCE = new wPn.IlO() { // from class: com.bytedance.sdk.openadsdk.component.reward.hp.6
        public void IlO(Context context, Intent intent, boolean z, int i) {
            if (z) {
                if (hp.this.Cc == null) {
                    hp hpVar = hp.this;
                    hpVar.Cc = new com.bytedance.sdk.openadsdk.component.reward.MY("net connect task", hpVar.tV);
                }
                com.bytedance.sdk.component.utils.DmF.IlO().post(hp.this.Cc);
            }
        }
    };

    public static class EO implements PAGRewardedAdLoadListener {
        private final AtomicInteger EO;
        private final PAGRewardedAdLoadListener IlO;
        private final AtomicBoolean MY;
        private final com.bytedance.sdk.openadsdk.core.model.IlO tV;

        private EO(PAGRewardedAdLoadListener pAGRewardedAdLoadListener, com.bytedance.sdk.openadsdk.core.model.IlO ilO) {
            this.MY = new AtomicBoolean(false);
            this.IlO = pAGRewardedAdLoadListener;
            this.tV = ilO;
            this.EO = new AtomicInteger(IlO());
        }

        private int IlO() {
            if (!this.tV.Cc()) {
                return 0;
            }
            int i = 0;
            for (int i2 = 0; i2 < this.tV.tV().size(); i2++) {
                oeT oet = this.tV.tV().get(i2);
                if (oet != null && !OOq.EO(oet) && oet.fdM() != null) {
                    i++;
                }
            }
            return i;
        }

        public void onError(int i, String str) {
            if (this.EO.decrementAndGet() > 0 || this.IlO == null || !this.MY.compareAndSet(false, true)) {
                return;
            }
            this.IlO.onError(i, str);
            com.bytedance.sdk.openadsdk.ea.EO.IlO("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.component.reward.hp.EO.1
                @Nullable
                public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", EO.this.tV.MY());
                    return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("choose_ad_load_error").MY(jSONObject.toString());
                }
            });
        }

        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            this.EO.decrementAndGet();
            if (this.IlO == null || !this.MY.compareAndSet(false, true)) {
                return;
            }
            this.IlO.onAdLoaded(pAGRewardedAd);
        }
    }

    public static class IlO implements PAGRewardedAdLoadListener {
        private final boolean Cc;
        private final com.bytedance.sdk.openadsdk.core.model.IlO EO;
        private final Context IlO;
        private final AdSlot MY;
        private final PAGRewardedAdLoadListener tV;

        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            hp.IlO(this.IlO).IlO(this.MY, this.EO, this.tV, pAGRewardedAd, this.Cc);
        }

        public void onError(int i, String str) {
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener = this.tV;
            if (pAGRewardedAdLoadListener != null) {
                pAGRewardedAdLoadListener.onError(i, str);
            }
        }

        public IlO(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.IlO ilO, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, boolean z) {
            this.IlO = context;
            this.MY = adSlot;
            this.EO = ilO;
            this.tV = pAGRewardedAdLoadListener;
            this.Cc = z;
        }
    }

    public static class MY extends com.bytedance.sdk.component.lEW.lEW {
        public final com.bytedance.sdk.openadsdk.core.model.IlO EO;
        public final oeT IlO;
        public final AdSlot MY;

        public MY(oeT oet, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.IlO ilO) {
            super("Reward Task");
            this.IlO = oet;
            this.MY = adSlot;
            this.EO = ilO;
        }

        @Override // java.lang.Runnable
        public void run() {
            oeT oet = this.IlO;
            if (oet == null || oet.fdM() == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.rp.IlO.MY myIlO = oeT.IlO(CacheDirFactory.getICacheDir(this.IlO.hHv()).IlO(), this.IlO);
            myIlO.IlO("material_meta", this.IlO);
            myIlO.IlO("ad_slot", this.MY);
            com.bytedance.sdk.openadsdk.core.rp.Cc.IlO.IlO(myIlO, new com.bykv.vk.openvk.IlO.IlO.IlO.Cc.MY() { // from class: com.bytedance.sdk.openadsdk.component.reward.hp.MY.1
                public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, int i, String str) {
                }

                public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, int i) {
                    rp rpVarIlO = rp.IlO(cl.IlO());
                    MY my = MY.this;
                    rpVarIlO.IlO(my.MY, my.EO);
                }
            });
        }
    }

    private void EO() {
        if (this.EO.get()) {
            this.EO.set(false);
            try {
                wPn.IlO(this.vCE);
            } catch (Exception unused) {
            }
        }
    }

    private void MY(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (TextUtils.isEmpty(adSlot.getBidAdm())) {
            com.bytedance.sdk.openadsdk.core.model.IlO IlO2 = rp.IlO(this.MY).IlO(adSlot.getCodeId(), true);
            if (IlO2 != null && IlO2.Cc()) {
                oeT oetVCE = IlO2.vCE();
                for (oeT oet : IlO2.tV()) {
                    if (oet.ssS() == null) {
                        oet.IlO(adSlot);
                    }
                }
                ea eaVar = new ea(this.MY, IlO2, adSlot);
                if (!IlO2.Bc() && !OOq.EO(oetVCE)) {
                    eaVar.MY();
                }
                if (pAGRewardedAdLoadListener != null) {
                    if (!IlO2.Bc() && cl.tV().cL() == 0) {
                        IlO(adSlot, IlO2, pAGRewardedAdLoadListener, (PAGRewardedAd) eaVar.IlO(), true);
                    }
                    EO eo = new EO(new IlO(this.MY, adSlot, IlO2, pAGRewardedAdLoadListener, true), IlO2);
                    for (int i = 0; i < IlO2.tV().size(); i++) {
                        IlO(IlO2.tV().get(i), adSlot, eo, eaVar, IlO2.Bc());
                        if (IlO2.hp()) {
                            break;
                        }
                    }
                }
                for (int i2 = 0; i2 < IlO2.tV().size(); i2++) {
                    com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO().IlO(IlO2.tV().get(i2), new com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO() { // from class: com.bytedance.sdk.openadsdk.component.reward.hp.1
                    });
                }
                return;
            }
        }
        IlO(adSlot, false, pAGRewardedAdLoadListener);
    }

    private hp(Context context) {
        Context applicationContext;
        if (context == null) {
            applicationContext = cl.IlO();
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.MY = applicationContext;
        MY();
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.Cc != null) {
            try {
                com.bytedance.sdk.component.utils.DmF.IlO().removeCallbacks(this.Cc);
            } catch (Exception unused) {
            }
            this.Cc = null;
        }
        EO();
    }

    public static hp IlO(Context context) {
        if (IlO == null) {
            synchronized (hp.class) {
                if (IlO == null) {
                    IlO = new hp(context);
                }
            }
        }
        return IlO;
    }

    public void IlO(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || !TextUtils.isEmpty(adSlot.getBidAdm()) || rp.IlO(this.MY).IlO(adSlot.getCodeId(), false) != null) {
            return;
        }
        IlO(adSlot, true, null);
    }

    public void IlO(String str, oeT oet) {
        rp.IlO(this.MY).IlO(str, oet);
    }

    public void IlO() {
        try {
            rp.IlO(this.MY).IlO();
        } catch (Throwable unused) {
        }
    }

    public void IlO(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        MY(adSlot, pAGRewardedAdLoadListener);
    }

    private void IlO(oeT oet, AdSlot adSlot, final EO eo, final ea eaVar, final boolean z) {
        boolean z2 = true;
        boolean z3 = false;
        if (eo == null || (!z && cl.tV().cL() != 1)) {
            z2 = false;
        }
        if (OOq.EO(oet)) {
            z3 = z2;
        } else {
            com.bytedance.sdk.openadsdk.core.rp.IlO.MY myIlO = oeT.IlO(CacheDirFactory.getICacheDir(oet.hHv()).IlO(), oet);
            myIlO.IlO("material_meta", oet);
            myIlO.IlO("ad_slot", adSlot);
            com.bytedance.sdk.openadsdk.core.rp.Cc.IlO.IlO(myIlO, new com.bykv.vk.openvk.IlO.IlO.IlO.Cc.MY() { // from class: com.bytedance.sdk.openadsdk.component.reward.hp.2
                public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo2, int i) {
                    Log.d("RewardVideoLoadManager", "onVideoPreloadSuccess: ");
                    if (eo != null) {
                        if (z || cl.tV().cL() == 1) {
                            eo.onAdLoaded(eaVar.IlO());
                        }
                    }
                }

                public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo2, int i, String str) {
                    if (eo != null) {
                        if (z || cl.tV().cL() == 1) {
                            eo.onError(i, str);
                        }
                    }
                }
            });
        }
        if (z3) {
            eo.onAdLoaded(eaVar.IlO());
        }
    }

    private void IlO(final AdSlot adSlot, final boolean z, final PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (com.bytedance.sdk.component.utils.ea.tV()) {
            com.bykv.vk.openvk.IlO.IlO.IlO.Bc.MY.IlO(adSlot.getBidAdm());
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        pP pPVar = new pP();
        pPVar.MY = z ? 2 : 1;
        if (cl.tV().EV(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            pPVar.lEW = 2;
        }
        cl.EO().IlO(adSlot, pPVar, 7, new xF.IlO() { // from class: com.bytedance.sdk.openadsdk.component.reward.hp.3
            public void IlO(int i, String str) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2;
                if (z || (pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener) == null) {
                    return;
                }
                pAGRewardedAdLoadListener2.onError(i, str);
            }

            public void IlO(com.bytedance.sdk.openadsdk.core.model.IlO ilO, com.bytedance.sdk.openadsdk.core.model.EO eo) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2;
                if (ilO.tV() != null && !ilO.tV().isEmpty()) {
                    ea eaVar = new ea(hp.this.MY, ilO, adSlot);
                    if (!z) {
                        if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                            com.bytedance.sdk.openadsdk.xF.IlO.tV.IlO().IlO(ilO.tV().isEmpty() ? null : ilO.tV().get(0));
                            com.bytedance.sdk.openadsdk.ea.EO.IlO(ilO.vCE(), System.currentTimeMillis() - jCurrentTimeMillis);
                        }
                        if (!ilO.Bc() && pAGRewardedAdLoadListener != null && cl.tV().cL() == 0) {
                            hp.this.IlO(adSlot, ilO, pAGRewardedAdLoadListener, (PAGRewardedAd) eaVar.IlO(), false);
                        }
                    }
                    com.bytedance.sdk.openadsdk.hp.IlO.IlO().IlO(ilO.vCE());
                    EO eo2 = new EO(new IlO(hp.this.MY, adSlot, ilO, pAGRewardedAdLoadListener, false), ilO);
                    for (int i = 0; i < ilO.tV().size(); i++) {
                        hp.this.IlO(ilO, ilO.tV().get(i), eaVar, adSlot, z, eo2, ilO.Bc());
                        if (ilO.hp()) {
                            return;
                        }
                    }
                    return;
                }
                if (z || (pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener) == null) {
                    return;
                }
                pAGRewardedAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.lEW.IlO(-3));
                eo.IlO(-3);
                com.bytedance.sdk.openadsdk.core.model.EO.IlO(eo);
            }
        });
    }

    private void MY(AdSlot adSlot) {
        if (Cc.MY() != 2) {
            return;
        }
        rp.IlO(this.MY).IlO(adSlot.getCodeId());
    }

    private void MY() {
        if (this.EO.get()) {
            return;
        }
        this.EO.set(true);
        wPn.IlO(this.vCE, this.MY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(final com.bytedance.sdk.openadsdk.core.model.IlO ilO, oeT oet, final ea eaVar, final AdSlot adSlot, final boolean z, final EO eo, final boolean z2) {
        com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO().IlO(oet, new com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO() { // from class: com.bytedance.sdk.openadsdk.component.reward.hp.4
        });
        boolean z3 = true;
        if (z && !OOq.EO(oet) && cl.tV().tl(adSlot.getCodeId()).tV == 1 && !com.bytedance.sdk.component.utils.xF.tV(this.MY)) {
            IlO(new MY(oet, adSlot, ilO));
            return;
        }
        boolean z4 = false;
        if (eo == null || (!z2 && cl.tV().cL() != 1)) {
            z3 = false;
        }
        if (!OOq.EO(oet)) {
            if (oet.fdM() != null) {
                com.bytedance.sdk.openadsdk.core.rp.IlO.MY myIlO = oeT.IlO(CacheDirFactory.getICacheDir(oet.hHv()).IlO(), oet);
                myIlO.IlO("material_meta", oet);
                myIlO.IlO("ad_slot", adSlot);
                com.bytedance.sdk.openadsdk.core.rp.Cc.IlO.IlO(myIlO, new com.bykv.vk.openvk.IlO.IlO.IlO.Cc.MY() { // from class: com.bytedance.sdk.openadsdk.component.reward.hp.5
                    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo2, int i) {
                        eaVar.MY();
                        if (z) {
                            rp.IlO(hp.this.MY).IlO(adSlot, ilO);
                        } else if (eo != null) {
                            if (z2 || cl.tV().cL() == 1) {
                                eo.onAdLoaded(eaVar.IlO());
                            }
                        }
                    }

                    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo2, int i, String str) {
                        if (eo != null) {
                            if (z2 || cl.tV().cL() == 1) {
                                eo.onError(i, str);
                            }
                        }
                    }
                });
            } else {
                z4 = z3;
            }
            z3 = z4;
        } else if (z) {
            rp.IlO(this.MY).IlO(adSlot, ilO);
        }
        if (z3) {
            eo.onAdLoaded(eaVar.IlO());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.IlO ilO, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, PAGRewardedAd pAGRewardedAd, boolean z) {
        if (pAGRewardedAdLoadListener != null) {
            pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
        }
        int iMY = Cc.MY();
        if (!z) {
            if (iMY == 2) {
                rp.IlO(this.MY).IlO(adSlot, ilO);
                MY(adSlot);
                return;
            }
            return;
        }
        if (iMY == 2) {
            MY(adSlot);
        } else if (iMY == 1) {
            rp.IlO(this.MY).IlO(adSlot.getCodeId(), null);
        }
    }

    private void IlO(MY my) {
        if (my == null) {
            return;
        }
        if (this.tV.size() > 0) {
            this.tV.remove(0);
        }
        this.tV.add(my);
    }
}
