package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class lj extends k7<nj, AdapterAdInteractionListener> {
    public lj(bg bgVar, ag agVar, List<NetworkSettings> list, qj qjVar, String str, tk tkVar, IronSourceSegment ironSourceSegment) {
        super(bgVar, agVar, new mj(str, list, qjVar), tkVar, ironSourceSegment);
    }

    public lj(List<NetworkSettings> list, qj qjVar, String str, tk tkVar, IronSourceSegment ironSourceSegment) {
        super(new mj(str, list, qjVar), tkVar, ironSourceSegment);
    }

    @Override // com.ironsource.m7
    public /* bridge */ /* synthetic */ p7 a(NetworkSettings networkSettings, BaseAdAdapter baseAdAdapter, int i, String str, l5 l5Var) {
        return a(networkSettings, (BaseAdAdapter<?, AdapterAdInteractionListener>) baseAdAdapter, i, str, l5Var);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public nj a(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdInteractionListener> baseAdAdapter, int i, String str, l5 l5Var) {
        return new nj(this, new k1(IronSource.AD_UNIT.INTERSTITIAL, this.o.o(), i, this.g, str, this.e, this.f, networkSettings, this.o.n()), baseAdAdapter, l5Var, this);
    }

    @Override // com.ironsource.m7
    public JSONObject b(NetworkSettings networkSettings) {
        return networkSettings.getInterstitialSettings();
    }

    @Override // com.ironsource.m7
    public j2 g() {
        return new uj();
    }

    @Override // com.ironsource.m7
    public String l() {
        return "IS";
    }

    @Override // com.ironsource.m7
    public String o() {
        return "OPW_IS";
    }
}
