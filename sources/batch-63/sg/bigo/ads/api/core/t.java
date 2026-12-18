package sg.bigo.ads.api.core;

import android.os.Parcel;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class t implements sg.bigo.ads.api.a.o {
    private int a = 0;

    public final void a(@NonNull Parcel parcel) {
        parcel.writeString(String.valueOf(this.a));
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.a = jSONObject.optInt("ll_on", 0);
        }
    }

    public final void b(@NonNull Parcel parcel) {
        if (parcel.dataAvail() > 0) {
            String string = parcel.readString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            String[] strArrSplit = string.split(",");
            if (strArrSplit.length > 0) {
                this.a = sg.bigo.ads.common.utils.q.a(strArrSplit[0], 0);
            }
        }
    }
}
