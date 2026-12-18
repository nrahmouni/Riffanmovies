package com.bytedance.sdk.openadsdk.core.rp.MY;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.WorkerThread;
import com.bytedance.sdk.component.utils.DmF;
import com.bytedance.sdk.component.utils.wPn;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.bWL.bWL;
import com.bytedance.sdk.openadsdk.bWL.hp;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.lEW.kBB;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.ea;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class EO extends com.bytedance.sdk.openadsdk.core.rp.IlO.IlO {
    private WeakReference<IlO> AK;
    private final boolean BS;
    private final boolean DM;
    private int Dxv;
    private MY Ea;
    private WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.tV> HSR;
    private final Runnable Jz;
    private Bc KC;
    private long YA;
    private final com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO fdM;
    private boolean gQ;
    private int hL;
    private boolean ii;
    private long mmj;
    private int nm;
    private int quf;
    private final boolean ssS;
    private int uvo;
    private final wPn.IlO wD;
    private final String zLG;

    public interface IlO {
        void IlO(int i);

        void vCE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean tV(int i, int i2) {
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void BS() {
        this.hL++;
        Cc cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
        if (cc == null) {
            return;
        }
        cc.MY();
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO ilO = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).wPn;
        if (ilO != null) {
            ilO.IlO(this.mmj, com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lMM));
        }
        this.mmj = System.currentTimeMillis() - this.YA;
        if (this.gQ) {
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW, null, true);
        }
        if (!((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oeT) {
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oeT = true;
            long j = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lMM;
            MY(j, j);
            long j2 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lMM;
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF = j2;
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).NV = j2;
            MY(this.KC);
        }
        if (!((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).ea && ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).es) {
            Cc(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc, null);
        }
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).bWL = true;
    }

    private void Cc(int i) {
        if (this.nm == i) {
            return;
        }
        this.nm = i;
        if (i != 4 && i != 0) {
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).cL = false;
        }
        if (!((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).cL && !rp() && this.BS) {
            EO(2, i);
        }
        WeakReference<IlO> weakReference = this.AK;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.AK.get().IlO(this.nm);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY HSR() {
        Cc cc;
        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).EV.getResources().getConfiguration().orientation != 1 || (cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc) == null) {
            return null;
        }
        return cc.hp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gQ() {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo;
        int i;
        int i2;
        try {
            if (HSR() != null && (eo = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE) != null && ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl != null) {
                int iTV = eo.tV();
                int iCc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE.Cc();
                final int width = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl.getWidth();
                final int height = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl.getHeight();
                if (width > 0 && height > 0 && iCc > 0 && iTV > 0) {
                    if (iTV == iCc) {
                        i2 = width > height ? height : width;
                        i = i2;
                    } else if (iTV > iCc) {
                        i2 = (int) ((((double) width) * 1.0d) / ((double) ((iTV * 1.0f) / iCc)));
                        i = width;
                    } else {
                        i = (int) ((((double) height) * 1.0d) / ((double) ((iCc * 1.0f) / iTV)));
                        i2 = height;
                    }
                    if (i2 <= height && i2 > 0) {
                        height = i2;
                    }
                    if (i <= width && i > 0) {
                        width = i;
                    }
                    ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.5
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, height);
                                layoutParams.addRule(13);
                                if (EO.this.HSR() instanceof TextureView) {
                                    ((TextureView) EO.this.HSR()).setLayoutParams(layoutParams);
                                    String unused = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).IlO;
                                } else if (EO.this.HSR() instanceof SurfaceView) {
                                    ((SurfaceView) EO.this.HSR()).setLayoutParams(layoutParams);
                                    String unused2 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).IlO;
                                }
                            } catch (Throwable unused3) {
                                String unused4 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).IlO;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            Objects.toString(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).EV);
            Objects.toString(HSR());
        } catch (Throwable th) {
            th.toString();
        }
    }

    private void ssS() {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE;
        if (eo != null) {
            if (!eo.Bc()) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE.IlO(false, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).zPa);
            } else if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).hp) {
                es();
            } else {
                MY(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).nvX);
            }
        }
        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).xF.get()) {
            wPn();
        }
    }

    public void Bc(boolean z) {
        Cc cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
        if (cc != null) {
            cc.IlO();
        }
        Cc cc2 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
        if (cc2 != null && z) {
            cc2.cL();
        }
        ssS();
    }

    public void DM() {
        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE != null) {
            MY(false);
            vSq();
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).xF.set(false);
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oeT = false;
            IlO(this.KC);
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE.DmF();
        }
    }

    public void YA() {
        if (this.ii && ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vAh) {
            this.ii = false;
            wPn.IlO(this.wD);
        }
    }

    public void ea() {
        if (this.ii || !((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vAh) {
            return;
        }
        Context applicationContext = cl.IlO().getApplicationContext();
        this.ii = true;
        wPn.IlO(this.wD, applicationContext);
    }

    public void mmj() {
        com.bytedance.sdk.openadsdk.core.EV.vCE vce = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc;
        if (vce != null) {
            vce.IlO(13);
        }
    }

    public void tV() {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE;
        if (eo != null) {
            eo.rp();
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE = null;
        }
        if (this.gQ) {
            if ("embeded_ad".equals(this.zLG)) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.xF();
            } else {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW, null, true);
            }
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).EO.removeCallbacksAndMessages(null);
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).rp.clear();
            if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).ea) {
                YA();
            }
        }
    }

    public void vCE(boolean z) {
        this.gQ = z;
    }

    public int zLG() {
        return this.Dxv;
    }

    public EO(Context context, ViewGroup viewGroup, oeT oet, String str, boolean z, boolean z2, boolean z3, Bc bc) {
        super(context, oet, viewGroup);
        this.YA = 0L;
        this.mmj = 0L;
        this.gQ = true;
        this.quf = 0;
        this.uvo = 0;
        this.fdM = new com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1
            public void EO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            }

            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW, 5);
                            com.bytedance.sdk.openadsdk.kBB.IlO.EO.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW, 5);
                            if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).oc != null) {
                                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).oc.IlO(9);
                            }
                        } catch (Exception unused) {
                        }
                        EO.this.BS();
                    }
                });
                if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW.QfH() == null || ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW.QfH().IlO() == null) {
                    return;
                }
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW.QfH().IlO().tV(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).DmF);
            }

            public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i) {
            }

            public void Cc(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
                com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW.QfH();
                if (ilOQfH != null && ilOQfH.IlO() != null) {
                    ilOQfH.IlO().EO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).DmF);
                }
                if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).oc != null) {
                    ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).oc.IlO(1);
                }
            }

            public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).EO.removeCallbacks(EO.this.Jz);
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (EO.this.HSR != null && EO.this.HSR.get() != null) {
                            EO.this.HSR.get();
                        }
                        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc != null) {
                            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc.MY();
                        }
                    }
                });
                if (EO.this.DM) {
                    return;
                }
                EO eo = EO.this;
                eo.IlO(eo.KC);
            }

            public void tV(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
                com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW.QfH();
                if (ilOQfH != null && ilOQfH.IlO() != null) {
                    ilOQfH.IlO().MY(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).DmF);
                }
                com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW, 3);
                if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).oc != null) {
                    ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).oc.IlO(0);
                }
            }

            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, long j) {
                if (!((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).AXM.get()) {
                    EO.this.OOq();
                }
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).pP = false;
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).EO.removeCallbacks(EO.this.Jz);
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc != null) {
                            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc.MY();
                        }
                        if (!((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).ea || EO.this.AK == null || EO.this.AK.get() == null) {
                            return;
                        }
                        ((IlO) EO.this.AK.get()).vCE();
                    }
                });
                EO.this.nvX();
                com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW, 0);
                if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).oc != null) {
                    ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).oc.EO();
                }
                EO eo = EO.this;
                eo.IlO(eo.KC);
            }

            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, final com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO ilO2) {
                if (oeT.vCE(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW)) {
                    com.bytedance.sdk.openadsdk.cl.EO.EO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.5
                        public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                            com.bytedance.sdk.openadsdk.cl.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                            try {
                                ilO3.MY("video_player");
                                ilO3.tV(zLG.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW));
                                ilO3.IlO("7.2.0.6");
                            } catch (Throwable unused) {
                            }
                            return ilO3;
                        }
                    });
                }
                String unused = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).IlO;
                ilO2.IlO();
                ilO2.MY();
                ilO2.EO();
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        int iIlO = ilO2.IlO();
                        int iMY = ilO2.MY();
                        if (!EO.this.tl() || iMY == -1004) {
                            if (EO.this.tV(iIlO, iMY)) {
                                String unused2 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).IlO;
                                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW, null, false);
                                EO.this.MY(true);
                                EO.this.tV();
                            }
                            if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc != null) {
                                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc.MY();
                            }
                            if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).wPn != null) {
                                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).wPn.MY(EO.this.mmj, com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).DmF, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lMM));
                            }
                            if (EO.this.HSR == null || EO.this.HSR.get() == null || EO.this.tl()) {
                                return;
                            }
                            ((com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.tV) EO.this.HSR.get()).IlO(iIlO, iMY);
                        }
                    }
                });
                EO.this.IlO(ilO2);
                com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW.QfH();
                if (ilOQfH != null && ilOQfH.IlO() != null) {
                    ilOQfH.IlO().IlO(com.bytedance.sdk.openadsdk.core.EV.IlO.IlO.Cc);
                }
                com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW, 6);
                com.bytedance.sdk.openadsdk.kBB.IlO.EO.MY(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW);
                if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).oc != null) {
                    ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).oc.IlO(14);
                }
            }

            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, boolean z4) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc != null) {
                            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc.MY();
                        }
                    }
                });
            }

            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i, int i2) {
                DmF.IlO().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        EO.this.gQ();
                    }
                });
            }

            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i, int i2, int i3) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).pP = true;
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.9
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc != null) {
                            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc.cl();
                            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).EO.postDelayed(EO.this.Jz, 8000L);
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW, 2);
                if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).oc != null) {
                    ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).oc.IlO(4);
                }
            }

            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).pP = false;
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).EO.removeCallbacks(EO.this.Jz);
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.10
                    @Override // java.lang.Runnable
                    public void run() {
                        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc.MY();
                    }
                });
                com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW, 0);
                if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).oc != null) {
                    ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).oc.IlO(5);
                }
            }

            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, final long j, final long j2) {
                if (Math.abs(j - ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).DmF) < 50) {
                    return;
                }
                if (!((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).AXM.get()) {
                    EO.this.OOq();
                }
                EO eo = EO.this;
                eo.IlO(eo.KC);
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        EO.this.IlO(j, j2);
                        EO.this.MY(j, j2);
                    }
                });
            }
        };
        this.hL = 0;
        this.Jz = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.4
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc != null) {
                    ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).lEW, null, false);
                    ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc.MY();
                    EO.this.MY(true);
                    String unused = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).IlO;
                }
            }
        };
        this.wD = new wPn.IlO() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.6
            @WorkerThread
            public void IlO(Context context2, Intent intent, boolean z4, final int i) {
                mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        EO.this.vCE(i);
                    }
                });
            }
        };
        this.ii = false;
        this.nm = xF.EO(context);
        IlO(z);
        this.zLG = str;
        try {
            this.quf = viewGroup.getWidth();
            this.uvo = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        IlO(context);
        this.DM = true;
        this.BS = z2;
        this.ssS = z3;
        if (bc != null) {
            this.KC = bc;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vCE(int i) {
        Cc(i);
        if (i == 4) {
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).cl = false;
        }
    }

    private void EO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        eo.tV(0);
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE.IlO(eo);
        this.YA = System.currentTimeMillis();
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.EO(8);
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.EO(0);
        IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).vCE == null) {
                    return;
                }
                EO.this.YA = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).Bc.tV(0);
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).vCE.IlO(true, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).DmF, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) EO.this).zPa);
            }
        });
        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).ea) {
            ea();
        }
    }

    public void MY(int i, int i2) {
        IlO(i, i2);
        Cc cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
        if (cc == null || i <= 0 || i2 <= 0) {
            return;
        }
        cc.EO(i, i2);
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.IlO(i, i2);
        gQ();
    }

    public void IlO(final vCE.IlO ilO) {
        Cc cc;
        if (!((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).ea || (cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc) == null) {
            return;
        }
        cc.IlO(new vCE.IlO() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.2
            public void IlO(View view, int i) {
                vCE.IlO ilO2 = ilO;
                if (ilO2 != null) {
                    ilO2.IlO(view, i);
                }
            }
        });
    }

    public void MY() {
        Cc cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
        if (cc != null) {
            cc.IlO();
        }
        Cc cc2 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
        if (cc2 != null) {
            cc2.cL();
        }
        ssS();
    }

    public void IlO(PAGNativeAd pAGNativeAd) {
        Cc cc;
        if (!((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).ea || (cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc) == null) {
            return;
        }
        cc.IlO(pAGNativeAd);
    }

    public void EO() {
        IlO(true, 3);
    }

    private boolean EO(int i, int i2) {
        if (i2 == 0) {
            IlO();
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).cl = true;
            Cc cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
            if (cc != null) {
                cc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW, null, false);
            }
        }
        if (i2 != 4 && i2 != 0) {
            Cc cc2 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
            if (cc2 != null) {
                cc2.IlO();
            }
            IlO();
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).cl = true;
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).cL = false;
            Cc cc3 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
            if (cc3 != null) {
                return cc3.IlO(i, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.fdM(), this.ssS);
            }
        } else if (i2 == 4) {
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).cl = false;
            Cc cc4 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
            if (cc4 != null) {
                cc4.ea();
            }
        }
        return true;
    }

    public void IlO(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return;
        }
        this.quf = i;
        this.uvo = i2;
    }

    public void tV(int i) {
        this.Dxv = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(long j, long j2) {
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.EO(j);
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF = j;
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lMM = j2;
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.IlO(j, j2);
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.IlO(com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(j, j2));
        try {
            com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO ilO = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).wPn;
            if (ilO != null) {
                ilO.IlO(j, j2);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).IlO, "onProgressUpdate error: ", th);
        }
        com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.QfH();
        if (ilOQfH == null || ilOQfH.IlO() == null) {
            return;
        }
        ilOQfH.IlO().IlO(j, j2, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc);
    }

    public void IlO(MY my) {
        this.Ea = my;
    }

    private void IlO(Context context) {
        ViewGroup hpVar;
        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).ea) {
            hpVar = new bWL(context);
        } else {
            hpVar = new hp(context);
        }
        ViewGroup viewGroup = hpVar;
        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).ea) {
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc = new Cc(context, viewGroup, true, 17, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW, this, AXM());
        } else {
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc = new tV(context, viewGroup, true, 17, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW, this, false);
        }
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.IlO(this);
    }

    public com.bytedance.sdk.openadsdk.core.EV.vCE IlO(View view, List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (!((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.xJ()) {
            return null;
        }
        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc == null) {
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc = com.bytedance.sdk.openadsdk.core.EV.vCE.IlO();
        }
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc.IlO(view, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.QfH().bWL());
        if (list != null && list.size() > 0) {
            for (Pair<View, FriendlyObstructionPurpose> pair : list) {
                if (pair != null) {
                    Object obj = pair.second;
                    ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc.IlO((View) pair.first, obj == null ? FriendlyObstructionPurpose.OTHER : (FriendlyObstructionPurpose) obj);
                }
            }
        }
        return ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc;
    }

    public void EO(int i) {
        Cc(i);
        if (i == 4) {
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).cl = false;
            MY();
        }
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.tV tVVar) {
        this.HSR = new WeakReference<>(tVVar);
    }

    public boolean IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        super.IlO(eo);
        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE != null) {
            ApmHelper.reportCustomError("", "twice playVideoUrl", new IllegalStateException());
            return true;
        }
        if (TextUtils.isEmpty(eo.zPa())) {
            return false;
        }
        MY(false);
        eo.zPa();
        eo.MY(com.bytedance.sdk.openadsdk.AXM.IlO.IlO("player_force_raw_url", 0) == 1);
        int i = this.Dxv + 1;
        this.Dxv = i;
        eo.Cc = i;
        MY(eo);
        vSq();
        com.bytedance.sdk.openadsdk.core.EV.vCE vce = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc;
        if (vce != null) {
            vce.IlO(false, 0.0f);
        }
        if (!kBB.MY(this.zLG) || ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF <= 0) {
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF = eo.NV();
        }
        if (kBB.MY(this.zLG) && ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF == ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lMM) {
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF = 0L;
        }
        if (eo.NV() <= 0) {
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oeT = false;
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).xF.set(false);
        } else {
            long jNV = eo.NV();
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF = jNV;
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).NV = Math.max(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).NV, jNV);
        }
        Cc cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
        if (cc != null) {
            cc.IlO();
            if (this.hL == 0) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.Bc();
            }
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.EO(eo.lEW(), eo.DmF());
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.EO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl);
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.IlO(eo.lEW(), eo.DmF());
        }
        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE == null) {
            com.bytedance.sdk.openadsdk.core.rp.tV.EO eo2 = new com.bytedance.sdk.openadsdk.core.rp.tV.EO();
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE = eo2;
            eo2.IlO(this.fdM);
        }
        cl();
        this.mmj = 0L;
        try {
            EO(eo);
            return true;
        } catch (Exception e) {
            IlO(new com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO(-10, 0, e.getMessage()));
            com.bytedance.sdk.component.utils.oeT.EO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).IlO, "[video] invoke NativeVideoController#playVideo cause exception :".concat(String.valueOf(e)));
            return false;
        }
    }

    public void IlO(boolean z, int i) {
        if (!((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oeT && ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).xF.get()) {
            if (z) {
                IlO(i, false);
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oeT = false;
            } else {
                oc();
            }
        }
        tV();
        com.bytedance.sdk.openadsdk.core.EV.vCE vce = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc;
        if (vce != null) {
            vce.tV();
        }
    }

    public final void IlO(int i, boolean z) {
        if (z || ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).dY) {
            if (z) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).dY = false;
            }
            if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oeT || !((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).xF.get()) {
                return;
            }
            ea.IlO ilO = new ea.IlO();
            ilO.MY(Cc());
            ilO.tV(lEW());
            ilO.EO(vCE());
            ilO.EO(i);
            ilO.tV(Bc());
            com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc, ilO, this.KC);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO
    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view) {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE;
        if (eo == null) {
            return;
        }
        if (eo.vCE()) {
            IlO();
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.MY(true, false);
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.vCE();
            return;
        }
        if (!((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE.Bc()) {
            Cc cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
            if (cc != null) {
                cc.EO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl);
            }
            Cc(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF);
            Cc cc2 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
            if (cc2 != null) {
                cc2.MY(false, false);
                return;
            }
            return;
        }
        Bc(false);
        Cc cc3 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
        if (cc3 != null) {
            cc3.MY(false, false);
        }
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view, boolean z) {
        EO(!((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).es);
        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).EV instanceof Activity) {
            Cc cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
            if (cc != null) {
                cc.MY(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl);
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.EO(false);
            }
            IlO(1);
            WeakReference weakReference = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).OOq;
            com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.MY my2 = weakReference != null ? (com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.MY) weakReference.get() : null;
            if (my2 != null) {
                my2.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).es);
            }
        }
    }

    public void IlO(IlO ilO) {
        this.AK = new WeakReference<>(ilO);
    }
}
