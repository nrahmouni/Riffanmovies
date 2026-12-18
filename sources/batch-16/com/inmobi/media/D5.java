package com.inmobi.media;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class D5 {
    public final JSONObject a;
    public final JSONArray b;
    public final z6 c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D5)) {
            return false;
        }
        D5 d5 = (D5) obj;
        return wh.p.b(this.a, d5.a) && wh.p.b(this.b, d5.b) && wh.p.b(this.c, d5.c);
    }

    public D5(JSONObject jSONObject, JSONArray jSONArray, z6 z6Var) {
        wh.p.g(jSONObject, "vitals");
        wh.p.g(jSONArray, "logs");
        wh.p.g(z6Var, "data");
        this.a = jSONObject;
        this.b = jSONArray;
        this.c = z6Var;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "IncompleteLogData(vitals=" + this.a + ", logs=" + this.b + ", data=" + this.c + ')';
    }
}
