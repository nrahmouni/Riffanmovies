package com.bytedance.sdk.openadsdk.component;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.Cc.lEW;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.ea;
import com.bytedance.sdk.openadsdk.core.widget.zPa;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.cl;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class EO {
    private float AXM;
    public int Bc;
    public final com.bytedance.sdk.openadsdk.component.IlO Cc;
    public View DmF;
    public final boolean EO;
    public lEW EV;
    public final Activity IlO;
    public final oeT MY;
    public com.bytedance.sdk.openadsdk.core.Cc.tV NV;
    private ea OOq;
    private ImageView bWL;
    private zPa cL;
    private ImageView cl;
    private PAGLogoView ea;
    private lEW es;
    private RelativeLayout hp;
    private com.bytedance.sdk.openadsdk.component.lEW.EO kBB;
    public FrameLayout lEW;
    private float oeT;
    private lEW pP;
    public final com.bytedance.sdk.openadsdk.component.lEW.IlO rp;
    public final FrameLayout tV;
    private com.bytedance.sdk.openadsdk.core.Cc.tV tl;

    @NonNull
    private final com.bytedance.sdk.openadsdk.component.DmF.lEW vAh = new com.bytedance.sdk.openadsdk.component.DmF.lEW();
    public final int vCE;
    private View wPn;
    private lEW xF;
    private lEW zPa;

    public static class IlO implements vCE.tV {
        public WeakReference<Activity> IlO;
        private final WeakReference<EO> MY;

        public void IlO(Object obj) {
            EO eo;
            if (this.IlO.get() == null || this.IlO.get().isFinishing() || (eo = this.MY.get()) == null) {
                return;
            }
            eo.IlO(obj);
        }

        public IlO(Activity activity, EO eo) {
            this.IlO = new WeakReference<>(activity);
            this.MY = new WeakReference<>(eo);
        }
    }

    public void Cc() {
    }

    public JSONObject IlO(JSONObject jSONObject) {
        return null;
    }

    public void MY() {
        if (this.MY.Os()) {
            this.Cc.EO();
        } else {
            lEW();
        }
    }

    public int tV() {
        return -1;
    }

    public static class MY implements cl.IlO {
        private final WeakReference<EO> IlO;

        public void IlO() {
        }

        public MY(EO eo) {
            this.IlO = new WeakReference<>(eo);
        }

        public void IlO(com.bytedance.sdk.openadsdk.cL.IlO.EO eo) {
            EO eo2;
            if (eo.Cc() && (eo2 = this.IlO.get()) != null) {
                eo2.IlO(eo);
                if (eo.MY() != null) {
                    eo2.IlO(eo.IlO());
                }
            }
        }
    }

    private void DmF() {
        if (this.es != null) {
            if (this.MY.VH() != null && !TextUtils.isEmpty(this.MY.VH().MY())) {
                this.es.setText(this.MY.VH().MY());
            } else if (TextUtils.isEmpty(this.MY.hL())) {
                this.es.setVisibility(8);
            } else {
                this.es.setText(this.MY.hL());
            }
        }
        if (this.xF != null) {
            if (TextUtils.isEmpty(this.MY.dm())) {
                this.xF.setVisibility(8);
            } else {
                this.xF.setText(this.MY.dm());
            }
        }
        if (this.cL != null && this.MY.HTA() != null && !TextUtils.isEmpty(this.MY.HTA().IlO())) {
            com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(this.MY.HTA().IlO(), this.MY.HTA().MY(), this.MY.HTA().EO(), this.cL, this.MY);
        }
        this.Cc.EO();
    }

    private void NV() {
        com.bytedance.sdk.openadsdk.core.model.zPa zpa = this.MY.Hg().get(0);
        cl.IlO(new com.bytedance.sdk.openadsdk.cL.vCE(zpa.IlO(), zpa.Bc()), zpa.MY(), zpa.EO(), new MY(this), com.bytedance.sdk.openadsdk.component.Bc.IlO.MY(TextUtils.isEmpty(zpa.Bc()) ? com.bytedance.sdk.component.utils.Cc.IlO(zpa.IlO()) : zpa.Bc()).getParent(), 25);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008f */
    private void lEW() {
        boolean z;
        this.vAh.IlO();
        this.zPa.setText(this.MY.aa());
        if (this.MY.mV()) {
            DmF();
            return;
        }
        if (this.EO) {
            MY(0);
            IlO(8);
            if (IlO(this.lEW)) {
                this.Cc.EO();
            } else {
                this.Cc.tV();
            }
            vCE.IlO(this.MY, new IlO(this.IlO, this), 25);
        } else {
            MY(8);
            IlO(0);
            NV();
            this.Cc.EO();
        }
        boolean z2 = true;
        if (this.pP == null) {
            z = false;
        } else {
            if (!TextUtils.isEmpty(this.MY.hL())) {
                this.pP.setText(this.MY.hL());
            } else if (this.MY.VH() != null) {
                this.pP.setText(this.MY.VH().MY());
            } else {
                z = false;
            }
            z = true;
        }
        if (this.tl != null) {
            com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(this.MY.HTA(), this.tl, this.MY);
        }
        ea eaVar = this.OOq;
        if (eaVar != null) {
            BS.IlO((TextView) null, eaVar, this.MY);
            if (this.MY.VH() == null || this.MY.VH().tV() < 0.0d) {
                this.OOq.setVisibility(8);
                z2 = z;
            }
        } else {
            z2 = z;
        }
        View view = this.wPn;
        if (view != null) {
            view.setVisibility(z2 ? 0 : 8);
        }
    }

    public com.bytedance.sdk.openadsdk.component.lEW.EO Bc() {
        return this.kBB;
    }

    public void EO() {
        com.bytedance.sdk.openadsdk.component.lEW.EO eo = this.kBB;
        if (eo != null) {
            eo.rp();
        }
    }

    public void IlO(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.component.DmF.EO tVVar = new com.bytedance.sdk.openadsdk.component.DmF.tV(this.IlO, this.MY);
        int iXF = this.MY.xF();
        if (iXF == 5) {
            tVVar = new com.bytedance.sdk.openadsdk.component.DmF.vCE(this.IlO, this.MY);
        } else if (iXF == 4) {
            tVVar = new com.bytedance.sdk.openadsdk.component.DmF.Cc(this.IlO, this.MY);
        }
        this.hp = tVVar;
        viewGroup.addView(tVVar);
        this.cl = tVVar.getBackImage();
        this.lEW = tVVar.getVideoContainer();
        this.bWL = tVVar.getImageView();
        this.zPa = tVVar.getClickButton();
        this.ea = tVVar.getAdLogo();
        this.pP = tVVar.getAdTitleTextView();
        this.tl = tVVar.getAdIconView();
        this.OOq = tVVar.getScoreBar();
        this.wPn = tVVar.getOverlayLayout();
        if (this.MY.mV()) {
            this.cL = tVVar.getIconOnlyView();
            this.es = tVVar.getTitle();
            this.xF = tVVar.getContent();
        }
        if (tVVar.getDspAdChoice() != null) {
            tVVar.getDspAdChoice().IlO(14, this.MY);
        }
        if (!this.MY.Os()) {
            this.vAh.IlO(tVVar, this.MY, this.oeT, this.AXM, this.EO);
        }
        this.DmF = tVVar.getTopDisLike();
        this.NV = tVVar.getTopSkip();
        this.EV = tVVar.getTopCountDown();
        if (tVVar instanceof com.bytedance.sdk.openadsdk.component.DmF.Cc) {
            ((com.bytedance.sdk.openadsdk.component.DmF.Cc) tVVar).setRenderListener(new com.bytedance.sdk.openadsdk.component.DmF.Cc.IlO() { // from class: com.bytedance.sdk.openadsdk.component.EO.1
                public void IlO(View view, int i) {
                    EO.this.Cc.Cc();
                }
            });
        }
    }

    public void vCE() {
        this.DmF.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.EO.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/EO$4;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_EO$4_onClick_e50e1b6275650bdecfea1c32ee5b1bb3(view);
            }

            public void safedk_EO$4_onClick_e50e1b6275650bdecfea1c32ee5b1bb3(View p0) {
                com.bytedance.sdk.openadsdk.component.IlO ilO = EO.this.Cc;
                if (ilO != null) {
                    ilO.MY(p0);
                }
            }
        });
        this.NV.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.EO.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/EO$5;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_EO$5_onClick_5b1d817e84c125a21c3ed79b5c9a7671(view);
            }

            public void safedk_EO$5_onClick_5b1d817e84c125a21c3ed79b5c9a7671(View p0) {
                com.bytedance.sdk.openadsdk.component.IlO ilO = EO.this.Cc;
                if (ilO != null) {
                    ilO.IlO(p0);
                }
            }
        });
    }

    public EO(Activity activity, oeT oet, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.IlO ilO, int i, boolean z, com.bytedance.sdk.openadsdk.component.lEW.IlO ilO2) {
        this.IlO = activity;
        this.MY = oet;
        this.tV = frameLayout;
        this.Bc = i;
        this.EO = z;
        this.Cc = ilO;
        this.vCE = oet.hFV();
        this.rp = ilO2;
    }

    private void MY(int i) {
        BS.IlO((View) this.lEW, i);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void IlO() {
        this.ea.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.EO.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/EO$2;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_EO$2_onClick_4184dd5a9c8f2aaa53aa1c92914fdecb(view);
            }

            public void safedk_EO$2_onClick_4184dd5a9c8f2aaa53aa1c92914fdecb(View p0) {
                try {
                    EO eo = EO.this;
                    TTWebsiteActivity.IlO(eo.IlO, eo.MY, "open_ad");
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.EO("AppOpenAdNativeManager", th.getMessage());
                }
            }
        });
        vCE();
        if (this.MY.Os()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.IlO.IlO IlO2 = com.bytedance.sdk.openadsdk.component.IlO.MY.IlO(this.MY, this.IlO, this.rp);
        IlO2.IlO(new com.bytedance.sdk.openadsdk.core.MY.MY.IlO() { // from class: com.bytedance.sdk.openadsdk.component.EO.3
            public void IlO(View view, int i) {
                EO.this.Cc.Cc();
            }
        });
        IlO2.IlO(this.kBB);
        if (this.MY.es() == 1) {
            this.hp.setOnClickListener(IlO2);
            this.hp.setOnTouchListener(IlO2);
        }
        this.zPa.setOnClickListener(IlO2);
        this.zPa.setOnTouchListener(IlO2);
    }

    public boolean IlO(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.lEW.EO eo = new com.bytedance.sdk.openadsdk.component.lEW.EO(this.IlO);
        this.kBB = eo;
        return eo.IlO(frameLayout, this.Cc, this.MY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(Object obj) {
        try {
            if (obj instanceof Bitmap) {
                this.cl.setImageDrawable(new BitmapDrawable(com.bytedance.sdk.openadsdk.core.cl.IlO().getResources(), (Bitmap) obj));
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.oeT.EO("AppOpenAdNativeManager", new Object[]{"open_ad", "bindBackGroundImage error"});
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.cL.IlO.EO eo) {
        if (eo.MY() != null) {
            this.bWL.setImageBitmap(eo.MY());
            return;
        }
        Drawable drawableTV = eo.tV();
        if (drawableTV != null) {
            this.bWL.setScaleType(ImageView.ScaleType.FIT_CENTER);
            if (Build.VERSION.SDK_INT >= 28 && (drawableTV instanceof AnimatedImageDrawable)) {
                ((AnimatedImageDrawable) drawableTV).start();
            }
            this.bWL.setImageDrawable(drawableTV);
            return;
        }
        if (this.MY.Hg() == null || this.MY.Hg().get(0) == null) {
            return;
        }
        Drawable drawableIlO = cl.IlO(eo.EO(), this.MY.Hg().get(0).MY());
        this.bWL.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.bWL.setImageDrawable(drawableIlO);
    }

    public void IlO(int i) {
        BS.IlO((View) this.bWL, i);
    }

    public void IlO(float f, float f2) {
        this.oeT = f;
        this.AXM = f2;
    }

    public void IlO(int i, boolean z) {
        lEW lew;
        if (this.NV == null || (lew = this.EV) == null) {
            return;
        }
        if (z) {
            if (lew.getVisibility() != 8) {
                this.EV.setVisibility(8);
            }
            if (this.NV.getVisibility() != 0) {
                this.NV.setVisibility(0);
                return;
            }
            return;
        }
        this.EV.setText(i + "s");
        if (this.EV.getVisibility() != 0) {
            this.EV.setVisibility(0);
        }
    }
}
