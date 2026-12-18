package com.bytedance.sdk.openadsdk.core.EV.MY;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class MY extends EO implements Comparable<MY> {
    private final float IlO;

    public static class IlO {
        private final String IlO;
        private final float MY;
        private EO.EnumC0012EO EO = EO.EnumC0012EO.TRACKING_URL;
        private boolean tV = false;

        public MY IlO() {
            return new MY(this.MY, this.IlO, this.EO, Boolean.valueOf(this.tV));
        }

        public IlO(String str, float f) {
            this.IlO = str;
            this.MY = f;
        }
    }

    public boolean IlO(float f) {
        return this.IlO <= f && !Cc();
    }

    private MY(float f, String str, EO.EnumC0012EO enumC0012EO, Boolean bool) {
        super(str, enumC0012EO, bool);
        this.IlO = f;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public int compareTo(MY my) {
        if (my == null) {
            return 1;
        }
        float f = this.IlO;
        float f2 = my.IlO;
        if (f > f2) {
            return 1;
        }
        return f < f2 ? -1 : 0;
    }

    public JSONObject MY() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", EO());
        jSONObject.put("trackingFraction", this.IlO);
        return jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.EV.MY.EO
    public void k_() {
        super.k_();
    }
}
