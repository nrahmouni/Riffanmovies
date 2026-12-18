package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.Nullable;
import io.bidmachine.protobuf.Waterfall;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class InternalAdLoadData {

    @Nullable
    private final String adResponse;

    @Nullable
    private final Waterfall.Result.EstimatedPrice price;

    @Nullable
    public String getAdResponse() {
        return this.adResponse;
    }

    @Nullable
    public Waterfall.Result.EstimatedPrice getPrice() {
        return this.price;
    }

    public InternalAdLoadData(@Nullable Waterfall.Result.EstimatedPrice estimatedPrice, @Nullable String str) {
        this.price = estimatedPrice;
        this.adResponse = str;
    }
}
