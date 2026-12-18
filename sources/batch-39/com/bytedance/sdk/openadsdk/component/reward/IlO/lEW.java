package com.bytedance.sdk.openadsdk.component.reward.IlO;

import android.webkit.DownloadListener;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class lEW {
    public static int EO = 2;
    public static int IlO = 0;
    public static int MY = 1;

    @Nullable
    private NV Cc;
    private final boolean tV;

    @Nullable
    private DmF vCE;

    public boolean Bc() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            return dmF.ea();
        }
        return false;
    }

    public void Cc() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.vCE();
        }
    }

    public boolean EO() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            return dmF.zPa();
        }
        return true;
    }

    public boolean IlO() {
        DmF dmF = this.vCE;
        return dmF != null && dmF.cl();
    }

    public float MY() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            return dmF.NV();
        }
        return 0.0f;
    }

    public void lEW() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.MY();
        }
    }

    public com.bytedance.sdk.openadsdk.xF.lEW tV() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            return dmF.cL();
        }
        return null;
    }

    public void vCE() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.Bc();
        }
    }

    public long DmF() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            return dmF.DmF();
        }
        return 0L;
    }

    public com.bytedance.sdk.openadsdk.rp.Cc EV() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            return dmF.bWL();
        }
        return null;
    }

    public void IlO(int i) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(i);
        }
    }

    public void NV() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.Cc();
        }
    }

    public void bWL() {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.lEW();
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.hp();
        }
    }

    public void cL() {
        NV nv = this.Cc;
        if (nv != null) {
            nv.EO();
        }
    }

    public void cl() {
        NV nv = this.Cc;
        if (nv != null) {
            nv.EV();
        }
    }

    public void ea() {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.IlO();
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO();
        }
    }

    public void hp() {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.tV();
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.EV();
        }
    }

    public void rp() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.tV();
        }
    }

    public void zPa() {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.Cc();
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.rp();
        }
    }

    public lEW(IlO ilO, oeT oet) {
        NV nv;
        boolean zNt = oet.nt();
        this.tV = zNt;
        if (zNt) {
            if (OOq.vCE(oet)) {
                nv = new Bc(ilO);
            } else {
                nv = new NV(ilO);
            }
            this.Cc = nv;
            return;
        }
        this.vCE = new DmF(ilO);
    }

    public void Bc(int i) {
        NV nv;
        if (this.tV && i != EO && (nv = this.Cc) != null) {
            nv.vCE();
            return;
        }
        DmF dmF = this.vCE;
        if (dmF == null || i == MY) {
            return;
        }
        dmF.EO();
    }

    public void Cc(boolean z) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.Cc(z);
        }
    }

    public void EO(int i) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.MY(i);
        }
    }

    public int MY(int i) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            return dmF.EO(i);
        }
        return 0;
    }

    public boolean lEW(int i) {
        if (this.tV && i == MY) {
            NV nv = this.Cc;
            if (nv != null) {
                return nv.NV();
            }
            return false;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            return dmF.lEW();
        }
        return false;
    }

    public void tV(boolean z) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.tV(z);
        }
    }

    public void vCE(int i) {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.IlO(i);
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.Cc(i);
        }
    }

    public void IlO(boolean z) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.MY(z);
        }
    }

    public void Cc(int i) {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.IlO(i);
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(i);
        }
    }

    public void EO(boolean z) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(z);
        }
    }

    public void MY(boolean z) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.vCE(z);
        }
    }

    public boolean tV(int i) {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                return nv.DmF();
            }
        } else {
            DmF dmF = this.vCE;
            if (dmF != null && dmF.DmF() - this.vCE.NV() >= i) {
                return true;
            }
        }
        return false;
    }

    public void IlO(JSONObject jSONObject) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(jSONObject);
        }
    }

    public void EO(String str) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(str);
        }
    }

    public void MY(String str) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.MY(str);
        }
    }

    public void IlO(int i, oeT oet, boolean z) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(i, oet, z);
        }
    }

    public void vCE(boolean z) {
        NV nv = this.Cc;
        if (nv != null) {
            nv.EO(z);
        }
    }

    public void IlO(DownloadListener downloadListener) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(downloadListener);
        }
    }

    public void IlO(String str) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.EO(str);
        }
    }

    public void IlO(int i, String str, String str2) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(i, str, str2);
        }
    }

    public void IlO(boolean z, String str, int i) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(z, str, i);
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.MY.Cc cc2) {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.IlO(cc2);
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(cc2);
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.rp.vCE vce, boolean z) {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.MY(z);
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(vce, z);
        }
    }
}
