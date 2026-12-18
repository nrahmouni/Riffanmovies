package com.unity3d.mediation.adapters.levelplay;

import com.ironsource.mediationsdk.adunit.adapter.BaseRewardedVideo;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.x7;
import com.unity3d.mediation.adapters.levelplay.LevelPlayBaseAdapter;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class LevelPlayBaseRewardedVideo<NetworkAdapter extends LevelPlayBaseAdapter> extends BaseRewardedVideo<NetworkAdapter> implements x7 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LevelPlayBaseRewardedVideo(NetworkSettings networkSettings) {
        super(networkSettings);
        p.g(networkSettings, "networkSettings");
    }

    public void collectBiddingData(AdData adData, BiddingDataCallback biddingDataCallback) {
        p.g(biddingDataCallback, "biddingDataCallback");
    }

    public final String getDynamicUserId() {
        return com.ironsource.mediationsdk.p.j().i();
    }
}
