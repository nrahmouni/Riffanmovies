package sg.bigo.ads.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class BannerAdRequest extends b<BannerAdRequest> {

    @NonNull
    public final List<AdSize> h;

    public static class Builder extends c<Builder, BannerAdRequest> {
        private List<AdSize> mAdSizes;

        /* JADX INFO: renamed from: createAdRequest, reason: from bridge method before code generation */
        public BannerAdRequest m37createAdRequest() {
            return new BannerAdRequest(((c) this).mSlotId, this.mAdSizes, ((c) this).mServerBidPayload);
        }

        public Builder withAdSizes(AdSize... adSizeArr) {
            this.mAdSizes = Arrays.asList(adSizeArr);
            return this;
        }
    }

    public BannerAdRequest(String str, List<AdSize> list, String str2) {
        super(str, str2);
        this.h = new ArrayList();
        if (list != null) {
            for (AdSize adSize : list) {
                if (adSize != null) {
                    this.h.add(adSize);
                }
            }
        }
    }

    @Nullable
    public final /* synthetic */ b a() {
        BannerAdRequest bannerAdRequest = new BannerAdRequest(((b) this).a, new ArrayList(this.h), ((b) this).b);
        bannerAdRequest.a(((b) this).g.a);
        ((b) bannerAdRequest).c = ((b) this).c;
        return bannerAdRequest;
    }

    @Nullable
    public final sg.bigo.ads.api.core.d b() {
        sg.bigo.ads.api.core.d dVarB = super.b();
        if (dVarB != null) {
            return dVarB;
        }
        if (this.h.isEmpty()) {
            return new sg.bigo.ads.api.core.d(AdError.ERROR_CODE_INVALID_REQUEST, 10003, "Ad sizes cannot be empty.");
        }
        return null;
    }

    public int c() {
        return 2;
    }

    public final Map<String, Object> d() {
        HashMap map = new HashMap();
        map.put("ad_size", sg.bigo.ads.ad.banner.a.a(this.h));
        return map;
    }
}
