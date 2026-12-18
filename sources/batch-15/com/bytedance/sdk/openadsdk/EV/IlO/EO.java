package com.bytedance.sdk.openadsdk.EV.IlO;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.IlO.cl;
import com.bytedance.sdk.openadsdk.core.vSq;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class EO extends com.bytedance.sdk.component.IlO.tV<JSONObject, JSONObject> {
    private final WeakReference<vSq> IlO;

    public static void IlO(cl clVar, final vSq vsq) {
        clVar.IlO("newClickEvent", new com.bytedance.sdk.component.IlO.tV.MY() { // from class: com.bytedance.sdk.openadsdk.EV.IlO.EO.1
            public com.bytedance.sdk.component.IlO.tV IlO() {
                return new EO(vsq);
            }
        });
    }

    public EO(vSq vsq) {
        this.IlO = new WeakReference<>(vsq);
    }

    public void IlO(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.IlO.vCE vce) throws Exception {
        vSq vsq = this.IlO.get();
        if (vsq == null) {
            EO();
        } else {
            vsq.Cc(jSONObject);
        }
    }
}
