package com.bytedance.sdk.openadsdk.ea.MY;

import com.bytedance.sdk.component.lEW.EO;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.ea.IlO.tV;
import com.bytedance.sdk.openadsdk.ea.MY;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO implements EO {
    public void IlO(final com.bytedance.sdk.component.lEW.MY.IlO ilO) {
        com.bytedance.sdk.openadsdk.ea.EO.IlO();
        com.bytedance.sdk.openadsdk.ea.EO.IlO("stats_sdk_thread_num", false, new MY() { // from class: com.bytedance.sdk.openadsdk.ea.MY.IlO.1
            public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                com.bytedance.sdk.component.lEW.MY.IlO ilO2;
                if (!cl.tV().KC() || (ilO2 = ilO) == null || ilO2.IlO() == null) {
                    return null;
                }
                return tV.MY().IlO("stats_sdk_thread_num").MY(ilO.IlO().toString());
            }
        });
    }
}
