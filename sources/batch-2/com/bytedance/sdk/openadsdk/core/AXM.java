package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.DM;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.pgl.ssdk.ces.out.DungeonFlag;
import com.safedk.android.internal.partials.PangleVideoBridge;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AXM implements xF<com.bytedance.sdk.openadsdk.tV.IlO> {
    private final Context IlO;

    public static class IlO {
        public final String Bc;
        public final String Cc;
        public final String DmF;
        public final long EO;
        public final int IlO;
        public final long MY;
        public final ArrayList<Integer> NV;

        @Nullable
        public final com.bytedance.sdk.openadsdk.core.model.IlO lEW;
        public final int tV;
        public final int vCE;

        public static IlO IlO(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.pP pPVar, com.bytedance.sdk.openadsdk.core.model.EO eo) {
            Object obj;
            String strOptString = jSONObject.optString("did");
            int iOptInt = jSONObject.optInt("processing_time_ms");
            long jOptLong = jSONObject.optLong("s_receive_ts");
            long jOptLong2 = jSONObject.optLong("s_send_ts");
            int iOptInt2 = jSONObject.optInt("status_code");
            String strOptString2 = jSONObject.optString("desc");
            String strOptString3 = jSONObject.optString("request_id");
            int iOptInt3 = jSONObject.optInt("reason");
            Pair pairIlO = com.bytedance.sdk.openadsdk.core.MY.IlO(jSONObject, adSlot, pPVar, eo);
            if (pairIlO != null && (obj = pairIlO.first) != null) {
                ((com.bytedance.sdk.openadsdk.core.model.IlO) obj).IlO(jSONObject.optLong("request_after"));
            }
            return pairIlO == null ? new IlO(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, null, jOptLong, jOptLong2, null) : new IlO(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, (com.bytedance.sdk.openadsdk.core.model.IlO) pairIlO.first, jOptLong, jOptLong2, (ArrayList) pairIlO.second);
        }

        private IlO(String str, int i, int i2, String str2, int i3, String str3, @Nullable com.bytedance.sdk.openadsdk.core.model.IlO ilO, long j, long j2, ArrayList<Integer> arrayList) {
            this.IlO = i;
            this.tV = i2;
            this.Cc = str2;
            this.Bc = str3;
            this.lEW = ilO;
            this.DmF = str;
            this.vCE = i3;
            this.MY = j;
            this.EO = j2;
            this.NV = arrayList;
        }
    }

    public static class MY {
        public final com.bytedance.sdk.openadsdk.core.model.lMM EO;
        public final int IlO;
        public final boolean MY;

        public static MY IlO(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int iOptInt = jSONObject.optInt("code");
            boolean zOptBoolean = jSONObject.optBoolean("verify");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            com.bytedance.sdk.openadsdk.core.model.lMM lmm = new com.bytedance.sdk.openadsdk.core.model.lMM();
            if (jSONObjectOptJSONObject != null) {
                try {
                    lmm.IlO(jSONObjectOptJSONObject.optInt("reason"));
                    lmm.MY(jSONObjectOptJSONObject.optInt("corp_type"));
                    lmm.EO(jSONObjectOptJSONObject.optInt("reward_amount"));
                    lmm.IlO(jSONObjectOptJSONObject.optString("reward_name"));
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", th.getMessage());
                }
            }
            return new MY(iOptInt, zOptBoolean, lmm);
        }

        private MY(int i, boolean z, com.bytedance.sdk.openadsdk.core.model.lMM lmm) {
            this.IlO = i;
            this.MY = z;
            this.EO = lmm;
        }
    }

    private boolean Cc(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString("message").equalsIgnoreCase("success");
        } catch (Throwable unused) {
            return false;
        }
    }

    private boolean EO(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [com.bytedance.sdk.openadsdk.es.IlO.MY.IlO] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.bytedance.sdk.openadsdk.core.AXM] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r28v0, types: [com.bytedance.sdk.openadsdk.core.AXM] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Map] */
    public void MY(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.pP pPVar, final int i, final xF.IlO ilO) {
        Throwable th;
        Object my;
        ?? r12 = this;
        if (!cl.tV().Aw()) {
            ilO.IlO(40060, lEW.IlO(40060));
            return;
        }
        boolean zEO = com.bytedance.sdk.openadsdk.AXM.IlO.EO();
        if (!zEO) {
            bWL.vCE();
        }
        final com.bytedance.sdk.openadsdk.core.model.EO eo = new com.bytedance.sdk.openadsdk.core.model.EO();
        eo.IlO(adSlot);
        if (!com.bytedance.sdk.openadsdk.core.settings.DmF.IlO()) {
            if (ilO != null) {
                ilO.IlO(1000, "Ad request is temporarily paused, Please contact your AM");
                eo.IlO(1000);
                com.bytedance.sdk.openadsdk.core.model.EO.IlO(eo);
                return;
            }
            return;
        }
        if (!cl.tV().BS()) {
            if (ilO != null) {
                ilO.IlO(-16, lEW.IlO(-16));
                eo.IlO(1001);
                com.bytedance.sdk.openadsdk.core.model.EO.IlO(eo);
                return;
            }
            return;
        }
        if (ilO == null) {
            return;
        }
        if (r12.tV(adSlot.getCodeId())) {
            ilO.IlO(-8, lEW.IlO(-8));
            return;
        }
        r12 = 0;
        r12 = 0;
        if (!TextUtils.isEmpty(adSlot.getBidAdm()) && !pPVar.vCE) {
            eo.MY(2);
            eo.IlO(adSlot.getBidAdm());
            if (com.bytedance.sdk.component.utils.ea.tV()) {
                com.bykv.vk.openvk.IlO.IlO.IlO.Bc.MY.IlO(adSlot.getBidAdm());
            }
            if (cl.tV().quf() && wPn.IlO().tV() == 1) {
                zLG.IlO("Pangle_Debug_Mode", adSlot.getBidAdm(), r12.IlO);
            }
            try {
                JSONObject jSONObjectIlO = r12.IlO(PangleVideoBridge.jsonObjectInit(adSlot.getBidAdm()));
                if (jSONObjectIlO == null) {
                    r12.IlO(ilO, eo);
                    return;
                }
                IlO IlO2 = IlO.IlO(jSONObjectIlO, adSlot, pPVar, eo);
                eo.IlO(IlO2.NV);
                rp.IlO(r12.IlO, IlO2.DmF);
                int i2 = IlO2.tV;
                if (i2 != 20000) {
                    ilO.IlO(i2, IlO2.Cc);
                    eo.IlO(IlO2.tV);
                    com.bytedance.sdk.openadsdk.core.model.EO.IlO(eo);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.model.IlO ilO2 = IlO2.lEW;
                if (ilO2 == null) {
                    r12.IlO(ilO, eo);
                    return;
                }
                if (ilO2.tV() != null && IlO2.lEW.tV().size() > 0) {
                    com.bytedance.sdk.openadsdk.ea.EO.IlO((com.bytedance.sdk.openadsdk.core.model.oeT) IlO2.lEW.tV().get(0));
                }
                if (r12.IlO(IlO2.lEW, ilO)) {
                    return;
                }
                ilO.IlO(IlO2.lEW, eo);
                Map mapIlO = com.bytedance.sdk.openadsdk.core.model.IlO.IlO(IlO2.lEW);
                if (mapIlO != null) {
                    com.bytedance.sdk.openadsdk.Bc.MY.IlO().IlO(mapIlO);
                }
                r12.IlO(IlO2.lEW);
                com.bytedance.sdk.openadsdk.core.tV.IlO.IlO().IlO(IlO2.lEW);
                return;
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.oeT.IlO("NetApiImpl", "get ad error: ", th2);
                r12.IlO(ilO, eo);
                return;
            }
        }
        JSONObject jSONObjectIlO2 = IlO(adSlot, pPVar, i);
        if (jSONObjectIlO2 == null) {
            ilO.IlO(-9, lEW.IlO(-9));
            eo.IlO(-9);
            com.bytedance.sdk.openadsdk.core.model.EO.IlO(eo);
            return;
        }
        if (cl.tV().quf() && wPn.IlO().tV() == 1) {
            zLG.IlO("Pangle_Debug_Mode", jSONObjectIlO2.toString(), r12.IlO);
        }
        String strIlO = zLG.IlO("/api/ad/union/sdk/get_ads/", true, false);
        final com.bytedance.sdk.component.Bc.MY.tV tVVarMY = com.bytedance.sdk.openadsdk.cL.Bc.IlO().MY().MY();
        try {
            tVVarMY.MY(com.bytedance.sdk.openadsdk.lEW.tV.IlO(tVVarMY, strIlO));
        } catch (Exception unused) {
        }
        tVVarMY.IlO(jSONObjectIlO2.toString(), cl.tV().zPa());
        Map mapIlO2 = com.bytedance.sdk.openadsdk.core.DmF.EO.IlO(strIlO, jSONObjectIlO2.toString());
        if (mapIlO2 != null && mapIlO2.size() > 0) {
            for (String str : mapIlO2.keySet()) {
                try {
                    tVVarMY.MY(str, (String) mapIlO2.get(str));
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", e.getMessage());
                }
            }
        }
        try {
            tVVarMY.MY("User-Agent", zLG.EO());
            r12.IlO(tVVarMY, jSONObjectIlO2);
        } catch (Exception unused2) {
        }
        final DM dmMY = DM.MY();
        final Map requestExtraMap = adSlot.getRequestExtraMap();
        boolean z = DmF.MY().es() && requestExtraMap != null;
        if (z) {
            requestExtraMap.put("pgad_start", dmMY);
        }
        tVVarMY.IlO(10);
        tVVarMY.IlO("get_ad");
        com.bytedance.sdk.openadsdk.cl.EO.IlO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.AXM.8
            public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                com.bytedance.sdk.openadsdk.cl.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                ilO3.MY("get_ad");
                ilO3.EO(adSlot.getCodeId());
                ilO3.tV(zLG.EO(adSlot.getDurationSlotType()));
                return ilO3;
            }
        });
        if (com.bytedance.sdk.component.utils.ea.tV()) {
            Thread.currentThread().getName();
        }
        if (zEO) {
            try {
                com.bytedance.sdk.component.Bc.MY myIlO = tVVarMY.IlO();
                if (myIlO == null) {
                    my = new com.bytedance.sdk.component.Bc.MY(false, 5001, "response is null, content type is not support!!", null, "REQUEST_BODY_NULL", 1L, 1L);
                }
                com.bytedance.sdk.component.Bc.MY my2 = myIlO;
                try {
                    if (my2.vCE()) {
                        my = requestExtraMap;
                        IlO(tVVarMY, my2, z, requestExtraMap, dmMY, adSlot, eo, ilO, pPVar, i);
                    } else {
                        Map map = requestExtraMap;
                        IlO(tVVarMY, new IOException(my2.MY()), my2, adSlot, z, map, ilO, eo);
                        com.bytedance.sdk.openadsdk.utils.oeT.IlO(tVVarMY.tV());
                        my = map;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    IlO(tVVarMY, new IOException(th.getMessage()), new com.bytedance.sdk.component.Bc.MY(false, 5002, "execute method throw exception", null, "REQUEST_BODY_EXCEPTION", 1L, 1L), adSlot, z, my, ilO, eo);
                }
            } catch (Throwable th4) {
                th = th4;
                my = requestExtraMap;
                r12 = 0;
            }
        } else {
            final boolean z2 = z;
            tVVarMY.IlO(new com.bytedance.sdk.component.Bc.IlO.MY() { // from class: com.bytedance.sdk.openadsdk.core.AXM.9
                public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo2, com.bytedance.sdk.component.Bc.MY my3) {
                    AXM.this.IlO(eo2, my3, z2, requestExtraMap, dmMY, adSlot, eo, ilO, pPVar, i);
                }

                public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo2, IOException iOException, com.bytedance.sdk.component.Bc.MY my3) {
                    AXM.this.IlO(tVVarMY, iOException, my3, adSlot, z2, requestExtraMap, ilO, eo);
                    if (eo2 != null) {
                        com.bytedance.sdk.openadsdk.utils.oeT.IlO(eo2.tV());
                    }
                }
            });
            r12 = 0;
        }
        com.bytedance.sdk.openadsdk.es.IlO.MY.IlO.IlO().IlO(r12);
    }

    private boolean tV(String str) {
        if (com.bytedance.sdk.openadsdk.core.Bc.MY.IlO()) {
            return true;
        }
        if (!com.bytedance.sdk.openadsdk.core.Bc.MY.IlO(str)) {
            return false;
        }
        String strMY = com.bytedance.sdk.openadsdk.core.Bc.MY.MY();
        if (!TextUtils.isEmpty(strMY)) {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(strMY, System.currentTimeMillis());
        }
        return true;
    }

    private byte[] Cc(String str) throws Throwable {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e;
        GZIPOutputStream gZIPOutputStream = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] byteArray = new byte[0];
        try {
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                        try {
                            gZIPOutputStream2.write(str.getBytes("utf-8"));
                            try {
                                gZIPOutputStream2.close();
                            } catch (IOException e2) {
                                com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", e2.toString());
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                        } catch (IOException e3) {
                            e = e3;
                            gZIPOutputStream = gZIPOutputStream2;
                            com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", e.toString());
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e4) {
                                    com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", e4.toString());
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArray = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                            }
                            return byteArray;
                        } catch (Throwable th2) {
                            th = th2;
                            gZIPOutputStream = gZIPOutputStream2;
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e5) {
                                    com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", e5.toString());
                                }
                            }
                            if (byteArrayOutputStream == null) {
                                throw th;
                            }
                            byteArrayOutputStream.toByteArray();
                            try {
                                byteArrayOutputStream.close();
                                throw th;
                            } catch (IOException e6) {
                                com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", e6.toString());
                                throw th;
                            }
                        }
                    } catch (IOException e7) {
                        e = e7;
                    }
                } catch (IOException e8) {
                    com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", e8.toString());
                }
            } catch (IOException e9) {
                e = e9;
                byteArrayOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = null;
            }
            return byteArray;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @DungeonFlag
    private JSONObject EO() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", DmF.MY().tV());
            jSONObject.put("name", DmF.MY().lEW());
            vCE(jSONObject);
            Context contextIlO = cl.IlO();
            String packageResourcePath = "";
            if (contextIlO != null) {
                try {
                    packageResourcePath = contextIlO.getPackageResourcePath();
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", "failed to get the application installation package path. error: " + th.getMessage());
                }
            }
            jSONObject.put("package_install_path", packageResourcePath);
            jSONObject.put("is_paid_app", DmF.MY().hp());
            jSONObject.put("apk_sign", com.bytedance.sdk.openadsdk.common.MY.Bc());
            jSONObject.put("app_running_time", (System.currentTimeMillis() - bWL.IlO()) / 1000);
            jSONObject.put("fmwname", DeviceUtils.EV(this.IlO));
            int i = 0;
            jSONObject.put("is_init", bWL.Cc() ? 1 : 0);
            if (contextIlO != null) {
                int rotation = ((WindowManager) contextIlO.getSystemService("window")).getDefaultDisplay().getRotation();
                if (rotation == 0) {
                    i = 1;
                } else if (rotation == 1) {
                    i = 3;
                } else if (rotation == 2) {
                    i = 2;
                } else if (rotation == 3) {
                    i = 4;
                }
                jSONObject.put("orientation_support", new JSONArray().put(i));
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @DungeonFlag
    private void vCE(JSONObject jSONObject) {
        try {
            jSONObject.put("package_name", zLG.Cc());
            jSONObject.put("version_code", zLG.vCE());
            jSONObject.put("version", zLG.Bc());
        } catch (Exception unused) {
        }
    }

    public AXM(Context context) {
        this.IlO = context;
    }

    @DungeonFlag
    private JSONObject IlO(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.pP pPVar, int i) {
        int i2;
        int i3;
        int i4;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            String strTV = (pPVar == null || TextUtils.isEmpty(pPVar.IlO)) ? zLG.tV() : pPVar.IlO;
            if (i == 7) {
                if (pPVar != null && (i4 = pPVar.MY) > 0) {
                    jSONObject2.put("req_type", i4);
                }
            } else if (i == 8) {
                if (pPVar != null && (i3 = pPVar.EO) > 0) {
                    jSONObject2.put("req_type", i3);
                }
            } else if (i == 3 && pPVar != null && (i2 = pPVar.tV) > 0) {
                jSONObject2.put("req_type", i2);
            }
            try {
                String strDmF = cl.tV().DmF();
                String strEs = cl.tV().es();
                if (strDmF != null && strEs != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("version", strDmF);
                    jSONObject3.put("param", strEs);
                    jSONObject2.put("abtest", jSONObject3);
                }
            } catch (Throwable unused) {
            }
            jSONObject2.put("request_id", strTV);
            zLG.IlO(jSONObject2);
            jSONObject2.put("ad_sdk_version", "7.2.0.6");
            jSONObject2.put("rewardedfull_link", com.bytedance.sdk.openadsdk.core.settings.hp.aP().tU() ? 1 : 0);
            jSONObject2.put("js_render_ver", com.bytedance.sdk.openadsdk.core.lEW.rp.MY());
            jSONObject2.put("js_render_v3_ver", com.bytedance.sdk.openadsdk.core.lEW.rp.EO());
            jSONObject2.put("source_type", "app");
            jSONObject2.put("app", EO());
            jSONObject2.put("device", DeviceUtils.IlO(this.IlO, true));
            jSONObject2.put("user", IlO(adSlot));
            jSONObject2.put("ua", zLG.EO());
            jSONObject2.put("channel", "main");
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(IlO(adSlot, i, pPVar));
            jSONObject2.put("adslots", jSONArray);
            IlO(jSONObject2, pPVar);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject2.put("ts", jCurrentTimeMillis);
            String strConcat = "";
            if (adSlot.getCodeId() != null && strTV != null) {
                strConcat = String.valueOf(jCurrentTimeMillis).concat(adSlot.getCodeId()).concat(strTV);
            }
            jSONObject2.put("req_sign", com.bytedance.sdk.component.utils.Cc.IlO(strConcat));
            if (com.bytedance.sdk.openadsdk.core.DmF.EO.Cc() != 0) {
                jSONObject2.put("pglx", String.valueOf(com.bytedance.sdk.openadsdk.core.DmF.EO.Cc()));
            }
            jSONObject2.put("adx_id", DmF.MY().tl());
            com.bytedance.sdk.openadsdk.vCE.MY.IlO().IlO(jSONObject2);
            jSONObject = IlO(PangleEncryptConstant.CryptDataScene.GET_ADS, jSONObject2);
            if (jSONObject != null) {
                jSONObject.put("ad_sdk_version", "7.2.0.6");
                jSONObject.put("oversea_version_type", 1);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("body data exception", new Object[]{th});
        }
        return jSONObject;
    }

    @NonNull
    private Map<String, String> tV(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json; charset=utf-8");
        if (EO(jSONObject)) {
            map.put("Content-Encoding", "union_sdk_encode");
        }
        return map;
    }

    public static JSONArray EO(String str) {
        try {
            Set<com.bytedance.sdk.openadsdk.core.NV.IlO.IlO> setIlO = com.bytedance.sdk.openadsdk.core.NV.IlO.MY.IlO().IlO(str);
            if (setIlO != null && setIlO.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.bytedance.sdk.openadsdk.core.NV.IlO.IlO ilO : setIlO) {
                    if (ilO != null && !TextUtils.isEmpty(ilO.Cc())) {
                        JSONObject jSONObject = new JSONObject();
                        String[] strArrSplit = ilO.IlO().split("_");
                        if (strArrSplit.length == 2) {
                            jSONObject.put("id", strArrSplit[1]);
                            jSONObject.put("md5", ilO.MY());
                            jSONArray.put(jSONObject);
                        } else {
                            continue;
                        }
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.oeT.IlO("NetApiImpl", "getUgenParentTplIds: ", e);
            return null;
        }
    }

    private void IlO(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.pP pPVar) {
        JSONArray jSONArray;
        if (pPVar == null || (jSONArray = pPVar.Cc) == null) {
            return;
        }
        try {
            jSONObject.put("source_temai_product_ids", jSONArray);
        } catch (Exception unused) {
        }
    }

    public void IlO(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.pP pPVar, final int i, xF.IlO ilO) {
        final com.bytedance.sdk.openadsdk.core.IlO.IlO ilO2 = new com.bytedance.sdk.openadsdk.core.IlO.IlO(ilO, adSlot);
        if (pPVar != null && (pPVar.MY == 2 || pPVar.EO == 2 || pPVar.tV == 2)) {
            adSlot.setPreload(true);
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            bWL.MY().post(new com.bytedance.sdk.component.lEW.lEW("getAd") { // from class: com.bytedance.sdk.openadsdk.core.AXM.1
                @Override // java.lang.Runnable
                public void run() {
                    AXM.this.MY(adSlot, pPVar, i, ilO2);
                }
            });
        } else {
            MY(adSlot, pPVar, i, ilO2);
        }
        if (com.bytedance.sdk.openadsdk.AXM.IlO.EO()) {
            bWL.Bc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(com.bytedance.sdk.component.Bc.MY.tV tVVar, IOException iOException, com.bytedance.sdk.component.Bc.MY my, final AdSlot adSlot, boolean z, Map<String, Object> map, xF.IlO ilO, com.bytedance.sdk.openadsdk.core.model.EO eo) {
        String message;
        com.bytedance.sdk.openadsdk.cl.EO.EO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.AXM.10
            public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                com.bytedance.sdk.openadsdk.cl.MY.IlO ilO2 = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                ilO2.MY("get_ad");
                ilO2.EO(adSlot.getCodeId());
                ilO2.tV(zLG.EO(adSlot.getDurationSlotType()));
                ilO2.IlO("7.2.0.6");
                return ilO2;
            }
        });
        if (my != null) {
            message = my.MY();
        } else {
            message = iOException != null ? iOException.getMessage() : "";
        }
        DM dmMY = DM.MY();
        if (z) {
            map.put("pgad_end", Long.valueOf(dmMY.IlO));
        }
        if (cl.tV().quf() && wPn.IlO().tV() == 1) {
            zLG.IlO("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, this.IlO);
        }
        int iIlO = 601;
        if (my != null) {
            iIlO = my.IlO();
        } else if (iOException != null && (iOException instanceof SocketTimeoutException)) {
            iIlO = 602;
        }
        if (ilO != null) {
            ilO.IlO(iIlO, message);
        }
        eo.IlO(iIlO);
        com.bytedance.sdk.openadsdk.core.model.EO.IlO(eo);
        com.bytedance.sdk.openadsdk.tV.IlO.vCE.EO.incrementAndGet();
        com.bytedance.sdk.openadsdk.tV.IlO.vCE.IlO.incrementAndGet();
        com.bytedance.sdk.openadsdk.tV.IlO.vCE.Bc.incrementAndGet();
        com.bytedance.sdk.openadsdk.tV.IlO.vCE.Cc();
        com.bytedance.sdk.openadsdk.tV.IlO.vCE.IlO(iIlO, message);
        com.bytedance.sdk.openadsdk.tV.IlO.vCE.EO();
        com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO("get_ad", tVVar.tV(), iIlO, message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0248 */
    /* JADX WARN: Code duplicated, block: B:115:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [com.bytedance.sdk.openadsdk.core.model.IlO] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17, types: [com.bytedance.sdk.openadsdk.core.model.pP] */
    /* JADX WARN: Type inference failed for: r13v18, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v11, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13, types: [com.bytedance.sdk.openadsdk.utils.DM] */
    /* JADX WARN: Type inference failed for: r14v2, types: [com.bytedance.sdk.openadsdk.core.xF$IlO] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13, types: [com.bytedance.sdk.openadsdk.utils.DM] */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.bytedance.sdk.openadsdk.core.model.EO] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.bytedance.sdk.openadsdk.core.AXM] */
    /* JADX WARN: Type inference failed for: r27v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v10 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r27v9 */
    /* JADX WARN: Type inference failed for: r31v1, types: [com.bytedance.sdk.openadsdk.core.model.EO] */
    /* JADX WARN: Type inference failed for: r32v1, types: [com.bytedance.sdk.openadsdk.core.xF$IlO] */
    public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo, com.bytedance.sdk.component.Bc.MY my, boolean z, Map<String, Object> map, DM dm, final AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.EO eo2, xF.IlO ilO, com.bytedance.sdk.openadsdk.core.model.pP pPVar, int i) {
        Throwable th;
        ?? jSONObject;
        xF.IlO ilO2;
        com.bytedance.sdk.openadsdk.core.model.EO eo3;
        com.bytedance.sdk.openadsdk.core.model.vSq vsq;
        if (z != 0) {
            map.put("pgad_end", dm);
        }
        if (my == null) {
            return;
        }
        if (my.vCE()) {
            com.bytedance.sdk.openadsdk.cl.EO.MY(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.AXM.11
                public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                    ilO3.MY("get_ad");
                    ilO3.EO(adSlot.getCodeId());
                    ilO3.tV(zLG.EO(adSlot.getDurationSlotType()));
                    ilO3.IlO("7.2.0.6");
                    return ilO3;
                }
            });
            com.bytedance.sdk.openadsdk.tV.IlO.vCE.MY.incrementAndGet();
            com.bytedance.sdk.openadsdk.tV.IlO.vCE.IlO.incrementAndGet();
            try {
                DM dmMY = DM.MY();
                String strTV = my.tV();
                JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(strTV);
                if (cl.tV().quf() && wPn.IlO().tV() == 1) {
                    String string = jSONObjectJsonObjectInit.toString();
                    jSONObject = this.IlO;
                    zLG.IlO("Pangle_Debug_Mode", string, jSONObject);
                }
                eo2.IlO(strTV);
                JSONObject jSONObjectIlO = IlO(jSONObjectJsonObjectInit);
                if (jSONObjectIlO == null) {
                    IlO(ilO, eo2);
                    com.bytedance.sdk.openadsdk.tV.IlO.vCE.vCE.incrementAndGet();
                    com.bytedance.sdk.openadsdk.tV.IlO.vCE.EO();
                    return;
                }
                IlO IlO2 = IlO.IlO(jSONObjectIlO, adSlot, pPVar, eo2);
                eo2.IlO(IlO2.NV);
                rp.IlO(this.IlO, IlO2.DmF);
                int i2 = IlO2.tV;
                if (i2 != 20000) {
                    eo2.IlO(i2);
                    if (!cl.tV().wPn() && IlO2.tV == 40029) {
                        ilO.IlO(-100, lEW.IlO(-100));
                    } else {
                        ilO.IlO(IlO2.tV, IlO2.Cc);
                    }
                    com.bytedance.sdk.openadsdk.core.model.EO.IlO(eo2);
                    com.bytedance.sdk.openadsdk.tV.IlO.vCE.vCE.incrementAndGet();
                    com.bytedance.sdk.openadsdk.tV.IlO.vCE.EO();
                    return;
                }
                com.bytedance.sdk.openadsdk.core.model.IlO ilO3 = IlO2.lEW;
                if (ilO3 == null) {
                    IlO(ilO, eo2);
                    com.bytedance.sdk.openadsdk.tV.IlO.vCE.Cc.incrementAndGet();
                    com.bytedance.sdk.openadsdk.tV.IlO.vCE.EO();
                    return;
                }
                if (IlO(ilO3, ilO)) {
                    return;
                }
                IlO2.lEW.EO(strTV);
                DM dmMY2 = DM.MY();
                if (pPVar != null && (vsq = pPVar.NV) != null) {
                    vsq.IlO(dm, dmMY, IlO2.IlO, dmMY2);
                }
                boolean z2 = com.bytedance.sdk.openadsdk.AXM.IlO.tV() && i == 1;
                try {
                    if (!z2 || IlO2.lEW.tV() == null || IlO2.lEW.tV().isEmpty()) {
                        z = "get_ad";
                    } else {
                        com.bytedance.sdk.openadsdk.core.model.oeT oet = (com.bytedance.sdk.openadsdk.core.model.oeT) IlO2.lEW.tV().get(0);
                        eo3 = zLG.EO(i);
                        boolean zLEW = IlO2.lEW.lEW();
                        ilO2 = new JSONObject();
                        jSONObject = new JSONObject();
                        long jIlO = 0;
                        try {
                            if (pPVar != null) {
                                try {
                                    DM dm2 = pPVar.DmF;
                                    Object obj = "get_ad";
                                    z = obj;
                                    if (dm2.IlO > 0) {
                                        jIlO = dmMY2.IlO(dm2);
                                        z = obj;
                                    }
                                } catch (Exception unused) {
                                    z = "get_ad";
                                }
                            } else {
                                z = "get_ad";
                            }
                            long j = jIlO;
                            if (oet != null) {
                                boolean zKC = oet.KC();
                                jSONObject.put("is_new_engine", zKC ? 1 : 0);
                                jSONObject.put("webview_cache_size", zKC ? com.bytedance.sdk.component.adexpress.Cc.Cc.IlO().tV() : com.bytedance.sdk.component.adexpress.Cc.Cc.IlO().EO());
                            }
                            jSONObject = pPVar;
                            ilO2 = dm;
                            eo3 = dmMY;
                            IlO(my.Bc(), (com.bytedance.sdk.openadsdk.core.model.pP) jSONObject, (DM) ilO2, (DM) eo3, IlO2.IlO, dmMY2, oet, (String) eo3, zLEW, (JSONObject) jSONObject, true);
                            ilO2.put("duration", j);
                            ilO2.put("extra_data", jSONObject);
                            ilO2.put("tag", eo3);
                            ilO2.put("callback_start", dmMY2.IlO());
                            IlO2.lEW.IlO(ilO2);
                        } catch (Exception unused2) {
                        }
                    }
                    ilO.IlO(IlO2.lEW, eo2);
                    IlO(IlO2.lEW);
                    com.bytedance.sdk.openadsdk.core.tV.IlO.IlO().IlO(IlO2.lEW);
                    Map mapIlO = com.bytedance.sdk.openadsdk.core.model.IlO.IlO(IlO2.lEW);
                    if (mapIlO != null) {
                        com.bytedance.sdk.openadsdk.Bc.MY.IlO().IlO(mapIlO);
                    }
                    try {
                        if (IlO2.lEW.tV() == null || IlO2.lEW.tV().isEmpty()) {
                            jSONObject = z;
                            ilO2 = ilO;
                            eo3 = eo2;
                        } else {
                            if (!z2) {
                                IlO(my.Bc(), pPVar, dm, dmMY, IlO2.IlO, dmMY2, (com.bytedance.sdk.openadsdk.core.model.oeT) IlO2.lEW.tV().get(0), zLG.EO(i), IlO2.lEW.lEW());
                            }
                            com.bytedance.sdk.openadsdk.tV.IlO.vCE.tV.incrementAndGet();
                            jSONObject = z;
                            ilO2 = ilO;
                            eo3 = eo2;
                        }
                        com.bytedance.sdk.openadsdk.tV.IlO.vCE.EO();
                    } catch (Throwable th2) {
                        th = th2;
                        com.bytedance.sdk.component.utils.oeT.IlO("NetApiImpl", "get ad error: ", th);
                        IlO(ilO2, eo3);
                        com.bytedance.sdk.openadsdk.tV.IlO.vCE.Cc.incrementAndGet();
                        com.bytedance.sdk.openadsdk.tV.IlO.vCE.EO();
                        if (my.vCE()) {
                        }
                        com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO(jSONObject, eo.tV(), my.IlO(), my.MY());
                    }
                } catch (Throwable th3) {
                    th = th3;
                    jSONObject = z;
                    ilO2 = ilO;
                    eo3 = eo2;
                    com.bytedance.sdk.component.utils.oeT.IlO("NetApiImpl", "get ad error: ", th);
                    IlO(ilO2, eo3);
                    com.bytedance.sdk.openadsdk.tV.IlO.vCE.Cc.incrementAndGet();
                    com.bytedance.sdk.openadsdk.tV.IlO.vCE.EO();
                    if (my.vCE()) {
                        com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO(jSONObject, eo.tV(), my.IlO(), my.MY());
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                jSONObject = "get_ad";
            }
        } else {
            com.bytedance.sdk.openadsdk.cl.EO.EO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.AXM.12
                public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO4 = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                    ilO4.MY("get_ad");
                    ilO4.EO(adSlot.getCodeId());
                    ilO4.tV(zLG.EO(adSlot.getDurationSlotType()));
                    ilO4.IlO("7.2.0.6");
                    return ilO4;
                }
            });
            int iIlO = my.IlO();
            String strMY = my.MY();
            ilO.IlO(iIlO, strMY);
            eo2.IlO(iIlO);
            com.bytedance.sdk.openadsdk.core.model.EO.IlO(eo2);
            com.bytedance.sdk.openadsdk.tV.IlO.vCE.lEW.incrementAndGet();
            com.bytedance.sdk.openadsdk.tV.IlO.vCE.EO.incrementAndGet();
            com.bytedance.sdk.openadsdk.tV.IlO.vCE.IlO.incrementAndGet();
            com.bytedance.sdk.openadsdk.tV.IlO.vCE.Cc();
            com.bytedance.sdk.openadsdk.tV.IlO.vCE.IlO(iIlO, strMY);
            com.bytedance.sdk.openadsdk.tV.IlO.vCE.EO();
            com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO("get_ad", eo.tV(), iIlO, strMY);
        }
    }

    @DungeonFlag
    private JSONObject MY(@NonNull String str, List<FilterWord> list, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("timestamp", System.currentTimeMillis());
            jSONObject2.put("ad_sdk_version", "7.2.0.6");
            JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(str);
            jSONObjectJsonObjectInit.put("gaid", com.bytedance.sdk.openadsdk.es.IlO.MY.IlO.IlO().MY());
            jSONObject2.put("extra", jSONObjectJsonObjectInit.toString());
            jSONObject2.put("filter_words", IlO(list));
            jSONObject2.put("dislike_source", str4);
            if (com.bytedance.sdk.openadsdk.core.settings.hp.aP().AK() && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                jSONObject2.put("creative_info", com.bytedance.sdk.component.utils.IlO.IlO(PangleVideoBridge.jsonObjectInit(str2)).toString());
                jSONObject2.put("feedback_type", 1);
                jSONObject2.put("user_description", str3);
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put("actions", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @NonNull
    private Map<String, String> MY() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/octet-stream;tt-data=a");
        return map;
    }

    private static String MY(AdSlot adSlot) {
        String strEa = DmF.MY().ea();
        if (adSlot == null) {
            return TextUtils.isEmpty(strEa) ? "" : strEa;
        }
        String userData = adSlot.getUserData();
        if (TextUtils.isEmpty(strEa)) {
            return userData;
        }
        if (TextUtils.isEmpty(userData)) {
            return strEa;
        }
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = new JSONArray(userData);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    hashSet.add(jSONObject.optString("name", null));
                }
            }
            try {
                JSONArray jSONArray2 = new JSONArray(strEa);
                int length2 = jSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                    if (jSONObject2 != null && !hashSet.contains(jSONObject2.optString("name", null))) {
                        jSONArray.put(jSONObject2);
                    }
                }
                return jSONArray.toString();
            } catch (Throwable unused) {
                return userData;
            }
        } catch (Throwable unused2) {
            return strEa;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static String MY(int i, String str) {
        Object obj;
        if (i == 3) {
            return com.bytedance.sdk.component.utils.IlO.EO(str);
        }
        if (i == 4) {
            Pair pairDecryptType4 = PangleEncryptManager.decryptType4(str);
            if (pairDecryptType4 != null && (obj = pairDecryptType4.second) != null) {
                String str2 = (String) obj;
                vAh.IlO(true);
                return str2;
            }
            vAh.IlO(false);
            vAh.IlO(2, PangleEncryptConstant.CryptDataScene.GET_ADS, pairDecryptType4 != null ? ((Integer) pairDecryptType4.first).intValue() : 0);
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.tV.Cc MY(JSONObject jSONObject) {
        int i;
        boolean z;
        boolean z2;
        String strMY = "error unknown";
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!com.bytedance.sdk.openadsdk.core.settings.DmF.IlO() || !cl.tV().Aw() || jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        com.bytedance.sdk.component.Bc.MY.tV tVVarMY = com.bytedance.sdk.openadsdk.cL.Bc.IlO().MY().MY();
        boolean z3 = false;
        int iIlO = 0;
        try {
            JSONObject jSONObjectIlO = IlO(PangleEncryptConstant.CryptDataScene.STATS_LOG, jSONObject);
            tVVarMY.IlO(jSONObjectIlO.toString(), cl.tV().zPa());
            tVVarMY.MY(zLG.tV("/api/ad/union/sdk/stats/batch/"));
            IlO(tVVarMY, jSONObjectIlO);
            tVVarMY.MY("User-Agent", zLG.EO());
            if (com.bytedance.sdk.openadsdk.core.settings.hp.aP().qvT()) {
                tVVarMY.MY("_disable_retry", "1");
            }
            com.bytedance.sdk.component.Bc.MY myIlO = tVVarMY.IlO();
            try {
                if (myIlO == null) {
                    return new com.bytedance.sdk.openadsdk.tV.Cc(false, 0, "error unknown", false);
                }
                z = true;
                if (!myIlO.vCE() || TextUtils.isEmpty(myIlO.tV())) {
                    z2 = false;
                    z = false;
                } else {
                    JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(myIlO.tV());
                    int iOptInt = jSONObjectJsonObjectInit.optInt("code", -1);
                    strMY = jSONObjectJsonObjectInit.optString("data", "");
                    z2 = iOptInt == 20000;
                    if (iOptInt != 60005) {
                        z = false;
                    }
                }
                try {
                    iIlO = myIlO.IlO();
                    if (!myIlO.vCE()) {
                        strMY = myIlO.MY();
                        com.bytedance.sdk.openadsdk.utils.oeT.IlO(tVVarMY.tV());
                    }
                } catch (Throwable unused) {
                    boolean z4 = z2;
                    i = iIlO;
                    z3 = z4;
                    int i2 = i;
                    z2 = z3;
                    iIlO = i2;
                }
                if (myIlO == null) {
                    com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO("stats", tVVarMY.tV(), -1, "response is null");
                } else if (!myIlO.vCE()) {
                    com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO("stats", tVVarMY.tV(), myIlO.IlO(), myIlO.MY());
                }
                com.bytedance.sdk.openadsdk.tV.IlO.IlO.IlO(com.bytedance.sdk.openadsdk.tV.IlO.IlO.MY, z2, iIlO, System.currentTimeMillis() - jCurrentTimeMillis);
                return new com.bytedance.sdk.openadsdk.tV.Cc(z2, iIlO, strMY, z);
            } catch (Throwable unused2) {
                i = 0;
                z = false;
            }
        } catch (Throwable unused3) {
            com.bytedance.sdk.openadsdk.tV.IlO.IlO.IlO(com.bytedance.sdk.openadsdk.tV.IlO.IlO.MY, false, 0, System.currentTimeMillis() - jCurrentTimeMillis);
            return new com.bytedance.sdk.openadsdk.tV.Cc(false, 0, "error unknown", false);
        }
    }

    public static JSONArray MY(String str) {
        try {
            Set setMY = com.bytedance.sdk.component.adexpress.IlO.MY.MY.MY(str);
            if (setMY != null && setMY.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = setMY.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.adexpress.IlO.EO.MY myIlO = com.bytedance.sdk.component.adexpress.IlO.MY.MY.IlO((String) it.next());
                    if (myIlO != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", myIlO.MY());
                        jSONObject.put("md5", myIlO.EO());
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.oeT.IlO("NetApiImpl", "getParentTplIds: ", e);
            return null;
        }
    }

    private boolean IlO(com.bytedance.sdk.openadsdk.core.model.IlO ilO, xF.IlO ilO2) {
        if (ilO == null) {
            ilO2.IlO(40053, lEW.IlO(40053));
            return true;
        }
        List<com.bytedance.sdk.openadsdk.core.model.oeT> listTV = ilO.tV();
        if (listTV.isEmpty()) {
            return false;
        }
        for (final com.bytedance.sdk.openadsdk.core.model.oeT oet : listTV) {
            if (TextUtils.isEmpty(oet.Uj().MY()) || TextUtils.isEmpty(oet.Uj().EO())) {
                ilO2.IlO(40053, lEW.IlO(40053));
                com.bytedance.sdk.openadsdk.tV.EO.IlO(System.currentTimeMillis(), oet, zLG.IlO(oet), "material_error", new com.bytedance.sdk.openadsdk.ea.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.core.AXM.13
                    public JSONObject IlO() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("ad_label", oet.Uj().vCE());
                            jSONObject2.put("pag_json_data", jSONObject3.toString());
                            jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                        } catch (Exception e) {
                            e.getMessage();
                        }
                        return jSONObject;
                    }
                });
                return true;
            }
        }
        return false;
    }

    private void IlO(com.bytedance.sdk.openadsdk.core.model.IlO ilO) {
        List listTV = ilO.tV();
        if (listTV == null || listTV.size() == 0) {
            return;
        }
        for (int i = 0; i < listTV.size(); i++) {
            com.bytedance.sdk.openadsdk.core.model.oeT oet = (com.bytedance.sdk.openadsdk.core.model.oeT) listTV.get(i);
            if (oet != null && oet.cL() == null) {
                IlO("", 0, 0, oet.HTA(), oet);
                IlO("", 0, 0, oet.Tx(), oet);
                List listHg = oet.Hg();
                if (listHg != null && listHg.size() > 0) {
                    for (int i2 = 0; i2 < listHg.size(); i2++) {
                        IlO(oet, (com.bytedance.sdk.openadsdk.core.model.zPa) listHg.get(i2));
                    }
                }
                if (oet.fdM() != null) {
                    IlO(oet.fdM().NV(), oet.fdM().EO(), oet.fdM().MY(), (com.bytedance.sdk.openadsdk.core.model.zPa) null, oet);
                }
            }
        }
    }

    private void IlO(String str, int i, int i2, com.bytedance.sdk.openadsdk.core.model.zPa zpa, com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        if (!TextUtils.isEmpty(str)) {
            com.bytedance.sdk.openadsdk.DmF.tV.IlO(str).IlO(i).MY(i2).Cc(BS.Cc(cl.IlO())).tV(BS.EO(cl.IlO())).EO(1).IlO(new com.bytedance.sdk.openadsdk.DmF.MY(oet, str, null), 4);
        } else {
            if (zpa == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.DmF.tV.IlO(zpa).EO(1).IlO(new com.bytedance.sdk.openadsdk.DmF.MY(oet, zpa.IlO(), null), 4);
        }
    }

    private void IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet, com.bytedance.sdk.openadsdk.core.model.zPa zpa) {
        if (zpa == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.DmF.tV.IlO(zpa).EO(1).IlO(new com.bytedance.sdk.openadsdk.DmF.MY(oet, zpa.IlO(), new com.bytedance.sdk.component.Cc.zPa() { // from class: com.bytedance.sdk.openadsdk.core.AXM.14
            public void IlO(int i, String str, @Nullable Throwable th) {
            }

            public void IlO(com.bytedance.sdk.component.Cc.EV ev) {
            }
        }), 4);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025 */
    private void IlO(com.bytedance.sdk.component.MY.IlO.NV nv, com.bytedance.sdk.openadsdk.core.model.pP pPVar, DM dm, DM dm2, int i, DM dm3, com.bytedance.sdk.openadsdk.core.model.oeT oet, String str, boolean z) {
        if (cl.tV().KC()) {
            JSONObject jSONObject = new JSONObject();
            long jIlO = 0;
            try {
                if (pPVar != null) {
                    DM dm4 = pPVar.DmF;
                    if (dm4.IlO > 0) {
                        jIlO = dm3.IlO(dm4);
                    }
                }
                IlO(nv, pPVar, dm, dm2, i, dm3, oet, str, z, jSONObject, false);
                com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, str, "load_ad_time", jIlO, jSONObject);
            } catch (Exception unused) {
            }
        }
    }

    private static void IlO(com.bytedance.sdk.component.MY.IlO.NV nv, com.bytedance.sdk.openadsdk.core.model.pP pPVar, DM dm, DM dm2, int i, DM dm3, com.bytedance.sdk.openadsdk.core.model.oeT oet, String str, boolean z, JSONObject jSONObject, boolean z2) throws JSONException {
        if (pPVar != null) {
            DM dm4 = pPVar.DmF;
            if (dm4.IlO > 0) {
                jSONObject.put("client_start_time", dm.IlO(dm4));
            }
        }
        jSONObject.put("network_time", dm2.IlO(dm));
        jSONObject.put("sever_time", i);
        jSONObject.put("client_end_time", dm3.IlO(dm2));
        if (z) {
            jSONObject.put("is_choose_ad", true);
        }
        if (str.equals("open_ad")) {
            jSONObject.put("is_icon_only", oet.mV() ? 1 : 0);
        }
        if (oet != null) {
            jSONObject.put("render_control_type", oet.oc());
        }
        jSONObject.put("webview_cache_size", com.bytedance.sdk.component.adexpress.Cc.Cc.IlO().EO());
        jSONObject.put("sync_barrier_open", z2 ? 1 : 0);
        long j = nv.MY;
        if (j > 0) {
            jSONObject.put("enqueue_2_run_ts", nv.EO - j);
            jSONObject.put("run_2_connect_end_ts", nv.Cc - nv.MY);
            jSONObject.put("connect_end_2_response_end_ts", nv.vCE - nv.Cc);
            jSONObject.put("response_end_2_callback_end_ts", SystemClock.elapsedRealtime() - nv.vCE);
        }
    }

    @WorkerThread
    @DungeonFlag
    public com.bytedance.sdk.openadsdk.tV.Cc IlO(JSONObject jSONObject, String str, boolean z) {
        Object obj;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArrEncryptV3 = null;
            if (!com.bytedance.sdk.openadsdk.core.settings.DmF.IlO()) {
                return null;
            }
            com.bytedance.sdk.component.Bc.MY.tV tVVarMY = com.bytedance.sdk.openadsdk.cL.Bc.IlO().MY().MY();
            tVVarMY.MY(str);
            if (com.bytedance.sdk.openadsdk.core.settings.hp.aP().qz()) {
                tVVarMY.MY("_disable_retry", "1");
            }
            boolean z2 = true;
            if (z) {
                com.bytedance.sdk.openadsdk.core.settings.vCE vceAP = com.bytedance.sdk.openadsdk.core.settings.hp.aP();
                PangleEncryptConstant.CryptDataScene cryptDataScene = PangleEncryptConstant.CryptDataScene.APP_LOG;
                boolean zIlO = vceAP.IlO(cryptDataScene);
                byte[] bArrCc = Cc(jSONObject.toString());
                if (zIlO) {
                    Pair pairEncryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(bArrCc);
                    if (pairEncryptType4WithoutBase64 != null && (obj = pairEncryptType4WithoutBase64.second) != null && ((byte[]) obj).length > 0) {
                        vAh.MY(true);
                        bArrEncryptV3 = (byte[]) obj;
                    } else {
                        int iIntValue = pairEncryptType4WithoutBase64 != null ? ((Integer) pairEncryptType4WithoutBase64.first).intValue() : 0;
                        vAh.MY(false);
                        vAh.IlO(1, cryptDataScene, iIntValue);
                    }
                }
                if (bArrEncryptV3 != null) {
                    tVVarMY.MY("Content-Encoding", "union_sdk_encode");
                    tVVarMY.MY("x-pgli18n", "4");
                    tVVarMY.IlO("application/octet-stream;tt-data=a", bArrEncryptV3);
                } else {
                    bArrEncryptV3 = PangleEncryptManager.encryptV3(bArrCc);
                    if (bArrEncryptV3 != null) {
                        IlO(MY(), tVVarMY);
                        tVVarMY.IlO("application/octet-stream;tt-data=a", bArrEncryptV3);
                    }
                }
            }
            if (bArrEncryptV3 == null) {
                try {
                    JSONObject jSONObjectIlO = com.bytedance.sdk.component.utils.IlO.IlO(jSONObject);
                    if (!EO(jSONObjectIlO)) {
                        jSONObjectIlO = jSONObject;
                    }
                    IlO(tV(jSONObjectIlO), tVVarMY);
                    tVVarMY.IlO(jSONObjectIlO.toString(), cl.tV().zPa());
                } catch (OutOfMemoryError e) {
                    com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", e.toString());
                    return new com.bytedance.sdk.openadsdk.tV.Cc(false, -2, "encrypt_error", false);
                }
            }
            com.bytedance.sdk.component.Bc.MY myIlO = tVVarMY.IlO();
            boolean zCc = (myIlO == null || !myIlO.vCE() || TextUtils.isEmpty(myIlO.tV())) ? false : Cc(PangleVideoBridge.jsonObjectInit(myIlO.tV()));
            String strMY = "error unknown";
            int iIlO = myIlO != null ? myIlO.IlO() : 0;
            if (zCc || iIlO != 200) {
                if (myIlO != null && myIlO.MY() != null) {
                    strMY = myIlO.MY();
                }
                z2 = false;
            } else {
                strMY = "server say not success";
            }
            if (myIlO == null) {
                com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO("applog", str, -1, "response is null");
            } else if (!myIlO.vCE()) {
                com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO("applog", str, iIlO, myIlO.MY());
            }
            IlO(jSONObject, z);
            com.bytedance.sdk.openadsdk.tV.IlO.IlO.IlO(com.bytedance.sdk.openadsdk.tV.IlO.IlO.IlO, zCc, iIlO, System.currentTimeMillis() - jCurrentTimeMillis);
            return new com.bytedance.sdk.openadsdk.tV.Cc(zCc, iIlO, strMY, z2);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("NetApiImpl", "uploadEvent error", th);
            return new com.bytedance.sdk.openadsdk.tV.Cc(false, 509, "service_busy", false);
        }
    }

    private void IlO(Map<String, String> map, com.bytedance.sdk.component.Bc.MY.tV tVVar) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    tVVar.MY(entry.getKey(), entry.getValue());
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", new Object[]{"ADD header exceptopn", e.getMessage()});
                }
            }
        }
        try {
            tVVar.MY("User-Agent", zLG.EO());
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", new Object[]{"ADD header exceptopn", e2.getMessage()});
        }
    }

    private void IlO(JSONObject jSONObject, boolean z) throws Throwable {
        Object obj;
        if (DmF.MY().xF()) {
            try {
                jSONObject.getJSONObject("header").put("aid", "4562");
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", new Object[]{"reportETEvent error", e.getMessage()});
            }
            com.bytedance.sdk.component.Bc.MY.tV tVVarMY = com.bytedance.sdk.openadsdk.cL.Bc.IlO().MY().MY();
            tVVarMY.MY(zLG.zPa());
            byte[] bArrEncryptV3 = null;
            if (z) {
                com.bytedance.sdk.openadsdk.core.settings.vCE vceAP = com.bytedance.sdk.openadsdk.core.settings.hp.aP();
                PangleEncryptConstant.CryptDataScene cryptDataScene = PangleEncryptConstant.CryptDataScene.APP_LOG;
                boolean zIlO = vceAP.IlO(cryptDataScene);
                byte[] bArrCc = Cc(jSONObject.toString());
                if (zIlO) {
                    Pair pairEncryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(bArrCc);
                    if (pairEncryptType4WithoutBase64 != null && (obj = pairEncryptType4WithoutBase64.second) != null && ((byte[]) obj).length > 0) {
                        vAh.MY(true);
                        bArrEncryptV3 = (byte[]) obj;
                    } else {
                        int iIntValue = pairEncryptType4WithoutBase64 != null ? ((Integer) pairEncryptType4WithoutBase64.first).intValue() : 0;
                        vAh.MY(false);
                        vAh.IlO(1, cryptDataScene, iIntValue);
                    }
                }
                if (bArrEncryptV3 != null) {
                    tVVarMY.MY("Content-Encoding", "union_sdk_encode");
                    tVVarMY.MY("x-pgli18n", "4");
                    tVVarMY.IlO("application/octet-stream;tt-data=a", bArrEncryptV3);
                } else {
                    bArrEncryptV3 = PangleEncryptManager.encryptV3(bArrCc);
                    if (bArrEncryptV3 != null) {
                        IlO(MY(), tVVarMY);
                        tVVarMY.IlO("application/octet-stream;tt-data=a", bArrEncryptV3);
                    }
                }
            }
            if (bArrEncryptV3 == null) {
                JSONObject jSONObjectIlO = com.bytedance.sdk.component.utils.IlO.IlO(jSONObject);
                if (EO(jSONObjectIlO)) {
                    jSONObject = jSONObjectIlO;
                }
                IlO(tV(jSONObject), tVVarMY);
                tVVarMY.IlO(jSONObject.toString(), cl.tV().zPa());
            }
            tVVarMY.IlO(7);
            tVVarMY.IlO("et_applog");
            tVVarMY.IlO(new com.bytedance.sdk.component.Bc.IlO.IlO() { // from class: com.bytedance.sdk.openadsdk.core.AXM.15
                public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo, com.bytedance.sdk.component.Bc.MY my) {
                    if (my == null || !my.vCE()) {
                        return;
                    }
                    my.tV();
                }

                public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo, IOException iOException) {
                    iOException.getMessage();
                }
            });
        }
    }

    public void IlO(@NonNull String str, List<FilterWord> list, String str2, String str3, String str4) {
        JSONObject jSONObjectMY;
        if (com.bytedance.sdk.openadsdk.core.settings.DmF.IlO() && (jSONObjectMY = MY(str, list, str2, str3, str4)) != null) {
            com.bytedance.sdk.component.Bc.MY.tV tVVarMY = com.bytedance.sdk.openadsdk.cL.Bc.IlO().MY().MY();
            final String strTV = zLG.tV("/api/ad/union/dislike_event/");
            JSONObject jSONObjectIlO = IlO(PangleEncryptConstant.CryptDataScene.DISLIKE, jSONObjectMY);
            String string = jSONObjectIlO != null ? jSONObjectIlO.toString() : null;
            IlO(tVVarMY, jSONObjectIlO);
            tVVarMY.MY(strTV);
            tVVarMY.tV(string);
            tVVarMY.IlO(7);
            tVVarMY.IlO("dislike");
            com.bytedance.sdk.openadsdk.cl.EO.IlO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.AXM.2
                public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                    ilO.MY("dislike");
                    return ilO;
                }
            });
            tVVarMY.IlO(new com.bytedance.sdk.component.Bc.IlO.IlO() { // from class: com.bytedance.sdk.openadsdk.core.AXM.3
                public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo, com.bytedance.sdk.component.Bc.MY my) {
                    if (my == null) {
                        com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO("dislike", strTV, -1, "response is null");
                        com.bytedance.sdk.openadsdk.cl.EO.EO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.AXM.3.3
                            public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                                com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                                ilO.MY("dislike");
                                return ilO;
                            }
                        });
                    } else if (my.vCE()) {
                        com.bytedance.sdk.openadsdk.cl.EO.MY(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.AXM.3.1
                            public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                                com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                                ilO.MY("dislike");
                                return ilO;
                            }
                        });
                    } else {
                        com.bytedance.sdk.openadsdk.cl.EO.EO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.AXM.3.2
                            public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                                com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                                ilO.MY("dislike");
                                return ilO;
                            }
                        });
                        com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO("dislike", strTV, my.IlO(), my.MY());
                    }
                }

                public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo, IOException iOException) {
                    com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO("dislike", strTV, -1, iOException != null ? iOException.getMessage() : "null");
                    if (eo != null) {
                        com.bytedance.sdk.openadsdk.utils.oeT.IlO(eo.tV());
                    }
                    com.bytedance.sdk.openadsdk.cl.EO.EO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.AXM.3.4
                        public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                            com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                            ilO.MY("dislike");
                            return ilO;
                        }
                    });
                }
            });
            try {
                String strOptString = PangleVideoBridge.jsonObjectInit(str).optString("cid", "");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.vCE.MY.IlO().IlO("dislike", strOptString, null, null);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.EO(e.getMessage(), new Object[0]);
            }
        }
    }

    private static JSONObject IlO(PangleEncryptConstant.CryptDataScene cryptDataScene, JSONObject jSONObject) {
        if (com.bytedance.sdk.openadsdk.core.settings.hp.aP().IlO(cryptDataScene)) {
            JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject, new oeT(cryptDataScene));
            vAh.IlO(jSONObjectEncryptType4);
            return jSONObjectEncryptType4;
        }
        return com.bytedance.sdk.component.utils.IlO.IlO(jSONObject);
    }

    private JSONArray IlO(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<FilterWord> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getId());
        }
        return jSONArray;
    }

    private void IlO(xF.IlO ilO, com.bytedance.sdk.openadsdk.core.model.EO eo) {
        ilO.IlO(-1, lEW.IlO(-1));
        eo.IlO(-1);
        com.bytedance.sdk.openadsdk.core.model.EO.IlO(eo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(xF.MY my) {
        my.IlO(-1, lEW.IlO(-1));
    }

    public static JSONObject IlO(AdSlot adSlot) {
        kBB kbb;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("personalized_ad", cl.tV().ssS());
            jSONObject.put("lmt", DeviceUtils.EO());
            jSONObject.put("gdpr", DmF.MY().NV());
            jSONObject.put("pa_consent", DmF.MY().EV());
            jSONObject.put("is_gdpr_user", cl.tV().DM());
            if (adSlot != null && kBB.IlO.containsKey(Integer.valueOf(adSlot.getCodeId())) && (kbb = (kBB) kBB.IlO.get(Integer.valueOf(adSlot.getCodeId()))) != null) {
                jSONObject.put("lastadomain", kbb.MY());
                jSONObject.put("lastbundle", kbb.EO());
                jSONObject.put("lastclick", kbb.tV());
                jSONObject.put("lastskip", kbb.Cc());
            }
            IlO(jSONObject, "keywords", DmF.MY().bWL());
            IlO(jSONObject, "data", MY(adSlot));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static void IlO(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    private JSONObject IlO(AdSlot adSlot, int i, com.bytedance.sdk.openadsdk.core.model.pP pPVar) {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", adSlot.getCodeId());
            jSONObject.put("adtype", i);
            if (!TextUtils.isEmpty(adSlot.getAdId()) || !TextUtils.isEmpty(adSlot.getCreativeId()) || !TextUtils.isEmpty(adSlot.getExt())) {
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(adSlot.getAdId())) {
                    jSONObject2.put("ad_id", adSlot.getAdId());
                }
                if (!TextUtils.isEmpty(adSlot.getCreativeId())) {
                    jSONObject2.put("creative_id", adSlot.getCreativeId());
                }
                if (adSlot.getExt() != null) {
                    jSONObject2.put("ext", adSlot.getExt());
                }
                jSONObject.put("preview_ads", jSONObject2);
            }
            if (pPVar != null) {
                jSONObject.put("render_method", pPVar.lEW);
                int i2 = pPVar.lEW;
                if (i2 == 1) {
                    IlO(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
                } else if (i2 == 2) {
                    IlO(jSONObject, "accepted_size", adSlot.getExpressViewAcceptedWidth(), adSlot.getExpressViewAcceptedHeight());
                }
            } else {
                jSONObject.put("render_method", 1);
                IlO(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
            }
            jSONObject.put("ptpl_ids", MY(adSlot.getCodeId()));
            jSONObject.put("ugen_ptpl_ids", EO(adSlot.getCodeId()));
            jSONObject.put("ptpl_ids_v3", EO(adSlot.getCodeId() + "_v3"));
            jSONObject.put("pos", AdSlot.getPosition(i));
            jSONObject.put("is_support_dpl", adSlot.isSupportDeepLink());
            if (adSlot.getNativeAdType() > 0 || i == 5) {
                jSONObject.put("is_origin_ad", true);
            }
            if (pPVar != null && (obj = pPVar.Bc) != null) {
                jSONObject.put("session_params", obj);
            }
            int adCount = adSlot.getAdCount();
            if (adCount <= 0) {
                adCount = 1;
            }
            if (adCount > 3) {
                adCount = 3;
            }
            if (i == 7 || i == 8) {
                adCount = 1;
            }
            if (pPVar != null && pPVar.Cc != null) {
                adCount = adSlot.getAdCount();
            }
            jSONObject.put("ad_count", adCount);
            if (i == 1) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("is_rotate_banner", adSlot.getIsRotateBanner());
                jSONObject3.put("rotate_time", adSlot.getRotateTime());
                jSONObject3.put("rotate_order", adSlot.getRotateOrder());
                jSONObject3.put("type", adSlot.getBannerType());
                jSONObject.put("banner", jSONObject3);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void IlO(JSONObject jSONObject, String str, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", i);
            jSONObject2.put("height", i2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    private void IlO(JSONObject jSONObject, String str, float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", (int) f);
            jSONObject2.put("height", (int) f2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    public void IlO(JSONObject jSONObject, final xF.MY my) {
        if (!com.bytedance.sdk.openadsdk.core.settings.DmF.IlO()) {
            if (my != null) {
                my.IlO(1000, "Ad request is temporarily paused, Please contact your AM");
            }
        } else {
            if (jSONObject == null || my == null) {
                return;
            }
            JSONObject jSONObjectIlO = IlO(PangleEncryptConstant.CryptDataScene.REWARD_VERIFY, jSONObject);
            com.bytedance.sdk.component.Bc.MY.tV tVVarMY = com.bytedance.sdk.openadsdk.cL.Bc.IlO().MY().MY();
            try {
                tVVarMY.MY(com.bytedance.sdk.openadsdk.lEW.tV.IlO(tVVarMY, zLG.tV("/api/ad/union/sdk/reward_video/reward/")));
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", e.getMessage());
            }
            IlO(tVVarMY, jSONObjectIlO);
            tVVarMY.tV(jSONObjectIlO != null ? jSONObjectIlO.toString() : "");
            tVVarMY.IlO(10);
            tVVarMY.IlO("reward");
            com.bytedance.sdk.openadsdk.cl.EO.IlO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.AXM.4
                public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                    ilO.MY("reward");
                    return ilO;
                }
            });
            tVVarMY.IlO(new com.bytedance.sdk.component.Bc.IlO.IlO() { // from class: com.bytedance.sdk.openadsdk.core.AXM.5
                public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo, com.bytedance.sdk.component.Bc.MY my2) {
                    if (my2 == null) {
                        com.bytedance.sdk.openadsdk.cl.EO.EO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.AXM.5.3
                            public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                                com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                                ilO.MY("reward");
                                return ilO;
                            }
                        });
                        com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO("reward", eo.tV(), -1, "response is null");
                        AXM.this.IlO(my);
                        return;
                    }
                    if (!my2.vCE() || TextUtils.isEmpty(my2.tV())) {
                        String strIlO = lEW.IlO(-2);
                        int iIlO = my2.IlO();
                        if (!my2.vCE() && !TextUtils.isEmpty(my2.MY())) {
                            strIlO = my2.MY();
                        }
                        my.IlO(iIlO, strIlO);
                        com.bytedance.sdk.openadsdk.cl.EO.EO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.AXM.5.2
                            public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                                com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                                ilO.MY("reward");
                                return ilO;
                            }
                        });
                        if (my2.vCE()) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO("reward", eo.tV(), iIlO, strIlO);
                        return;
                    }
                    try {
                        JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(my2.tV());
                        String strMY = AXM.MY(jSONObjectJsonObjectInit.optInt("cypher", -1), jSONObjectJsonObjectInit.optString("message"));
                        if (!TextUtils.isEmpty(strMY)) {
                            try {
                                jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(strMY);
                            } catch (Throwable unused) {
                            }
                        }
                        MY myIlO = MY.IlO(jSONObjectJsonObjectInit);
                        int i = myIlO.IlO;
                        if (i != 20000) {
                            my.IlO(i, lEW.IlO(i));
                        } else if (myIlO.EO == null) {
                            AXM.this.IlO(my);
                        } else {
                            my.IlO(myIlO);
                            com.bytedance.sdk.openadsdk.cl.EO.MY(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.AXM.5.1
                                public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                                    ilO.MY("reward");
                                    return ilO;
                                }
                            });
                        }
                    } catch (JSONException e2) {
                        com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", e2.getMessage());
                        AXM.this.IlO(my);
                    }
                }

                public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo, IOException iOException) {
                    String message = iOException != null ? iOException.getMessage() : "";
                    my.IlO(-2, message);
                    if (eo != null) {
                        String strTV = eo.tV();
                        com.bytedance.sdk.openadsdk.utils.oeT.IlO(strTV);
                        com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO("reward", strTV, -1, message);
                    }
                    com.bytedance.sdk.openadsdk.cl.EO.EO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.AXM.5.4
                        public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                            com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                            ilO.MY("reward");
                            return ilO;
                        }
                    });
                }
            });
        }
    }

    public JSONObject IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return jSONObject;
        }
        try {
            int iOptInt = jSONObject.optInt("cypher", -1);
            String strOptString = jSONObject.optString("message");
            String strOptString2 = jSONObject.optString("auction_price", "");
            String strMY = MY(iOptInt, strOptString);
            if (TextUtils.isEmpty(strMY)) {
                return jSONObject;
            }
            JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(strMY);
            try {
                jSONObjectJsonObjectInit.put("auction_price", strOptString2);
            } catch (Throwable unused) {
            }
            return jSONObjectJsonObjectInit;
        } catch (Throwable unused2) {
            return jSONObject;
        }
    }

    private void IlO(com.bytedance.sdk.component.Bc.MY.tV tVVar, JSONObject jSONObject) {
        try {
            if (EO(jSONObject) && jSONObject.optInt("cypher") == 4) {
                tVVar.MY("x-pgli18n", "4");
                tVVar.MY("Content-Type", "application/json; charset=utf-8");
            }
        } catch (Exception unused) {
        }
    }

    public com.bytedance.sdk.component.adexpress.IlO.EO.IlO IlO() {
        com.bytedance.sdk.component.adexpress.IlO.EO.IlO IlO2 = null;
        if (!com.bytedance.sdk.openadsdk.core.settings.DmF.IlO()) {
            return null;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tpl_fetch_model", "date", 0L);
        String strYA = cl.tV().YA();
        String strMY = com.bytedance.sdk.openadsdk.multipro.tV.tV.MY("tpl_fetch_model", "last_url", "");
        if (jCurrentTimeMillis <= cl.tV().tl() && jCurrentTimeMillis >= 0 && TextUtils.equals(strYA, strMY)) {
            String strMY2 = com.bytedance.sdk.openadsdk.multipro.tV.tV.MY("tpl_fetch_model", "model", "");
            try {
                if (!TextUtils.isEmpty(strMY2)) {
                    return com.bytedance.sdk.component.adexpress.IlO.EO.IlO.Cc(strMY2);
                }
            } catch (Exception unused) {
            }
        }
        try {
            com.bytedance.sdk.component.Bc.MY.MY myEO = com.bytedance.sdk.openadsdk.cL.Bc.IlO().MY().EO();
            String strIlO = com.bytedance.sdk.openadsdk.lEW.tV.IlO(myEO, strYA);
            myEO.MY(strIlO);
            com.bytedance.sdk.component.Bc.MY myIlO = myEO.IlO();
            if (myIlO == null || !myIlO.vCE()) {
                return null;
            }
            JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(myIlO.tV());
            jSONObjectJsonObjectInit.put("template_fetch_url", strIlO);
            IlO2 = com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO(jSONObjectJsonObjectInit);
            com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tpl_fetch_model", "date", Long.valueOf(System.currentTimeMillis() / 1000));
            com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tpl_fetch_model", "model", jSONObjectJsonObjectInit.toString());
            com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tpl_fetch_model", "last_url", strYA);
            return IlO2;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("NetApiImpl", th.getMessage());
            return IlO2;
        }
    }

    public void IlO(String str) {
        com.bytedance.sdk.component.Bc.MY.MY myEO = com.bytedance.sdk.openadsdk.cL.Bc.IlO().MY().EO();
        myEO.MY(str);
        myEO.IlO("upload_bidding");
        myEO.IlO(7);
        myEO.IlO(new com.bytedance.sdk.component.Bc.IlO.IlO() { // from class: com.bytedance.sdk.openadsdk.core.AXM.6
            public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo, IOException iOException) {
            }

            public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo, com.bytedance.sdk.component.Bc.MY my) {
                my.tV();
            }
        });
    }

    public void IlO(JSONObject jSONObject, String str) {
        com.bytedance.sdk.component.Bc.MY.tV tVVarMY = com.bytedance.sdk.openadsdk.cL.Bc.IlO().MY().MY();
        tVVarMY.MY(str);
        Pair pairGenerateRequestHeader = ApmHelper.generateRequestHeader();
        tVVarMY.MY("cypher", (String) pairGenerateRequestHeader.first);
        tVVarMY.MY("transfer-param", (String) pairGenerateRequestHeader.second);
        tVVarMY.MY("x-pangle-target-idc", cl.tV().eDn());
        tVVarMY.IlO(jSONObject);
        tVVarMY.IlO(5);
        tVVarMY.IlO("apm_pv");
        tVVarMY.IlO(new com.bytedance.sdk.component.Bc.IlO.IlO() { // from class: com.bytedance.sdk.openadsdk.core.AXM.7
            public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo, IOException iOException) {
            }

            public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo, com.bytedance.sdk.component.Bc.MY my) {
                my.tV();
            }
        });
    }
}
