package com.bytedance.sdk.openadsdk.component.reward.IlO;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.zLG;
import java.io.File;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class cl {
    private boolean AXM;
    private final Activity Bc;
    private FrameLayout DmF;
    public boolean EO;
    private long EV;
    private final String NV;
    private com.bytedance.sdk.openadsdk.tV.Bc OOq;
    private String cl;
    private long ea;
    private boolean es;
    private final oeT lEW;
    private long rp;
    public final boolean tV;
    private com.bytedance.sdk.openadsdk.core.rp.tV.IlO.IlO tl;
    public com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO vCE;
    private final IlO xF;
    private long zPa;
    public boolean IlO = false;
    public boolean MY = false;
    public boolean Cc = false;
    private long hp = -1L;
    private int bWL = -1;
    private boolean oeT = false;
    private int vAh = 0;
    private float kBB = 1.0f;
    private boolean pP = false;
    private HashSet<String> cL = new HashSet<>();

    public void dY() {
        this.oeT = false;
        cl();
    }

    private void ssS() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo == null || eo.NV() == null) {
            return;
        }
        this.EV = this.vCE.Cc();
        if (this.vCE.NV().EO() || !this.vCE.NV().MY()) {
            this.vCE.IlO();
            this.vCE.EO();
            this.IlO = true;
        }
    }

    public long AXM() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo != null) {
            return eo.lEW();
        }
        return 0L;
    }

    public void BS() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo instanceof com.bytedance.sdk.openadsdk.core.rp.tV.IlO) {
            ((com.bytedance.sdk.openadsdk.core.rp.tV.IlO) eo).BS();
        }
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO Bc() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo != null) {
            return eo instanceof com.bytedance.sdk.openadsdk.component.reward.EO ? ((com.bytedance.sdk.openadsdk.component.reward.EO) eo).zPa() : eo.EV();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.tV.Bc Cc() {
        return this.OOq;
    }

    public View DM() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo instanceof com.bytedance.sdk.openadsdk.core.rp.tV.IlO) {
            return (View) ((com.bytedance.sdk.openadsdk.core.rp.tV.IlO) eo).DM();
        }
        return null;
    }

    public boolean DmF() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        return eo != null && eo.hp();
    }

    public boolean EO() {
        return this.oeT;
    }

    public long EV() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        return eo != null ? eo.Cc() : this.EV;
    }

    public long IlO() {
        return this.hp;
    }

    public long MY() {
        return this.ea;
    }

    public boolean NV() {
        return this.IlO;
    }

    public boolean OOq() {
        return this.vCE != null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0041 */
    public double YA() {
        double dVCE;
        long jTV;
        com.bytedance.sdk.openadsdk.component.reward.EV ev;
        com.bytedance.sdk.openadsdk.core.model.xF xFVarEa = this.lEW.ea();
        if (!com.bytedance.sdk.openadsdk.core.model.es.tV(this.lEW) || xFVarEa == null) {
            if (!com.bytedance.sdk.openadsdk.core.model.es.Cc(this.lEW) || xFVarEa == null) {
                com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myFdM = this.lEW.fdM();
                dVCE = myFdM != null ? myFdM.vCE() * ((double) myFdM.oeT()) : 0.0d;
            } else {
                jTV = xFVarEa.tV();
            }
            ev = this.xF.PTq;
            if (ev != null) {
                ev.IlO((long) dVCE);
            }
            return dVCE;
        }
        jTV = xFVarEa.MY();
        dVCE = jTV;
        ev = this.xF.PTq;
        if (ev != null) {
            ev.IlO((long) dVCE);
        }
        return dVCE;
    }

    public void cL() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.tV();
        }
    }

    public void cl() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo == null) {
            return;
        }
        eo.EO();
        this.vCE = null;
    }

    public long ea() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo != null) {
            return eo.vCE();
        }
        return 0L;
    }

    public void es() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.MY();
        }
    }

    public long hp() {
        return this.EV;
    }

    public long kBB() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo != null) {
            return eo.lEW() + this.vCE.vCE();
        }
        return 0L;
    }

    public boolean lEW() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        return (eo == null || eo.NV() == null || !this.vCE.NV().Bc()) ? false : true;
    }

    public void mmj() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo instanceof com.bytedance.sdk.openadsdk.core.rp.tV.IlO) {
            ((com.bytedance.sdk.openadsdk.core.rp.tV.IlO) eo).YA();
        }
    }

    public boolean nvX() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo == null || eo.NV() == null) {
            return false;
        }
        return this.vCE.NV().IlO();
    }

    public void oc() {
        int i = this.vAh;
        if (i == 1 || i == 2) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("switch", 0);
                IlO(jSONObject);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.RFVideoPlayerMag", "onStopPlaySpeed: ", th);
            }
        }
    }

    public int oeT() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo != null) {
            return eo.DmF();
        }
        return 0;
    }

    public long pP() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo != null) {
            return eo.lEW();
        }
        return 0L;
    }

    public long rp() {
        return this.rp;
    }

    public boolean tV() {
        int i;
        if (this.pP) {
            return this.oeT && this.vAh == 1;
        }
        return this.oeT && ((i = this.vAh) == 2 || i == 1);
    }

    public boolean tl() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo != null) {
            if (eo.NV() != null) {
                com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilONV = this.vCE.NV();
                if (ilONV.Bc() || ilONV.lEW()) {
                    com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo2 = this.vCE;
                    if (eo2 instanceof com.bytedance.sdk.openadsdk.core.rp.tV.IlO) {
                        ((com.bytedance.sdk.openadsdk.core.rp.tV.IlO) eo2).mmj();
                    }
                    return true;
                }
            } else if (NV()) {
                IlO(false);
                com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo3 = this.vCE;
                if (eo3 instanceof com.bytedance.sdk.openadsdk.core.rp.tV.IlO) {
                    ((com.bytedance.sdk.openadsdk.core.rp.tV.IlO) eo3).mmj();
                }
                return true;
            }
        }
        return false;
    }

    public int vAh() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo != null) {
            return eo.Bc();
        }
        return 0;
    }

    public boolean vCE() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        return (eo == null || eo.NV() == null || !this.vCE.NV().vCE()) ? false : true;
    }

    public boolean vSq() {
        return this.EO;
    }

    public boolean wPn() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        return eo != null && eo.NV() == null;
    }

    public void xF() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.IlO();
        }
    }

    public void zLG() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo instanceof com.bytedance.sdk.openadsdk.core.rp.tV.IlO) {
            ((com.bytedance.sdk.openadsdk.core.rp.tV.IlO) eo).zLG();
        }
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.IlO zPa() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo != null) {
            return eo.NV();
        }
        return null;
    }

    public cl(IlO ilO) {
        this.xF = ilO;
        this.Bc = ilO.BS;
        this.lEW = ilO.MY;
        this.tV = ilO.tV;
        this.NV = ilO.Cc;
    }

    private void MY(long j, long j2) {
        int iAbs = (int) Math.abs(((long) this.bWL) - j);
        int i = this.bWL;
        if (i < 0 || iAbs > 500 || i > j2 || iAbs >= 500 || this.cL.contains(this.cl)) {
            return;
        }
        if (this.bWL > j) {
            com.bytedance.sdk.openadsdk.core.bWL.EO().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.cl.1
                @Override // java.lang.Runnable
                public void run() {
                    cl.this.lMM();
                    cl.this.xF.tl.IlO(cl.this.bWL, cl.this.cl);
                }
            }, iAbs);
        } else {
            lMM();
            this.xF.tl.IlO(this.bWL, this.cl);
        }
        this.cL.add(this.cl);
    }

    public void EO(boolean z) {
        this.AXM = z;
        if (this.vCE instanceof com.bytedance.sdk.openadsdk.core.rp.tV.IlO) {
            if (z) {
                ((com.bytedance.sdk.openadsdk.core.rp.tV.IlO) this.vCE).MY(this.lEW.fdM().oeT());
            } else {
                this.lEW.fdM().NV(1);
                ((com.bytedance.sdk.openadsdk.core.rp.tV.IlO) this.vCE).MY(1);
            }
        }
    }

    public void IlO(long j) {
        this.hp = j;
    }

    public void bWL() {
        try {
            if (vCE()) {
                this.vCE.IlO();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("RewardFullVideoPlayerManager onPause throw Exception :" + th.getMessage(), new Object[0]);
        }
    }

    public void lMM() {
        try {
            if (vCE()) {
                this.Cc = true;
                xF();
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAD.RFVideoPlayerMag", "onPause throw Exception :" + e.getMessage());
        }
    }

    public void IlO(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.tV.Bc bc) {
        if (this.es) {
            return;
        }
        this.es = true;
        this.DmF = frameLayout;
        if (this.lEW.eeU() != null) {
            this.vAh = this.lEW.eeU().MY();
            this.kBB = this.lEW.eeU().IlO();
        }
        this.OOq = bc;
        if (oeT.Cc(this.lEW)) {
            this.pP = true;
            this.vCE = new com.bytedance.sdk.openadsdk.core.rp.tV.IlO(this.Bc, this.DmF, this.lEW, bc);
            EO(this.AXM);
            com.bytedance.sdk.openadsdk.core.rp.tV.IlO.IlO ilO = this.tl;
            if (ilO != null) {
                ((com.bytedance.sdk.openadsdk.core.rp.tV.IlO) this.vCE).IlO(ilO);
                return;
            }
            return;
        }
        this.pP = false;
        com.bytedance.sdk.openadsdk.component.reward.EO eo = new com.bytedance.sdk.openadsdk.component.reward.EO(this.lEW, bc);
        this.vCE = eo;
        com.bytedance.sdk.openadsdk.core.rp.tV.IlO.IlO ilO2 = this.tl;
        if (ilO2 != null) {
            eo.IlO(ilO2);
        }
    }

    public void MY(long j) {
        this.EV = j;
    }

    public void MY(boolean z) {
        this.EO = z;
    }

    public void MY(com.bytedance.sdk.openadsdk.core.rp.tV.MY my) {
        if (!tl() || my == null) {
            return;
        }
        my.IlO(hp(), true);
    }

    public void IlO(com.bytedance.sdk.openadsdk.tV.Bc bc) {
        this.OOq = bc;
    }

    public void IlO(long j, long j2) {
        this.rp = j;
        MY(j, j2);
    }

    public void IlO(int i, String str) {
        this.bWL = i;
        this.cl = str;
    }

    public void IlO(boolean z) {
        this.IlO = z;
    }

    public void IlO(int i, int i2) {
        if (this.vCE != null) {
            com.bytedance.sdk.openadsdk.tV.Cc.MY.ea.IlO ilO = new com.bytedance.sdk.openadsdk.tV.Cc.MY.ea.IlO();
            ilO.EO(ea());
            ilO.tV(kBB());
            ilO.MY(EV());
            ilO.IlO(i);
            ilO.MY(i2);
            com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.tV(this.vCE.EV(), ilO);
        }
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO ilO) {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.IlO(ilO);
        }
    }

    public void IlO(boolean z, String str) {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.IlO(z, str);
        }
    }

    public void IlO(String str, boolean z) {
        if (this.vCE != null) {
            long jEV = EV();
            if (this.lEW.FNH()) {
                jEV = this.xF.EO();
            }
            long j = jEV;
            JSONObject jSONObjectIlO = zLG.IlO(this.lEW, this.vCE.vCE(), this.vCE.NV());
            try {
                jSONObjectIlO.put("auto_click", z);
                if (!z) {
                    IlO ilO = this.xF;
                    com.bytedance.sdk.openadsdk.tV.EO.IlO(jSONObjectIlO, ilO.tV ? ilO.MY.MY() : ilO.MY.IlO(), (int) j);
                }
            } catch (Exception unused) {
            }
            com.bytedance.sdk.openadsdk.tV.EO.IlO(this.lEW, this.NV, str, j, oeT(), jSONObjectIlO, this.OOq);
            kBB();
            oeT();
        }
        zLG();
    }

    public boolean IlO(long j, boolean z, Map<String, Object> map, com.bytedance.sdk.openadsdk.component.reward.MY.MY my) {
        boolean zIlO = false;
        if (!OOq()) {
            return false;
        }
        if (com.bytedance.sdk.openadsdk.core.model.es.tV(this.xF.MY) || com.bytedance.sdk.openadsdk.core.model.es.Cc(this.xF.MY)) {
            return true;
        }
        if (!z || !wPn()) {
            IlO(my);
        }
        try {
            zIlO = IlO(j, this.xF.uvo);
        } catch (Exception e) {
            Log.e("TTAD.RFVideoPlayerMag", "playVideo: ", e);
        }
        if (zIlO && !z) {
            this.xF.wPn.IlO(map);
        }
        return zIlO;
    }

    public void IlO(com.bytedance.sdk.openadsdk.component.reward.MY.MY my) {
        if (this.xF.NV.get()) {
            return;
        }
        IlO ilO = this.xF;
        if (!ilO.KC || OOq.EO(ilO.MY)) {
            return;
        }
        if ((!oeT.Cc(this.xF.MY) && com.bytedance.sdk.openadsdk.core.cl.tV().rp(String.valueOf(this.xF.vCE)) == 1 && this.xF.tl.tV()) || com.bytedance.sdk.openadsdk.core.model.es.tV(this.xF.MY) || com.bytedance.sdk.openadsdk.core.model.es.Cc(this.xF.MY) || this.Cc || !my.vCE()) {
            return;
        }
        this.xF.HSR.removeMessages(300);
        Message messageObtain = Message.obtain();
        messageObtain.what = 300;
        this.xF.HSR.sendMessageDelayed(messageObtain, 5000L);
    }

    public boolean IlO(JSONObject jSONObject) {
        int i;
        if (this.vCE != null && jSONObject != null && ((i = this.vAh) == 1 || i == 2)) {
            int iOptInt = jSONObject.optInt("switch", 0);
            float fOptDouble = (float) jSONObject.optDouble("speed", 0.0d);
            this.kBB = fOptDouble;
            if (fOptDouble <= 0.0f && this.xF.MY.eeU() != null) {
                this.kBB = this.xF.MY.eeU().IlO();
            }
            if (iOptInt == 0) {
                this.kBB = 1.0f;
                if (this.oeT) {
                    long jCurrentTimeMillis = this.ea + (System.currentTimeMillis() - this.zPa);
                    this.ea = jCurrentTimeMillis;
                    com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.vCE;
                    if (eo != null) {
                        eo.IlO(jCurrentTimeMillis);
                    }
                    com.bytedance.sdk.openadsdk.core.rp.tV.MY my = this.xF.ssS;
                    if (my != null) {
                        my.EO(false);
                    }
                }
            } else if (iOptInt == 1 && !this.oeT) {
                this.zPa = System.currentTimeMillis();
                com.bytedance.sdk.openadsdk.core.rp.tV.MY my2 = this.xF.ssS;
                if (my2 != null) {
                    my2.EO(true);
                }
            }
            this.oeT = iOptInt == 1;
            if (this.vAh == 1) {
                return true;
            }
            com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo2 = this.vCE;
            if (eo2 == null) {
                return false;
            }
            return eo2.IlO(this.kBB);
        }
        this.oeT = false;
        return false;
    }

    private boolean IlO(long j, boolean z) {
        if (this.vCE == null || this.lEW.fdM() == null) {
            return false;
        }
        String strIlO = CacheDirFactory.getICacheDir(this.lEW.hHv()).IlO();
        File file = new File(strIlO, this.lEW.fdM().bWL());
        if (file.exists() && file.length() > 0) {
            this.MY = true;
        }
        com.bytedance.sdk.openadsdk.core.rp.IlO.MY myIlO = oeT.IlO(strIlO, this.lEW);
        myIlO.MY(this.lEW.ED());
        myIlO.MY(this.DmF.getWidth());
        myIlO.EO(this.DmF.getHeight());
        myIlO.EO(this.lEW.KT());
        myIlO.IlO(j);
        myIlO.IlO(z);
        return this.vCE.IlO(myIlO);
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.rp.tV.MY my) {
        try {
            this.Cc = false;
            if (NV()) {
                ssS();
                MY(my);
            } else if (lEW()) {
                es();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAD.RFVideoPlayerMag", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public void IlO(boolean z, com.bytedance.sdk.openadsdk.core.rp.tV.MY my, boolean z2) {
        if (!z2 || z || this.Cc) {
            return;
        }
        if (lEW()) {
            es();
            Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: continue play");
        } else {
            ssS();
            MY(my);
            Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: recreate video player & exec play");
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.rp.tV.IlO.IlO ilO) {
        this.tl = ilO;
    }
}
