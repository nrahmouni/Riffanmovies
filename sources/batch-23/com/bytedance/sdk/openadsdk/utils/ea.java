package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ea implements com.bytedance.sdk.openadsdk.oem.IlO {
    private static boolean EO;
    private static final ea IlO = new ea();
    private static com.bytedance.sdk.openadsdk.component.reward.IlO.IlO MY;

    public static void IlO(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        com.bytedance.sdk.openadsdk.core.model.tl tlVarIWr = ilO.MY.IWr();
        if (tlVarIWr == null || !tlVarIWr.Bc()) {
            return;
        }
        MY = ilO;
        IPMiBroadcastReceiver iPMiBroadcastReceiverIlO = IPMiBroadcastReceiver.IlO(ilO.gQ);
        if (iPMiBroadcastReceiverIlO != null) {
            iPMiBroadcastReceiverIlO.IlO(IlO);
        }
    }

    public static void MY() {
        EO = true;
    }

    public static void IlO() {
        if (MY == null) {
            return;
        }
        MY = null;
        IPMiBroadcastReceiver iPMiBroadcastReceiverIlO = IPMiBroadcastReceiver.IlO(com.bytedance.sdk.openadsdk.core.cl.IlO());
        if (iPMiBroadcastReceiverIlO != null) {
            iPMiBroadcastReceiverIlO.IlO();
        }
        EO = false;
    }

    public void IlO(String str, final int i) {
        com.bytedance.sdk.openadsdk.core.model.tV tVVarVH;
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = MY;
        if (ilO == null || (tVVarVH = ilO.MY.VH()) == null) {
            return;
        }
        String strEO = tVVarVH.EO();
        if (TextUtils.isEmpty(strEO) || !strEO.equals(str)) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.ea.1
            @Override // java.lang.Runnable
            public void run() {
                int i2;
                boolean z;
                if (ea.MY != null && (i2 = i) > 0 && i2 <= 5) {
                    boolean z2 = true;
                    if (i2 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ea.EO) {
                        ea.MY.ssS.tV();
                        HashMap map = new HashMap();
                        map.put("click_scence", 4);
                        com.bytedance.sdk.openadsdk.tV.EO.IlO("click", ea.MY.MY, new com.bytedance.sdk.openadsdk.core.model.NV.IlO().IlO(), ea.MY.Cc, true, map, 1);
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        ea.IlO();
                    }
                }
            }
        });
    }
}
