package sg.bigo.ads.controller.c;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class d extends b implements sg.bigo.ads.api.core.i {

    @Nullable
    public sg.bigo.ads.api.core.i.b D;

    @NonNull
    public final sg.bigo.ads.api.core.i.a E;
    private boolean F;
    private boolean G;

    public d(long j, @NonNull sg.bigo.ads.api.core.h hVar, @NonNull sg.bigo.ads.api.a.l lVar, @NonNull JSONObject jSONObject) {
        super(j, hVar, lVar, jSONObject);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("display");
        if (jSONObjectOptJSONObject != null) {
            this.D = new h(jSONObjectOptJSONObject);
        }
        this.E = new e(jSONObject);
    }

    public final boolean aA() {
        return this.G;
    }

    public final boolean au() {
        return a(32);
    }

    @Nullable
    public final sg.bigo.ads.api.core.i.b av() {
        return this.D;
    }

    @NonNull
    public final sg.bigo.ads.api.core.i.a aw() {
        return this.E;
    }

    public final void ax() {
        this.F = true;
    }

    public final boolean ay() {
        return this.F;
    }

    public final void az() {
        this.G = true;
    }
}
