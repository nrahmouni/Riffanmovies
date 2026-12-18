package com.unity3d.ads.beta;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Map;
import kotlin.Pair;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: BannerLoadOptions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class BannerLoadOptions {
    private final String adMarkup;
    private final Pair<Integer, Integer> bannerSize;
    private final Map<String, String> extras;
    private final BannerShowListener listener;
    private final String placementId;

    /* JADX INFO: compiled from: BannerLoadOptions.kt */
    public static final class Builder {
        private String adMarkup;
        private final Pair<Integer, Integer> bannerSize;
        private Map<String, String> extras;
        private BannerShowListener listener;
        private final String placementId;

        public Builder(String str, Pair<Integer, Integer> pair) {
            p.g(str, HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID);
            p.g(pair, "bannerSize");
            this.placementId = str;
            this.bannerSize = pair;
        }

        public final BannerLoadOptions build() {
            return new BannerLoadOptions(this.placementId, this.bannerSize, this.adMarkup, this.extras, this.listener);
        }

        public final Builder withAdMarkup(String str) {
            p.g(str, "adMarkup");
            this.adMarkup = str;
            return this;
        }

        public final Builder withExtras(Map<String, String> map) {
            p.g(map, "extras");
            this.extras = map;
            return this;
        }

        public final Builder withListener(BannerShowListener bannerShowListener) {
            p.g(bannerShowListener, "listener");
            this.listener = bannerShowListener;
            return this;
        }
    }

    public BannerLoadOptions(String str, Pair<Integer, Integer> pair, String str2, Map<String, String> map, BannerShowListener bannerShowListener) {
        p.g(str, HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID);
        p.g(pair, "bannerSize");
        this.placementId = str;
        this.bannerSize = pair;
        this.adMarkup = str2;
        this.extras = map;
        this.listener = bannerShowListener;
    }

    public final String getAdMarkup() {
        return this.adMarkup;
    }

    public final Pair<Integer, Integer> getBannerSize() {
        return this.bannerSize;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final BannerShowListener getListener() {
        return this.listener;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public /* synthetic */ BannerLoadOptions(String str, Pair pair, String str2, Map map, BannerShowListener bannerShowListener, int i, i iVar) {
        this(str, pair, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : map, (i & 16) != 0 ? null : bannerShowListener);
    }
}
