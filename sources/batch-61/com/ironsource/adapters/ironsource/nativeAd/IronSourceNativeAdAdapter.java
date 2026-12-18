package com.ironsource.adapters.ironsource.nativeAd;

import android.app.Activity;
import c7.a;
import com.ironsource.adapters.ironsource.IronSourceAdapter;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adapter.AbstractNativeAdAdapter;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.n9;
import com.ironsource.th;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class IronSourceNativeAdAdapter extends AbstractNativeAdAdapter<IronSourceAdapter> {
    private th nativeAd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IronSourceNativeAdAdapter(IronSourceAdapter ironSourceAdapter) {
        super(ironSourceAdapter);
        p.g(ironSourceAdapter, "adapter");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadNativeAdForBidding$lambda$0(IronSourceNativeAdAdapter ironSourceNativeAdAdapter, JSONObject jSONObject, NativeAdSmashListener nativeAdSmashListener, String str) {
        p.g(ironSourceNativeAdAdapter, "this$0");
        p.g(jSONObject, "$config");
        p.g(nativeAdSmashListener, "$listener");
        try {
            th thVarA = th.j.a();
            thVarA.a(new IronSourceNativeAdListener(new IronSourceNativeAdViewBinder(thVarA, ironSourceNativeAdAdapter.getNativeAdProperties(jSONObject)), nativeAdSmashListener));
            Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
            JSONObject jSONObjectPrepareLoadParams = ironSourceNativeAdAdapter.prepareLoadParams(jSONObject, str);
            p.f(currentActiveActivity, "activity");
            thVarA.a(currentActiveActivity, jSONObjectPrepareLoadParams);
            ironSourceNativeAdAdapter.nativeAd = thVarA;
        } catch (Exception e) {
            n9.d().a(e);
            nativeAdSmashListener.onNativeAdLoadFailed(new IronSourceError(510, "IronSourceAdapter loadNativeAd exception " + e.getMessage()));
        }
    }

    private final JSONObject prepareLoadParams(JSONObject jSONObject, String str) throws JSONException {
        JSONObject jSONObjectPut = IronSourceVideoBridge.jsonObjectInit().put("demandSourceName", ((IronSourceAdapter) getAdapter()).getDemandSourceName(jSONObject)).put("apiVersion", "2").put("inAppBidding", true).put(((IronSourceAdapter) getAdapter()).ADM_KEY, d.b().a(str));
        HashMap initParams = ((IronSourceAdapter) getAdapter()).getInitParams();
        p.f(initParams, "extraParams");
        for (Map.Entry entry : initParams.entrySet()) {
            jSONObjectPut.put((String) entry.getKey(), (String) entry.getValue());
        }
        p.f(jSONObjectPut, "loadParams");
        return jSONObjectPut;
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdAdapterInterface
    public void destroyNativeAd(JSONObject jSONObject) {
        p.g(jSONObject, "config");
        th thVar = this.nativeAd;
        if (thVar != null) {
            thVar.destroy();
        }
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdAdapterInterface
    public Map<String, Object> getNativeAdBiddingData(JSONObject jSONObject, JSONObject jSONObject2) {
        p.g(jSONObject, "config");
        return new HashMap();
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdAdapterInterface
    public void initNativeAdForBidding(String str, String str2, JSONObject jSONObject, NativeAdSmashListener nativeAdSmashListener) {
        p.g(jSONObject, "config");
        p.g(nativeAdSmashListener, "listener");
        ((IronSourceAdapter) getAdapter()).initSDK(str, jSONObject);
        nativeAdSmashListener.onNativeAdInitSuccess();
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdAdapterInterface
    public void loadNativeAdForBidding(JSONObject jSONObject, JSONObject jSONObject2, String str, NativeAdSmashListener nativeAdSmashListener) {
        p.g(jSONObject, "config");
        p.g(nativeAdSmashListener, "listener");
        postOnUIThread(new a(this, jSONObject, nativeAdSmashListener, str));
    }

    public void releaseMemory(IronSource.AD_UNIT ad_unit, JSONObject jSONObject) {
        p.g(ad_unit, "adUnit");
    }
}
