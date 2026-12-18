package sg.bigo.ads.controller.c;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class s implements sg.bigo.ads.api.core.o.d {
    private final boolean a;
    private final int b;
    private boolean c = false;
    private final long d;
    private final long e;
    private long f;

    public s(@NonNull JSONObject jSONObject) {
        this.a = jSONObject.optInt("play_ad_downloading", 0) == 1;
        this.b = jSONObject.optInt("play_ad_threshold", 50);
        this.d = jSONObject.optLong("play_ad_min_second", 6L) * 1000;
        this.e = jSONObject.optLong("threshold_max_second", 15L) * 1000;
    }

    public final long a() {
        return this.f;
    }

    public final void a(long j) {
        this.f = j;
    }

    public final void a(boolean z) {
        this.c = z;
    }

    public final boolean b() {
        return this.a;
    }

    @IntRange(from = 1, to = 100)
    public final int c() {
        if (!this.a) {
            return 100;
        }
        long j = this.f;
        if (j <= this.d) {
            return 100;
        }
        long j2 = this.e;
        if (j <= j2) {
            return this.b;
        }
        return j < (3 * j2) / 2 ? (int) ((((long) this.b) * j2) / j) : (this.b * 2) / 3;
    }

    public final boolean d() {
        return this.c;
    }
}
