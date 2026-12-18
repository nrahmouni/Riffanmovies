package com.bytedance.sdk.openadsdk.core.NV.Cc;

import com.bytedance.adsdk.ugeno.core.zPa;
import com.bytedance.sdk.component.adexpress.MY.hp;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class IlO extends hp {
    private float EO;
    private JSONObject IlO;
    private zPa MY;
    private float tV;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.NV.Cc.IlO$IlO, reason: collision with other inner class name */
    public static class C0009IlO extends hp.IlO {
        private float EO;
        private JSONObject IlO;
        private zPa MY;
        private float tV;

        public C0009IlO MY(float f) {
            this.tV = f;
            return this;
        }

        public C0009IlO IlO(JSONObject jSONObject) {
            this.IlO = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
        public IlO IlO() {
            return new IlO(this);
        }

        public C0009IlO IlO(zPa zpa) {
            this.MY = zpa;
            return this;
        }

        public C0009IlO IlO(float f) {
            this.EO = f;
            return this;
        }
    }

    public zPa dY() {
        return this.MY;
    }

    public float oc() {
        return this.tV;
    }

    public JSONObject vSq() {
        return this.IlO;
    }

    public float wPn() {
        return this.EO;
    }

    public IlO(C0009IlO c0009IlO) {
        super(c0009IlO);
        this.IlO = c0009IlO.IlO;
        this.MY = c0009IlO.MY;
        this.EO = c0009IlO.EO;
        this.tV = c0009IlO.tV;
    }
}
