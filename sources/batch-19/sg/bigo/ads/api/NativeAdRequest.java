package sg.bigo.ads.api;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class NativeAdRequest extends b {

    public static class Builder extends c<Builder, NativeAdRequest> {
        /* JADX INFO: renamed from: createAdRequest, reason: from bridge method before code generation */
        public NativeAdRequest m509createAdRequest() {
            return new NativeAdRequest(((c) this).mSlotId, ((c) this).mServerBidPayload);
        }
    }

    public NativeAdRequest(String str, String str2) {
        super(str, str2);
    }

    public final int c() {
        return 1;
    }

    @Nullable
    public final Map<String, Object> d() {
        return null;
    }
}
