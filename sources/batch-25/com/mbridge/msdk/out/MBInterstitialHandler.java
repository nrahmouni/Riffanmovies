package com.mbridge.msdk.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.t0;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class MBInterstitialHandler {
    private com.mbridge.msdk.interstitial.controller.a mController;
    private String unitId;

    public String getCreativeIdWithUnitId() {
        com.mbridge.msdk.interstitial.controller.a aVar = this.mController;
        return aVar != null ? aVar.a() : "";
    }

    public String getRequestId() {
        com.mbridge.msdk.interstitial.controller.a aVar = this.mController;
        return aVar != null ? aVar.b() : "";
    }

    public void preload() {
        try {
            com.mbridge.msdk.interstitial.controller.a aVar = this.mController;
            if (aVar != null) {
                aVar.f();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setInterstitialListener(InterstitialListener interstitialListener) {
        try {
            com.mbridge.msdk.interstitial.controller.a aVar = this.mController;
            if (aVar != null) {
                aVar.a(interstitialListener);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void show() {
        try {
            this.mController.j();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public MBInterstitialHandler(Context context, Map<String, Object> map) {
        if (this.mController == null) {
            this.mController = new com.mbridge.msdk.interstitial.controller.a();
        }
        if (map != null && map.containsKey("unit_id")) {
            String str = (String) map.get("unit_id");
            this.unitId = str;
            if (!TextUtils.isEmpty(str)) {
                String strE = t0.e(str);
                if (!TextUtils.isEmpty(strE)) {
                    t0.b(str, strE);
                }
            }
        }
        this.mController.a(context, map);
        if (c.m().d() == null && context != null) {
            c.m().b(context);
        }
    }
}
