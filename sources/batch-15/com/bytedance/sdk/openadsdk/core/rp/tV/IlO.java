package com.bytedance.sdk.openadsdk.core.rp.tV;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.DmF;
import com.bytedance.sdk.openadsdk.bWL.bWL;
import com.bytedance.sdk.openadsdk.cl.tV;
import com.bytedance.sdk.openadsdk.core.EV.vCE;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.kBB.MY.Cc;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.bytedance.sdk.openadsdk.utils.zPa;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class IlO extends com.bytedance.sdk.openadsdk.core.rp.IlO.IlO {
    private final Runnable AK;
    private long BS;
    public final EO.MY DM;
    private final int HSR;
    public long YA;
    private boolean gQ;
    public boolean mmj;
    private InterfaceC0015IlO quf;
    private long ssS;
    private final Bc zLG;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.rp.tV.IlO$1, reason: invalid class name */
    public class AnonymousClass1 implements EO.MY {
        private boolean MY = true;

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0002IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            String unused = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).IlO;
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).oc != null) {
                        try {
                            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).oc.IlO(9);
                        } catch (Exception unused2) {
                        }
                    }
                    IlO.this.HSR();
                }
            });
            com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW.QfH();
            if (ilOQfH != null && ilOQfH.IlO() != null) {
                long jCc = IlO.this.Cc();
                ilOQfH.IlO().tV(jCc);
                ilOQfH.IlO().Cc(jCc);
            }
            Cc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW, 5);
            com.bytedance.sdk.openadsdk.kBB.IlO.EO.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW, 5);
            if (IlO.this.quf != null) {
                IlO.this.quf.IlO(3);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0002IlO
        public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i) {
        }

        public AnonymousClass1() {
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0002IlO
        public void Cc(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            Cc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW, 0);
            if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).oc != null) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).oc.IlO(1);
            }
            if (IlO.this.quf != null) {
                IlO.this.quf.IlO(1);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0002IlO
        public void EO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            String unused = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).IlO;
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0002IlO
        public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            String unused = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).IlO;
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).EO.removeCallbacks(IlO.this.AK);
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).Bc != null) {
                        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).Bc.MY();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0002IlO
        public void tV(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW.QfH();
            if (ilOQfH != null && ilOQfH.IlO() != null) {
                ilOQfH.IlO().MY(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).DmF);
            }
            Cc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW, 3);
            if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).oc != null) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).oc.IlO(0);
            }
            if (IlO.this.quf != null) {
                IlO.this.quf.IlO(2);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0002IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, long j) {
            String unused = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).IlO;
            if (!((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).xF.get()) {
                IlO.this.OOq();
            }
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).pP = false;
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).EO.removeCallbacks(IlO.this.AK);
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).Bc != null) {
                        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).Bc.MY();
                    }
                }
            });
            if (!((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).xF.get()) {
                IlO ilO2 = IlO.this;
                ilO2.YA = j;
                ilO2.IlO(ilO2.zLG);
                IlO.this.nvX();
            }
            if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).oc != null) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).oc.EO();
            }
            Cc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW, 0);
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0002IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO ilO2) {
            String unused = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).IlO;
            ilO2.IlO();
            ilO2.MY();
            ilO2.EO();
            if (oeT.vCE(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW)) {
                com.bytedance.sdk.openadsdk.cl.EO.EO(new tV() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.5
                    public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                        com.bytedance.sdk.openadsdk.cl.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                        try {
                            ilO3.MY("video_player");
                            ilO3.tV(zLG.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW));
                            ilO3.IlO("7.2.0.6");
                        } catch (Throwable unused2) {
                        }
                        return ilO3;
                    }
                });
            }
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).EO.removeCallbacks(IlO.this.AK);
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.6
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).Bc != null) {
                        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).Bc.MY();
                    }
                    if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).wPn != null) {
                        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).wPn.MY(IlO.this.ssS, com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).DmF, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lMM));
                    }
                }
            });
            IlO.this.IlO(ilO2);
            Cc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW, 6);
            com.bytedance.sdk.openadsdk.kBB.IlO.EO.MY(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW);
            if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).oc != null) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).oc.IlO(14);
            }
            if (IlO.this.quf != null) {
                IlO.this.quf.IlO(4);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0002IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, boolean z) {
            String unused = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).IlO;
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).EO.removeCallbacks(IlO.this.AK);
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).Bc != null) {
                        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).Bc.MY();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0002IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i, int i2) {
            String unused = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).IlO;
            DmF.IlO().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).vCE == null) {
                        return;
                    }
                    try {
                        final float fTV = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).vCE.tV();
                        final float fCc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).vCE.Cc();
                        if (fTV == 0.0f || fCc == 0.0f) {
                            return;
                        }
                        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.8.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (!IlO.this.AK()) {
                                    IlO.this.IlO(fTV, fCc);
                                    return;
                                }
                                if (es.MY(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW) || ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).kBB.vCE == 4) {
                                    IlO.this.IlO(true, fTV, fCc);
                                    return;
                                }
                                if (es.EO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW)) {
                                    IlO.this.IlO(true, fTV, fCc);
                                    return;
                                }
                                if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW.DM() == 3) {
                                    IlO.this.IlO(true, fTV, fCc);
                                } else if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW.DM() == 0) {
                                    IlO.this.EO(fTV, fCc);
                                } else {
                                    IlO.this.MY(fTV, fCc);
                                }
                            }
                        });
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.oeT.EO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).IlO, th.getMessage());
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0002IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i, int i2, int i3) {
            String unused = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).IlO;
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).pP = true;
            IlO.this.gQ();
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.9
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).Bc != null) {
                        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).Bc.cl();
                    }
                }
            });
            Cc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW, 3);
            if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).oc != null) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).oc.IlO(4);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0002IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i) {
            String unused = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).IlO;
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).pP = false;
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).EO.removeCallbacks(IlO.this.AK);
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.10
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).Bc != null) {
                        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).Bc.MY();
                    }
                }
            });
            Cc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW, 0);
            if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).oc != null) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).oc.IlO(5);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0002IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, long j, long j2) {
            if (Math.abs(j - ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).DmF) < 50) {
                return;
            }
            if (!((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).xF.get()) {
                IlO.this.OOq();
            }
            IlO ilO2 = IlO.this;
            ilO2.IlO(ilO2.zLG);
            IlO.this.IlO(j, j2);
            IlO.this.MY(j, j2);
            com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW.QfH();
            if (ilOQfH != null && ilOQfH.IlO() != null) {
                ilOQfH.IlO().IlO(j, j2, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).oc);
            }
            if (!this.MY || j2 - j >= 500) {
                return;
            }
            this.MY = false;
            IlO(ilO);
        }

        public void IlO(int i, int i2) {
            IlO ilO = IlO.this;
            ilO.MY(ilO.zLG);
            ((com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO) ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).kBB).Cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).vCE.xF();
            if (oeT.vCE(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW)) {
                com.bytedance.sdk.openadsdk.cl.EO.IlO(new tV() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.2
                    public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                        com.bytedance.sdk.openadsdk.cl.MY.IlO ilO2 = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                        try {
                            ilO2.MY("video_player");
                            ilO2.tV(zLG.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).lEW));
                            ilO2.IlO("7.2.0.6");
                        } catch (Throwable unused) {
                        }
                        return ilO2;
                    }
                });
            }
            IlO.this.vSq();
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).xF.set(false);
            IlO ilO2 = IlO.this;
            ilO2.IlO(ilO2.zLG);
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.rp.tV.IlO$IlO, reason: collision with other inner class name */
    public interface InterfaceC0015IlO {
        void IlO(int i);
    }

    public void ea() {
    }

    public boolean kBB() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean AK() {
        return ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.La() == 100.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void HSR() {
        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc == null) {
            return;
        }
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).EO.removeCallbacks(this.AK);
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.MY();
        this.ssS = System.currentTimeMillis() - this.BS;
        if (!this.gQ) {
            this.gQ = true;
            long j = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lMM;
            MY(j, j);
            long j2 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lMM;
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF = j2;
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).NV = j2;
            MY(this.zLG);
        }
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO ilO = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).wPn;
        if (ilO != null) {
            ilO.IlO(this.ssS, com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lMM));
        }
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).bWL = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gQ() {
        int iZLG;
        int i = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).kBB.vCE;
        if (i == 2 || i == 1) {
            iZLG = cl.tV().zLG() * 1000;
        } else {
            iZLG = i == 4 ? cl.tV().lEW(String.valueOf(this.HSR)) : 5000;
        }
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).EO.removeCallbacks(this.AK);
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).EO.postDelayed(this.AK, iZLG);
    }

    private boolean quf() {
        return DM() == null || ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE == null || (!com.bytedance.sdk.openadsdk.core.NV.tV.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.nvX()) ? ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.uvo() != null : ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.Ea() != null) || ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.zLG() == 1;
    }

    private void ssS() {
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE.EO(dY());
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).kBB);
        this.BS = System.currentTimeMillis();
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.EO(8);
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.EO(0);
        IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.2
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).vCE == null) {
                    return;
                }
                IlO.this.BS = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).Bc.tV(0);
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).vCE.IlO(true, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).DmF, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).zPa);
            }
        });
    }

    public void BS() {
        vCE vce = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc;
        if (vce != null) {
            vce.IlO(13);
        }
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY DM() {
        com.bytedance.sdk.openadsdk.core.rp.MY.Cc cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
        if (cc != null) {
            return cc.hp();
        }
        return null;
    }

    public void YA() {
        this.DM.IlO((com.bykv.vk.openvk.IlO.IlO.IlO.IlO) null, 0, 0);
    }

    public void mmj() {
        if (this.gQ || !((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).xF.get()) {
            return;
        }
        wPn();
        com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.QfH();
        if (ilOQfH == null || ilOQfH.IlO() == null) {
            return;
        }
        ilOQfH.IlO().EO(Cc());
    }

    public void zLG() {
        vCE vce = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc;
        if (vce != null) {
            vce.IlO(2);
        }
    }

    public IlO(Context context, ViewGroup viewGroup, oeT oet, Bc bc) {
        super(context, oet, viewGroup);
        this.BS = 0L;
        this.ssS = 0L;
        this.gQ = false;
        this.YA = 0L;
        this.mmj = false;
        this.DM = new AnonymousClass1();
        this.AK = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).wPn != null) {
                    IlO.this.ea();
                    ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).wPn.IlO();
                }
            }
        };
        this.zLG = bc;
        this.HSR = oet.hFV();
        if (oet.xJ() && oet.QfH() != null && ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl != null) {
            if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc == null) {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc = vCE.IlO();
            }
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl, oet.QfH().bWL());
        }
        com.bytedance.sdk.openadsdk.core.rp.MY.Cc cc = new com.bytedance.sdk.openadsdk.core.rp.MY.Cc(context.getApplicationContext(), new bWL(context), true, 17, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW, this);
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc = cc;
        cc.IlO(this);
    }

    public void tV() {
        EO();
    }

    public void EO() {
        EO eo = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE;
        if (eo == null) {
            return;
        }
        eo.rp();
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE = null;
        com.bytedance.sdk.openadsdk.core.rp.MY.Cc cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
        if (cc != null) {
            cc.DmF();
        }
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).EO.removeCallbacks(this.AK);
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).EO.removeCallbacksAndMessages(null);
        vCE vce = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc;
        if (vce != null) {
            vce.tV();
        }
    }

    public void MY() {
        com.bytedance.sdk.openadsdk.core.rp.MY.Cc cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
        if (cc != null) {
            cc.IlO();
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.ea();
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.cL();
        }
        EO eo = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE;
        if (eo != null) {
            if (eo.Bc()) {
                if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).hp) {
                    if (com.bytedance.sdk.openadsdk.core.DmF.kBB()) {
                        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE.MY(3);
                        EO eo2 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE;
                        eo2.IlO(false, eo2.cl(), ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).zPa);
                    } else {
                        es();
                    }
                } else {
                    MY(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).nvX);
                }
            } else {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE.IlO(false, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).zPa);
            }
        }
        if (this.gQ || !((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).xF.get()) {
            return;
        }
        wPn();
        com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.QfH();
        if (ilOQfH == null || ilOQfH.IlO() == null) {
            return;
        }
        ilOQfH.IlO().EO(Cc());
    }

    public void IlO(boolean z, float f, float f2) {
        try {
            Objects.toString(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.ssS());
            if (!quf() || z) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f, (int) f2);
                layoutParams.addRule(13);
                if (DM() != null) {
                    if (DM() instanceof TextureView) {
                        ((TextureView) DM()).setLayoutParams(layoutParams);
                    } else if (DM() instanceof SurfaceView) {
                        ((SurfaceView) DM()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl.getLayoutParams();
                    if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl.getHeight() > 0) {
                        float fMin = Math.min(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl.getWidth() / f, ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl.getHeight() / f2);
                        if (layoutParams2 != null) {
                            layoutParams.width = (int) (f * fMin);
                            layoutParams.height = (int) (f2 * fMin);
                            if (DM() instanceof TextureView) {
                                ((TextureView) DM()).setLayoutParams(layoutParams);
                            } else if (DM() instanceof SurfaceView) {
                                ((SurfaceView) DM()).setLayoutParams(layoutParams);
                            }
                            if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).kBB.vCE == 4) {
                                layoutParams2.width = layoutParams.width;
                                layoutParams2.height = layoutParams.height;
                                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).IlO, "changeSize error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EO(float f, float f2) {
        try {
            if (DM() != null && ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE != null) {
                boolean z = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.BES() == 1;
                int[] iArrMY = BS.MY(cl.IlO());
                IlO(iArrMY[0], iArrMY[1], f, f2, z);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(float f, float f2) {
        try {
            Objects.toString(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.ssS());
            if (quf()) {
                return;
            }
            int[] iArrMY = BS.MY(cl.IlO());
            boolean z = false;
            boolean z2 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.BES() == 1;
            float f3 = iArrMY[0];
            float f4 = iArrMY[1];
            if (z2) {
                if (f > f2) {
                    IlO(f3, f4, f, f2, true);
                    return;
                }
            } else if (f < f2) {
                IlO(f3, f4, f, f2, false);
                return;
            }
            float f5 = f / f2;
            float f6 = f3 / f4;
            if (z2) {
                if (f6 < 0.5625f && f5 == 0.5625f) {
                    f = (9.0f * f4) / 16.0f;
                    z = true;
                    f2 = f4;
                }
            } else if (f6 > 1.7777778f && f5 == 1.7777778f) {
                f2 = (9.0f * f3) / 16.0f;
                z = true;
                f = f3;
            }
            if (z) {
                f3 = f;
                f4 = f2;
            }
            int i = (int) f3;
            int i2 = (int) f4;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i2);
            layoutParams.addRule(13);
            if (DM() != null) {
                if (DM() instanceof TextureView) {
                    ((TextureView) DM()).setLayoutParams(layoutParams);
                } else if (DM() instanceof SurfaceView) {
                    ((SurfaceView) DM()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i2;
                    layoutParams2.width = i;
                    ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl.setLayoutParams(layoutParams2);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).IlO, "changeSize error", th);
        }
    }

    public boolean IlO(@NonNull com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        int iIlO;
        View view;
        super.IlO(eo);
        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE != null) {
            return false;
        }
        eo.zPa();
        if (TextUtils.isEmpty(eo.zPa())) {
            return false;
        }
        eo.MY(com.bytedance.sdk.openadsdk.AXM.IlO.IlO("player_force_raw_url", 0) == 1);
        MY(eo);
        eo.tV(1);
        this.mmj = !eo.zPa().startsWith("http");
        if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc != null) {
            if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).kBB.vCE == 1) {
                iIlO = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.MY();
            } else {
                iIlO = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.IlO();
            }
            ViewGroup viewGroup = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl;
            if (viewGroup != null && (view = (View) viewGroup.getParent()) != null) {
                try {
                    View viewFindViewById = view.findViewById(zPa.rp);
                    View viewFindViewById2 = view.findViewById(zPa.Ei);
                    vCE vce = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc;
                    FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                    vce.IlO(viewFindViewById2, friendlyObstructionPurpose);
                    ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc.IlO(viewFindViewById, friendlyObstructionPurpose);
                } catch (Throwable unused) {
                }
            }
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).oc.IlO(iIlO > 0, iIlO / 1000.0f);
        }
        vSq();
        if (eo.NV() > 0) {
            long jNV = eo.NV();
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF = jNV;
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).NV = Math.max(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).NV, jNV);
        }
        com.bytedance.sdk.openadsdk.core.rp.MY.Cc cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
        if (cc != null) {
            cc.IlO();
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.Bc();
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.EO(eo.lEW(), eo.DmF());
            ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc.EO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl);
        }
        EO eo2 = new EO();
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE = eo2;
        eo2.IlO(this.DM);
        cl();
        this.ssS = 0L;
        ssS();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(final long j, final long j2) {
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.EO(j);
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF = j;
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lMM = j2;
        final int iIlO = com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(j, j2);
        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.4
            @Override // java.lang.Runnable
            public void run() {
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).Bc.IlO(j, j2);
                ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).Bc.IlO(iIlO);
                try {
                    if (((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).wPn != null) {
                        ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).wPn.IlO(j, j2);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) IlO.this).IlO, "onProgressUpdate error: ", th);
                }
            }
        });
    }

    public void IlO(boolean z, int i) {
        EO();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(float f, float f2) {
        ViewGroup viewGroup;
        try {
            if (DM() != null && ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE != null && (viewGroup = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl) != null) {
                float width = viewGroup.getWidth();
                float f3 = f / (width * 1.0f);
                float height = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl.getHeight();
                if (f3 <= f2 / (1.0f * height)) {
                    width = f * (height / f2);
                } else {
                    height = f2 * (width / f);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
                layoutParams.addRule(13);
                if (DM() instanceof TextureView) {
                    ((TextureView) DM()).setLayoutParams(layoutParams);
                } else if (DM() instanceof SurfaceView) {
                    ((SurfaceView) DM()).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).IlO, "changeVideoSizeSupportInteraction error", th);
        }
    }

    private void IlO(float f, float f2, float f3, float f4, boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        try {
            if (f3 <= 0.0f || f4 <= 0.0f) {
                f3 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.fdM().EO();
                f4 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).lEW.fdM().MY();
            }
            if (f4 > 0.0f && f3 > 0.0f) {
                if (z) {
                    if (f3 < f4) {
                        return;
                    }
                    layoutParams = new RelativeLayout.LayoutParams((int) f, (int) ((f4 * f) / f3));
                } else if (f3 > f4) {
                    return;
                } else {
                    layoutParams = new RelativeLayout.LayoutParams((int) ((f3 * f2) / f4), (int) f2);
                }
                layoutParams.addRule(13);
                if (DM() != null) {
                    if (DM() instanceof TextureView) {
                        ((TextureView) DM()).setLayoutParams(layoutParams);
                    } else if (DM() instanceof SurfaceView) {
                        ((SurfaceView) DM()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl.getLayoutParams();
                    if (!com.bytedance.sdk.component.adexpress.tV.MY.IlO(cl.IlO()) || ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl.getHeight() <= 0 || layoutParams2 == null) {
                        return;
                    }
                    layoutParams2.width = layoutParams.width;
                    layoutParams2.height = layoutParams.height;
                    ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl.setLayoutParams(layoutParams2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view) {
        EO eo = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).vCE;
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
            com.bytedance.sdk.openadsdk.core.rp.MY.Cc cc = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
            if (cc != null) {
                cc.EO(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).tl);
            }
            Cc(((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).DmF);
            com.bytedance.sdk.openadsdk.core.rp.MY.Cc cc2 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
            if (cc2 != null) {
                cc2.MY(false, false);
                return;
            }
            return;
        }
        MY();
        com.bytedance.sdk.openadsdk.core.rp.MY.Cc cc3 = ((com.bytedance.sdk.openadsdk.core.rp.IlO.IlO) this).Bc;
        if (cc3 != null) {
            cc3.MY(false, false);
        }
    }

    public void IlO(InterfaceC0015IlO interfaceC0015IlO) {
        this.quf = interfaceC0015IlO;
    }
}
