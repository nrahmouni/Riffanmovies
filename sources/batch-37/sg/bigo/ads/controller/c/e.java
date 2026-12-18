package sg.bigo.ads.controller.c;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e implements sg.bigo.ads.api.core.i.a {
    private final boolean a;

    public e(@NonNull JSONObject jSONObject) {
        this.a = jSONObject.optInt("banner_pre_load", 0) == 1;
    }

    public final boolean a() {
        return this.a;
    }

    @NonNull
    public final String[] b() {
        return new String[0];
    }
}
