package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zLG;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@Deprecated
public class oc implements OOq {
    private static final Map<Integer, String> Cc = new HashMap<Integer, String>(12) { // from class: com.bytedance.sdk.openadsdk.core.oc.1
        {
            put(1, "abtest");
            put(2, "user_data");
            put(3, "gaid");
            put(4, "apk-sign");
            put(5, "app_set_id_scope");
            put(6, "app_set_id");
            put(7, "installed_source");
            put(8, "app_running_time");
            put(9, "vendor");
            put(10, "model");
            put(11, "user_agent_device");
            put(12, "user_agent_webview");
            put(13, "sys_compiling_time");
            put(14, "sec_did");
            put(15, "url");
            put(16, "X-Argus");
            put(17, "X-Ladon");
            put(18, "X-Khronos");
            put(19, "X-Gorgon");
            put(20, "pangle_m");
            put(21, "screen_height");
            put(22, "screen_width");
            put(23, "rom_version");
            put(24, "carrier_name");
            put(25, "os_version");
            put(26, "conn_type");
            put(27, "boot");
            put(28, "feature_data");
            put(29, "t_ver");
            put(30, "aab");
            put(31, "w_ver");
            put(32, "is_fold");
            put(33, "abi");
            put(34, "is_multi");
        }
    };
    public boolean IlO = false;
    public boolean MY = false;
    public String EO = "com.union_test.internationad";
    public String tV = "8025677";
    private int vCE = 0;

    /* JADX INFO: renamed from: Cc, reason: merged with bridge method [inline-methods] */
    public oc MY(String str) {
        DmF.MY().EO(str);
        return this;
    }

    public OOq EO(int i) {
        this.vCE = i;
        return this;
    }

    public String EO() {
        return "7.2.0.6";
    }

    /* JADX INFO: renamed from: tV, reason: merged with bridge method [inline-methods] */
    public oc IlO(String str) {
        DmF.MY().IlO(str);
        return this;
    }

    public static void Bc() {
        try {
            com.bytedance.sdk.openadsdk.cl.EO.MY(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.oc.3
                public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                    ilO.MY("bidding_token");
                    return ilO;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAdManagerImpl", th.getMessage());
        }
    }

    public static void lEW() {
        try {
            com.bytedance.sdk.openadsdk.cl.EO.EO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.oc.4
                public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                    ilO.MY("bidding_token");
                    return ilO;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAdManagerImpl", th.getMessage());
        }
    }

    public static void vCE() {
        try {
            com.bytedance.sdk.openadsdk.cl.EO.IlO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.oc.2
                public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                    ilO.MY("bidding_token");
                    return ilO;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAdManagerImpl", th.getMessage());
        }
    }

    public OOq Cc(int i) {
        DmF.MY().Cc(i);
        return this;
    }

    public OOq EO(String str) {
        DmF.MY().lEW(str);
        return this;
    }

    public OOq IlO(int i) {
        DmF.MY().vCE(i);
        return this;
    }

    public OOq MY(int i) {
        DmF.MY().tV(i);
        return this;
    }

    public int tV() {
        return this.vCE;
    }

    private boolean DmF() {
        if (!"TX".equals(com.bytedance.sdk.openadsdk.core.settings.hp.aP().mmj()) && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.hp.aP().mmj())) {
            return false;
        }
        return true;
    }

    public int Cc() {
        return DmF.MY().EV();
    }

    public OOq IlO() {
        com.bytedance.sdk.component.utils.ea.IlO("PangleSDK-7206");
        com.bykv.vk.openvk.IlO.IlO.IlO.Bc.EO.IlO("PangleSDK-7206");
        com.bytedance.sdk.component.utils.oeT.IlO("PangleSDK-7206");
        com.bytedance.sdk.component.utils.ea.MY();
        com.bytedance.sdk.component.Bc.IlO.IlO();
        com.bykv.vk.openvk.IlO.IlO.IlO.Bc.EO.IlO();
        com.bytedance.sdk.component.utils.oeT.IlO();
        return this;
    }

