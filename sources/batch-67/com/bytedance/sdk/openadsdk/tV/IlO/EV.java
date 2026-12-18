package com.bytedance.sdk.openadsdk.tV.IlO;

import android.content.Context;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class EV implements com.bytedance.sdk.component.vCE.IlO.Cc {
    private final String IlO = "[7206]";

    public boolean Bc() {
        return false;
    }

    public boolean EO() {
        return true;
    }

    public com.bytedance.sdk.component.vCE.IlO.vCE EV() {
        com.bytedance.sdk.component.vCE.IlO.vCE vceIlO;
        synchronized (this) {
            vceIlO = com.bytedance.sdk.openadsdk.multipro.IlO.IlO.IlO(cl.IlO());
        }
        return vceIlO;
    }

    public com.bytedance.sdk.component.vCE.IlO.tV.IlO IlO(JSONObject jSONObject) {
        return null;
    }

    public boolean IlO() {
        return false;
    }

    public boolean IlO(Context context) {
        return xF.IlO(context);
    }

    public boolean MY() {
        return false;
    }

    public boolean lEW() {
        return true;
    }

    public com.bytedance.sdk.component.vCE.IlO.Bc rp() {
        return null;
    }

    public int vCE() {
        return 1;
    }

    public String IlO(String str) {
        return com.bytedance.sdk.component.tV.IlO.MY(str, com.bytedance.sdk.openadsdk.core.IlO.IlO());
    }

    public com.bytedance.sdk.component.vCE.IlO.Cc.EO NV() {
        return new Bc();
    }

    public boolean bWL() {
        return BinderPoolService.IlO;
    }

    public int cl() {
        return com.bytedance.sdk.openadsdk.AXM.IlO.IlO("batch_log_config", "once_max", 10);
    }

    public long ea() {
        long jIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("log_queue_timeout", 40000);
        if (jIlO < 30000 || jIlO > 120000) {
            return 40000L;
        }
        return jIlO;
    }

    public void hp() {
        IlO.IlO(IlO.vCE);
    }

    public boolean zPa() {
        return com.bytedance.sdk.openadsdk.AXM.IlO.IlO("batch_log_config", "enable", 0) == 1;
    }

    public Executor Cc() {
        return mmj.lEW();
    }

    public String DmF() {
        return zLG.EO();
    }

    public int EO(String str) {
        return com.bytedance.sdk.openadsdk.core.settings.hp.aP().PTq().IlO(str);
    }

    public void IlO(boolean z, int i, long j, com.bytedance.sdk.component.vCE.IlO.vCE.tV tVVar) {
        Runnable runnableIlO;
        if (tVVar == null) {
            return;
        }
        IlO.IlO(IlO.EO, z, i, j);
        if (z) {
            com.bytedance.sdk.openadsdk.ea.EO.IlO("track_link_result", false, new hp(true, tVVar));
            return;
        }
        bWL bwlPTq = com.bytedance.sdk.openadsdk.core.settings.hp.aP().PTq();
        if (bwlPTq != null && tVVar.tV() < bwlPTq.IlO(tVVar.vCE())) {
            if (!bwlPTq.IlO() || (runnableIlO = tVVar.IlO(com.bytedance.sdk.openadsdk.core.rp.IlO(cl.IlO()), null)) == null) {
                return;
            }
            mmj.IlO().schedule(runnableIlO, bwlPTq.MY(tVVar.vCE()), TimeUnit.SECONDS);
            return;
        }
        com.bytedance.sdk.openadsdk.ea.EO.IlO("track_link_result", false, new hp(false, tVVar));
    }

    public String MY(String str) {
        return com.bytedance.sdk.component.tV.IlO.IlO(str, com.bytedance.sdk.openadsdk.core.IlO.IlO());
    }

    public Executor tV() {
        return mmj.tV();
    }

    public void IlO(boolean z) {
        IlO.IlO(IlO.vCE, z);
    }

    public HandlerThread IlO(String str, int i) {
        return com.bytedance.sdk.component.utils.lEW.IlO(str, i);
    }
}
