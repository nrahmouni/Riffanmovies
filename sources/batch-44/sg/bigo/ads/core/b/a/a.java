package sg.bigo.ads.core.b.a;

import io.bidmachine.media3.database.VersionTable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a {
    public int a = 10;
    public int b = 900000;
    public int c = 259200000;

    public a() {
        b();
    }

    private void b() {
        this.a = 10;
        this.b = 900000;
        this.c = 259200000;
    }

    public final int a() {
        return Math.round(this.a * 0.8f);
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            b();
            return;
        }
        this.a = jSONObject.optInt("num", 10);
        int iOptInt = jSONObject.optInt("interval") * VersionTable.FEATURE_EXTERNAL;
        this.b = iOptInt;
        if (iOptInt == 0) {
            this.b = 900000;
        }
        this.c = jSONObject.optInt("expired") * VersionTable.FEATURE_EXTERNAL;
    }
}
