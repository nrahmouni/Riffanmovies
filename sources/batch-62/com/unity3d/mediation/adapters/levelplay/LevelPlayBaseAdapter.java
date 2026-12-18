package com.unity3d.mediation.adapters.levelplay;

import com.ironsource.mediationsdk.adunit.adapter.BaseAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdaptiveInterface;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.x7;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class LevelPlayBaseAdapter extends BaseAdapter implements x7, AdapterAdaptiveInterface {
    private boolean mAdapterDebug;

    public void collectBiddingData(AdData adData, BiddingDataCallback biddingDataCallback) {
        p.g(biddingDataCallback, "biddingDataCallback");
    }

    public int getAdaptiveHeight(int i2) {
        return -1;
    }

    public boolean isAdaptersDebugEnabled() {
        return this.mAdapterDebug;
    }

    public void setAdapterDebug(boolean z) {
        this.mAdapterDebug = z;
    }
}
