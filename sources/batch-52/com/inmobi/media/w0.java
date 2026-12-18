package com.inmobi.media;

import com.inmobi.ads.core.Trackers;
import com.inmobi.ads.core.TrackingInfo;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class w0 {
    public static U5 a() {
        return new U5().a(new ub("ads", x0.class), new v6(new r0(), h.class)).a(new ub("trackingInfo", h.class), new v6(new s0(), TrackingInfo.class)).a(new ub("trackers", TrackingInfo.class), new v6(new t0(), Trackers.class)).a(new ub("url", Trackers.class), new v6(new u0(), String.class)).a(new ub("imExts", Trackers.class), new v6(new v0(), String.class));
    }

    public static x0 a(JSONObject jSONObject, long j, String str, String str2, f5 f5Var) {
        h hVar;
        wh.p.g(jSONObject, "adContent");
        wh.p.g(str2, "requestId");
        try {
            long jOptLong = jSONObject.optLong("expiry", -1L);
            long millis = jOptLong > 0 ? TimeUnit.SECONDS.toMillis(jOptLong) : -1L;
            JSONArray jSONArray = jSONObject.getJSONArray("ads");
            if (jSONArray.length() == 0) {
                if (f5Var != null) {
                    String strA = x0.a();
                    wh.p.f(strA, "access$getTAG$cp(...)");
                    ((g5) f5Var).b(strA, "no ads");
                }
                return null;
            }
            x0 x0Var = (x0) a().a(jSONObject, x0.class);
            if (f5Var != null) {
                String strA2 = x0.a();
                wh.p.f(strA2, "access$getTAG$cp(...)");
                ((g5) f5Var).a(strA2, "adSet parsing success");
            }
            if (x0Var == null || x0Var.c().length() <= 0) {
                return null;
            }
            x0.a(x0Var, j);
            x0.b(x0Var, str2);
            x0.a(x0Var, str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                Iterator it = x0Var.f().iterator();
                int i2 = 0;
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            jh.s.q();
                        }
                        h hVar2 = (h) next;
                        if (wh.p.b(jSONObject2.optString("impressionId"), hVar2.s())) {
                            try {
                                if (f5Var != null) {
                                    String strA3 = x0.a();
                                    wh.p.f(strA3, "access$getTAG$cp(...)");
                                    ((g5) f5Var).a(strA3, "inflating ad at index - " + i2);
                                }
                                String str3 = J.a;
                                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                                wh.p.f(jSONObject3, "getJSONObject(...)");
                                J.a(hVar2, jSONObject3, str, millis, f5Var);
                            } catch (Exception e) {
                                if (f5Var != null) {
                                    String strA4 = x0.a();
                                    wh.p.f(strA4, "access$getTAG$cp(...)");
                                    ((g5) f5Var).a(strA4, "Error inflating ad", e);
                                }
                                w5 w5Var = w5.a;
                                d2 d2Var = new d2(e);
                                wh.p.g(d2Var, "event");
                                w5.d.a(d2Var);
                                hVar = hVar2;
                            }
                        } else {
                            i2 = i3;
                        }
                    }
                    hVar = null;
                    break;
                }
                if (hVar != null) {
                    if (f5Var != null) {
                        String strA5 = x0.a();
                        wh.p.f(strA5, "access$getTAG$cp(...)");
                        ((g5) f5Var).b(strA5, "removing invalid ad  at index - " + jh.b0.a0(x0Var.f(), hVar));
                    }
                    wh.w.a(x0Var.f()).remove(hVar);
                }
            }
            if (x0Var.f().isEmpty()) {
                return null;
            }
            return x0Var;
        } catch (JSONException e2) {
            if (f5Var == null) {
                return null;
            }
            String strA6 = x0.a();
            wh.p.f(strA6, "access$getTAG$cp(...)");
            ((g5) f5Var).a(strA6, "Exception while inflating AdSet", e2);
            return null;
        }
    }
}
