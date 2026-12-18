package sg.bigo.ads.api;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class InterstitialAdRequest extends b {
    private int h;

    public static class Builder extends c<Builder, InterstitialAdRequest> {
        /* JADX INFO: renamed from: createAdRequest, reason: from bridge method before code generation */
        public InterstitialAdRequest m508createAdRequest() {
            return new InterstitialAdRequest(((c) this).mSlotId, ((c) this).mServerBidPayload);
        }
    }

    public InterstitialAdRequest(String str, String str2) {
        super(str, str2);
        this.h = 3;
    }

    public final boolean a(int i) {
        if (i == 3) {
            this.h = 3;
            return false;
        }
        if (i != 20) {
            return true;
        }
        this.h = 20;
        return false;
    }

    public final int c() {
        return this.h;
    }

    @Nullable
    public final Map<String, Object> d() {
        return null;
    }
}
