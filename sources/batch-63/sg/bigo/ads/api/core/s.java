package sg.bigo.ads.api.core;

import android.os.Parcel;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class s implements sg.bigo.ads.api.a.n {
    private int a = 0;
    private long b = 5000L;
    private long c = 21600000L;

    public final void a(@NonNull Parcel parcel) {
        parcel.writeString(this.a + "," + this.b + "," + this.c);
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.a = jSONObject.optInt("duration_on", 0);
            this.b = jSONObject.optLong("duration_valid_interval", 5000L);
            this.c = jSONObject.optLong("suspend_limit", 21600000L);
        }
    }

    public final boolean a() {
        return this.a == 1;
    }

    public final long b() {
        return this.b;
    }

    public final void b(@NonNull Parcel parcel) {
        if (parcel.dataAvail() > 0) {
            String string = parcel.readString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            String[] strArrSplit = string.split(",");
            if (strArrSplit.length >= 3) {
                this.a = sg.bigo.ads.common.utils.q.a(strArrSplit[0], 0);
                this.b = sg.bigo.ads.common.utils.q.a(strArrSplit[1], 5000L);
                this.c = sg.bigo.ads.common.utils.q.a(strArrSplit[2], 21600000L);
            }
        }
    }

    public final long c() {
        return this.c;
    }
}
