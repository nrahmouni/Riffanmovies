package com.ironsource;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class en extends m7<in, AdapterAdListener> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en(List<? extends NetworkSettings> list, vm vmVar, String str, tk tkVar, IronSourceSegment ironSourceSegment) {
        super(new fn(str, list, vmVar), tkVar, ironSourceSegment);
        wh.p.g(vmVar, "configs");
        wh.p.g(tkVar, "publisherDataHolder");
    }

    @Override // com.ironsource.m7
    public void G() {
    }

    @Override // com.ironsource.m7
    public boolean H() {
        return false;
    }

    public final void M() {
        kv kvVar;
        int iIntValue;
        dm dmVar;
        IronLog.INTERNAL.verbose();
        try {
            in inVar = (in) this.a.d();
            if (inVar != null) {
                Integer numR = inVar.r();
                if (numR == null) {
                    iIntValue = this.C.a(this.o.b());
                } else {
                    wh.p.f(numR, "it.sessionDepth ?: sessi…epth(mManagerData.adUnit)");
                    iIntValue = numR.intValue();
                }
                c2 c2Var = this.s;
                if (c2Var != null && (dmVar = c2Var.g) != null) {
                    dmVar.a(iIntValue);
                }
                inVar.P();
                this.a.a(null);
                this.a.b(null);
            }
            this.i = null;
            a(m7.f.NONE);
        } catch (Throwable th) {
            n9.d().a(th);
            String str = "destroyNativeAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(b(str));
            c2 c2Var2 = this.s;
            if (c2Var2 == null || (kvVar = c2Var2.k) == null) {
                return;
            }
            kvVar.g(str);
        }
    }

    @Override // com.ironsource.m7
    public /* bridge */ /* synthetic */ p7 a(NetworkSettings networkSettings, BaseAdAdapter baseAdAdapter, int i, String str, l5 l5Var) {
        return a(networkSettings, (BaseAdAdapter<?, AdapterAdListener>) baseAdAdapter, i, str, l5Var);
    }

    @Override // com.ironsource.m7
    public Map<String, Object> a(z1 z1Var) {
        wh.p.g(z1Var, "event");
        Map<String, Object> mapA = super.a(z1Var);
        Placement placement = this.i;
        if (placement != null) {
            wh.p.f(mapA, vi.a);
            mapA.put("placement", placement.getPlacementName());
        }
        UUID uuid = this.w;
        if (uuid != null) {
            wh.p.f(mapA, vi.a);
            mapA.put("objectId", uuid);
        }
        wh.p.f(mapA, vi.a);
        return mapA;
    }

    public final void a(InternalNativeAdListener internalNativeAdListener) {
        wh.p.g(internalNativeAdListener, "nativeAdListener");
        a(new dn(internalNativeAdListener));
    }

    @Override // com.ironsource.m7
    public void a(IronSourceError ironSourceError) {
        this.t.a(ironSourceError);
    }

    public final void a(Placement placement) {
        String str;
        int iB;
        IronLog.INTERNAL.verbose("placement = " + placement);
        if (placement == null || TextUtils.isEmpty(placement.getPlacementName())) {
            wh.v vVar = wh.v.a;
            Object[] objArr = new Object[1];
            objArr[0] = placement == null ? "placement is null" : "placement name is empty";
            str = String.format("can't load native ad - %s", Arrays.copyOf(objArr, 1));
            wh.p.f(str, "format(format, *args)");
            iB = y1.b(this.o.b());
        } else if (this.E.b(ContextProvider.getInstance().getApplicationContext(), placement, this.o.b())) {
            wh.v vVar2 = wh.v.a;
            str = String.format("placement %s is capped", Arrays.copyOf(new Object[]{placement.getPlacementName()}, 1));
            wh.p.f(str, "format(format, *args)");
            iB = y1.f(this.o.b());
        } else {
            str = null;
            iB = 510;
        }
        if (TextUtils.isEmpty(str)) {
            this.i = placement;
            A();
        } else {
            IronLog.API.error(b(str));
            a(iB, str, false);
        }
    }

    @Override // com.ironsource.m7
    public void a(p7<?> p7Var, AdInfo adInfo) {
        if (p7Var instanceof in) {
            in inVar = (in) p7Var;
            this.t.a(inVar.Q(), inVar.R(), adInfo);
        }
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public in a(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdListener> baseAdAdapter, int i, String str, l5 l5Var) {
        wh.p.g(networkSettings, "providerSettings");
        wh.p.g(baseAdAdapter, je.E1);
        wh.p.g(str, "currentAuctionId");
        wh.p.g(l5Var, "item");
        return new in(this, new k1(IronSource.AD_UNIT.NATIVE_AD, this.o.o(), i, this.g, str, this.e, this.f, networkSettings, this.o.n()), baseAdAdapter, this.i, l5Var, this);
    }

    @Override // com.ironsource.m7
    public JSONObject b(NetworkSettings networkSettings) {
        wh.p.g(networkSettings, "providerSettings");
        JSONObject nativeAdSettings = networkSettings.getNativeAdSettings();
        wh.p.f(nativeAdSettings, "providerSettings.nativeAdSettings");
        return nativeAdSettings;
    }

    @Override // com.ironsource.m7
    public j2 g() {
        return new gb();
    }

    @Override // com.ironsource.m7
    public String l() {
        return "NA";
    }

    @Override // com.ironsource.m7
    public String o() {
        return "OPW_NT";
    }

    @Override // com.ironsource.m7
    public boolean v() {
        return false;
    }
}
