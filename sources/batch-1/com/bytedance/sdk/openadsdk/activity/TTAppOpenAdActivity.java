package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.core.view.p1;
import com.bumptech.glide.disklrucache.DiskLruCache;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.ea;
import com.bytedance.sdk.openadsdk.component.DmF.lEW;
import com.bytedance.sdk.openadsdk.core.bWL;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.kBB;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.pP;
import com.bytedance.sdk.openadsdk.core.settings.hp;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.DM;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.PangleVideoBridge;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class TTAppOpenAdActivity extends TTBaseActivity implements vSq.IlO, com.bytedance.sdk.openadsdk.core.rp.tV.IlO.IlO {
    private static com.bytedance.sdk.openadsdk.IlO.tV.MY lEW;
    private oeT AXM;
    private ea EV;
    private com.bytedance.sdk.openadsdk.component.vCE.MY NV;
    private FrameLayout OOq;
    private boolean cL;
    private float cl;
    private Bc ea;
    private int es;
    private com.bytedance.sdk.openadsdk.component.EO oc;
    private IListenerManager oeT;
    private int pP;
    private TTAdDislikeToast rp;
    private int tl;
    private com.bytedance.sdk.openadsdk.IlO.tV.MY vAh;
    private AdSlot vSq;
    private boolean wPn;
    private String xF;
    private float zPa;
    public final AtomicBoolean IlO = new AtomicBoolean(false);
    public final vSq MY = new vSq(Looper.getMainLooper(), this);
    public final AtomicBoolean EO = new AtomicBoolean(false);
    public final AtomicBoolean tV = new AtomicBoolean(false);
    private final com.bytedance.sdk.openadsdk.component.lEW.IlO DmF = new com.bytedance.sdk.openadsdk.component.lEW.IlO();
    public boolean Cc = false;
    private final AtomicBoolean hp = new AtomicBoolean(false);
    private DM bWL = DM.EO();
    private final AtomicBoolean kBB = new AtomicBoolean(false);
    public long vCE = 0L;
    private volatile boolean dY = false;
    private final com.bytedance.sdk.openadsdk.component.IlO lMM = new com.bytedance.sdk.openadsdk.component.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.1
        public void IlO() {
            TTAppOpenAdActivity.this.oeT();
            TTAppOpenAdActivity.this.xF();
            TTAppOpenAdActivity.this.finish();
        }

        public void MY(long j, int i) {
            com.bytedance.sdk.openadsdk.component.lEW.EO eoBc;
            StringBuilder sb = new StringBuilder("onError() called with: totalPlayTime = [");
            sb.append(j);
            sb.append("], percent = [");
            sb.append(i);
            sb.append("]");
            if (TTAppOpenAdActivity.this.oc != null && (eoBc = TTAppOpenAdActivity.this.oc.Bc()) != null) {
                TTAppOpenAdActivity.this.oeT();
                eoBc.IlO(true);
            }
            TTAppOpenAdActivity.this.xF();
            TTAppOpenAdActivity.this.finish();
        }

        public void Cc() {
            TTAppOpenAdActivity.this.es();
        }

        public void EO() {
            TTAppOpenAdActivity.this.vCE();
            TTAppOpenAdActivity.this.bWL.Cc();
            TTAppOpenAdActivity.this.cl();
            if (TTAppOpenAdActivity.this.cL) {
                TTAppOpenAdActivity.this.rp();
            }
            if (TTAppOpenAdActivity.this.oc.Bc() == null || TTAppOpenAdActivity.this.oc.Bc().MY() == null) {
                return;
            }
            TTAppOpenAdActivity.this.oc.Bc().MY().IlO(TTAppOpenAdActivity.this);
        }

        public void tV() {
            TTAppOpenAdActivity.this.finish();
        }

        public void IlO(long j, long j2) {
            TTAppOpenAdActivity.this.DmF.MY(j);
            TTAppOpenAdActivity tTAppOpenAdActivity = TTAppOpenAdActivity.this;
            if (!tTAppOpenAdActivity.Cc && tTAppOpenAdActivity.oc != null && TTAppOpenAdActivity.this.oc.Bc() != null && TTAppOpenAdActivity.this.oc.Bc().Cc()) {
                TTAppOpenAdActivity.this.oc.Bc().lEW();
            }
            TTAppOpenAdActivity.this.hp();
        }

        public void MY(View view) {
            TTAppOpenAdActivity.this.IlO();
        }

        public void MY() {
            TTAppOpenAdActivity.this.dY = true;
            if (com.bytedance.sdk.openadsdk.AXM.IlO.IlO("splash_auto_close_switch", 0) == 0) {
                TTAppOpenAdActivity.this.Bc();
                TTAppOpenAdActivity.this.finish();
            }
        }

        public void IlO(View view) {
            TTAppOpenAdActivity.this.AXM();
        }

        public void IlO(int i, boolean z) {
            if (TTAppOpenAdActivity.this.oc != null) {
                TTAppOpenAdActivity.this.oc.IlO(i, z);
            }
        }
    };
    private final Runnable nvX = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.5
        @Override // java.lang.Runnable
        public void run() {
            if (TTAppOpenAdActivity.this.hp.get()) {
                return;
            }
            if (TTAppOpenAdActivity.this.AXM != null && TTAppOpenAdActivity.this.AXM.xJ() && TTAppOpenAdActivity.this.AXM.QfH() != null && TTAppOpenAdActivity.this.AXM.QfH().IlO() != null) {
                TTAppOpenAdActivity.this.AXM.QfH().IlO().IlO(0L);
            }
            TTAppOpenAdActivity.this.ea = new Bc();
            TTAppOpenAdActivity.this.ea.IlO(System.currentTimeMillis(), 1.0f);
            TTAppOpenAdActivity.this.bWL.Cc();
            if (TTAppOpenAdActivity.this.NV != null) {
                TTAppOpenAdActivity.this.NV.MY();
            }
            if (TTAppOpenAdActivity.this.oc != null) {
                TTAppOpenAdActivity.this.oc.Cc();
            }
            TTAppOpenAdActivity.this.cL();
            View viewFindViewById = TTAppOpenAdActivity.this.findViewById(R.id.content);
            JSONObject jSONObject = new JSONObject();
            try {
                if (viewFindViewById != null) {
                    jSONObject.put("width", viewFindViewById.getWidth());
                    jSONObject.put("height", viewFindViewById.getHeight());
                    jSONObject.put("alpha", viewFindViewById.getAlpha());
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("root_view", jSONObject.toString());
                jSONObject2.put("ad_root", TTAppOpenAdActivity.this.pP);
                jSONObject2.put("openad_creative_type", TTAppOpenAdActivity.this.cL ? "video_normal_ad" : "image_normal_ad");
                if (lEW.EO() == null) {
                    jSONObject2.put("appicon_acquirefail", DiskLruCache.VERSION_1);
                }
                if (TTAppOpenAdActivity.this.wPn || TTAppOpenAdActivity.this.AXM.Os()) {
                    jSONObject2.put("dynamic_show_type", TTAppOpenAdActivity.this.zPa());
                    TTAppOpenAdActivity.this.IlO(jSONObject2);
                }
                jSONObject2.put("is_icon_only", TTAppOpenAdActivity.this.AXM.mV() ? 1 : 0);
                com.bytedance.sdk.openadsdk.tV.EO.IlO(TTAppOpenAdActivity.this.AXM, "open_ad", jSONObject2);
                com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(TTAppOpenAdActivity.this.findViewById(R.id.content), TTAppOpenAdActivity.this.AXM, new com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(TTAppOpenAdActivity.this.zPa()));
                com.bytedance.sdk.openadsdk.kBB.IlO.EO.IlO(TTAppOpenAdActivity.this.AXM);
                TTAppOpenAdActivity.this.hp.set(true);
            } catch (JSONException e) {
                Log.e("TTAppOpenAdActivity", "run: ", e);
                TTAppOpenAdActivity.this.finish();
            }
        }
    };

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.bytedance.sdk", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        cl.MY(getApplicationContext());
        if (!MY(bundle)) {
            finish();
            return;
        }
        if (!bWL.Cc()) {
            finish();
            return;
        }
        if (bundle != null) {
            com.bytedance.sdk.openadsdk.tV.EO.Cc(this.AXM, "open_ad", null);
        }
        this.cL = oeT.Cc(this.AXM);
        new StringBuilder("onCreate: isVideo is ").append(this.cL);
        if (this.cL) {
            this.DmF.IlO((float) this.AXM.fdM().vCE());
        } else {
            this.DmF.IlO(cl.tV().oeT(String.valueOf(this.es)));
        }
        com.bytedance.sdk.openadsdk.component.vCE.MY my = new com.bytedance.sdk.openadsdk.component.vCE.MY(this.DmF);
        this.NV = my;
        my.IlO(this.lMM);
        lEW();
        FrameLayout frameLayout = new FrameLayout(this);
        this.OOq = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        try {
            setContentView(this.OOq);
            this.OOq.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        int iNvX = TTAppOpenAdActivity.this.AXM.nvX();
                        TTAppOpenAdActivity tTAppOpenAdActivity = TTAppOpenAdActivity.this;
                        boolean z = true;
                        if (tTAppOpenAdActivity.AXM == null || TTAppOpenAdActivity.this.AXM.oc() != 2 || iNvX == 1) {
                            z = false;
                        }
                        tTAppOpenAdActivity.wPn = z;
                        if (TTAppOpenAdActivity.this.wPn) {
                            TTAppOpenAdActivity tTAppOpenAdActivity2 = TTAppOpenAdActivity.this;
                            tTAppOpenAdActivity2.oc = new com.bytedance.sdk.openadsdk.component.MY(tTAppOpenAdActivity2, tTAppOpenAdActivity2.AXM, TTAppOpenAdActivity.this.OOq, TTAppOpenAdActivity.this.lMM, TTAppOpenAdActivity.this.tl, TTAppOpenAdActivity.this.cL, TTAppOpenAdActivity.this.DmF, TTAppOpenAdActivity.this.NV);
                        } else {
                            TTAppOpenAdActivity tTAppOpenAdActivity3 = TTAppOpenAdActivity.this;
                            tTAppOpenAdActivity3.oc = new com.bytedance.sdk.openadsdk.component.EO(tTAppOpenAdActivity3, tTAppOpenAdActivity3.AXM, TTAppOpenAdActivity.this.OOq, TTAppOpenAdActivity.this.lMM, TTAppOpenAdActivity.this.tl, TTAppOpenAdActivity.this.cL, TTAppOpenAdActivity.this.DmF);
                            TTAppOpenAdActivity.this.oc.IlO(TTAppOpenAdActivity.this.cl, TTAppOpenAdActivity.this.zPa);
                        }
                        TTAppOpenAdActivity.this.oc.IlO(TTAppOpenAdActivity.this.OOq);
                        TTAppOpenAdActivity.this.oc.IlO();
                        TTAppOpenAdActivity.this.oc.MY();
                    } catch (Throwable th) {
                        TTAppOpenAdActivity.this.finish();
                        com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenAdActivity", th.getMessage());
                    }
                }
            });
            try {
                final View decorView = getWindow().getDecorView();
                if (Build.VERSION.SDK_INT >= 35) {
                    decorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.3
                        @Override // android.view.View.OnApplyWindowInsetsListener
                        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                            List<Rect> boundingRects;
                            try {
                                DisplayCutout displayCutoutA = p1.a(windowInsets);
                                if (displayCutoutA != null && (boundingRects = displayCutoutA.getBoundingRects()) != null && !boundingRects.isEmpty()) {
                                    decorView.setPadding(displayCutoutA.getSafeInsetLeft(), displayCutoutA.getSafeInsetTop(), displayCutoutA.getSafeInsetRight(), displayCutoutA.getSafeInsetBottom());
                                }
                            } catch (Throwable unused) {
                            }
                            return windowInsets;
                        }
                    });
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            com.bytedance.sdk.openadsdk.ea.EO.MY();
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AXM() {
        com.bytedance.sdk.openadsdk.component.EO eo;
        kBB.EO(this.es);
        xF();
        if (this.cL && (eo = this.oc) != null && eo.Bc() != null) {
            oeT();
            this.oc.Bc().IlO(4);
        }
        com.bytedance.sdk.openadsdk.component.tV.IlO.IlO(this.AXM, (int) this.DmF.EO(), this.NV.IlO(), this.DmF.MY());
        oeT oet = this.AXM;
        if (oet != null && oet.xJ() && this.AXM.QfH() != null && this.AXM.QfH().IlO() != null) {
            com.bytedance.sdk.openadsdk.core.EV.tV tVVarIlO = this.AXM.QfH().IlO();
            long jHp = 0;
            com.bytedance.sdk.openadsdk.component.EO eo2 = this.oc;
            if (eo2 != null && eo2.Bc() != null) {
                jHp = this.oc.Bc().hp();
            }
            tVVarIlO.vCE(jHp);
            tVVarIlO.Cc(jHp);
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bc() {
        com.bytedance.sdk.component.utils.oeT.IlO("TTAppOpenAdActivity", "invoke callback onAdDismiss, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdTimeOver");
            return;
        }
        com.bytedance.sdk.openadsdk.IlO.tV.MY my = this.vAh;
        if (my != null) {
            my.EO();
        }
    }

    private void DmF() {
        int iMin;
        int iMax;
        new StringBuilder("changeScreenOrientation: mOrientation=").append(this.tl);
        int i = Build.VERSION.SDK_INT;
        if (i != 26) {
            if (i == 27) {
                try {
                    NV();
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenAdActivity", th.getMessage());
                    return;
                }
            } else {
                NV();
            }
        }
        Pair pairNV = BS.NV(getApplicationContext());
        if (this.tl == 2) {
            iMin = Math.max(((Integer) pairNV.first).intValue(), ((Integer) pairNV.second).intValue());
            iMax = Math.min(((Integer) pairNV.first).intValue(), ((Integer) pairNV.second).intValue());
        } else {
            iMin = Math.min(((Integer) pairNV.first).intValue(), ((Integer) pairNV.second).intValue());
            iMax = Math.max(((Integer) pairNV.first).intValue(), ((Integer) pairNV.second).intValue());
        }
        this.zPa = iMax;
        this.cl = iMin;
        float fIlO = BS.IlO();
        if (BS.EO(this)) {
            int i2 = this.tl;
            if (i2 == 1) {
                this.zPa -= fIlO;
            } else if (i2 == 2) {
                this.cl -= fIlO;
            }
        }
        com.bytedance.sdk.openadsdk.component.EO eo = this.oc;
        if (eo != null) {
            eo.IlO(this.cl, this.zPa);
        }
    }

    private void EV() {
        if (this.EV == null) {
            ea eaVar = new ea(this, this.AXM);
            this.EV = eaVar;
            eaVar.setDislikeSource("video_player");
            this.EV.setCallback(new ea.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.4
                public void IlO(View view) {
                    TTAppOpenAdActivity.this.EO.set(true);
                    TTAppOpenAdActivity.this.EO();
                    com.bytedance.sdk.openadsdk.kBB.IlO.EO.IlO(TTAppOpenAdActivity.this.AXM, 8);
                }

                public void MY(View view) {
                    TTAppOpenAdActivity.this.EO.set(false);
                    TTAppOpenAdActivity.this.MY();
                    com.bytedance.sdk.openadsdk.kBB.IlO.EO.IlO(TTAppOpenAdActivity.this.AXM, 4);
                }

                public void IlO(FilterWord filterWord) {
                    if (TTAppOpenAdActivity.this.tV.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    TTAppOpenAdActivity.this.tV.set(true);
                    TTAppOpenAdActivity.this.ea();
                }
            });
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
        frameLayout.addView(this.EV);
        if (this.rp == null) {
            TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this);
            this.rp = tTAdDislikeToast;
            frameLayout.addView(tTAdDislikeToast);
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private void NV() {
        if (this.tl != 2) {
            setRequestedOrientation(1);
        } else if (Cc()) {
            setRequestedOrientation(8);
        } else {
            setRequestedOrientation(0);
        }
        if (this.tl == 2 || !BS.EO(this)) {
            getWindow().addFlags(1024);
        }
    }

    private void bWL() {
        this.rp.show(TTAdDislikeToast.getDislikeTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cL() {
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdShow");
            return;
        }
        com.bytedance.sdk.openadsdk.IlO.tV.MY my = this.vAh;
        if (my != null) {
            my.IlO();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cl() {
        if (this.hp.get()) {
            return;
        }
        try {
            getWindow().getDecorView().post(this.nvX);
        } catch (Throwable unused) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ea() {
        this.rp.show(TTAdDislikeToast.getDislikeSendTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void es() {
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdClicked");
        } else {
            com.bytedance.sdk.openadsdk.IlO.tV.MY my = this.vAh;
            if (my != null) {
                my.onAdClicked();
            }
        }
        if (hp.aP().vAh(String.valueOf(this.es))) {
            this.kBB.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hp() {
        if (!this.cL || this.AXM.mV()) {
            return;
        }
        this.MY.removeMessages(100);
    }

    private void lEW() {
        if (26 != Build.VERSION.SDK_INT) {
            this.tl = this.AXM.BES();
        } else if (getResources().getConfiguration().orientation == 1) {
            this.tl = 1;
        } else {
            this.tl = 2;
        }
        DmF();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oeT() {
        oeT oet;
        try {
            if (this.NV == null || (oet = this.AXM) == null || oet.eeU() == null) {
                return;
            }
            int iMY = this.AXM.eeU().MY();
            if (iMY == 1 || iMY == 2) {
                this.NV.IlO(iMY, this.AXM.eeU().IlO(), false);
                com.bytedance.sdk.openadsdk.component.EO eo = this.oc;
                if (eo == null || eo.Bc() == null) {
                    return;
                }
                this.oc.Bc().MY().IlO(this.DmF.IlO());
                this.oc.Bc().MY().IlO(1.0f);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenAdActivity", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rp() {
        if (!this.cL || this.AXM.mV() || this.dY) {
            return;
        }
        this.MY.sendEmptyMessageDelayed(100, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vCE() {
        Log.d("TTAppOpenAdActivity", "startCountDownTimer() called");
        oeT oet = this.AXM;
        int iAXM = (oet == null || oet.tV() < 0) ? cl.tV().AXM(String.valueOf(this.es)) : this.AXM.tV();
        this.NV.IlO(this.DmF.MY());
        this.NV.MY(iAXM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xF() {
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdSkip");
            return;
        }
        com.bytedance.sdk.openadsdk.IlO.tV.MY my = this.vAh;
        if (my != null) {
            my.MY();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int zPa() {
        if (this.AXM.Os()) {
            return 5;
        }
        if (this.wPn) {
            return this.oc.tV();
        }
        return -1;
    }

    public boolean Cc() {
        try {
            return getIntent().getIntExtra("orientation_angle", 0) == 3;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenAdActivity", e.getMessage());
            return false;
        }
    }

    public void EO() {
        if (this.cL) {
            com.bytedance.sdk.openadsdk.component.EO eo = this.oc;
            if (eo != null && eo.Bc() != null && this.oc.Bc().Cc()) {
                this.oc.Bc().lEW();
            }
            hp();
        }
        com.bytedance.sdk.openadsdk.component.vCE.MY my = this.NV;
        if (my != null) {
            my.tV();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            oeT oet = this.AXM;
            bundle.putString("material_meta", oet != null ? oet.eDn().toString() : null);
            bundle.putString("multi_process_meta_md5", this.xF);
            bundle.putInt("ad_source", this.pP);
            bundle.putLong("start_show_time", this.vCE);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenAdActivity", th.getMessage());
        }
        lEW = this.vAh;
        super.onSaveInstanceState(bundle);
    }

    public IListenerManager tV() {
        if (this.oeT == null) {
            this.oeT = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.IlO.IlO().IlO(7));
        }
        return this.oeT;
    }

    public void MY() {
        if (this.EO.get()) {
            return;
        }
        if (this.cL) {
            com.bytedance.sdk.openadsdk.component.EO eo = this.oc;
            if (eo != null && eo.Bc() != null && this.oc.Bc().vCE()) {
                this.oc.Bc().EV();
            }
            rp();
        }
        com.bytedance.sdk.openadsdk.component.vCE.MY my = this.NV;
        if (my != null) {
            my.EO();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        BS.IlO(this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (TTAppOpenAdActivity.this.isFinishing()) {
                            return;
                        }
                        TTAppOpenAdActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                BS.IlO(TTAppOpenAdActivity.this);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenAdActivity", e.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (cl.tV().xF(String.valueOf(this.es)) == 1) {
            if (this.DmF.EO() >= ((long) cl.tV().AXM(String.valueOf(this.es))) * 1000) {
                AXM();
            }
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.AXM != null) {
            com.bytedance.sdk.openadsdk.vCE.MY.IlO().IlO("videoForceBreak", this.AXM);
        }
        this.MY.removeCallbacksAndMessages(null);
        com.bytedance.sdk.openadsdk.component.vCE.MY my = this.NV;
        if (my != null) {
            my.Cc();
        }
        com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(this.AXM);
        com.bytedance.sdk.openadsdk.kBB.IlO.EO.MY(this.AXM);
        if (this.cL) {
            com.bytedance.sdk.openadsdk.component.tV.IlO.IlO(this.AXM, this.DmF.EO(), this.DmF.MY(), true);
        } else {
            com.bytedance.sdk.openadsdk.component.tV.IlO.IlO(this.AXM, -1L, this.DmF.MY(), false);
        }
        if (this.bWL.vCE() && this.hp.get()) {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(String.valueOf(this.bWL.tV()), this.AXM, "open_ad", this.ea);
            this.bWL = DM.EO();
        }
        com.bytedance.sdk.openadsdk.component.EO eo = this.oc;
        if (eo != null) {
            eo.EO();
        }
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("recycleRes");
        }
        Bc();
        lEW = null;
        this.vAh = null;
        ea eaVar = this.EV;
        if (eaVar != null) {
            eaVar.setCallback(null);
        }
        if (hp.aP().kBB(String.valueOf(this.es)) == 1 && !oeT.Bc(this.AXM) && !this.AXM.uAj()) {
            com.bytedance.sdk.openadsdk.component.vCE.IlO(cl.IlO()).IlO(this.vSq);
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.Cc = false;
        EO();
    }

    @Override // android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.EO eo;
        super.onResume();
        this.Cc = true;
        if (this.IlO.getAndSet(true)) {
            if (this.kBB.get()) {
                xF();
                if (this.cL && (eo = this.oc) != null && eo.Bc() != null) {
                    oeT();
                    this.oc.Bc().IlO(3);
                }
                finish();
                return;
            }
            MY();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.tV.IlO(this, this.AXM);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        int i;
        super.onWindowFocusChanged(z);
        if (z) {
            if (!this.wPn) {
                this.bWL.Cc();
            }
            oeT oet = this.AXM;
            if (oet != null && oet.NLy() && !this.AXM.TkD()) {
                this.AXM.Bc(true);
                oeT oet2 = this.AXM;
                com.bytedance.sdk.openadsdk.tV.EO.IlO(oet2, "open_ad", oet2.hjY());
            }
        } else if (this.hp.get()) {
            if (this.bWL.vCE()) {
                com.bytedance.sdk.openadsdk.tV.EO.IlO(String.valueOf(this.bWL.tV()), this.AXM, "open_ad", this.ea);
            }
            this.bWL = DM.EO();
        }
        oeT oet3 = this.AXM;
        if (z) {
            i = 4;
        } else {
            i = 8;
        }
        com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(oet3, i);
        com.bytedance.sdk.openadsdk.kBB.IlO.EO.IlO(this.AXM, z);
    }

    public void IlO() {
        if (isFinishing()) {
            return;
        }
        if (this.tV.get()) {
            bWL();
            return;
        }
        if (this.EV == null) {
            try {
                EV();
            } catch (Throwable th) {
                ApmHelper.reportCustomError("initDislike error", "TTAppOpenAdActivity", th);
            }
        }
        ea eaVar = this.EV;
        if (eaVar != null) {
            eaVar.IlO();
        }
    }

    private boolean MY(Bundle bundle) {
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra("multi_process_materialmeta");
                if (stringExtra != null) {
                    try {
                        this.AXM = com.bytedance.sdk.openadsdk.core.MY.IlO(PangleVideoBridge.jsonObjectInit(stringExtra));
                    } catch (Exception e) {
                        com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenAdActivity", new Object[]{"open_ad", "initData MultiGlobalInfo throws ", e});
                    }
                }
                this.xF = intent.getStringExtra("multi_process_meta_md5");
            }
        } else {
            this.AXM = pP.IlO().MY();
            this.vAh = pP.IlO().Cc();
            pP.IlO().vCE();
        }
        IlO(getIntent());
        IlO(bundle);
        oeT oet = this.AXM;
        if (oet == null) {
            finish();
            return false;
        }
        this.vSq = oet.ssS();
        this.AXM.IlO(this.vCE);
        this.es = this.AXM.hFV();
        com.bytedance.sdk.openadsdk.utils.MY.IlO(this.AXM);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject IlO(JSONObject jSONObject) {
        if (zPa() == 0) {
            return this.oc.IlO(jSONObject);
        }
        return null;
    }

    private void IlO(final String str) {
        mmj.EO(new com.bytedance.sdk.component.lEW.lEW("AppOpenAd_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTAppOpenAdActivity.this.tV().executeAppOpenAdCallback(TTAppOpenAdActivity.this.xF, str);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenAdActivity", new Object[]{"open_ad", "executeAppOpenAdCallback execute throw Exception : ", th});
                }
            }
        }, 5);
    }

    public void IlO(Intent intent) {
        if (intent != null) {
            this.pP = intent.getIntExtra("ad_source", 0);
            this.vCE = intent.getLongExtra("start_show_time", 0L);
        }
    }

    public void IlO(Bundle bundle) {
        if (bundle != null) {
            if (this.vAh == null) {
                this.vAh = lEW;
                lEW = null;
            }
            try {
                String string = bundle.getString("material_meta");
                this.xF = bundle.getString("multi_process_meta_md5");
                this.pP = bundle.getInt("ad_source", 0);
                this.vCE = bundle.getLong("start_show_time", 0L);
                this.AXM = com.bytedance.sdk.openadsdk.core.MY.IlO(PangleVideoBridge.jsonObjectInit(string));
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenAdActivity", th.getMessage());
            }
        }
    }

    public void IlO(Message message) {
        com.bytedance.sdk.openadsdk.component.EO eo;
        if (message.what == 100) {
            if (this.cL && (eo = this.oc) != null && eo.Bc() != null) {
                oeT();
                this.oc.Bc().IlO(1);
            }
            xF();
            finish();
        }
    }

    public void IlO(int i) {
        if (i == 2 || i == 3 || i == 4) {
            oeT();
        }
    }
}
