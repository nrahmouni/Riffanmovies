package com.bytedance.sdk.openadsdk.EV.IlO;

import com.bytedance.sdk.component.IlO.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.vSq;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class EV extends com.bytedance.sdk.component.IlO.tV<JSONObject, JSONObject> {
    private long EO;
    private WeakReference<vSq> IlO;
    private oeT MY;
    private HashSet<Integer> tV = new HashSet<>();

    public EV(vSq vsq, oeT oet) {
        this.IlO = new WeakReference<>(vsq);
        this.MY = oet;
    }

    public static void IlO(cl clVar, final vSq vsq, final oeT oet) {
        clVar.IlO("requestDelayCallback", new com.bytedance.sdk.component.IlO.tV.MY() { // from class: com.bytedance.sdk.openadsdk.EV.IlO.EV.1
            public com.bytedance.sdk.component.IlO.tV IlO() {
                return new EV(vsq, oet);
            }
        });
    }

    public void IlO(JSONObject jSONObject, com.bytedance.sdk.component.IlO.vCE vce) throws Exception {
        vSq vsq = this.IlO.get();
        if (vsq != null && jSONObject != null) {
            vsq.IlO(new com.bytedance.sdk.openadsdk.rp.MY() { // from class: com.bytedance.sdk.openadsdk.EV.IlO.EV.2
                public void IlO(int i) {
                    EV.this.tV.add(Integer.valueOf(i));
                    if (EV.this.tV.size() >= EV.this.EO) {
                        try {
                            EV.this.IlO(new JSONObject());
                            EV.this.tV.clear();
                        } catch (Exception e) {
                            e.getMessage();
                        }
                    }
                }
            });
            int iOptInt = jSONObject.optInt("delay", -1);
            if (iOptInt < 0) {
                return;
            }
            this.EO = iOptInt / 1000;
            return;
        }
        EO();
    }
}
