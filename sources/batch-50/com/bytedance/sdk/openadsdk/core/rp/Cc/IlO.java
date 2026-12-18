package com.bytedance.sdk.openadsdk.core.rp.Cc;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO;
import com.bytedance.sdk.component.MY.IlO.Bc;
import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.DmF;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.EV;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.NV;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.rp;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO {
    public static final com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO IlO = new com.bykv.vk.openvk.IlO.IlO.MY.IlO.MY.IlO();

    private static boolean IlO(EO eo) {
        return true;
    }

    private static void MY(EO eo, oeT oet, AdSlot adSlot) {
        if (IlO(eo)) {
            com.bytedance.sdk.openadsdk.ea.EO.IlO("load_video_start", new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oet, zLG.EO(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(oet, null, -1, eo), new EV(eo.zPa(), eo.hp() ? eo.rp() : eo.vCE())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void EO(EO eo, oeT oet, AdSlot adSlot) {
        if (!IlO(eo)) {
            return;
        }
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.MY(new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oet, zLG.EO(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(oet, null, -1, eo), new DmF(eo.zPa(), eo.vCE())));
    }

    public static void IlO(final EO eo, final com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.IlO ilO) {
        AdSlot adSlot;
        if ((eo.vCE() > 0 || eo.hp()) && eo.cL() != -2) {
            if (eo.cL() != 1) {
                eo.Cc(6000);
                eo.vCE(6000);
                eo.Bc(6000);
                boolean z = eo.Cc("material_meta") != null && (eo.Cc("material_meta") instanceof oeT);
                boolean z2 = eo.Cc("ad_slot") != null && (eo.Cc("ad_slot") instanceof AdSlot);
                oeT oet = null;
                if (z && z2) {
                    oet = (oeT) eo.Cc("material_meta");
                    adSlot = (AdSlot) eo.Cc("ad_slot");
                    MY(eo, oet, adSlot);
                } else {
                    adSlot = null;
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                final oeT oet2 = oet;
                final AdSlot adSlot2 = adSlot;
                final com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.IlO ilO2 = new com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.IlO() { // from class: com.bytedance.sdk.openadsdk.core.rp.Cc.IlO.1
                    public void IlO(EO eo2, int i) {
                        com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.IlO ilO3 = ilO;
                        if (ilO3 != null) {
                            ilO3.IlO(eo2, i);
                        }
                        if (oet2 == null || adSlot2 == null) {
                            return;
                        }
                        IlO.MY(eo, oet2, adSlot2, SystemClock.elapsedRealtime() - jElapsedRealtime);
                    }

                    public void MY(EO eo2, int i) {
                        AdSlot adSlot3;
                        com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.IlO ilO3 = ilO;
                        if (ilO3 != null) {
                            ilO3.IlO(eo2, i);
                        }
                        oeT oet3 = oet2;
                        if (oet3 != null && (adSlot3 = adSlot2) != null) {
                            IlO.EO(eo, oet3, adSlot3);
                        }
                        eo.cl();
                    }

                    public void IlO(EO eo2, int i, String str) {
                        com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.IlO ilO3 = ilO;
                        if (ilO3 != null) {
                            ilO3.IlO(eo2, i, str);
                        }
                        if (oet2 == null || adSlot2 == null) {
                            return;
                        }
                        IlO.MY(eo, oet2, adSlot2, SystemClock.elapsedRealtime() - jElapsedRealtime, i, str);
                    }
                };
                if (!IlO(eo.zPa())) {
                    if (ilO != null) {
                        ilO.IlO(eo, 404, "unexpected url: " + eo.zPa());
                    }
                    MY(eo, oet, adSlot, SystemClock.elapsedRealtime() - jElapsedRealtime, -1, "video url is invalid");
                    return;
                }
                lEW lew = new lEW("VideoPreload") { // from class: com.bytedance.sdk.openadsdk.core.rp.Cc.IlO.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            IlO.IlO.IlO(cl.IlO(), eo, ilO2);
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                    }
                };
                if (mmj.vCE()) {
                    mmj.MY(lew);
                    return;
                } else {
                    lew.run();
                    return;
                }
            }
        }
        if (ilO != null) {
            ilO.IlO(eo, 100);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void MY(EO eo, oeT oet, AdSlot adSlot, long j, int i, String str) {
        if (IlO(eo)) {
            String strEO = zLG.EO(adSlot.getDurationSlotType());
            JSONObject jSONObjectIlO = com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(oet, null, -1, eo);
            NV nv = new NV();
            nv.IlO(eo.zPa());
            nv.IlO(eo.vCE());
            nv.MY(j);
            nv.IlO(i);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            nv.MY(str);
            nv.EO("");
            com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oet, strEO, jSONObjectIlO, nv));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void MY(EO eo, oeT oet, AdSlot adSlot, long j) {
        if (IlO(eo)) {
            String strEO = zLG.EO(adSlot.getDurationSlotType());
            JSONObject jSONObjectIlO = com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(oet, null, -1, eo);
            rp rpVar = new rp();
            rpVar.IlO(eo.zPa());
            rpVar.IlO(eo.vCE());
            rpVar.MY(j);
            if (eo.oeT() == 1) {
                rpVar.EO(1L);
            } else {
                rpVar.EO(0L);
            }
            com.bytedance.sdk.openadsdk.ea.EO.IlO("load_video_success", new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oet, strEO, jSONObjectIlO, rpVar));
        }
    }

    public static boolean IlO(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            str = "http:" + str.substring(3);
        } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
            str = "https:" + str.substring(4);
        }
        return Bc.EO(str) != null;
    }
}
