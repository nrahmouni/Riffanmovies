package com.bytedance.sdk.openadsdk.utils;

import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class oeT {
    public static final String[] EO = {"api16-access-ttp.tiktokpangle.us", "api16-access-ttp-b.tiktokpangle.us", "api16-access-ttp.tiktokpangle-b.us", "api16-access-ttp-b.tiktokpangle-b.us"};
    public static int IlO = Integer.MIN_VALUE;
    public static int MY = Integer.MIN_VALUE;

    public static String IlO() {
        if (IlO == Integer.MIN_VALUE) {
            IlO = com.bytedance.sdk.openadsdk.core.DmF.Cc();
        }
        if (IlO < 0) {
            IlO = 0;
        }
        String[] strArr = EO;
        try {
            return strArr[IlO % strArr.length];
        } catch (Throwable unused) {
            return strArr[0];
        }
    }

    public static synchronized void MY() {
        if (MY == 0) {
            return;
        }
        MY = 0;
        com.bytedance.sdk.openadsdk.core.DmF.MY(0);
    }

    public static synchronized void IlO(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        while (true) {
            try {
                String[] strArr = EO;
                if (i >= strArr.length) {
                    break;
                }
                if (str.contains(strArr[i])) {
                    int i2 = IlO + 1;
                    IlO = i2;
                    com.bytedance.sdk.openadsdk.core.DmF.IlO(i2);
                    break;
                }
                i++;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        if (str.contains("/api/ad/union/sdk/settings/") || str.contains("/api/ad/union/sdk/strategies/adn")) {
            if (MY == Integer.MIN_VALUE) {
                MY = com.bytedance.sdk.openadsdk.core.DmF.vCE();
            }
            int i3 = MY + 1;
            MY = i3;
            if (i3 >= 3) {
                final String strVSq = com.bytedance.sdk.openadsdk.core.settings.hp.aP().vSq();
                final int i4 = MY;
                com.bytedance.sdk.openadsdk.core.settings.hp.aP().BES();
                MY = 0;
                com.bytedance.sdk.openadsdk.ea.EO.IlO();
                com.bytedance.sdk.openadsdk.ea.EO.IlO("clear_domain", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.utils.oeT.1
                    public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("domain", strVSq);
                            jSONObject.put("times", i4);
                        } catch (Exception unused) {
                        }
                        return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("clear_domain").MY(jSONObject.toString());
                    }
                });
            }
            com.bytedance.sdk.openadsdk.core.DmF.MY(MY);
        }
    }

    public static void IlO(com.bytedance.sdk.component.DmF.vCE vce, String str) {
        HashMap map = new HashMap();
        map.put("Referer", "https://www.pangleglobal.com/");
        vce.IlO(str, map);
    }
}
