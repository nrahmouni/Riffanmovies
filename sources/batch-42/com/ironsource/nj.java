package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class nj extends l7<h2> implements InterstitialAdListener {
    public nj(xp xpVar, k1 k1Var, BaseAdAdapter<?, AdapterAdInteractionListener> baseAdAdapter, l5 l5Var, h2 h2Var) {
        super(xpVar, k1Var, baseAdAdapter, new a3(k1Var.g(), k1Var.g().getInterstitialSettings(), IronSource.AD_UNIT.INTERSTITIAL), l5Var, h2Var);
    }
}
