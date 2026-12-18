package com.bytedance.sdk.openadsdk.tV.Cc.MY;

import com.bytedance.sdk.openadsdk.core.model.oeT;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ea {
    private oeT Cc;
    private int EO;
    private long IlO;
    private String MY;
    private com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO tV;

    public static class IlO {
        private int Bc;
        private int DmF;
        private int NV;
        private int lEW;
        private com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO rp;
        private int vCE;
        private long IlO = 0L;
        private long MY = 0L;
        private long EO = 0L;
        private long tV = 0L;
        private boolean Cc = false;
        private boolean EV = false;

        public long EO() {
            return this.MY;
        }

        public long IlO() {
            return this.tV;
        }

        public long MY() {
            return this.IlO;
        }

        public long tV() {
            return this.EO;
        }

        private void bWL() {
            long j = this.EO;
            if (j > 0) {
                long j2 = this.IlO;
                if (j2 > j) {
                    long j3 = j2 % j;
                    this.IlO = j3;
                    if (j3 == 0) {
                        this.IlO = j;
                    }
                }
            }
        }

        public int Bc() {
            long j = this.EO;
            if (j <= 0) {
                return 0;
            }
            return Math.min((int) ((this.IlO * 100) / j), 100);
        }

        public int Cc() {
            return this.vCE;
        }

        public int DmF() {
            return this.DmF;
        }

        public void EO(long j) {
            this.MY = j;
        }

        public boolean EV() {
            return this.EV;
        }

        public void IlO(long j) {
            this.tV = j;
        }

        public void MY(long j) {
            this.IlO = j;
            bWL();
        }

        public int NV() {
            return this.NV;
        }

        public com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO hp() {
            return this.rp;
        }

        public int lEW() {
            return this.lEW;
        }

        public boolean rp() {
            return this.Cc;
        }

        public void tV(long j) {
            this.EO = j;
            bWL();
        }

        public int vCE() {
            return this.Bc;
        }

        public void EO(int i) {
            this.lEW = i;
        }

        public void IlO(int i) {
            this.vCE = i;
        }

        public void IlO(boolean z) {
            this.Cc = z;
        }

        public void MY(int i) {
            this.Bc = i;
        }

        public void tV(int i) {
            this.NV = i;
        }

        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO ilO) {
            this.rp = ilO;
        }
    }

    public oeT Cc() {
        return this.Cc;
    }

    public int EO() {
        return this.EO;
    }

    public long IlO() {
        return this.IlO;
    }

    public String MY() {
        return this.MY;
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO tV() {
        return this.tV;
    }

    public ea(long j, String str, int i, com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, oeT oet) {
        this.IlO = j;
        this.MY = str;
        this.EO = i;
        this.tV = eo;
        this.Cc = oet;
    }
}
