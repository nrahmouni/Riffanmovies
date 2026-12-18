package com.bytedance.sdk.openadsdk.core.rp.MY;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.cL.Bc;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.settings.hp;
import com.bytedance.sdk.openadsdk.core.widget.cl;
import com.bytedance.sdk.openadsdk.core.widget.es;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.EV;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.bytedance.sdk.openadsdk.utils.zPa;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class Cc implements com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY<oeT>, com.bykv.vk.openvk.IlO.IlO.IlO.vCE.IlO, vSq.IlO, com.bytedance.sdk.openadsdk.core.MY.IlO.IlO, cl.IlO, es.MY {
    public boolean AXM;
    public View Bc;
    public ImageView Cc;
    private long DM;
    public View DmF;
    public ViewGroup EO;
    public ImageView EV;
    public final int IlO;
    public final int MY;
    public View NV;
    public es OOq;
    public boolean YA;
    public TextView bWL;
    public int cL;
    public int cl;
    public com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO dY;
    public TextView ea;
    public int es;
    public com.bytedance.sdk.openadsdk.core.widget.IlO hp;
    public int kBB;
    public ImageView lEW;
    public com.bytedance.sdk.openadsdk.core.MY.IlO lMM;
    private vCE.IlO mmj;
    public com.bytedance.sdk.openadsdk.core.MY.IlO nvX;
    public boolean oc;
    public boolean oeT;
    public oeT pP;
    public View rp;
    public com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY tV;
    public Context tl;
    public int vAh;
    public View vCE;
    public com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE vSq;
    public IlO wPn;
    public int xF;
    private final String zLG;
    public TextView zPa;

    public Cc(Context context, ViewGroup viewGroup, boolean z, int i, oeT oet, com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo, boolean z2) {
        this.IlO = 228;
        this.MY = 160;
        this.AXM = true;
        this.oc = true;
        this.YA = true;
        this.zLG = Build.MODEL;
        if (this instanceof tV) {
            return;
        }
        this.tl = com.bytedance.sdk.openadsdk.core.cl.IlO().getApplicationContext();
        tV(z2);
        this.EO = viewGroup;
        this.AXM = z;
        this.kBB = i;
        this.dY = eo;
        this.pP = oet;
        tV(8);
        IlO(context, this.EO);
        tV();
        rp();
    }

    public void Cc() {
    }

    public void EO(int i) {
        BS.IlO(this.EO, 0);
        com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY my = this.tV;
        if (my != null) {
            my.setVisibility(i);
        }
    }

    public void EO(boolean z) {
    }

    public void EV() {
        IlO(true, false);
    }

    public void IlO(int i) {
    }

    public void IlO(long j) {
    }

    public void IlO(long j, long j2) {
    }

    public void IlO(Message message) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.cl.IlO
    public void IlO(View view, boolean z) {
    }

    public void IlO(ViewGroup viewGroup) {
    }

    public void IlO(String str) {
    }

    public void MY(ViewGroup viewGroup) {
    }

    public void MY(boolean z) {
    }

    public void MY(boolean z, boolean z2) {
        ImageView imageView = this.Cc;
        if (imageView != null) {
            if (z) {
                imageView.setImageDrawable(EV.IlO(this.tl, "tt_play_movebar_textpage"));
            } else {
                imageView.setImageDrawable(EV.IlO(this.tl, "tt_stop_movebar_textpage"));
            }
        }
    }

    public boolean MY(int i) {
        return false;
    }

    public boolean NV() {
        return false;
    }

    public void tV() {
        this.tV.IlO(this);
        this.Cc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/rp/MY/Cc$4;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_Cc$4_onClick_bef694dc1efdca9e665f771f6a82ec7c(view);
            }

            public void safedk_Cc$4_onClick_bef694dc1efdca9e665f771f6a82ec7c(View p0) {
                if (Cc.this.zPa()) {
                    TextView textView = Cc.this.zPa;
                    if (textView == null || textView.getVisibility() != 0) {
                        Cc cc = Cc.this;
                        cc.wPn.IlO(cc, p0);
                    }
                }
            }
        });
    }

    public void vCE() {
    }

    private int Cc(int i) {
        if (this.es <= 0 || this.xF <= 0) {
            return 0;
        }
        int iMY = BS.MY(this.tl, 228.0f);
        int iMY2 = BS.MY(this.tl, 160.0f);
        int i2 = (int) (this.xF * ((i * 1.0f) / this.es));
        if (i2 > iMY) {
            return iMY;
        }
        return i2 < iMY2 ? iMY2 : i2;
    }

    private boolean pP() {
        return oeT.Cc(this.pP) && (!com.bytedance.sdk.openadsdk.core.NV.tV.IlO(this.pP.nvX()) ? this.pP.uvo() == null : this.pP.Ea() == null) && this.pP.lMM() == 1;
    }

    private void vCE(int i) {
        BS.IlO(this.rp, i);
    }

    public boolean AXM() {
        return this.AXM;
    }

    public void Bc() {
        oeT oet;
        BS.vCE(this.vCE);
        BS.vCE(this.Bc);
        if (this.lEW != null && (oet = this.pP) != null && oet.fdM() != null && this.pP.fdM().NV() != null) {
            BS.vCE(this.lEW);
            Bc.IlO().IlO(this.pP.fdM().NV(), this.pP.fdM().EO(), this.pP.fdM().MY(), this.lEW, this.pP);
        }
        if (this.Cc.getVisibility() == 0) {
            BS.IlO(this.Cc, 8);
        }
    }

    public void DmF() {
        tV(8);
        if (kBB()) {
            this.tV.setVisibility(8);
        }
        ImageView imageView = this.lEW;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        tV(8);
        BS.IlO(this.NV, 8);
        BS.IlO(this.EV, 8);
        BS.IlO(this.rp, 8);
        BS.IlO(this.hp, 8);
        BS.IlO(this.bWL, 8);
        BS.IlO(this.ea, 8);
        es esVar = this.OOq;
        if (esVar != null) {
            esVar.IlO(true);
        }
    }

    public void bWL() {
        if (this.wPn == null || this.OOq != null) {
            return;
        }
        System.currentTimeMillis();
        es esVar = new es();
        this.OOq = esVar;
        esVar.IlO(this.tl, this.EO);
        this.OOq.IlO(this.wPn, this);
        System.currentTimeMillis();
    }

    @TargetApi(14)
    public void cL() {
        BS.IlO(this.EO, 0);
        com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY my = this.tV;
        if (my != null) {
            BS.IlO(my.getView(), 0);
        }
    }

    public void cl() {
        BS.vCE(this.vCE);
        BS.vCE(this.Bc);
        if (this.Cc.getVisibility() == 0) {
            BS.IlO(this.Cc, 8);
        }
    }

    public void ea() {
        es esVar = this.OOq;
        if (esVar != null) {
            esVar.IlO(false);
        }
    }

    public void es() {
        try {
            BS.IlO(this.NV, 8);
            BS.IlO(this.EV, 8);
            BS.IlO(this.rp, 8);
            BS.IlO(this.hp, 8);
            BS.IlO(this.bWL, 8);
            BS.IlO(this.ea, 8);
            BS.IlO(this.zPa, 8);
        } catch (Exception unused) {
        }
    }

    public long getVideoProgress() {
        if (this.DM <= 0) {
            oeT oet = this.pP;
            if (oet != null && oet.fdM() != null) {
                this.DM = (long) (this.pP.fdM().vCE() * 1000.0d);
            }
            com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.dY;
            if (eo != null) {
                this.DM = eo.lEW();
            }
        }
        return this.DM;
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY hp() {
        return this.tV;
    }

    public boolean kBB() {
        return (this.kBB & 4) != 4 || this.AXM;
    }

    public void lEW() {
        BS.Cc(this.vCE);
    }

    public boolean oeT() {
        return this.oeT;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b */
    /* JADX WARN: Code duplicated, block: B:22:0x005c */
    /* JADX WARN: Code duplicated, block: B:23:0x0062 */
    /* JADX WARN: Code duplicated, block: B:31:0x0094 */
    /* JADX WARN: Code duplicated, block: B:33:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:36:? */
    public void rp() {
        String str;
        int i;
        int i2;
        String str2;
        com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE vce;
        com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE vce2;
        com.bytedance.sdk.openadsdk.core.MY.IlO ilO;
        String str3 = this.oc ? "embeded_ad" : "embeded_ad_landingpage";
        if (this.pP.EJ()) {
            i2 = 7;
            str2 = "rewarded_video";
        } else {
            if (!this.pP.hS()) {
                if (this.pP.Tgn()) {
                    i2 = 2;
                    str2 = "banner_ad";
                } else {
                    str = str3;
                    i = 1;
                }
                if (this.pP.Jz() == 4) {
                    this.vSq = com.bytedance.sdk.openadsdk.es.IlO.IlO.Bc.IlO(this.tl, this.pP, str);
                }
                com.bytedance.sdk.openadsdk.core.MY.IlO ilO2 = new com.bytedance.sdk.openadsdk.core.MY.IlO(this.tl, this.pP, str, i);
                this.lMM = ilO2;
                ilO2.IlO(this);
                this.lMM.MY(true);
                if (this.oc) {
                    this.lMM.IlO(true);
                } else {
                    this.lMM.IlO(false);
                    this.lMM.EO(true);
                }
                this.lMM.IlO(this.dY);
                this.lMM.Cc(true);
                this.lMM.IlO(new com.bytedance.sdk.openadsdk.core.MY.MY.IlO() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.1
                    public void IlO(View view, int i3) {
                        if (Cc.this.mmj != null) {
                            Cc.this.mmj.IlO(view, i3);
                        }
                    }
                });
                vce = this.vSq;
                if (vce != null && (ilO = this.lMM) != null) {
                    ilO.IlO(vce);
                }
                if (pP()) {
                    com.bytedance.sdk.openadsdk.core.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.core.MY.IlO(this.tl, this.pP, str, i) { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.2
                        public boolean EO() {
                            View view = Cc.this.NV;
                            if (view != null && view.getVisibility() == 0) {
                                return true;
                            }
                            View view2 = Cc.this.rp;
                            if (view2 != null && view2.getVisibility() == 0) {
                                return true;
                            }
                            com.bytedance.sdk.openadsdk.core.widget.IlO ilO4 = Cc.this.hp;
                            if (ilO4 != null && ilO4.getVisibility() == 0) {
                                return true;
                            }
                            TextView textView = Cc.this.bWL;
                            return textView != null && textView.getVisibility() == 0;
                        }

                        public boolean MY() {
                            es esVar = Cc.this.OOq;
                            boolean zIlO = esVar != null ? esVar.IlO() : false;
                            Cc.this.Cc.getVisibility();
                            return zIlO || Cc.this.Cc.getVisibility() == 0;
                        }
                    };
                    this.nvX = ilO3;
                    ilO3.IlO(new com.bytedance.sdk.openadsdk.core.MY.MY.IlO() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.3
                        public void IlO(View view, int i3) {
                            if (Cc.this.mmj != null) {
                                Cc.this.mmj.IlO(view, i3);
                            }
                        }
                    });
                    this.nvX.MY(true);
                    this.nvX.IlO(this.oc);
                    this.nvX.IlO(this.dY);
                    this.nvX.Cc(true);
                    vce2 = this.vSq;
                    if (vce2 != null) {
                        this.nvX.IlO(vce2);
                    }
                    this.nvX.IlO(this);
                }
            }
            i2 = 5;
            str2 = "fullscreen_interstitial_ad";
        }
        i = i2;
        str = str2;
        if (this.pP.Jz() == 4) {
            this.vSq = com.bytedance.sdk.openadsdk.es.IlO.IlO.Bc.IlO(this.tl, this.pP, str);
        }
        com.bytedance.sdk.openadsdk.core.MY.IlO ilO4 = new com.bytedance.sdk.openadsdk.core.MY.IlO(this.tl, this.pP, str, i);
        this.lMM = ilO4;
        ilO4.IlO(this);
        this.lMM.MY(true);
        if (this.oc) {
            this.lMM.IlO(true);
        } else {
            this.lMM.IlO(false);
            this.lMM.EO(true);
        }
        this.lMM.IlO(this.dY);
        this.lMM.Cc(true);
        this.lMM.IlO(new com.bytedance.sdk.openadsdk.core.MY.MY.IlO() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.1
            public void IlO(View view, int i3) {
                if (Cc.this.mmj != null) {
                    Cc.this.mmj.IlO(view, i3);
                }
            }
        });
        vce = this.vSq;
        if (vce != null) {
            ilO.IlO(vce);
        }
        if (pP()) {
            com.bytedance.sdk.openadsdk.core.MY.IlO ilO5 = new com.bytedance.sdk.openadsdk.core.MY.IlO(this.tl, this.pP, str, i) { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.2
                public boolean EO() {
                    View view = Cc.this.NV;
                    if (view != null && view.getVisibility() == 0) {
                        return true;
                    }
                    View view2 = Cc.this.rp;
                    if (view2 != null && view2.getVisibility() == 0) {
                        return true;
                    }
                    com.bytedance.sdk.openadsdk.core.widget.IlO ilO6 = Cc.this.hp;
                    if (ilO6 != null && ilO6.getVisibility() == 0) {
                        return true;
                    }
                    TextView textView = Cc.this.bWL;
                    return textView != null && textView.getVisibility() == 0;
                }

                public boolean MY() {
                    es esVar = Cc.this.OOq;
                    boolean zIlO = esVar != null ? esVar.IlO() : false;
                    Cc.this.Cc.getVisibility();
                    return zIlO || Cc.this.Cc.getVisibility() == 0;
                }
            };
            this.nvX = ilO5;
            ilO5.IlO(new com.bytedance.sdk.openadsdk.core.MY.MY.IlO() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.3
                public void IlO(View view, int i3) {
                    if (Cc.this.mmj != null) {
                        Cc.this.mmj.IlO(view, i3);
                    }
                }
            });
            this.nvX.MY(true);
            this.nvX.IlO(this.oc);
            this.nvX.IlO(this.dY);
            this.nvX.Cc(true);
            vce2 = this.vSq;
            if (vce2 != null) {
                this.nvX.IlO(vce2);
            }
            this.nvX.IlO(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.cl.IlO
    public boolean vAh() {
        es esVar = this.OOq;
        return esVar != null && esVar.IlO();
    }

    public void xF() {
        ImageView imageView = this.EV;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        com.bytedance.sdk.openadsdk.core.widget.IlO ilO = this.hp;
        if (ilO != null) {
            ilO.setImageBitmap(null);
        }
    }

    public boolean zPa() {
        return this.wPn != null;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void IlO(Object obj, WeakReference weakReference, boolean z) {
        IlO((oeT) obj, (WeakReference<Context>) weakReference, z);
    }

    public void tV(boolean z) {
        this.oc = z;
        if (z) {
            com.bytedance.sdk.openadsdk.core.MY.IlO ilO = this.lMM;
            if (ilO != null) {
                ilO.IlO(true);
            }
            com.bytedance.sdk.openadsdk.core.MY.IlO ilO2 = this.nvX;
            if (ilO2 != null) {
                ilO2.IlO(true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.MY.IlO ilO3 = this.lMM;
        if (ilO3 != null) {
            ilO3.IlO(false);
        }
        com.bytedance.sdk.openadsdk.core.MY.IlO ilO4 = this.nvX;
        if (ilO4 != null) {
            ilO4.IlO(false);
        }
    }

    public void EO(int i, int i2) {
        this.es = i;
        this.xF = i2;
    }

    public void IlO(vCE.IlO ilO) {
        this.mmj = ilO;
    }

    public void MY(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.EO.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (i == -1 || i == -2 || i > 0) {
            layoutParams.width = i;
        }
        if (i2 == -1 || i2 == -2 || i2 > 0) {
            layoutParams.height = i2;
        }
        this.EO.setLayoutParams(layoutParams);
    }

    public void IlO(PAGNativeAd pAGNativeAd) {
        com.bytedance.sdk.openadsdk.core.MY.IlO ilO = this.lMM;
        if (ilO != null) {
            ilO.IlO(pAGNativeAd);
        }
        com.bytedance.sdk.openadsdk.core.MY.IlO ilO2 = this.nvX;
        if (ilO2 != null) {
            ilO2.IlO(pAGNativeAd);
        }
    }

    public void EO(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.EO.getParent() == null) {
            viewGroup.addView(this.EO);
        }
        tV(0);
    }

    public void MY() {
        BS.Cc(this.vCE);
        BS.Cc(this.Bc);
        ImageView imageView = this.lEW;
        if (imageView != null) {
            BS.Cc(imageView);
        }
    }

    public View EO() {
        return this.EO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.ViewGroup, android.widget.RelativeLayout] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View, com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY] */
    public void IlO(Context context, View view) {
        ?? eo;
        System.currentTimeMillis();
        oeT oet = this.pP;
        if ((oet == null || ((!oet.fo() && !this.pP.Tgn()) || hp.aP().jM())) && view != null) {
            view.setKeepScreenOn(true);
        }
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo2 = this.dY;
        if (eo2 != null && eo2.bWL()) {
            eo = new com.bykv.vk.openvk.IlO.IlO.IlO.vCE.tV(this.tl);
        } else {
            eo = new com.bykv.vk.openvk.IlO.IlO.IlO.vCE.EO(this.tl);
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(eo, 0, layoutParams);
        }
        BS.IlO(eo, 8);
        this.tV = eo;
        this.Cc = (ImageView) view.findViewById(zPa.xJ);
        this.vCE = view.findViewById(zPa.XvI);
        this.Bc = view.findViewById(zPa.BC);
        this.lEW = (ImageView) view.findViewById(zPa.IRy);
        this.DmF = view.findViewById(zPa.NST);
        System.currentTimeMillis();
    }

    public void MY(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.tV.getHolder()) {
            return;
        }
        this.oeT = false;
        if (zPa()) {
            this.wPn.MY(this, surfaceHolder);
        }
    }

    public void tV(int i) {
        this.vAh = i;
        BS.IlO(this.EO, i);
    }

    public Cc(Context context, ViewGroup viewGroup, boolean z, int i, oeT oet, com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo) {
        this(context, viewGroup, z, i, oet, eo, true);
    }

    public void IlO(View view, Context context) {
        View view2;
        if (view == null || context == null || (view2 = this.DmF) == null || view2.getParent() == null || this.NV != null) {
            return;
        }
        this.NV = this.DmF;
        this.EV = (ImageView) view.findViewById(zPa.ao);
        this.rp = view.findViewById(zPa.aP);
        this.hp = (com.bytedance.sdk.openadsdk.core.widget.IlO) view.findViewById(zPa.ssS);
        this.bWL = (TextView) view.findViewById(zPa.gQ);
        this.ea = (TextView) view.findViewById(zPa.HSR);
        this.zPa = (TextView) view.findViewById(zPa.AK);
    }

    public boolean IlO(int i, com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY my, boolean z) {
        es esVar = this.OOq;
        return esVar == null || esVar.IlO(i, my, z);
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO ilO) {
        if (ilO instanceof IlO) {
            this.wPn = (IlO) ilO;
            bWL();
        }
    }

    public void IlO(int i, int i2) {
        if (i == -1) {
            i = BS.EO(this.tl);
        }
        if (i <= 0) {
            return;
        }
        this.cl = i;
        if (!AXM() && !NV() && (this.kBB & 8) != 8) {
            this.cL = Cc(i);
        } else {
            this.cL = i2;
        }
        MY(this.cl, this.cL);
    }

    public void IlO() {
        IlO(false, this.AXM);
        es();
    }

    public void IlO(boolean z) {
        this.YA = z;
    }

    /* JADX WARN: Code duplicated, block: B:92:0x0218 */
    @SuppressLint({"ClickableViewAccessibility"})
    public void IlO(final oeT oet, WeakReference<Context> weakReference, boolean z) {
        String strGm;
        oeT oet2;
        oeT oet3;
        if (oet == null) {
            return;
        }
        IlO(false, this.AXM);
        IlO(this.EO, com.bytedance.sdk.openadsdk.core.cl.IlO());
        View view = this.NV;
        if (view != null) {
            BS.IlO(view, 0);
        }
        ImageView imageView = this.EV;
        if (imageView != null) {
            BS.IlO(imageView, 0);
        }
        BS.IlO(this.rp, 0);
        if (this.EV != null && (oet3 = this.pP) != null && oet3.fdM() != null && this.pP.fdM().NV() != null) {
            Bc.IlO().IlO(this.pP.fdM().NV(), this.pP.fdM().EO(), this.pP.fdM().MY(), this.EV, oet);
        }
        if (!TextUtils.isEmpty(oet.hL())) {
            strGm = oet.hL();
        } else if (!TextUtils.isEmpty(oet.dm())) {
            strGm = oet.dm();
        } else {
            strGm = !TextUtils.isEmpty(oet.gm()) ? oet.gm() : "";
        }
        if (this.hp != null && (oet2 = this.pP) != null && oet2.HTA() != null && this.pP.HTA().IlO() != null) {
            BS.IlO(this.hp, 0);
            BS.IlO(this.bWL, 4);
            oeT oet4 = this.pP;
            if (oet4 != null && oet4.xJ()) {
                com.bytedance.sdk.openadsdk.DmF.tV.IlO(this.pP.HTA()).EO(1).IlO(new com.bytedance.sdk.openadsdk.DmF.MY(oet, this.pP.HTA().IlO(), new com.bytedance.sdk.component.Cc.zPa() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.5
                    public void IlO(com.bytedance.sdk.component.Cc.EV ev) {
                        Object objMY = ev.MY();
                        if (objMY != null) {
                            if (objMY instanceof Bitmap) {
                                com.bytedance.sdk.openadsdk.core.widget.IlO ilO = Cc.this.hp;
                                if (ilO != null) {
                                    ilO.setImageBitmap((Bitmap) objMY);
                                }
                            } else if ((objMY instanceof Drawable) && Cc.this.hp != null) {
                                if (Build.VERSION.SDK_INT >= 28 && (objMY instanceof AnimatedImageDrawable)) {
                                    ((AnimatedImageDrawable) objMY).start();
                                }
                                Cc.this.hp.setImageDrawable((Drawable) objMY);
                            }
                            com.bytedance.sdk.openadsdk.tV.EO.MY(Cc.this.pP, Cc.this.pP != null ? zLG.EO(oet.OyN()) : null, "load_vast_icon_success", null);
                        }
                    }

                    public void IlO(int i, String str, Throwable th) {
                        Cc.this.IlO(i, str, oet);
                    }
                }));
                if (this.pP.QfH() != null && this.pP.QfH().MY() != null) {
                    this.pP.QfH().MY().MY(0L);
                }
            } else {
                Bc.IlO().IlO(this.pP.HTA(), this.hp, oet);
            }
            oeT oet5 = this.pP;
            if (oet5 != null && oet5.xJ()) {
                try {
                    this.hp.setTag(570425345, "VAST_ICON");
                } catch (Throwable unused) {
                }
            }
            oeT oet6 = this.pP;
            if (oet6 != null && oet6.QfH() != null && this.pP.QfH().MY() != null) {
                final com.bytedance.sdk.openadsdk.core.EV.MY MY = this.pP.QfH().MY();
                com.bytedance.sdk.openadsdk.core.widget.IlO ilO = this.hp;
                if (ilO != null) {
                    ilO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.6
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.openadsdk.core.EV.MY my;
                            com.bytedance.sdk.openadsdk.core.widget.IlO ilO2 = Cc.this.hp;
                            if (ilO2 == null || !ilO2.isShown() || (my = MY) == null) {
                                return;
                            }
                            my.MY(Cc.this.getVideoProgress());
                        }
                    });
                }
            }
            if (pP()) {
                this.hp.setOnClickListener(this.nvX);
                this.hp.setOnTouchListener(this.nvX);
            } else {
                this.hp.setOnClickListener(this.lMM);
                this.hp.setOnTouchListener(this.lMM);
            }
        } else if (!TextUtils.isEmpty(strGm)) {
            BS.IlO(this.hp, 4);
            BS.IlO(this.bWL, 0);
            TextView textView = this.bWL;
            if (textView != null) {
                textView.setText(strGm.substring(0, 1));
                if (pP()) {
                    this.bWL.setOnClickListener(this.nvX);
                    this.bWL.setOnTouchListener(this.nvX);
                } else {
                    this.bWL.setOnClickListener(this.lMM);
                    this.bWL.setOnTouchListener(this.lMM);
                }
            }
        }
        if (this.ea != null && !TextUtils.isEmpty(strGm)) {
            this.ea.setText(strGm);
            this.ea.setTag(570425345, "VAST_TITLE");
        }
        BS.IlO(this.ea, 0);
        BS.IlO(this.zPa, 0);
        String strAa = oet.aa();
        if (TextUtils.isEmpty(strAa)) {
            int iJz = oet.Jz();
            if (iJz == 2 || iJz == 3) {
                strAa = pP.IlO(this.tl, "tt_video_mobile_go_detail");
            } else if (iJz == 4) {
                strAa = pP.IlO(this.tl, "tt_video_download_apk");
            } else if (iJz == 5) {
                strAa = pP.IlO(this.tl, "tt_video_dial_phone");
            } else if (iJz != 8) {
                strAa = pP.IlO(this.tl, "tt_video_mobile_go_detail");
            } else {
                strAa = pP.IlO(this.tl, "tt_video_mobile_go_detail");
            }
        }
        TextView textView2 = this.zPa;
        if (textView2 != null) {
            textView2.setText(strAa);
            this.zPa.setOnClickListener(this.lMM);
            this.zPa.setOnTouchListener(this.lMM);
        }
        if (this.YA) {
            return;
        }
        vCE(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(final int i, final String str, final oeT oet) {
        com.bytedance.sdk.openadsdk.tV.EO.IlO(new lEW("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.7
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i);
                    jSONObject.put("description", i + ":" + str);
                    jSONObject.put("url", Cc.this.pP.HTA().IlO());
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.tV.EO.MY(Cc.this.pP, Cc.this.pP != null ? zLG.EO(oet.OyN()) : null, "load_vast_icon_fail", jSONObject);
            }
        });
    }

    public void IlO(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.tV.getHolder()) {
            return;
        }
        this.oeT = true;
        if (zPa()) {
            this.wPn.IlO(this, surfaceHolder);
        }
    }

    public void IlO(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder != this.tV.getHolder()) {
            return;
        }
        zPa();
    }

    public void IlO(SurfaceTexture surfaceTexture, int i, int i2) {
        this.oeT = true;
        if (zPa()) {
            this.wPn.IlO(this, surfaceTexture);
        }
    }

    public boolean IlO(SurfaceTexture surfaceTexture) {
        this.oeT = false;
        if (!zPa()) {
            return true;
        }
        this.wPn.MY(this, surfaceTexture);
        return true;
    }

    public void IlO(boolean z, boolean z2, boolean z3) {
        BS.IlO(this.Cc, (!z || this.vCE.getVisibility() == 0) ? 8 : 0);
    }

    public void IlO(boolean z, boolean z2) {
        BS.IlO(this.Cc, 8);
    }

    public void IlO(Drawable drawable) {
        ViewGroup viewGroup = this.EO;
        if (viewGroup != null) {
            viewGroup.setBackgroundDrawable(drawable);
        }
    }
}