    public int MY() {
        return DmF.MY().NV();
    }

    public OOq tV(int i) {
        DmF.MY().EO(i);
        return this;
    }

    private JSONObject MY(PAGBiddingRequest pAGBiddingRequest) {
        try {
            PAGBannerSize bannerSize = pAGBiddingRequest.getBannerSize();
            if (bannerSize != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("width", bannerSize.getWidth());
                if (bannerSize.getType() == 3) {
                    jSONObject.put("height", bannerSize.getMaxHeight());
                } else {
                    jSONObject.put("height", bannerSize.getHeight());
                }
                jSONObject.put("type", bannerSize.getType());
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050 */
    public String IlO(PAGBiddingRequest pAGBiddingRequest) {
        boolean z;
        int size;
        try {
            zLG.NV("getBiddingToken");
            com.bytedance.sdk.openadsdk.core.DmF.EO.IlO();
            vCE();
            String adxId = (pAGBiddingRequest == null || pAGBiddingRequest.getAdxId() == null) ? "" : pAGBiddingRequest.getAdxId();
            boolean z2 = false;
            if (TextUtils.equals(adxId, DmF.MY().tl())) {
                if (cl.tV().uF()) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (!DmF() || cl.tV().oc(adxId)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                lEW();
                return "";
            }
            if (DmF.MY().rp()) {
                lEW();
                return "";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_init", bWL.Cc() ? 1 : 0);
            String strDmF = cl.tV().DmF();
            String strEs = cl.tV().es();
            if (strDmF != null && strEs != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("version", strDmF);
                jSONObject2.put("param", strEs);
                jSONObject.put("abtest", jSONObject2);
            }
            jSONObject.put("language", rp.MY());
            jSONObject.put("ad_sdk_version", "7.2.0.6");
            jSONObject.put("package_name", zLG.Cc());
            if (pAGBiddingRequest != null) {
                jSONObject.put("user_data", AXM.IlO(TextUtils.isEmpty(pAGBiddingRequest.getSlotId()) ? null : new AdSlot.Builder().setCodeId(pAGBiddingRequest.getSlotId()).build()));
            }
            jSONObject.put("ts", System.currentTimeMillis() / 1000);
            String strMY = com.bytedance.sdk.openadsdk.multipro.tV.tV.MY("ttopenadsdk", "key_ipv6", "");
            if (!strMY.isEmpty()) {
                jSONObject.put("ipv6", strMY);
            } else {
                String strMY2 = com.bytedance.sdk.openadsdk.multipro.tV.tV.MY("ttopenadsdk", "key_ipv4", "");
                if (!strMY2.isEmpty()) {
                    jSONObject.put("ipv4", strMY2);
                }
            }
            jSONObject.put("adx_id", adxId);
            Object objEDn = cl.tV().eDn();
            jSONObject.put("target_region", objEDn);
            if (jSONObject.toString().getBytes().length <= 2680) {
                com.bytedance.sdk.openadsdk.core.settings.vCE vceTV = cl.tV();
                com.bytedance.sdk.openadsdk.es.IlO.MY.IlO.IlO().IlO(jSONObject);
                if (pAGBiddingRequest != null) {
                    jSONObject.put("banner", MY(pAGBiddingRequest));
                }
                jSONObject.put("app_reg", vceTV.Aw() ? 1 : 0);
                Context contextIlO = cl.IlO();
                jSONObject.put("apk-sign", com.bytedance.sdk.openadsdk.common.MY.Bc());
                jSONObject.put("app_set_id_scope", com.bytedance.sdk.openadsdk.core.settings.tV.MY());
                jSONObject.put("app_set_id", com.bytedance.sdk.openadsdk.core.settings.tV.EO());
                jSONObject.put("installed_source", com.bytedance.sdk.openadsdk.core.settings.tV.tV());
                jSONObject.put("app_running_time", (System.currentTimeMillis() - bWL.IlO()) / 1000);
                jSONObject.put("rewardedfull_link", com.bytedance.sdk.openadsdk.core.settings.hp.aP().tU() ? 1 : 0);
                jSONObject.put("js_render_ver", com.bytedance.sdk.openadsdk.core.lEW.rp.MY());
                jSONObject.put("js_render_v3_ver", com.bytedance.sdk.openadsdk.core.lEW.rp.EO());
                jSONObject.put("vendor", Build.MANUFACTURER);
                jSONObject.put("model", Build.MODEL);
                jSONObject.put("user_agent_device", zLG.MY());
                jSONObject.put("user_agent_webview", zLG.EO());
                jSONObject.put("sys_compiling_time", rp.MY(contextIlO));
                jSONObject.put("screen_height", BS.Cc(contextIlO));
                jSONObject.put("screen_width", BS.EO(contextIlO));
                jSONObject.put("rom_version", com.bytedance.sdk.openadsdk.utils.OOq.IlO());
                jSONObject.put("carrier_name", com.bytedance.sdk.openadsdk.utils.oc.IlO());
                jSONObject.put("os_version", Build.VERSION.RELEASE);
                jSONObject.put("conn_type", zLG.rp(contextIlO));
                if (vceTV.OOq("boot")) {
                    jSONObject.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                }
                zLG.IlO(jSONObject);
                com.bytedance.sdk.openadsdk.core.DmF.EO.IlO(jSONObject);
                com.bytedance.sdk.openadsdk.utils.lEW.IlO(jSONObject, contextIlO);
                jSONObject.put("is_multi", com.bytedance.sdk.openadsdk.multipro.MY.EO());
                size = Cc.size();
            } else {
                size = 2;
            }
            while (size > 0 && jSONObject.toString().getBytes().length > 2680) {
                jSONObject.remove(Cc.get(Integer.valueOf(size)));
                size--;
            }
            com.bytedance.sdk.openadsdk.vCE.MY.IlO().IlO(jSONObject);
            if (com.bytedance.sdk.openadsdk.core.settings.hp.BC() && com.bytedance.sdk.openadsdk.core.settings.hp.aP().IlO(PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN)) {
                z2 = true;
            }
            JSONObject jSONObjectIlO = IlO(jSONObject, z2);
            while (size > 0 && jSONObjectIlO.toString().getBytes().length > 4096) {
                jSONObject.remove(Cc.get(Integer.valueOf(size)));
                jSONObjectIlO = IlO(jSONObject, z2);
                size--;
            }
            if (jSONObjectIlO.length() > 0) {
                jSONObjectIlO.put("target_region", objEDn);
            }
            if (com.bytedance.sdk.component.utils.ea.tV()) {
                jSONObjectIlO.toString();
                int length = jSONObjectIlO.toString().getBytes().length;
            }
            jSONObjectIlO.toString();
            Bc();
            return jSONObjectIlO.toString();
        } catch (Throwable unused) {
            lEW();
            return "";
        }
    }

    private JSONObject IlO(JSONObject jSONObject, boolean z) {
        JSONObject jSONObjectIlO;
        if (z) {
            jSONObjectIlO = PangleEncryptManager.encryptType4(jSONObject, new oeT(PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN));
            vAh.IlO(jSONObjectIlO);
        } else {
            jSONObjectIlO = com.bytedance.sdk.component.utils.IlO.IlO(jSONObject);
        }
        return jSONObjectIlO != null ? jSONObjectIlO : new JSONObject();
    }

    public boolean IlO(String str, int i, String str2, String str3, String str4) {
        if (!this.EO.equals(cl.IlO().getPackageName()) || !this.tV.equals(DmF.MY().tV()) || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Method methodIlO = com.bytedance.sdk.component.utils.oc.IlO("com.bytedance.sdk.openadsdk.TTC3Proxy", "verityPlayable", new Class[]{String.class, Integer.TYPE, String.class, String.class, String.class});
            if (methodIlO != null) {
                methodIlO.invoke(null, str, Integer.valueOf(i), str2, str3, str4);
            }
        } catch (Throwable unused) {
        }
        return true;
    }
}
