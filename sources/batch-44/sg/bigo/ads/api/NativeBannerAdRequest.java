package sg.bigo.ads.api;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class NativeBannerAdRequest extends BannerAdRequest {

    public static class Builder extends c<Builder, NativeBannerAdRequest> {
        private List<AdSize> mAdSizes;

        /* JADX INFO: renamed from: createAdRequest, reason: from bridge method before code generation */
        public NativeBannerAdRequest m179createAdRequest() {
            return new NativeBannerAdRequest(((c) this).mSlotId, this.mAdSizes);
        }

        public Builder withAdSizes(AdSize... adSizeArr) {
            this.mAdSizes = Arrays.asList(adSizeArr);
            return this;
        }
    }

    public NativeBannerAdRequest(String str, List<AdSize> list) {
        super(str, list, null);
    }

    public final int c() {
        return 0;
    }
}
