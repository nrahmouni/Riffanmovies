package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class zq extends n7<ar> {
    public zq(List<NetworkSettings> list, cr crVar, String str, boolean z, tk tkVar, IronSourceSegment ironSourceSegment) {
        super(new xq(str, list, crVar, z), tkVar, ironSourceSegment);
    }

    public LoadWhileShowSupportState a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        return ((AdapterSettingsInterface) adapterBaseInterface).getLoadWhileShowSupportedState(networkSettings);
    }

    public void a(IronSourceError ironSourceError) {
        m2.a aVarA = ((m7) this).o.h().a();
        if (aVarA == m2.a.AUTOMATIC_LOAD_AFTER_CLOSE || aVarA == m2.a.AUTOMATIC_LOAD_WHILE_SHOW) {
            ((m7) this).t.a(false, null);
        } else {
            super.a(ironSourceError);
        }
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public ar a(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, int i, String str, l5 l5Var) {
        return new ar(this, new k1(IronSource.AD_UNIT.REWARDED_VIDEO, ((m7) this).o.o(), i, ((m7) this).g, str, ((m7) this).e, ((m7) this).f, networkSettings, ((m7) this).o.n()), baseAdAdapter, l5Var, this);
    }

    public JSONObject b(NetworkSettings networkSettings) {
        return networkSettings.getRewardedVideoSettings();
    }

    public j2 g() {
        return new fr();
    }

    public String l() {
        return IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE;
    }

    public String o() {
        return IronSourceConstants.OPW_RV_MANAGER_NAME;
    }

    public boolean q() {
        return ((m7) this).o.h().a() == m2.a.MANUAL;
    }

    public boolean t() {
        return ((m7) this).o.h().a() == m2.a.AUTOMATIC_LOAD_WHILE_SHOW;
    }
}
