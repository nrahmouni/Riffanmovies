package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b0 implements b2 {
    private final u2 a;
    private final a0 b;
    private final BaseAdAdapter<?, ?> c;

    public b0(u2 u2Var, a0 a0Var, BaseAdAdapter<?, ?> baseAdAdapter) {
        wh.p.g(u2Var, "adTools");
        wh.p.g(a0Var, "instanceData");
        this.a = u2Var;
        this.b = a0Var;
        this.c = baseAdAdapter;
    }

    @Override // com.ironsource.b2
    public Map<String, Object> a(z1 z1Var) {
        String adapterVersion;
        wh.p.g(z1Var, "event");
        HashMap map = new HashMap();
        try {
            BaseAdAdapter<?, ?> baseAdAdapter = this.c;
            String networkSDKVersion = "";
            if (baseAdAdapter != null) {
                AdapterBaseInterface networkAdapter = baseAdAdapter.getNetworkAdapter();
                wh.p.d(networkAdapter);
                adapterVersion = networkAdapter.getAdapterVersion();
            } else {
                adapterVersion = "";
            }
            wh.p.f(adapterVersion, "if (adapter != null) ada…!!.adapterVersion else \"\"");
            map.put("providerAdapterVersion", adapterVersion);
            BaseAdAdapter<?, ?> baseAdAdapter2 = this.c;
            if (baseAdAdapter2 != null) {
                AdapterBaseInterface networkAdapter2 = baseAdAdapter2.getNetworkAdapter();
                wh.p.d(networkAdapter2);
                networkSDKVersion = networkAdapter2.getNetworkSDKVersion();
            }
            wh.p.d(networkSDKVersion);
            map.put("providerSDKVersion", networkSDKVersion);
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(m1.a(this.a, "could not get adapter version for event data " + this.b.w(), null, 2, null));
        }
        String strI = this.b.j().i();
        wh.p.f(strI, "instanceData.adapterConfig.subProviderId");
        map.put("spId", strI);
        String strA = this.b.j().a();
        wh.p.f(strA, "instanceData.adapterConfig.adSourceNameForEvents");
        map.put("provider", strA);
        map.put("instanceType", Integer.valueOf(this.b.s()));
        String strK = this.b.n().k();
        u2 u2Var = this.a;
        wh.p.f(strK, "serverData");
        String strE = u2Var.e(strK);
        if (!TextUtils.isEmpty(strE)) {
            map.put("dynamicDemandSource", strE);
        }
        map.put("sessionDepth", Integer.valueOf(this.b.v()));
        if (!TextUtils.isEmpty(this.b.u().getCustomNetwork())) {
            String customNetwork = this.b.u().getCustomNetwork();
            wh.p.f(customNetwork, "instanceData.providerSettings.customNetwork");
            map.put("customNetwork", customNetwork);
        }
        return map;
    }
}
