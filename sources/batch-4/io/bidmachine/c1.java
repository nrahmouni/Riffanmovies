package io.bidmachine;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.openrtb.Response;
import io.bidmachine.models.AuctionResult;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingAd;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AuctionResultImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c1 implements AuctionResult {

    @Nullable
    private final String[] adDomains;

    @Nullable
    private final String cid;

    @Nullable
    private final CreativeFormat creativeFormat;

    @NonNull
    private final String creativeId;

    @NonNull
    private final Map<String, String> customParams;

    @Nullable
    private final String deal;

    @Nullable
    private final String demandSource;

    @NonNull
    private final String id;

    @NonNull
    private final String networkKey;

    @NonNull
    private final Map<String, String> networkParams;
    private final double price;

    @NonNull
    private Map<String, String> createCustomParams(@Nullable AdExtension adExtension) {
        HashMap map = new HashMap();
        if (adExtension != null) {
            try {
                map.putAll(adExtension.getCustomParamsMap());
            } catch (Exception unused) {
            }
        }
        return map;
    }

    @NonNull
    @VisibleForTesting
    public Map<String, String> createClientParams(@Nullable HeaderBiddingAd headerBiddingAd) {
        Map clientParamsMap;
        HashMap map = new HashMap();
        if (headerBiddingAd != null && (clientParamsMap = headerBiddingAd.getClientParamsMap()) != null) {
            map.putAll(clientParamsMap);
        }
        return map;
    }

    @Nullable
    public String[] getAdDomains() {
        return this.adDomains;
    }

    @Nullable
    public String getCid() {
        return this.cid;
    }

    @Nullable
    public CreativeFormat getCreativeFormat() {
        return this.creativeFormat;
    }

    @NonNull
    public String getCreativeId() {
        return this.creativeId;
    }

    @NonNull
    public Map<String, String> getCustomParams() {
        return this.customParams;
    }

    @Nullable
    public String getDeal() {
        return this.deal;
    }

    @Nullable
    public String getDemandSource() {
        return this.demandSource;
    }

    @NonNull
    public String getId() {
        return this.id;
    }

    @NonNull
    public String getNetworkKey() {
        return this.networkKey;
    }

    @NonNull
    public Map<String, String> getNetworkParams() {
        return this.networkParams;
    }

    public double getPrice() {
        return this.price;
    }

    @NonNull
    public String toString() {
        return "id=" + this.id + ", demandSource=" + this.demandSource + ", price=" + this.price + ", creativeId=" + this.creativeId + ", cid=" + this.cid;
    }

    public c1(@NonNull AdsType adsType, @NonNull Response.Seatbid seatbid, @NonNull Response.Seatbid.Bid bid, @NonNull Ad ad, @NonNull NetworkAdapter networkAdapter, @Nullable AdExtension adExtension) {
        this.id = bid.getId();
        this.demandSource = seatbid.getSeat();
        this.price = bid.getPrice();
        this.deal = bid.getDeal();
        this.creativeId = ad.getId();
        this.cid = bid.getCid();
        if (ad.getAdomainCount() > 0) {
            this.adDomains = (String[]) ad.getAdomainList().toArray(new String[0]);
        } else {
            this.adDomains = null;
        }
        this.customParams = createCustomParams(adExtension);
        this.networkKey = networkAdapter.getKey();
        this.networkParams = createClientParams(adsType.obtainHeaderBiddingAd(ad));
        this.creativeFormat = identifyCreativeFormat(ad);
    }

    @Nullable
    @VisibleForTesting
    public static CreativeFormat identifyCreativeFormat(@NonNull Ad ad) {
        if (ad.hasDisplay()) {
            Ad.Display display = ad.getDisplay();
            if (!display.hasBanner() && TextUtils.isEmpty(display.getAdm())) {
                if (display.hasNative()) {
                    return CreativeFormat.Native;
                }
                return null;
            }
            return CreativeFormat.Banner;
        }
        if (ad.hasVideo()) {
            return CreativeFormat.Video;
        }
        return null;
    }
}
