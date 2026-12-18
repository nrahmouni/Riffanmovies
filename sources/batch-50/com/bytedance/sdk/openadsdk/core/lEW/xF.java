package com.bytedance.sdk.openadsdk.core.lEW;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.dY;
import com.bytedance.sdk.openadsdk.core.lMM;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.vSq;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.google.ads.mediation.applovin.AppLovinMediationAdapter;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.PangleVideoBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class xF extends com.bytedance.sdk.openadsdk.core.Cc.EO implements com.bytedance.sdk.component.adexpress.MY.ea, com.bytedance.sdk.component.adexpress.MY.lEW, com.bytedance.sdk.component.adexpress.dynamic.tV, com.bytedance.sdk.openadsdk.core.MY.IlO.IlO, bWL {
    public static int vAh = 500;
    private final ViewTreeObserver.OnScrollChangedListener AK;
    public HashSet<String> AXM;
    private float BO;
    private boolean BS;
    private DmF Bc;
    private PAGExpressAdWrapperListener Cc;
    private String DM;
    public final Context DmF;
    private kBB Dxv;
    private com.bytedance.sdk.openadsdk.EO.EO EO;
    public AdSlot EV;
    private ThemeStatusBroadcastReceiver Ea;
    private EO HSR;
    private com.bytedance.sdk.component.adexpress.MY.DmF HTA;
    private final SparseArray<com.bytedance.sdk.openadsdk.core.MY.EO.IlO> Hg;
    private boolean IlO;
    private com.bytedance.sdk.component.adexpress.MY.zPa Jz;
    private final Runnable KC;
    private int MY;
    public String NV;
    public com.bytedance.sdk.openadsdk.tV.Bc OOq;
    private com.bytedance.sdk.component.adexpress.MY.hp Tx;
    private String YA;
    public boolean bWL;
    public boolean cL;
    public boolean cl;
    private float dY;
    private long dm;
    public boolean ea;
    public int es;
    private com.bytedance.sdk.component.adexpress.MY.NV.IlO fdM;
    private final AtomicBoolean gQ;
    private com.bytedance.sdk.openadsdk.core.EO.DmF gm;
    private List<com.bytedance.sdk.component.adexpress.MY.NV> hL;
    public FrameLayout hp;
    private com.bytedance.sdk.openadsdk.core.NV.Cc.EO ii;
    public boolean kBB;
    private String lEW;
    private float lMM;
    private com.bytedance.sdk.openadsdk.core.NV.EO.MY mmj;
    private com.bytedance.sdk.openadsdk.core.NV.MY.Bc nm;
    private com.bytedance.sdk.openadsdk.tV.tV.Cc nvX;
    public com.bytedance.sdk.component.adexpress.MY.MY oc;
    public ViewGroup oeT;
    private int pFe;
    public int pP;
    private final Runnable quf;
    private float qvT;
    private float qz;
    public com.bytedance.sdk.openadsdk.core.model.oeT rp;
    private oeT ssS;
    private TTDislikeDialogAbstract tV;
    public boolean tl;
    private float ts;
    private final Runnable uvo;
    private lEW vCE;
    public com.bytedance.sdk.component.adexpress.MY.tV<? extends View> vSq;
    private com.bytedance.sdk.component.adexpress.MY.vCE wD;
    public long wPn;
    public String xF;
    private com.bytedance.sdk.openadsdk.core.EO.Bc.IlO zLG;
    public com.bytedance.sdk.component.adexpress.MY.EO zPa;

    public xF(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.oeT oet, AdSlot adSlot, String str) {
        super(context);
        this.IlO = true;
        this.MY = 0;
        this.NV = "embeded_ad";
        this.lEW = null;
        this.ea = false;
        this.cl = false;
        this.cL = true;
        this.es = -1;
        this.YA = "";
        this.kBB = false;
        this.BS = true;
        this.pP = -1;
        this.OOq = new com.bytedance.sdk.openadsdk.tV.Bc();
        this.wPn = 0L;
        this.gQ = new AtomicBoolean(false);
        this.AK = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.lEW.xF.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                xF xFVar = xF.this;
                if (xFVar.cL) {
                    xFVar.vAh();
                    xF xFVar2 = xF.this;
                    xFVar2.removeCallbacks(xFVar2.quf);
                    xF xFVar3 = xF.this;
                    xFVar3.postDelayed(xFVar3.quf, 500L);
                }
            }
        };
        this.quf = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.lEW.xF.2
            @Override // java.lang.Runnable
            public void run() {
                if (!dY.IlO(xF.this, 0, 5, false)) {
                    xF.this.vCE(8);
                } else {
                    xF xFVar = xF.this;
                    xFVar.vCE(xFVar.getVisibility());
                }
            }
        };
        this.uvo = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.lEW.xF.3
            @Override // java.lang.Runnable
            public void run() {
                xF.this.vCE(0);
            }
        };
        this.KC = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.lEW.xF.4
            @Override // java.lang.Runnable
            public void run() {
                xF.this.vCE(8);
            }
        };
        this.pFe = 8;
        this.Hg = new SparseArray<>();
        this.qz = -1.0f;
        this.qvT = -1.0f;
        this.ts = -1.0f;
        this.BO = -1.0f;
        this.dm = 0L;
        this.NV = str;
        this.DmF = context;
        this.rp = oet;
        this.EV = adSlot;
        this.kBB = false;
        Bc();
    }

    public int Cc() {
        return 0;
    }

    public long EO() {
        return 0L;
    }

    public void IlO() {
    }

    public void IlO(int i) {
    }

    public void IlO(int i, com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
    }

    public void IlO(int i, String str) {
    }

    public void IlO(com.bytedance.sdk.component.adexpress.MY.hp.IlO ilO) {
    }

    public void IlO(String str, JSONObject jSONObject) {
    }

    public void IlO(boolean z, String str) {
    }

    public boolean IlO(com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
        return true;
    }

    public boolean IlO(JSONObject jSONObject) {
        return false;
    }

    public void MY() {
    }

    public void MY(int i) {
    }

    public void MY(JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Cc.EO, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/lEW/xF;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, motionEvent);
        return safedk_xF_dispatchTouchEvent_0aba22d37c1fe3b36fcaec2292b55be1(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.Cc.EO, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void onvideoComplate() {
    }

    public void setTimeUpdate(int i) {
    }

    public long tV() {
        return 0L;
    }

    public void vCE() {
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003e */
    private void DmF() {
        long jOptLong;
        boolean z;
        com.bytedance.sdk.component.adexpress.MY.hp.IlO ilO;
        com.bytedance.sdk.openadsdk.tV.cl clVar = new com.bytedance.sdk.openadsdk.tV.cl(1, this.NV, this.rp);
        this.nvX = clVar;
        this.HTA = new hp(clVar, this.NV, this.rp, this.lEW);
        final boolean zKC = this.rp.KC();
        try {
            com.bytedance.sdk.openadsdk.core.model.oeT.IlO ilOUvo = this.rp.uvo();
            if (ilOUvo != null) {
                String strEV = ilOUvo.EV();
                if (TextUtils.isEmpty(strEV)) {
                    jOptLong = 0;
                } else {
                    jOptLong = PangleVideoBridge.jsonObjectInit(strEV).optLong("render_delay_time");
                }
            } else {
                jOptLong = 0;
            }
        } catch (Exception unused) {
        }
        try {
            z = !com.bytedance.sdk.openadsdk.core.model.oeT.Cc(this.rp) && com.bytedance.sdk.openadsdk.core.cl.tV().rp(this.lEW) == 1;
            try {
                if (!com.bytedance.sdk.openadsdk.core.settings.hp.aP().hp(this.lEW) || this.rp.vAh() == 5 || this.rp.vAh() == 6 || this.rp.fHv() == 3) {
                    z = true;
                }
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            z = false;
        }
        long jMin = Math.min(Math.max(jOptLong, 0L), 10000L);
        int renderTimeout = getRenderTimeout();
        double dVCE = this.rp.fdM() != null ? this.rp.fdM().vCE() * ((double) this.rp.fdM().oeT()) : 0.0d;
        int i = this.pP;
        this.tl = i != -1 && i < ((int) dVCE);
        if (com.bytedance.sdk.openadsdk.core.NV.tV.IlO(this.rp) || com.bytedance.sdk.openadsdk.core.NV.tV.MY(this.rp)) {
            com.bytedance.sdk.openadsdk.core.NV.Cc.IlO.IlO ilO2 = new com.bytedance.sdk.openadsdk.core.NV.Cc.IlO.IlO();
            if (com.bytedance.sdk.openadsdk.core.NV.tV.IlO(this.rp)) {
                ilO2.IlO(com.bytedance.sdk.openadsdk.core.NV.tV.IlO(this.rp, this.NV));
            }
            ilO2.IlO((com.bytedance.adsdk.ugeno.core.zPa) this.HTA);
            ilO2.IlO(this.dY);
            ilO2.MY(this.lMM);
            ilO = ilO2;
        } else {
            ilO = new com.bytedance.sdk.component.adexpress.MY.hp.IlO();
        }
        ilO.Cc(zKC);
        ilO.IlO(this.NV).MY(this.rp.ED()).EO(this.rp.tcT()).tV(this.rp.KT()).IlO(this.HTA).tV(this.rp.BK()).IlO(renderTimeout).MY(this.rp.uF()).EO(this.BS).MY(this.rp.DM()).IlO(jMin).EO(this.rp.Jz()).IlO(com.bytedance.sdk.openadsdk.core.lEW.IlO.MY.MY(this.rp)).tV(z).Cc(this.pP).IlO(this.tl).IlO(dVCE).vCE(com.bytedance.sdk.openadsdk.core.settings.hp.aP().BO()).Bc(this.rp.Uj().IlO()).lEW(this.rp.Uj().MY()).IlO(new com.bytedance.sdk.component.adexpress.MY.Cc() { // from class: com.bytedance.sdk.openadsdk.core.lEW.xF.5
            public JSONObject IlO() {
                try {
                    xF xFVar = xF.this;
                    com.bytedance.sdk.openadsdk.core.model.oeT oet = xFVar.rp;
                    if (oet == null) {
                        xFVar.YA = "material is null";
                        return null;
                    }
                    if (zKC) {
                        xFVar.ssS = new oeT();
                        float f = xF.this.dY;
                        float f2 = xF.this.lMM;
                        xF xFVar2 = xF.this;
                        JSONObject jSONObjectIlO = com.bytedance.sdk.openadsdk.core.lEW.IlO.MY.IlO(f, f2, xFVar2.ea, xFVar2.rp, xFVar2.NV, xFVar2.ssS);
                        xF.this.YA = com.bytedance.sdk.openadsdk.core.lEW.IlO.MY.IlO();
                        return jSONObjectIlO;
                    }
                    if (!com.bytedance.sdk.openadsdk.core.NV.tV.IlO(oet)) {
                        float f3 = xF.this.dY;
                        float f4 = xF.this.lMM;
                        xF xFVar3 = xF.this;
                        JSONObject jSONObjectIlO2 = com.bytedance.sdk.openadsdk.core.lEW.IlO.MY.IlO(f3, f4, xFVar3.ea, xFVar3.rp);
                        xF.this.MY(jSONObjectIlO2);
                        return jSONObjectIlO2;
                    }
                    xF.this.ssS = new oeT();
                    xF xFVar4 = xF.this;
                    JSONObject jSONObjectIlO3 = com.bytedance.sdk.openadsdk.core.NV.tV.IlO(xFVar4.rp, xFVar4.ssS);
                    xF.this.YA = com.bytedance.sdk.openadsdk.core.NV.tV.IlO();
                    return jSONObjectIlO3;
                } catch (Throwable unused4) {
                    return null;
                }
            }
        });
        IlO(ilO);
        this.Tx = ilO.IlO();
    }

    private void EV() {
        this.MY = this.rp.nvX();
        try {
            rp();
            oeT();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.oeT.IlO("NativeExpressView", "NativeExpressView dynamicRender fail", e);
        }
        boolean z = this.rp.YA() == 1;
        this.IlO = z;
        if (z) {
            com.bytedance.sdk.component.adexpress.MY.vCE vce = new com.bytedance.sdk.component.adexpress.MY.vCE(this.DmF, this.Tx, new AXM(this, this.Ea, this.Tx));
            this.wD = vce;
            this.hL.add(vce);
        }
        Objects.toString(this.hL);
        this.fdM = new com.bytedance.sdk.component.adexpress.MY.rp(this.hL, this.HTA);
    }

    private void NV() {
        if (this.rp.OyN() == 1 && this.rp.xJ()) {
            com.bytedance.sdk.component.adexpress.MY.vCE vce = new com.bytedance.sdk.component.adexpress.MY.vCE(this.DmF, this.Tx, new AXM(this, this.Ea, this.Tx));
            this.wD = vce;
            this.hL.add(vce);
            this.fdM = new com.bytedance.sdk.component.adexpress.MY.rp(this.hL, this.HTA);
            return;
        }
        if (OOq()) {
            EV();
            return;
        }
        try {
            rp();
            kBB kbb = new kBB(this.DmF, this.Tx, this.Ea, this.nvX, this.rp);
            this.Dxv = kbb;
            com.bytedance.sdk.component.adexpress.MY.zPa zpa = new com.bytedance.sdk.component.adexpress.MY.zPa(this.DmF, this.Tx, kbb, this);
            this.Jz = zpa;
            this.hL.add(zpa);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.oeT.IlO("NativeExpressView", "NativeExpressView dynamicRender fail", e);
        }
        com.bytedance.sdk.component.adexpress.MY.vCE vce2 = new com.bytedance.sdk.component.adexpress.MY.vCE(this.DmF, this.Tx, new AXM(this, this.Ea, this.Tx));
        this.wD = vce2;
        this.hL.add(vce2);
        this.fdM = new com.bytedance.sdk.component.adexpress.MY.rp(this.hL, this.HTA);
    }

    private boolean OOq() {
        return TextUtils.equals(this.NV, "fullscreen_interstitial_ad") || TextUtils.equals(this.NV, "rewarded_video") || TextUtils.equals("open_ad", this.NV) || kBB.MY(this.NV) || TextUtils.equals(this.NV, "embeded_ad");
    }

    private int getAdSlotType() {
        String str = this.NV;
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return 1;
            case "rewarded_video":
                return 7;
            case "open_ad":
                return 3;
            case "fullscreen_interstitial_ad":
                return 8;
            case "interaction":
                return 2;
            default:
                return 5;
        }
    }

    private boolean kBB() {
        return com.bytedance.sdk.openadsdk.core.model.oeT.Cc(this.rp);
    }

    private void lEW() {
        com.bytedance.sdk.openadsdk.core.model.oeT.IlO ilOUvo = this.rp.uvo();
        if (!TextUtils.equals(this.NV, "embeded_ad") || ilOUvo == null) {
            return;
        }
        String strRp = ilOUvo.rp();
        if (TextUtils.isEmpty(strRp)) {
            return;
        }
        try {
            JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(strRp);
            int iOptInt = jSONObjectJsonObjectInit.optInt("width");
            int iOptInt2 = jSONObjectJsonObjectInit.optInt("height");
            if (iOptInt == 0 || iOptInt2 == 0) {
                return;
            }
            this.lMM = iOptInt2;
            this.dY = iOptInt;
        } catch (Exception unused) {
        }
    }

    private void oeT() {
        com.bytedance.sdk.openadsdk.core.model.oeT oet = this.rp;
        if (oet == null || oet.OyN() != 1 || this.rp.oc() == 2) {
            com.bytedance.sdk.openadsdk.core.vCE.IlO.IlO ilO = new com.bytedance.sdk.openadsdk.core.vCE.IlO.IlO();
            int i = this.MY;
            if (i != 0) {
                if (i == 3) {
                    com.bytedance.sdk.component.adexpress.dynamic.Cc.Bc bc = new com.bytedance.sdk.component.adexpress.dynamic.Cc.Bc();
                    Context applicationContext = this.DmF.getApplicationContext();
                    com.bytedance.sdk.component.adexpress.MY.hp hpVar = this.Tx;
                    ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver = this.Ea;
                    boolean z = this.kBB;
                    com.bytedance.sdk.component.adexpress.MY.MY my = new com.bytedance.sdk.component.adexpress.MY.MY(applicationContext, hpVar, themeStatusBroadcastReceiver, z, bc, this, ilO, new vCE(this.DmF, themeStatusBroadcastReceiver, z, bc, hpVar, ilO));
                    this.oc = my;
                    this.hL.add(my);
                    return;
                }
                if (i == 7) {
                    com.bytedance.sdk.openadsdk.core.NV.Cc.EO eo = new com.bytedance.sdk.openadsdk.core.NV.Cc.EO(this.DmF, this.rp, this.kBB, (com.bytedance.sdk.openadsdk.core.NV.Cc.IlO) this.Tx, this);
                    this.ii = eo;
                    com.bytedance.sdk.openadsdk.core.NV.MY.Bc bc2 = new com.bytedance.sdk.openadsdk.core.NV.MY.Bc(this.DmF, eo, this, this.Tx);
                    this.nm = bc2;
                    this.hL.add(bc2);
                    return;
                }
                if (i != 9) {
                    if (i != 10) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.NV.Cc.vCE vce = new com.bytedance.sdk.openadsdk.core.NV.Cc.vCE(this.DmF, this.rp, this.kBB, (com.bytedance.sdk.openadsdk.core.NV.Cc.IlO) this.Tx, this);
                    this.ii = vce;
                    com.bytedance.sdk.openadsdk.core.NV.MY.Bc bc3 = new com.bytedance.sdk.openadsdk.core.NV.MY.Bc(this.DmF, vce, this, this.Tx);
                    this.nm = bc3;
                    this.hL.add(bc3);
                    return;
                }
            }
            kBB kbb = new kBB(this.DmF, this.Tx, this.Ea, this.nvX, this.rp);
            this.Dxv = kbb;
            com.bytedance.sdk.component.adexpress.MY.zPa zpa = new com.bytedance.sdk.component.adexpress.MY.zPa(this.DmF, this.Tx, kbb, this);
            this.Jz = zpa;
            this.hL.add(zpa);
        }
    }

    private void pP() {
        List<com.bytedance.sdk.component.adexpress.MY.NV> list = this.hL;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.MY.NV> it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    private void tl() {
        List<com.bytedance.sdk.component.adexpress.MY.NV> list = this.hL;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.MY.NV> it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vAh() {
        if (this.gQ.get()) {
            this.OOq.IlO(System.currentTimeMillis(), dY.IlO(this));
        }
    }

    public void AXM() {
        com.bytedance.sdk.openadsdk.core.NV.EO.MY my = new com.bytedance.sdk.openadsdk.core.NV.EO.MY(this.DmF, this.rp);
        this.mmj = my;
        my.IlO(this);
        this.mmj.IlO(new com.bytedance.sdk.openadsdk.core.NV.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.core.lEW.xF.7
        });
    }

    public void Bc() {
        this.AXM = new HashSet<>();
        this.Ea = new ThemeStatusBroadcastReceiver();
        AdSlot adSlot = this.EV;
        if (adSlot != null) {
            this.dY = adSlot.getExpressViewAcceptedWidth();
            this.lMM = this.EV.getExpressViewAcceptedHeight();
            lEW();
            this.lEW = this.EV.getCodeId();
            if (TextUtils.equals(this.NV, "fullscreen_interstitial_ad")) {
                this.pP = this.rp.IlO();
            } else if (TextUtils.equals(this.NV, "rewarded_video")) {
                this.pP = this.rp.MY();
            } else if (TextUtils.equals(this.NV, "open_ad")) {
                com.bytedance.sdk.openadsdk.core.model.oeT oet = this.rp;
                if (oet == null || oet.tV() < 0) {
                    this.pP = com.bytedance.sdk.openadsdk.core.cl.tV().AXM(this.lEW);
                } else {
                    this.pP = this.rp.tV();
                }
                if (this.pP < 0) {
                    this.pP = 5;
                }
            }
        }
        setBackgroundColor(0);
        if (this.rp.Os()) {
            this.HSR = new EO(this.DmF, this, this.rp, this.NV);
            return;
        }
        DmF();
        this.hL = new ArrayList();
        NV();
        com.bytedance.sdk.component.adexpress.MY.zPa zpa = this.Jz;
        if (zpa != null) {
            this.Dxv = (kBB) zpa.MY();
        }
        vSq jsObject = getJsObject();
        if (jsObject != null) {
            jsObject.vCE(this.NV);
        }
    }

    public void Cc(int i) {
        if (com.bytedance.sdk.openadsdk.core.model.es.EO(this.rp)) {
            com.bytedance.sdk.component.adexpress.MY.tV<? extends View> tVVar = this.vSq;
            if (tVVar instanceof kBB) {
                ((kBB) tVVar).MY(i);
            }
        }
    }

    public com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO EO(int i) {
        return new com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(i);
    }

    public void MY(int i, int i2) {
        int iMin;
        if (TextUtils.equals(this.NV, "banner_ad")) {
            return;
        }
        int i3 = this.pP;
        int i4 = ((i2 < i3 || i3 < 0 || !(this.tl || TextUtils.equals(this.NV, "open_ad"))) && !((i == 0 && TextUtils.equals(this.NV, "open_ad")) || Cc() == 5)) ? 0 : 1;
        if (i2 <= this.pP) {
            com.bytedance.sdk.openadsdk.core.model.oeT oet = this.rp;
            iMin = (oet == null || oet.fdM() == null) ? this.pP - i2 : (int) (Math.min(this.pP, this.rp.fdM().vCE() * ((double) this.rp.fdM().oeT())) - ((double) i2));
        } else {
            iMin = 0;
        }
        com.bytedance.sdk.component.adexpress.MY.MY my = this.oc;
        if (my != null && my.MY() != null) {
            this.oc.MY().setTime(String.valueOf(i), i4, iMin, false);
        }
        com.bytedance.sdk.component.adexpress.MY.tV<? extends View> tVVar = this.vSq;
        if (tVVar instanceof com.bytedance.sdk.openadsdk.core.NV.Cc.EO) {
            ((com.bytedance.sdk.openadsdk.core.NV.Cc.EO) tVVar).setTime(String.valueOf(i), i4, iMin, false);
        }
    }

    public void a_(int i) {
        com.bytedance.sdk.component.adexpress.MY.DmF dmF = this.HTA;
        if (dmF != null) {
            if (!this.IlO) {
                dmF.lEW();
            }
            this.HTA.DmF();
            ((hp) this.HTA).EV();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.Cc;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderFail(this, com.bytedance.sdk.openadsdk.core.lEW.IlO(i), i);
        }
        oeT oet = this.ssS;
        if (oet != null) {
            oet.IlO(this.rp, this.NV);
        }
    }

    public void bWL() {
        if (this.rp == null) {
            return;
        }
        this.wPn = SystemClock.elapsedRealtime();
        if (this.rp.Os()) {
            EO eo = this.HSR;
            if (eo == null) {
                a_(AppLovinMediationAdapter.ERROR_PRESENTATON_AD_NOT_READY);
                return;
            } else {
                eo.IlO(this);
                this.HSR.IlO();
                return;
            }
        }
        this.nvX.IlO();
        com.bytedance.sdk.component.adexpress.MY.NV.IlO ilO = this.fdM;
        if (ilO != null) {
            ilO.IlO(this);
        }
        try {
            this.fdM.IlO();
        } catch (Throwable unused) {
        }
    }

    public boolean cL() {
        com.bytedance.sdk.component.adexpress.MY.tV<? extends View> tVVar = this.vSq;
        return tVVar != null && (tVVar instanceof AXM);
    }

    public void cl() {
        try {
            FrameLayout frameLayout = this.hp;
            if (frameLayout == null || frameLayout.getParent() == null) {
                return;
            }
            removeView(this.hp);
        } catch (Throwable unused) {
        }
    }

    public void ea() {
        kBB kbb = this.Dxv;
        if (kbb == null || kbb.MY() == null) {
            return;
        }
        this.Dxv.vCE();
    }

    public void es() {
        com.bytedance.sdk.openadsdk.core.model.oeT oet = this.rp;
        if (oet == null || oet.QfH() == null || this.rp.QfH().IlO() == null) {
            return;
        }
        this.rp.QfH().IlO().Cc(getVideoProgress());
    }

    public com.bytedance.sdk.openadsdk.tV.Bc getAdShowTime() {
        return this.OOq;
    }

    public EO getBrandBannerController() {
        return this.HSR;
    }

    public lEW getClickCreativeListener() {
        return this.vCE;
    }

    public DmF getClickListener() {
        return this.Bc;
    }

    public String getClosedListenerKey() {
        return this.DM;
    }

    public int getDynamicShowType() {
        com.bytedance.sdk.component.adexpress.MY.tV<? extends View> tVVar = this.vSq;
        if (tVVar != null) {
            return tVVar.EO();
        }
        return 0;
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.lMM).intValue();
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.dY).intValue();
    }

    public vSq getJsObject() {
        kBB kbb = this.Dxv;
        if (kbb != null) {
            return kbb.zPa();
        }
        return null;
    }

    public int getRenderEngineCacheType() {
        NV nvEa;
        com.bytedance.sdk.component.adexpress.MY.tV<? extends View> tVVar = this.vSq;
        if (!(tVVar instanceof kBB) || (nvEa = ((kBB) tVVar).ea()) == null) {
            return 0;
        }
        return nvEa.IlO();
    }

    public String getUgenTemplateErrorReason() {
        return this.YA;
    }

    public long getVideoProgress() {
        com.bytedance.sdk.openadsdk.core.EO.DmF dmF = this.gm;
        if (dmF != null) {
            return dmF.getVideoProgress();
        }
        return 0L;
    }

    public com.bytedance.sdk.component.DmF.vCE getWebView() {
        kBB kbb = this.Dxv;
        if (kbb == null) {
            return null;
        }
        return kbb.IlO();
    }

    public void hp() {
        com.bytedance.sdk.component.adexpress.MY.tV<? extends View> tVVar = this.vSq;
        if (tVVar instanceof kBB) {
            if (tVVar == null) {
                return;
            }
            ((kBB) tVVar).lEW();
            com.bytedance.sdk.openadsdk.core.model.oeT oet = this.rp;
            com.bytedance.sdk.component.utils.DmF.MY().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.lEW.xF.6
                @Override // java.lang.Runnable
                public void run() {
                    xF.this.Cc(1);
                }
            }, ((long) (oet != null ? oet.zPa().tV() : 5)) * 1000);
        }
        com.bytedance.sdk.openadsdk.core.model.oeT oet2 = this.rp;
        if (oet2 != null && oet2.QfH() != null && this.rp.QfH().IlO() != null) {
            this.rp.QfH().IlO().IlO(0L);
        }
        if ((this.vSq instanceof com.bytedance.sdk.openadsdk.core.NV.Cc.vCE) && com.bytedance.sdk.openadsdk.core.model.ea.IlO(this.rp)) {
            IlO(this.vSq);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b3 */
    public boolean safedk_xF_dispatchTouchEvent_0aba22d37c1fe3b36fcaec2292b55be1(MotionEvent p0) {
        int i;
        SparseArray<com.bytedance.sdk.openadsdk.core.MY.EO.IlO> sparseArray;
        lEW lew = this.vCE;
        int i2 = 0;
        if (lew != null) {
            lew.MY(p0.getDeviceId());
            this.vCE.IlO(p0.getSource());
            this.vCE.EO(p0.getToolType(0));
        }
        DmF dmF = this.Bc;
        if (dmF != null) {
            dmF.MY(p0.getDeviceId());
            this.Bc.IlO(p0.getSource());
            this.Bc.EO(p0.getToolType(0));
        }
        int actionMasked = p0.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                i = 3;
            } else if (actionMasked != 2) {
                i2 = actionMasked != 3 ? -1 : 4;
            } else {
                this.ts += Math.abs(p0.getX() - this.qz);
                this.BO += Math.abs(p0.getY() - this.qvT);
                this.qz = p0.getX();
                this.qvT = p0.getY();
                i = (System.currentTimeMillis() - this.dm <= 200 || (this.ts <= 8.0f && this.BO <= 8.0f)) ? 2 : 1;
            }
            sparseArray = this.Hg;
            if (sparseArray != null) {
                sparseArray.put(p0.getActionMasked(), new com.bytedance.sdk.openadsdk.core.MY.EO.IlO(i, p0.getSize(), p0.getPressure(), System.currentTimeMillis()));
            }
            return super.dispatchTouchEvent(p0);
        }
        this.qz = p0.getRawX();
        this.qvT = p0.getRawY();
        this.dm = System.currentTimeMillis();
        i = i2;
        sparseArray = this.Hg;
        if (sparseArray != null) {
            sparseArray.put(p0.getActionMasked(), new com.bytedance.sdk.openadsdk.core.MY.EO.IlO(i, p0.getSize(), p0.getPressure(), System.currentTimeMillis()));
        }
        return super.dispatchTouchEvent(p0);
    }

    public void setBackupListener(com.bytedance.sdk.component.adexpress.MY.EO eo) {
        this.zPa = eo;
        com.bytedance.sdk.component.adexpress.MY.vCE vce = this.wD;
        if (vce != null) {
            vce.IlO(eo);
        }
    }

    public void setBannerClickClosedListener(com.bytedance.sdk.openadsdk.core.EO.Bc.IlO ilO) {
        this.zLG = ilO;
    }

    public void setClickCreativeListener(lEW lew) {
        this.vCE = lew;
        if (lew != null) {
            lew.IlO(this);
        }
    }

    public void setClickListener(DmF dmF) {
        this.Bc = dmF;
    }

    public void setClosedListenerKey(String str) {
        this.DM = str;
        EO eo = this.HSR;
        if (eo != null) {
            eo.IlO(str);
        }
    }

    public void setDislike(com.bytedance.sdk.openadsdk.EO.EO eo) {
        IlO ilO;
        com.bytedance.sdk.component.adexpress.MY.tV<? extends View> tVVar = this.vSq;
        if (tVVar != null && (tVVar instanceof AXM) && (ilO = (IlO) tVVar.Cc()) != null) {
            ilO.setDislikeInner(eo);
        }
        EO eo2 = this.HSR;
        if (eo2 != null) {
            eo2.IlO(eo);
        }
        this.EO = eo;
    }

    public void setExpressInteractionListener(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        this.Cc = pAGExpressAdWrapperListener;
        EO eo = this.HSR;
        if (eo != null) {
            eo.IlO(pAGExpressAdWrapperListener);
        }
    }

    public void setJsbLandingPageOpenListener(com.bytedance.sdk.openadsdk.core.widget.Cc cc) {
        if (this.Dxv != null && getJsObject() != null) {
            getJsObject().IlO(cc);
        }
        com.bytedance.sdk.openadsdk.core.NV.Cc.EO eo = this.ii;
        if (eo != null) {
            eo.IlO(cc);
        }
    }

    public void setOuterDislike(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        IlO ilO;
        com.bytedance.sdk.component.adexpress.MY.tV<? extends View> tVVar = this.vSq;
        if (tVVar != null && (tVVar instanceof AXM) && (ilO = (IlO) tVVar.Cc()) != null) {
            ilO.setDislikeOuter(tTDislikeDialogAbstract);
        }
        EO eo = this.HSR;
        if (eo != null) {
            eo.IlO(tTDislikeDialogAbstract);
        }
        this.tV = tTDislikeDialogAbstract;
    }

    public void setSoundMute(boolean z) {
        this.kBB = z;
        com.bytedance.sdk.component.adexpress.MY.MY my = this.oc;
        if (my != null && my.MY() != null) {
            this.oc.MY().setSoundMute(z);
        }
        com.bytedance.sdk.component.adexpress.MY.tV<? extends View> tVVar = this.vSq;
        if (tVVar instanceof com.bytedance.sdk.openadsdk.core.NV.Cc.EO) {
            ((com.bytedance.sdk.openadsdk.core.NV.Cc.EO) tVVar).setSoundMute(z);
        }
    }

    public void setVastVideoHelper(com.bytedance.sdk.openadsdk.core.EO.DmF dmF) {
        this.gm = dmF;
    }

    public void setVideoBusiness(com.bytedance.sdk.openadsdk.core.rp.tV.MY my) {
        kBB kbb = this.Dxv;
        if (kbb != null) {
            kbb.IlO(my);
        }
    }

    public void setVideoFrameChangeListener(com.bytedance.sdk.openadsdk.rp.Bc bc) {
        if (this.Dxv == null || getJsObject() == null) {
            return;
        }
        getJsObject().IlO(bc);
    }

    public void vCE(int i) {
        com.bytedance.sdk.component.adexpress.MY.tV<? extends View> tVVar = this.vSq;
        if (tVVar == null || !(tVVar instanceof kBB)) {
            return;
        }
        ((kBB) tVVar).IlO(i);
        this.pFe = i;
    }

    public boolean xF() {
        return this.gQ.get();
    }

    public void zPa() {
        try {
            EO eo = this.HSR;
            if (eo != null) {
                eo.MY();
            }
            es();
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            List<com.bytedance.sdk.component.adexpress.MY.NV> list = this.hL;
            if (list != null) {
                Iterator<com.bytedance.sdk.component.adexpress.MY.NV> it = list.iterator();
                while (it.hasNext()) {
                    it.next().IlO();
                }
            }
            com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(this.rp);
            com.bytedance.sdk.openadsdk.kBB.IlO.EO.MY(this.rp);
            this.EO = null;
            this.tV = null;
            this.EV = null;
            this.rp = null;
            this.Cc = null;
            this.vCE = null;
            this.zPa = null;
            this.Bc = null;
            com.bytedance.sdk.openadsdk.core.NV.EO.MY my = this.mmj;
            if (my != null) {
                my.EO();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("NativeExpressView", "detach error", th);
        }
    }

    private void rp() {
        if (!com.bytedance.sdk.openadsdk.core.bWL.Cc()) {
            rp.IlO();
        }
    }

    public int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.core.cl.tV().pP();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        vAh();
        pP();
        getViewTreeObserver().addOnScrollChangedListener(this.AK);
        com.bytedance.sdk.openadsdk.core.DmF.MY().IlO(this.DM, this.zLG);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.AK);
        com.bytedance.sdk.openadsdk.core.DmF.MY().vCE(this.DM);
        tl();
        IlO(8, true, true);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        vAh();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        int visibility;
        super.onWindowFocusChanged(z);
        if (Build.VERSION.SDK_INT < 28) {
            if (z) {
                visibility = getVisibility();
            } else {
                visibility = 8;
            }
            onWindowVisibilityChanged(visibility);
        }
        vAh();
        com.bytedance.sdk.openadsdk.kBB.IlO.EO.IlO(this.rp, z);
        if (z) {
            com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(this.rp, 4);
        } else {
            com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(this.rp, 8);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        IlO(i, true, false);
    }

    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        try {
            int i3 = Integer.parseInt(String.valueOf(charSequence));
            MY(i3, i);
            com.bytedance.sdk.openadsdk.core.NV.EO.MY my = this.mmj;
            if (my != null) {
                my.IlO(i3);
            }
        } catch (NumberFormatException unused) {
        }
    }

    public void IlO(int i, boolean z, boolean z2) {
        this.cL = z;
        removeCallbacks(this.KC);
        removeCallbacks(this.uvo);
        if (i == 0) {
            if (z2) {
                this.uvo.run();
                return;
            } else {
                postDelayed(this.uvo, 50L);
                return;
            }
        }
        if (z2) {
            this.KC.run();
        } else {
            postDelayed(this.KC, 50L);
        }
    }

    public void IlO(View view, int i, com.bytedance.sdk.component.adexpress.EO eo) {
        View view2;
        JSONObject jSONObject;
        com.bytedance.sdk.component.utils.oeT.IlO("ClickCreativeListener", new Object[]{"trigger Class2 method1", Integer.valueOf(i)});
        if (i == -1 || eo == null) {
            return;
        }
        HashMap map = new HashMap();
        if (OOq.EO(this.rp)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 1);
        }
        com.bytedance.sdk.openadsdk.core.model.bWL bwl = (com.bytedance.sdk.openadsdk.core.model.bWL) eo;
        if (com.bytedance.sdk.openadsdk.core.model.es.EO(this.rp)) {
            try {
                JSONObject jSONObject2 = bwl.cl;
                if (jSONObject2 != null) {
                    int iOptInt = jSONObject2.optInt("click_type", 0);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("click_type", iOptInt);
                    map.put("pag_json_data", jSONObject3.toString());
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.EO(th.toString(), new Object[0]);
            }
        }
        lEW lew = this.vCE;
        if (lew != null) {
            lew.tV(getDynamicShowType());
            this.vCE.IlO(map);
        }
        DmF dmF = this.Bc;
        if (dmF != null) {
            dmF.tV(getDynamicShowType());
            this.Bc.IlO(map);
        }
        float f = bwl.IlO;
        float f2 = bwl.MY;
        float f3 = bwl.EO;
        float f4 = bwl.tV;
        boolean z = bwl.ea;
        SparseArray<com.bytedance.sdk.openadsdk.core.MY.EO.IlO> sparseArray = bwl.bWL;
        if (sparseArray == null || sparseArray.size() == 0) {
            sparseArray = this.Hg;
        }
        SparseArray<com.bytedance.sdk.openadsdk.core.MY.EO.IlO> sparseArray2 = sparseArray;
        String str = bwl.EV;
        JSONObject jSONObjectIlO = null;
        if (view == null) {
            view2 = this;
        } else {
            jSONObjectIlO = view != this ? IlO(view) : null;
            view2 = view;
        }
        bwl.rp = i;
        if (jSONObjectIlO != null && bwl.hp == null) {
            bwl.hp = jSONObjectIlO;
        }
        if (i != 13) {
            switch (i) {
                case 1:
                    FrameLayout frameLayout = this.hp;
                    if (frameLayout != null) {
                        frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                    }
                    com.bytedance.sdk.openadsdk.core.model.oeT oet = this.rp;
                    if (oet == null || oet.pP() != 1 || z) {
                        DmF dmF2 = this.Bc;
                        if (dmF2 != null) {
                            dmF2.IlO(bwl);
                            this.Bc.IlO(str);
                            this.Bc.IlO(view2, f, f2, f3, f4, sparseArray2, z);
                        }
                        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.Cc;
                        if (pAGExpressAdWrapperListener != null && !bwl.cL) {
                            pAGExpressAdWrapperListener.onAdClicked();
                            break;
                        }
                    }
                    break;
                case 2:
                    if (bwl.zPa > 0) {
                        lMM.IlO(true);
                    }
                    lEW lew2 = this.vCE;
                    if (lew2 != null) {
                        lew2.IlO(bwl);
                        this.vCE.IlO(str);
                        if (com.bytedance.sdk.openadsdk.core.model.es.EO(this.rp) && (jSONObject = bwl.cl) != null) {
                            this.vCE.tV(jSONObject.optBoolean("is_ceiling_page", false));
                        }
                        this.vCE.IlO(view2, f, f2, f3, f4, sparseArray2, z);
                    }
                    PAGExpressAdWrapperListener pAGExpressAdWrapperListener2 = this.Cc;
                    if (pAGExpressAdWrapperListener2 != null && !bwl.cL) {
                        pAGExpressAdWrapperListener2.onAdClicked();
                    }
                    lMM.IlO(false);
                    com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(this.rp, 9);
                    break;
                case 3:
                    TTDislikeDialogAbstract tTDislikeDialogAbstract = this.tV;
                    if (tTDislikeDialogAbstract != null) {
                        tTDislikeDialogAbstract.show();
                    } else {
                        com.bytedance.sdk.openadsdk.EO.EO eo2 = this.EO;
                        if (eo2 != null) {
                            eo2.IlO();
                        } else {
                            TTDelegateActivity.IlO(this.rp, this.DM);
                        }
                    }
                    break;
                case 4:
                    FrameLayout frameLayout2 = this.hp;
                    if (frameLayout2 != null) {
                        frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                    }
                    com.bytedance.sdk.openadsdk.core.model.oeT oet2 = this.rp;
                    if (oet2 == null || oet2.pP() != 1 || z) {
                        zLG.EO(this.rp);
                        if ("embeded_ad".equals(this.NV) && kBB() && !this.bWL && zLG.EO(this.rp)) {
                            lEW lew3 = this.vCE;
                            if (lew3 != null) {
                                lew3.IlO(bwl);
                                this.vCE.IlO(str);
                                this.vCE.IlO(view2, f, f2, f3, f4, sparseArray2, z);
                            }
                        } else {
                            DmF dmF3 = this.Bc;
                            if (dmF3 != null) {
                                dmF3.IlO(bwl);
                                this.Bc.IlO(str);
                                this.Bc.IlO(view2, f, f2, f3, f4, sparseArray2, z);
                            }
                        }
                        PAGExpressAdWrapperListener pAGExpressAdWrapperListener3 = this.Cc;
                        if (pAGExpressAdWrapperListener3 != null && !bwl.cL) {
                            pAGExpressAdWrapperListener3.onAdClicked();
                            break;
                        }
                    }
                    break;
                case 5:
                    IlO(!this.kBB, "dynamicClick");
                    break;
                case 6:
                    IlO();
                    break;
                case 7:
                    TTWebsiteActivity.IlO(this.DmF, this.rp, this.NV);
                    break;
            }
            return;
        }
        int i2 = bwl.es;
        if (i2 >= 0) {
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("switch", i2);
                IlO(jSONObject4);
            } catch (Throwable unused) {
            }
        }
    }

    public void MY(int i, String str) {
        vSq vsqZPa;
        com.bytedance.sdk.component.adexpress.MY.tV<? extends View> tVVar = this.vSq;
        if (tVVar == null || !(tVVar instanceof kBB) || (vsqZPa = ((kBB) tVVar).zPa()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time", i);
            jSONObject.put("flag", str);
            vsqZPa.IlO("onVideoPaused", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public xF(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.oeT oet, AdSlot adSlot, String str, boolean z, boolean z2) {
        super(context);
        this.IlO = true;
        this.MY = 0;
        this.NV = "embeded_ad";
        this.lEW = null;
        this.ea = false;
        this.cl = false;
        this.cL = true;
        this.es = -1;
        this.YA = "";
        this.kBB = false;
        this.BS = true;
        this.pP = -1;
        this.OOq = new com.bytedance.sdk.openadsdk.tV.Bc();
        this.wPn = 0L;
        this.gQ = new AtomicBoolean(false);
        this.AK = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.lEW.xF.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                xF xFVar = xF.this;
                if (xFVar.cL) {
                    xFVar.vAh();
                    xF xFVar2 = xF.this;
                    xFVar2.removeCallbacks(xFVar2.quf);
                    xF xFVar3 = xF.this;
                    xFVar3.postDelayed(xFVar3.quf, 500L);
                }
            }
        };
        this.quf = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.lEW.xF.2
            @Override // java.lang.Runnable
            public void run() {
                if (!dY.IlO(xF.this, 0, 5, false)) {
                    xF.this.vCE(8);
                } else {
                    xF xFVar = xF.this;
                    xFVar.vCE(xFVar.getVisibility());
                }
            }
        };
        this.uvo = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.lEW.xF.3
            @Override // java.lang.Runnable
            public void run() {
                xF.this.vCE(0);
            }
        };
        this.KC = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.lEW.xF.4
            @Override // java.lang.Runnable
            public void run() {
                xF.this.vCE(8);
            }
        };
        this.pFe = 8;
        this.Hg = new SparseArray<>();
        this.qz = -1.0f;
        this.qvT = -1.0f;
        this.ts = -1.0f;
        this.BO = -1.0f;
        this.dm = 0L;
        this.NV = str;
        this.DmF = context;
        this.rp = oet;
        this.EV = adSlot;
        this.kBB = z;
        this.BS = z2;
        Bc();
    }

    public static JSONObject IlO(View view) {
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", view.getWidth());
            jSONObject.put("height", view.getHeight());
            jSONObject.put("left", iArr[0]);
            jSONObject.put("top", iArr[1]);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public void IlO(com.bytedance.sdk.component.adexpress.MY.tV<? extends View> tVVar, com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
        com.bytedance.sdk.openadsdk.core.model.oeT oet;
        this.gQ.set(true);
        this.vSq = tVVar;
        tVVar.EO();
        if (this.pFe != getWindowVisibility()) {
            vCE(getWindowVisibility());
        }
        if (tVVar.EO() == 3 && (oet = this.rp) != null && oet.vAh() == 1) {
            this.rp.Cc(0);
        }
        if (tVVar.EO() != 1) {
            View viewCc = tVVar.Cc();
            if (viewCc.getParent() != null) {
                ((ViewGroup) viewCc.getParent()).removeView(viewCc);
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < getChildCount(); i++) {
                arrayList.add(getChildAt(i));
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (arrayList.get(i2) instanceof com.bytedance.sdk.component.DmF.vCE) {
                    removeView((View) arrayList.get(i2));
                }
            }
            if (com.bytedance.sdk.openadsdk.core.model.es.EO(this.rp)) {
                addView(tVVar.Cc(), new FrameLayout.LayoutParams(-1, -1));
            } else {
                addView(tVVar.Cc());
            }
        }
        com.bytedance.sdk.openadsdk.core.model.oeT oet2 = this.rp;
        if (oet2 != null) {
            com.bytedance.sdk.openadsdk.ea.EO.IlO(oet2.Bc(), this.wPn, this.NV, tVVar.EO());
        }
        com.bytedance.sdk.component.adexpress.MY.DmF dmF = this.HTA;
        if (dmF != null) {
            ((hp) dmF).EV();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.Cc;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderSuccess(this, (float) bwl.tV(), (float) bwl.Cc());
        }
        if ((this.vSq instanceof com.bytedance.sdk.openadsdk.core.NV.Cc.vCE) && com.bytedance.sdk.openadsdk.core.model.ea.IlO(this.rp)) {
            AXM();
        }
        if (IlO(bwl)) {
            com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(this, this.rp, EO(getDynamicShowType()));
        }
        oeT oet3 = this.ssS;
        if (oet3 != null) {
            oet3.IlO(this.rp, this.NV);
        }
    }

    public JSONObject IlO(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        if (!(this.vSq instanceof kBB)) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            int renderEngineCacheType = getRenderEngineCacheType();
            if (oet != null) {
                if (oet.uvo() != null && oet.uvo().bWL()) {
                    jSONObject.put("engine_version", oet.uvo().hp());
                } else if (oet.Ea() != null) {
                    jSONObject.put("engine_version", "v3");
                } else {
                    jSONObject.put("engine_version", "v1");
                }
            }
            jSONObject.put("engine_type", renderEngineCacheType);
        } catch (Exception e) {
            e.getMessage();
        }
        return jSONObject;
    }

    public void IlO(com.bytedance.sdk.component.adexpress.MY.tV tVVar) {
        if (this.mmj == null) {
            return;
        }
        try {
            if (tVVar instanceof com.bytedance.sdk.openadsdk.core.NV.Cc.vCE) {
                ViewGroup viewGroup = (ViewGroup) ((com.bytedance.sdk.openadsdk.core.NV.Cc.vCE) tVVar).vCE().EV();
                this.oeT = viewGroup;
                if (viewGroup != null) {
                    this.mmj.IlO();
                    View viewMY = this.mmj.MY();
                    if (viewMY != null) {
                        ViewGroup viewGroup2 = (ViewGroup) viewMY.getParent();
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(viewMY);
                        }
                        this.oeT.addView(viewMY, new ViewGroup.LayoutParams(-1, -1));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
