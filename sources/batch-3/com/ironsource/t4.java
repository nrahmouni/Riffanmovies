package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface t4 {

    public static final class a implements t4 {
        private final JSONObject a;

        public a() {
            this(null, 1, null);
        }

        public a(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        public /* synthetic */ a(JSONObject jSONObject, int i, wh.i iVar) {
            this((i & 1) != 0 ? IronSourceVideoBridge.jsonObjectInit() : jSONObject);
        }

        @Override // com.ironsource.t4
        public com.ironsource.mediationsdk.demandOnly.p a(String str) {
            wh.p.g(str, "instanceId");
            JSONObject jSONObject = this.a;
            JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject(str) : null;
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("plumbus") : null;
            return strOptString != null ? new com.ironsource.mediationsdk.demandOnly.p.a(strOptString) : new com.ironsource.mediationsdk.demandOnly.p.b();
        }
    }

    com.ironsource.mediationsdk.demandOnly.p a(String str);
}
