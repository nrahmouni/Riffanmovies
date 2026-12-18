package sg.bigo.ads.core.d.a;

import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a {
    public int a = 10;
    public int b = 900000;
    public final HashMap<String, C0036a> c;

    /* JADX INFO: renamed from: sg.bigo.ads.core.d.a.a$a, reason: collision with other inner class name */
    public static class C0036a {
        public String a;
        public boolean b;
        public boolean c;
        public int d;

        public static C0036a a(String str) {
            C0036a c0036a = new C0036a();
            c0036a.a = str;
            c0036a.b = true;
            c0036a.c = true;
            c0036a.d = 86400000;
            return c0036a;
        }

        public final void a(JSONObject jSONObject) {
            if (jSONObject == null) {
                sg.bigo.ads.common.t.a.a(0, "Stats", "eventConfig is null.");
                return;
            }
            this.a = jSONObject.optString("event_id");
            this.b = jSONObject.optInt("status") == 1;
            this.c = jSONObject.optInt("delay") == 1;
            int iOptInt = jSONObject.optInt("expired") * 1000;
            this.d = iOptInt;
            if (iOptInt == 0) {
                this.d = 86400000;
            }
        }
    }

    public a() {
        HashMap<String, C0036a> map = new HashMap<>();
        this.c = map;
        b();
        map.put("06002002", C0036a.a("06002002"));
        map.put("06002007", C0036a.a("06002007"));
    }

    private void b() {
        this.a = 10;
        this.b = 900000;
        this.c.clear();
    }

    public final int a() {
        return Math.round(this.a * 0.8f);
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            b();
            return;
        }
        this.a = jSONObject.optInt("delay_num", 10);
        int iOptInt = jSONObject.optInt("delay_interval") * 1000;
        this.b = iOptInt;
        if (iOptInt == 0) {
            this.b = 900000;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("event_config");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            C0036a c0036a = new C0036a();
            c0036a.a(jSONArrayOptJSONArray.optJSONObject(i));
            if (q.b((CharSequence) c0036a.a)) {
                this.c.put(c0036a.a, c0036a);
            }
        }
    }

    public final boolean a(String str) {
        C0036a c0036a = this.c.get(str);
        if (c0036a == null) {
            return false;
        }
        return c0036a.b;
    }
}
