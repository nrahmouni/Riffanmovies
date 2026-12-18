package com.bytedance.sdk.openadsdk.tV.Cc.IlO;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.Cc;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.DmF;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.MY;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.NV;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.bWL;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.ea;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.hp;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.lEW;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.tV;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.vCE;
import com.bytedance.sdk.openadsdk.utils.pP;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.safedk.android.internal.partials.PangleVideoBridge;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class IlO {
    private static final Map<com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO, ea> IlO = Collections.synchronizedMap(new WeakHashMap());

    public static void EO(com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO ilO, ea.IlO ilO2) {
        ea eaVar;
        if (ilO == null || ilO2 == null || (eaVar = IlO.get(ilO)) == null) {
            return;
        }
        EO eoTV = eaVar.tV();
        oeT oetCc = eaVar.Cc();
        if (eoTV == null || oetCc == null) {
            return;
        }
        long jMY = ilO2.MY();
        long jTV = ilO2.tV();
        bWL bwl = new bWL(ilO2.hp());
        bwl.IlO(ilO2.EO());
        bwl.MY(jTV);
        JSONObject jSONObjectIlO = IlO(oetCc, eaVar.MY(), eaVar.EO(), eoTV);
        int i = eoTV.Cc;
        if (i > 0) {
            try {
                jSONObjectIlO.put("play_time", i);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oetCc, zLG.IlO(oetCc), jSONObjectIlO, bwl);
        ilO3.IlO(ilO2.EV());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jMY);
            jSONObject.put("percent", ilO2.Bc());
            IlO(ilO3, "play_error", jSONObject);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", e2);
        }
        IlO.remove(ilO);
    }

    public static void tV(com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO ilO, ea.IlO ilO2) {
        ea eaVar;
        if (ilO == null || ilO2 == null || (eaVar = IlO.get(ilO)) == null) {
            return;
        }
        EO eoTV = eaVar.tV();
        oeT oetCc = eaVar.Cc();
        if (eoTV == null || oetCc == null) {
            return;
        }
        long jMY = ilO2.MY();
        long jTV = ilO2.tV();
        MY my = new MY();
        my.IlO(ilO2.EO());
        my.MY(jTV);
        my.IlO(ilO2.Cc());
        my.MY(ilO2.vCE());
        com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oetCc, zLG.IlO(oetCc), IlO(oetCc, eaVar.MY(), eaVar.EO(), eoTV), my);
        ilO3.IlO(ilO2.EV());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jMY);
            jSONObject.put("percent", ilO2.Bc());
            IlO(ilO3, "endcard_skip", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", e);
        }
    }

    public static void Cc(com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO ilO, ea.IlO ilO2) {
        ea eaVar;
        if (ilO == null || ilO2 == null || ilO2.NV() <= 0 || (eaVar = IlO.get(ilO)) == null) {
            return;
        }
        EO eoTV = eaVar.tV();
        oeT oetCc = eaVar.Cc();
        if (eoTV == null || oetCc == null) {
            return;
        }
        long jTV = ilO2.tV();
        hp hpVar = new hp();
        hpVar.IlO(ilO2.EO());
        hpVar.MY(jTV);
        hpVar.IlO(ilO2.NV());
        JSONObject jSONObjectIlO = IlO(oetCc, eaVar.MY(), eaVar.EO(), eoTV);
        int i = eoTV.Cc;
        if (i > 0) {
            try {
                jSONObjectIlO.put("play_time", i);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oetCc, zLG.IlO(oetCc), jSONObjectIlO, hpVar);
        ilO3.IlO(ilO2.EV());
        IlO(ilO3, "play_buffer");
    }

    public static JSONObject IlO(oeT oet, String str, int i, EO eo) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("session_id", str);
            }
            if (i > 0) {
                jSONObject.put("play_type", String.valueOf(i));
            }
            if (oet != null) {
                com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myFdM = oet.fdM();
                if (myFdM != null) {
                    jSONObject.put("video_resolution", myFdM.DmF());
                    jSONObject.put("video_size", Long.valueOf(myFdM.Cc()));
                    jSONObject.put("video_url", myFdM.EV());
                    jSONObject.put("player_type", eo.cL());
                    jSONObject.put("video_encode_type", eo.bWL() ? 1 : 0);
                }
                if (eo.IlO()) {
                    jSONObject.put("pag_json_data", PangleVideoBridge.jsonObjectInit(eo.EO().toString()).toString());
                }
                jSONObject.put("dp_creative_type", oet.lQ());
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", e);
        }
        return jSONObject;
    }

    public static void MY(com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO<DmF> ilO) {
        com.bytedance.sdk.openadsdk.ea.EO.IlO("load_video_cancel", ilO);
    }

    public static void MY(com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO ilO, ea.IlO ilO2) {
        ea eaVar;
        if (ilO == null || ilO2 == null || (eaVar = IlO.get(ilO)) == null) {
            return;
        }
        EO eoTV = eaVar.tV();
        oeT oetCc = eaVar.Cc();
        if (eoTV == null || oetCc == null) {
            return;
        }
        long jMY = ilO2.MY();
        long jTV = ilO2.tV();
        if (jTV <= 0 || jMY <= 0) {
            return;
        }
        Cc cc = new Cc();
        cc.IlO(ilO2.EO());
        cc.MY(jTV);
        JSONObject jSONObjectIlO = IlO(oetCc, eaVar.MY(), eaVar.EO(), eoTV);
        int i = eoTV.Cc;
        if (i > 0) {
            try {
                jSONObjectIlO.put("play_time", i);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oetCc, zLG.IlO(oetCc), jSONObjectIlO, cc);
        ilO3.IlO(ilO2.EV());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jMY);
            jSONObject.put("percent", ilO2.Bc());
            IlO(ilO3, "feed_continue", jSONObject);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", e2);
        }
    }

    public static void IlO(com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO<NV> ilO) {
        com.bytedance.sdk.openadsdk.ea.EO.IlO("load_video_error", ilO);
    }

    public static void IlO(oeT oet, com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO ilO, EO eo) {
        int i;
        int i2;
        if (oet == null || ilO == null || eo == null) {
            return;
        }
        String strIlO = pP.IlO();
        if (eo.pP()) {
            i = 3;
            i2 = i;
        } else if (CacheDirFactory.getICacheDir(oet.hHv()).IlO(eo)) {
            i2 = 1;
        } else {
            i = 2;
            i2 = i;
        }
        IlO.put(ilO, new ea(SystemClock.elapsedRealtime(), strIlO, i2, eo, oet));
        JSONObject jSONObjectIlO = IlO(oet, strIlO, i2, eo);
        String strIlO2 = zLG.IlO(oet);
        try {
            int i3 = eo.Cc;
            if (i3 > 0) {
                jSONObjectIlO.put("play_time", i3);
            }
            jSONObjectIlO.put("is_mute", eo.EV() ? 1 : 0);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", e);
        }
        com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO ilO2 = new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oet, strIlO2, jSONObjectIlO, null);
        ilO2.IlO(eo.cL() == -1);
        IlO(ilO2, "play_start");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String tV(EO eo) {
        return new File(eo.Cc(), eo.cl()).getAbsolutePath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long EO(EO eo) {
        if (eo == null) {
            return 0L;
        }
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myKBB = eo.bWL() ? eo.kBB() : eo.vAh();
        if (myKBB != null) {
            return Double.valueOf(myKBB.vCE() * 1000.0d).longValue();
        }
        return 0L;
    }

    public static void MY(com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO ilO, ea.IlO ilO2, Bc bc) {
        if (ilO == null || ilO2 == null) {
            return;
        }
        Cc(ilO, ilO2);
        ea eaVar = IlO.get(ilO);
        if (eaVar == null) {
            return;
        }
        EO eoTV = eaVar.tV();
        oeT oetCc = eaVar.Cc();
        if (eoTV == null || oetCc == null) {
            return;
        }
        long jMY = ilO2.MY();
        long jTV = ilO2.tV();
        vCE vce = new vCE();
        vce.MY(ilO2.EO());
        vce.IlO(jTV);
        vce.IlO(ilO2.DmF());
        JSONObject jSONObjectIlO = IlO(oetCc, eaVar.MY(), eaVar.EO(), eoTV);
        int i = eoTV.Cc;
        if (i > 0) {
            try {
                jSONObjectIlO.put("play_time", i);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", e);
            }
        }
        IlO(ilO2, oetCc, jSONObjectIlO);
        com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oetCc, zLG.IlO(oetCc), jSONObjectIlO, vce);
        ilO3.IlO(ilO2.EV());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jMY);
            jSONObject.put("percent", ilO2.Bc());
            IlO(ilO3, "feed_over", jSONObject, bc);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", e2);
        }
        IlO.remove(ilO);
    }

    public static void IlO(Context context, com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO ilO, ea.IlO ilO2, Bc bc) {
        ea eaVar;
        if (context == null || ilO == null || ilO2 == null || (eaVar = IlO.get(ilO)) == null) {
            return;
        }
        EO eoTV = eaVar.tV();
        oeT oetCc = eaVar.Cc();
        if (eoTV == null || oetCc == null) {
            return;
        }
        if (!ilO2.EV()) {
            IlO(oetCc, eoTV, ilO2);
        }
        lEW lew = new lEW();
        lew.IlO(ilO2.rp() ? 1 : 0);
        lew.MY(CacheDirFactory.getICacheDir(oetCc.hHv()).MY(eoTV));
        lew.IlO(SystemClock.elapsedRealtime() - eaVar.IlO());
        JSONObject jSONObjectIlO = IlO(oetCc, eaVar.MY(), eaVar.EO(), eoTV);
        int i = eoTV.Cc;
        if (i > 0) {
            try {
                jSONObjectIlO.put("play_time", i);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oetCc, zLG.IlO(oetCc), jSONObjectIlO, lew);
        ilO3.IlO(ilO2.EV());
        IlO(ilO3, "feed_play", bc);
    }

    public static void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO ilO, ea.IlO ilO2) {
        ea eaVar;
        if (ilO == null || ilO2 == null || (eaVar = IlO.get(ilO)) == null) {
            return;
        }
        EO eoTV = eaVar.tV();
        oeT oetCc = eaVar.Cc();
        if (eoTV == null || oetCc == null) {
            return;
        }
        long jMY = ilO2.MY();
        long jTV = ilO2.tV();
        if (jTV <= 0 || jMY <= 0) {
            return;
        }
        com.bytedance.sdk.openadsdk.tV.Cc.MY.Bc bc = new com.bytedance.sdk.openadsdk.tV.Cc.MY.Bc();
        bc.IlO(ilO2.EO());
        bc.MY(jTV);
        JSONObject jSONObjectIlO = IlO(oetCc, eaVar.MY(), eaVar.EO(), eoTV);
        int i = eoTV.Cc;
        if (i > 0) {
            try {
                jSONObjectIlO.put("play_time", i);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", th);
            }
        }
        IlO(ilO2, oetCc, jSONObjectIlO);
        com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oetCc, zLG.IlO(oetCc), jSONObjectIlO, bc);
        ilO3.IlO(ilO2.EV());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jMY);
            jSONObject.put("percent", ilO2.Bc());
            IlO(ilO3, "feed_pause", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", e);
        }
    }

    private static void IlO(ea.IlO ilO, oeT oet, JSONObject jSONObject) {
        if (oet != null) {
            try {
                if (oet.eeU() != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("speed_type", oet.eeU().MY());
                    jSONObject2.put("speed", oet.eeU().IlO());
                    jSONObject2.put("speed_duration", ilO.IlO());
                    jSONObject.put("pag_json_data", jSONObject2.toString());
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", th);
            }
        }
    }

    public static void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO ilO, ea.IlO ilO2, Bc bc) {
        if (ilO == null || ilO2 == null) {
            return;
        }
        Cc(ilO, ilO2);
        ea eaVar = IlO.get(ilO);
        if (eaVar == null) {
            return;
        }
        EO eoTV = eaVar.tV();
        oeT oetCc = eaVar.Cc();
        if (eoTV == null || oetCc == null) {
            return;
        }
        long jMY = ilO2.MY();
        long jTV = ilO2.tV();
        tV tVVar = new tV();
        tVVar.MY(ilO2.EO());
        tVVar.IlO(jTV);
        tVVar.IlO(ilO2.lEW());
        tVVar.MY(ilO2.DmF());
        JSONObject jSONObjectIlO = IlO(oetCc, eaVar.MY(), eaVar.EO(), eoTV);
        int i = eoTV.Cc;
        if (i > 0) {
            try {
                jSONObjectIlO.put("play_time", i);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", e);
            }
        }
        IlO(ilO2, oetCc, jSONObjectIlO);
        com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oetCc, zLG.IlO(oetCc), jSONObjectIlO, tVVar);
        ilO3.IlO(ilO2.EV());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jMY);
            jSONObject.put("percent", ilO2.Bc());
            IlO(ilO3, "feed_break", jSONObject, bc);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", e2);
        }
    }

    public static void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO ilO, boolean z, String str) {
        ea eaVar;
        if (ilO == null || (eaVar = IlO.get(ilO)) == null) {
            return;
        }
        EO eoTV = eaVar.tV();
        oeT oetCc = eaVar.Cc();
        if (eoTV == null || oetCc == null) {
            return;
        }
        JSONObject jSONObjectIlO = IlO(oetCc, eaVar.MY(), eaVar.EO(), eoTV);
        try {
            int i = eoTV.Cc;
            if (i > 0) {
                jSONObjectIlO.put("play_time", i);
            }
            jSONObjectIlO.put("is_mute", z ? 1 : 0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("from", str);
            jSONObjectIlO.put("pag_json_data", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.VideoEventManager", "", e);
        }
        IlO(new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oetCc, zLG.IlO(oetCc), jSONObjectIlO, null), "mute_state_change");
    }

    private static void IlO(com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO ilO, String str) {
        IlO(ilO, str, (JSONObject) null, (Bc) null);
    }

    private static void IlO(com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO ilO, String str, JSONObject jSONObject) {
        IlO(ilO, str, jSONObject, (Bc) null);
    }

    private static void IlO(com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO ilO, String str, Bc bc) {
        IlO(ilO, str, (JSONObject) null, bc);
    }

    private static void IlO(final com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO ilO, String str, final JSONObject jSONObject, final Bc bc) {
        if (ilO == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (ilO.Cc() && !TextUtils.isEmpty(ilO.MY())) {
            String strMY = ilO.MY();
            strMY.hashCode();
            if (strMY.equals("stream") || strMY.equals("embeded_ad")) {
                str = "customer_".concat(String.valueOf(str));
            }
        }
        final String str2 = str;
        com.bytedance.sdk.openadsdk.tV.EO.IlO(System.currentTimeMillis(), ilO.IlO(), ilO.MY(), str2, new com.bytedance.sdk.openadsdk.ea.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.1
            public JSONObject IlO() {
                Bc bc2;
                try {
                    JSONObject jSONObjectEO = ilO.EO();
                    if (ilO.tV() != null) {
                        ilO.tV().IlO(jSONObjectEO);
                    }
                    if (("feed_play".equals(str2) || "feed_over".equals(str2) || "feed_break".equals(str2)) && (bc2 = bc) != null) {
                        bc2.IlO(jSONObjectEO);
                    }
                    jSONObject.put("ad_extra_data", jSONObjectEO.toString());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    private static void IlO(final oeT oet, final EO eo, final ea.IlO ilO) {
        com.bytedance.sdk.openadsdk.ea.EO.IlO();
        com.bytedance.sdk.openadsdk.ea.EO.IlO("pangle_video_play_state", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.2
            public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", IlO.EO(eo));
                jSONObject.put("player_duration", ilO.tV());
                jSONObject.put("cache_path_type", CacheDirFactory.getCacheType());
                jSONObject.put("url", eo.zPa());
                jSONObject.put("path", IlO.tV(eo));
                jSONObject.put("player_type", eo.cL());
                com.bytedance.sdk.openadsdk.ea.IlO.tV tVVarIlO = com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("pangle_video_play_state");
                oeT oet2 = oet;
                return tVVarIlO.IlO(oet2 != null ? oet2.OyN() : 0).MY(jSONObject.toString());
            }
        });
    }
}
