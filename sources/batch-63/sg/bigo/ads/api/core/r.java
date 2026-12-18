package sg.bigo.ads.api.core;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class r {
    public boolean a = false;
    private String b = kf.b.ANONYMOUS_REGION_ID;
    private int c = 0;
    private int d = 0;

    public r() {
        a();
    }

    private void a() {
        this.a = false;
        this.b = kf.b.ANONYMOUS_REGION_ID;
        this.c = 3;
        this.d = 20000;
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            a();
            return;
        }
        this.a = true;
        this.b = jSONObject.optString("http_succ_code");
        this.c = jSONObject.optInt("retry_cnt", 3);
        int iOptInt = jSONObject.optInt("retry_interval") * 1000;
        this.d = iOptInt;
        if (iOptInt < 20000) {
            this.d = 20000;
        }
    }

    public final boolean a(int i) {
        if (i >= 100) {
            return this.b.contains(String.valueOf(i));
        }
        return false;
    }

    public final boolean a(long j2, long j4) {
        return j2 + ((long) this.d) < j4;
    }

    public final boolean b(int i) {
        return i < this.c;
    }
}
