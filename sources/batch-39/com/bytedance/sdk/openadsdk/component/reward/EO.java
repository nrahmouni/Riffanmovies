package com.bytedance.sdk.openadsdk.component.reward;

import android.os.CountDownTimer;
import com.bytedance.sdk.openadsdk.core.model.oeT;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class EO implements com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO {
    private final oeT Bc;
    private boolean Cc;
    private com.bytedance.sdk.openadsdk.core.rp.tV.IlO.IlO DmF;
    private final IlO IlO;
    private final com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO lEW;
    private long vCE;
    private boolean MY = true;
    private long EO = 0L;
    private boolean tV = false;

    public static class IlO implements com.bykv.vk.openvk.IlO.IlO.IlO.IlO {
        private final com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO Bc;
        private com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO Cc;
        private long DmF;
        private int EO = 0;
        private final long IlO;
        private long MY;
        private final com.bytedance.sdk.openadsdk.tV.Bc lEW;
        private CountDownTimer tV;
        private long vCE;

        public int Cc() {
            return 0;
        }

        public boolean EO() {
            return false;
        }

        public void EV() {
            this.EO = 2;
            this.MY = this.vCE;
            CountDownTimer countDownTimer = this.tV;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.tV = null;
            }
        }

        public boolean IlO() {
            return false;
        }

        public boolean MY() {
            return false;
        }

        public int bWL() {
            return 0;
        }

        public long hp() {
            return 0L;
        }

        public void rp() {
            this.EO = 0;
            CountDownTimer countDownTimer = this.tV;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.tV = null;
            }
            if (this.Cc != null) {
                this.Cc = null;
            }
        }

        public int tV() {
            return 0;
        }

        public boolean Bc() {
            return this.EO == 2;
        }

        public long DmF() {
            return this.DmF;
        }

        public void MY(long j2) {
            this.MY = j2;
        }

        public void NV() {
            if (this.EO == 1) {
                return;
            }
            this.EO = 1;
            final long jEa = ea();
            final long j2 = jEa - this.MY;
            CountDownTimer countDownTimer = new CountDownTimer(j2, 200L) { // from class: com.bytedance.sdk.openadsdk.component.reward.EO.IlO.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    IlO.this.EO = 4;
                    IlO.this.vCE = jEa;
                    if (IlO.this.Cc != null) {
                        IlO.this.Cc.IlO(IlO.this.zPa(), 100);
                    }
                    com.bytedance.sdk.openadsdk.tV.Cc.MY.ea.IlO ilO = new com.bytedance.sdk.openadsdk.tV.Cc.MY.ea.IlO();
                    ilO.MY(jEa);
                    ilO.tV(jEa);
                    ilO.EO(IlO.this.hp());
                    ilO.tV(IlO.this.bWL());
                    ilO.IlO(IlO.this.DmF());
                    com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.MY(IlO.this.Bc, ilO, IlO.this.lEW);
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j3) {
                    long j4 = (j2 - j3) + IlO.this.MY;
                    IlO.this.vCE = j4;
                    if (IlO.this.Cc != null) {
                        IlO.this.Cc.IlO(j4, jEa);
                    }
                }
            };
            this.tV = countDownTimer;
            countDownTimer.start();
        }

        public long ea() {
            return this.IlO;
        }

        public boolean lEW() {
            return this.EO == 0;
        }

        public boolean vCE() {
            return this.EO == 1;
        }

        public long zPa() {
            return this.vCE;
        }

        public IlO(long j2, com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO ilO, com.bytedance.sdk.openadsdk.tV.Bc bc) {
            this.IlO = j2;
            this.Bc = ilO;
            this.lEW = bc;
        }

        public void IlO(long j2) {
            this.DmF = j2;
        }

        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO ilO) {
            this.Cc = ilO;
        }
    }

    public int Bc() {
        return 0;
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY EV() {
        return null;
    }

    public void IlO(long j2) {
        this.vCE = j2;
        IlO ilO = this.IlO;
        if (ilO != null) {
            ilO.IlO(j2);
        }
    }

    public boolean IlO(float f) {
        return false;
    }

    public boolean bWL() {
        return false;
    }

    public boolean hp() {
        return false;
    }

    public long vCE() {
        return 0L;
    }

    public long Cc() {
        return this.IlO.zPa();
    }

    public int DmF() {
        return com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(this.IlO.vCE, this.IlO.IlO);
    }

    public void EO() {
        this.IlO.rp();
    }

    public void MY() {
        this.IlO.NV();
        com.bytedance.sdk.openadsdk.tV.Cc.MY.ea.IlO ilO = new com.bytedance.sdk.openadsdk.tV.Cc.MY.ea.IlO();
        ilO.MY(Cc());
        ilO.tV(lEW());
        ilO.EO(vCE());
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.MY(this.lEW, ilO);
        com.bytedance.sdk.openadsdk.core.rp.tV.IlO.IlO ilO2 = this.DmF;
        if (ilO2 != null) {
            ilO2.IlO(1);
        }
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.IlO NV() {
        return this.IlO;
    }

    public long ea() {
        return this.vCE;
    }

    public long lEW() {
        return this.IlO.ea();
    }

    public boolean rp() {
        return this.Cc;
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO zPa() {
        return this.lEW;
    }

    public EO(oeT oet, com.bytedance.sdk.openadsdk.tV.Bc bc) {
        long jVCE;
        com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO ilO = new com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO() { // from class: com.bytedance.sdk.openadsdk.component.reward.EO.1
        };
        this.lEW = ilO;
        this.Bc = oet;
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myFdM = oet.fdM();
        long j2 = 10;
        if (myFdM != null) {
            jVCE = (long) myFdM.vCE();
        } else {
            jVCE = 10;
        }
        if (jVCE <= 0) {
            myFdM.IlO(10.0d);
        } else {
            j2 = jVCE;
        }
        this.IlO = new IlO(j2 * 1000, ilO, bc);
    }

    public void tV() {
        EO();
    }

    public void IlO() {
        this.IlO.EV();
        com.bytedance.sdk.openadsdk.tV.Cc.MY.ea.IlO ilO = new com.bytedance.sdk.openadsdk.tV.Cc.MY.ea.IlO();
        ilO.MY(Cc());
        ilO.tV(lEW());
        ilO.EO(vCE());
        ilO.IlO(ea());
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(this.lEW, ilO);
        com.bytedance.sdk.openadsdk.core.rp.tV.IlO.IlO ilO2 = this.DmF;
        if (ilO2 != null) {
            ilO2.IlO(2);
        }
    }

    public void IlO(boolean z, int i) {
        EO();
    }

    public boolean IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        this.tV = eo.EV();
        if (eo.NV() > 0) {
            this.IlO.MY(eo.NV());
        }
        eo.MY(com.bytedance.sdk.openadsdk.AXM.IlO.IlO("player_force_raw_url", 0) == 1);
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(this.Bc, this.lEW, eo);
        this.IlO.NV();
        return true;
    }

    public void IlO(boolean z, String str) {
        this.tV = z;
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO ilO) {
        this.IlO.IlO(ilO);
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.rp.tV.IlO.IlO ilO) {
        this.DmF = ilO;
    }
}
