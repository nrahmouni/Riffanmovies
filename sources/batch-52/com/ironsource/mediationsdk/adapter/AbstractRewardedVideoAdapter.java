package com.ironsource.mediationsdk.adapter;

import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import ih.s;
import java.util.Map;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class AbstractRewardedVideoAdapter<AdNetworkAdapter> extends AbstractAdUnitAdapter<AdNetworkAdapter> implements RewardedVideoAdapterInterface {
    public AbstractRewardedVideoAdapter(AdNetworkAdapter adnetworkadapter) {
        super(adnetworkadapter);
    }

    public void collectRewardedVideoBiddingData(JSONObject jSONObject, JSONObject jSONObject2, BiddingDataCallback biddingDataCallback) {
        s sVar;
        p.g(jSONObject, "config");
        p.g(biddingDataCallback, "biddingDataCallback");
        Map<String, Object> rewardedVideoBiddingData = getRewardedVideoBiddingData(jSONObject, jSONObject2);
        if (rewardedVideoBiddingData != null) {
            biddingDataCallback.onSuccess(rewardedVideoBiddingData);
            sVar = s.a;
        } else {
            sVar = null;
        }
        if (sVar == null) {
            biddingDataCallback.onFailure("bidding data map is null");
        }
    }

    public void disposeRewardedVideoAd(JSONObject jSONObject) {
    }

    public Map<String, Object> getRewardedVideoBiddingData(JSONObject jSONObject, JSONObject jSONObject2) {
        p.g(jSONObject, "config");
        return null;
    }

    public void initAndLoadRewardedVideo(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, RewardedVideoSmashListener rewardedVideoSmashListener) {
        p.g(jSONObject, "config");
        p.g(rewardedVideoSmashListener, "listener");
    }

    public void initRewardedVideoForDemandOnly(String str, String str2, JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        p.g(jSONObject, "config");
        p.g(rewardedVideoSmashListener, "listener");
    }

    public void initRewardedVideoWithCallback(String str, String str2, JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        p.g(jSONObject, "config");
        p.g(rewardedVideoSmashListener, "listener");
    }

    public boolean isRewardedVideoAvailable(JSONObject jSONObject) {
        p.g(jSONObject, "config");
        return false;
    }

    public void loadRewardedVideo(JSONObject jSONObject, JSONObject jSONObject2, RewardedVideoSmashListener rewardedVideoSmashListener) {
        p.g(jSONObject, "config");
        p.g(rewardedVideoSmashListener, "listener");
    }

    public void loadRewardedVideoForBidding(JSONObject jSONObject, JSONObject jSONObject2, String str, RewardedVideoSmashListener rewardedVideoSmashListener) {
        p.g(jSONObject, "config");
        p.g(rewardedVideoSmashListener, "listener");
    }

    public void showRewardedVideo(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        p.g(jSONObject, "config");
        p.g(rewardedVideoSmashListener, "listener");
    }
}
