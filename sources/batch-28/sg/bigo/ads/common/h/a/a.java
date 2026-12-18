package sg.bigo.ads.common.h.a;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a {
    public int a = 3;
    public int b = 20;
    public int c = 40;
    public long d = 432000000L;

    public a() {
        c();
    }

    private void c() {
        this.a = 3;
        this.b = 20;
        this.c = 40;
        this.d = 432000000L;
    }

    public final int a() {
        int i = this.b;
        if (i == 0) {
            return Integer.MAX_VALUE;
        }
        return i;
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            c();
            return;
        }
        this.a = jSONObject.optInt("download_parallel_num", 3);
        int iOptInt = jSONObject.optInt("num", 20);
        this.b = iOptInt;
        this.c = iOptInt * 2;
        long jOptInt = ((long) jSONObject.optInt("valid_period")) * 1000;
        if (jOptInt == 0) {
            jOptInt = 432000000;
        }
        this.d = jOptInt;
    }

    public final boolean b() {
        return this.a <= 0;
    }
}
