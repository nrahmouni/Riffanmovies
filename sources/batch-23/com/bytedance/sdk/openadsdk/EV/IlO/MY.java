package com.bytedance.sdk.openadsdk.EV.IlO;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.IlO.cl;
import com.bytedance.sdk.openadsdk.core.vSq;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class MY extends com.bytedance.sdk.component.IlO.tV<JSONObject, JSONObject> {
    private final WeakReference<vSq> IlO;

    public static void IlO(cl clVar, final vSq vsq) {
        clVar.IlO("interstitial_webview_close", new com.bytedance.sdk.component.IlO.tV.MY() { // from class: com.bytedance.sdk.openadsdk.EV.IlO.MY.1
            @Override // com.bytedance.sdk.component.IlO.tV.MY
            public com.bytedance.sdk.component.IlO.tV IlO() {
                return new MY(vsq);
            }
        });
    }

    public MY(vSq vsq) {
        this.IlO = new WeakReference<>(vsq);
    }

    @Override // com.bytedance.sdk.component.IlO.tV
    public void IlO(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.IlO.vCE vce) throws Exception {
        com.bytedance.sdk.openadsdk.core.DmF.MY().es();
        vSq vsq = this.IlO.get();
        if (vsq == null) {
            EO();
        } else {
            vsq.lEW();
        }
    }
}
