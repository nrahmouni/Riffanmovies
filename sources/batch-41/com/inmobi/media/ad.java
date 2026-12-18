package com.inmobi.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ad {
    public static final List h = jh.s.k(new String[]{"image/jpeg", "image/png", "image/jpg"});
    public final int a;
    public final int b;
    public final String d;
    public boolean g;
    public String c = null;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();

    public final ArrayList a(int i) {
        ArrayList arrayList = new ArrayList();
        for (Zc zc : this.e) {
            if (zc.a == i) {
                arrayList.add(zc);
            }
        }
        return arrayList;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.d;
            if (str != null) {
                jSONObject.put("id", str);
            }
            jSONObject.put("width", this.a);
            jSONObject.put("height", this.b);
            jSONObject.put("clickThroughUrl", this.c);
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                jSONArray.put(((Zc) it.next()).toString());
            }
            jSONObject.put("resources", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = this.f.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(((u8) it2.next()).toString());
            }
            jSONObject.put("trackers", jSONArray2);
            String string = jSONObject.toString();
            wh.p.f(string, "toString(...)");
            return string;
        } catch (JSONException e) {
            wh.p.f("ad", "TAG");
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
            return "";
        }
    }

    public ad(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.d = str;
    }

    public final ArrayList a(String str) {
        wh.p.g(str, "trackerEventType");
        ArrayList arrayList = new ArrayList();
        for (u8 u8Var : this.f) {
            if (wh.p.b(u8Var.b, str)) {
                arrayList.add(u8Var);
            }
        }
        return arrayList;
    }
}
