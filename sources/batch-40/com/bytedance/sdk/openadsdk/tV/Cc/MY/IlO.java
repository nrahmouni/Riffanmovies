package com.bytedance.sdk.openadsdk.tV.Cc.MY;

import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.EO;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class IlO<T extends EO> {
    private boolean Cc = false;
    private JSONObject EO;
    private oeT IlO;
    private String MY;
    private T tV;

    public oeT IlO() {
        return this.IlO;
    }

    public boolean Cc() {
        return this.Cc;
    }

    public JSONObject EO() {
        if (this.EO == null) {
            this.EO = new JSONObject();
        }
        return this.EO;
    }

    public void IlO(boolean z) {
        this.Cc = z;
    }

    public String MY() {
        return this.MY;
    }

    public T tV() {
        return this.tV;
    }

    public IlO(oeT oet, String str, JSONObject jSONObject, T t) {
        this.IlO = oet;
        this.MY = str;
        this.EO = jSONObject;
        this.tV = t;
    }
}
