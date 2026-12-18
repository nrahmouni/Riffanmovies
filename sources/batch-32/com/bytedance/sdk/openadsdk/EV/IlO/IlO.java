package com.bytedance.sdk.openadsdk.EV.IlO;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.IlO.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.vSq;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class IlO extends com.bytedance.sdk.component.IlO.tV<JSONObject, JSONObject> {
    private final WeakReference<vSq> IlO;

    public IlO(vSq vsq) {
        this.IlO = new WeakReference<>(vsq);
    }

    public static void IlO(cl clVar, final vSq vsq) {
        clVar.IlO("getNetworkData", new com.bytedance.sdk.component.IlO.tV.MY() { // from class: com.bytedance.sdk.openadsdk.EV.IlO.IlO.1
            public com.bytedance.sdk.component.IlO.tV IlO() {
                return new IlO(vsq);
            }
        });
    }

    public void IlO(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.IlO.vCE vce) throws Exception {
        vSq vsq = this.IlO.get();
        if (vsq == null) {
            EO();
        } else {
            vsq.IlO(jSONObject, new com.bytedance.sdk.openadsdk.rp.tV() { // from class: com.bytedance.sdk.openadsdk.EV.IlO.IlO.2
                public void IlO(boolean z, List<oeT> list) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        if (!z) {
                            IlO.this.IlO(jSONObject2);
                        } else {
                            jSONObject2.put("creatives", vSq.MY(list));
                            IlO.this.IlO(jSONObject2);
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}
