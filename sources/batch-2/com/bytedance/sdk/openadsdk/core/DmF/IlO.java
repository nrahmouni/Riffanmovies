package com.bytedance.sdk.openadsdk.core.DmF;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.openadsdk.core.DmF;
import com.bytedance.sdk.openadsdk.core.bWL;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.rp;
import com.bytedance.sdk.openadsdk.core.settings.hp;
import com.bytedance.sdk.openadsdk.multipro.tV.tV;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.pgl.ssdk.ces.out.PglSSCallBack;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class IlO {
    private PglSSManager IlO;
    private volatile boolean MY;
    private volatile boolean EO = true;
    private volatile boolean tV = false;

    public void EO() {
        if (lEW()) {
            DmF();
            if (this.IlO != null) {
                bWL.MY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.DmF.IlO.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            HashMap map = new HashMap();
                            map.put("check_clz", cl.tV().OW());
                            IlO.this.IlO.setCustomInfo(map);
                        } catch (Throwable th) {
                            oeT.EO("MSSdkImpl", new Object[]{"setCustomInfo", th.getMessage()});
                        }
                    }
                });
            }
        }
    }

    public boolean MY() {
        return this.MY;
    }

    private void DmF() {
        if (this.IlO == null) {
            this.IlO = PglSSManager.getInstance();
        }
    }

    private Class NV() {
        Class<PglSSManager> cls;
        try {
            cls = PglSSManager.class;
            String str = PglSSManager.REPORT_SCENE_ADSHOW;
            try {
                this.EO = true;
            } catch (Throwable unused) {
                this.EO = false;
            }
        } catch (Throwable unused2) {
            cls = null;
        }
        return cls;
    }

    private boolean lEW() {
        if (!this.MY && this.EO) {
            IlO();
        }
        return this.MY;
    }

    public int Bc() {
        if (this.EO) {
            return PglSSManager.getInitStatus();
        }
        return 5;
    }

    public synchronized void IlO() {
        if (!this.MY) {
            try {
                Context contextIlO = cl.IlO();
                String strTV = DmF.MY().tV();
                if (TextUtils.isEmpty(strTV)) {
                    strTV = DmF.IlO("app_id", Long.MAX_VALUE);
                }
                if (TextUtils.isEmpty(strTV)) {
                    return;
                }
                String strIlO = rp.IlO(contextIlO);
                String strMY = com.bytedance.sdk.openadsdk.es.IlO.MY.IlO.IlO().MY();
                PglSSConfig pglSSConfigBuild = PglSSConfig.builder().setAppId(strTV).setOVRegionType(2).setAdsdkVersion("7.2.0.6").build();
                String strMY2 = tV.MY("ttopenadsdk", "key_ipv6", "");
                HashMap map = new HashMap();
                if (!TextUtils.isEmpty(strMY2)) {
                    map.put("key_ipv6", strMY2);
                }
                Set setLa = hp.aP().La();
                if (setLa != null && !setLa.isEmpty()) {
                    map.put("fields_allowed", setLa);
                }
                String strHp = zLG.hp();
                if (!TextUtils.isEmpty(strHp)) {
                    map.put("key_transfer_host", strHp);
                }
                map.put("target-idc", hp.aP().eDn());
                String strIlO2 = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("sec_config", "");
                if (!TextUtils.isEmpty(strIlO2)) {
                    map.put("sec_config", strIlO2);
                }
                pglSSConfigBuild.setCustomInfo(map);
                pglSSConfigBuild.setCallBack(new PglSSCallBack() { // from class: com.bytedance.sdk.openadsdk.core.DmF.IlO.1
                    public void reportSoftDecData(final String str, final String str2) {
                        com.bytedance.sdk.openadsdk.ea.EO.IlO(str, false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.core.DmF.IlO.1.1
                            @Override // com.bytedance.sdk.openadsdk.ea.MY
                            @Nullable
                            public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                                return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO(str).MY(str2);
                            }
                        });
                    }
                });
                PglSSManager.init(contextIlO, pglSSConfigBuild, null, null, strIlO, strMY);
                DmF();
                this.MY = true;
            } catch (Throwable unused) {
                NV();
                this.MY = false;
            }
            try {
                if (this.EO) {
                    EO(PglSSManager.getLoadError());
                }
            } catch (Throwable th) {
                oeT.EO("mssdk", th.getMessage());
            }
        }
    }

    public void MY(String str) {
        if (lEW()) {
            DmF();
            PglSSManager pglSSManager = this.IlO;
            if (pglSSManager != null) {
                pglSSManager.setDeviceId(str);
            }
        }
    }

    public IlO() {
        IlO();
    }

    public String Cc() {
        if (!lEW()) {
            return "";
        }
        DmF();
        PglSSManager pglSSManager = this.IlO;
        if (pglSSManager == null) {
            return "";
        }
        return pglSSManager.getSofChara();
    }

    public String tV() {
        if (!lEW()) {
            return "";
        }
        DmF();
        PglSSManager pglSSManager = this.IlO;
        if (pglSSManager == null) {
            return "";
        }
        return pglSSManager.getToken();
    }

    public long vCE() {
        if (!lEW()) {
            return 0L;
        }
        DmF();
        PglSSManager pglSSManager = this.IlO;
        if (pglSSManager == null) {
            return 0L;
        }
        return pglSSManager.getECForBidding();
    }

    private void EO(final String str) {
        if (this.tV || TextUtils.isEmpty(str)) {
            return;
        }
        cl.Cc().IlO(new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.core.DmF.IlO.4
            @Override // com.bytedance.sdk.openadsdk.ea.MY
            public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("secsdk_init_error").MY(str);
            }
        }, false);
        this.tV = true;
    }

    public void IlO(String str) {
        if (lEW()) {
            DmF();
            PglSSManager pglSSManager = this.IlO;
            if (pglSSManager != null) {
                pglSSManager.setGaid(str);
            }
        }
    }

    public void IlO(final Map<String, Object> map) {
        if (lEW()) {
            DmF();
            if (this.IlO != null) {
                bWL.MY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.DmF.IlO.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            IlO.this.IlO.setCustomInfo(map);
                        } catch (Throwable th) {
                            oeT.EO("MSSdkImpl", new Object[]{"setCustomInfo", th.getMessage()});
                        }
                    }
                });
            }
        }
    }

    public void IlO(String str, Map<String, Object> map) {
        if (lEW()) {
            DmF();
            PglSSManager pglSSManager = this.IlO;
            if (pglSSManager != null) {
                pglSSManager.reportNow(str, map);
            }
        }
    }

    public void IlO(MotionEvent motionEvent) {
        if (MY()) {
            DmF();
            PglSSManager pglSSManager = this.IlO;
            if (pglSSManager != null) {
                pglSSManager.checkEventVirtual(motionEvent);
            }
        }
    }

    public Map<String, String> IlO(String str, byte[] bArr) {
        Map<String, String> featureHash;
        return (!lEW() || (featureHash = this.IlO.getFeatureHash(str, bArr)) == null) ? new HashMap() : featureHash;
    }
}
