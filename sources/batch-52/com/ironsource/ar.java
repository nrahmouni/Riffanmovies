package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class ar extends o7<t2> implements RewardedVideoAdListener {
    public ar(xp xpVar, k1 k1Var, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, l5 l5Var, t2 t2Var) {
        super(xpVar, k1Var, baseAdAdapter, new a3(k1Var.g(), k1Var.g().getRewardedVideoSettings(), IronSource.AD_UNIT.REWARDED_VIDEO), l5Var, t2Var);
    }
}
