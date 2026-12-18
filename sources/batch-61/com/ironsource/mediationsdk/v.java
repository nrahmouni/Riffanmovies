package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNetworkDataInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.sj;
import com.ironsource.wb;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class v implements AdapterNetworkData {
    private final String a;
    private final JSONObject b;

    public v(String str, JSONObject jSONObject) {
        wh.p.g(str, "networkName");
        wh.p.g(jSONObject, "data");
        this.a = str;
        this.b = IronSourceVideoBridge.jsonObjectInit(jSONObject.toString());
    }

    private final void a(Collection<? extends AbstractAdapter> collection) {
        List listT = jh.b0.T(collection);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listT) {
            if (c.a(this.a, (AbstractAdapter) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractAdapter) it.next()).setNetworkData(this);
        }
    }

    private final void b(Collection<? extends AdapterBaseWrapper> collection) {
        List listT = jh.b0.T(collection);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listT) {
            if (c.a(this.a, (AdapterBaseWrapper) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jh.t.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((AdapterBaseWrapper) it.next()).getAdapterBaseInterface());
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (obj2 instanceof AdapterNetworkDataInterface) {
                arrayList3.add(obj2);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            ((AdapterNetworkDataInterface) it2.next()).setNetworkData(this);
        }
    }

    public final String a() {
        return this.a;
    }

    public final void a(Collection<? extends AbstractAdapter> collection, Collection<? extends AdapterBaseWrapper> collection2) {
        wh.p.g(collection, "adapters");
        wh.p.g(collection2, "networkAdapters");
        try {
            a(collection);
            b(collection2);
        } catch (Exception e) {
            IronLog.INTERNAL.error("error while setting network data: " + e.getMessage());
        }
    }

    public JSONObject allData() {
        return this.b;
    }

    public final void b() {
        Iterator<String> itKeys = this.b.keys();
        wh.p.f(itKeys, "networkData.keys()");
        String strF0 = jh.b0.f0(SequencesKt___SequencesKt.F(ei.n.e(itKeys)), ",", null, null, 0, null, null, 62, null);
        sj.i().a(new wb(57, IronSourceUtils.getMediationAdditionalData(false).put("ext1", this.a + " - " + strF0)));
    }

    public <T> T dataByKeyIgnoreCase(String str, Class<T> cls) {
        Object next;
        wh.p.g(str, "desiredKey");
        wh.p.g(cls, "valueType");
        Iterator<String> itKeys = allData().keys();
        wh.p.f(itKeys, "allData()\n          .keys()");
        Iterator it = ei.n.e(itKeys).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!fi.y.B((String) next, str, true));
        String str2 = (String) next;
        if (str2 == null) {
            return null;
        }
        Object objOpt = allData().opt(str2);
        if (!cls.isInstance(objOpt)) {
            objOpt = null;
        }
        if (objOpt != null) {
            return cls.cast(objOpt);
        }
        return null;
    }

    public JSONObject networkDataByAdUnit(IronSource.AD_UNIT ad_unit) {
        wh.p.g(ad_unit, "adUnit");
        JSONObject jSONObjectOptJSONObject = this.b.optJSONObject(ad_unit.toString());
        return jSONObjectOptJSONObject == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObjectOptJSONObject;
    }

    public String toString() {
        return "NetworkData(networkName=" + this.a + ", networkData=" + this.b + ')';
    }
}
