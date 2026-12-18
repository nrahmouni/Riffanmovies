package com.ironsource;

import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNetworkDataInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class pn {
    private final ConcurrentHashMap<String, JSONObject> a;

    public pn() {
        this(null, 1, null);
    }

    public pn(ConcurrentHashMap<String, JSONObject> concurrentHashMap) {
        wh.p.g(concurrentHashMap, "networkDataMap");
        this.a = concurrentHashMap;
    }

    public /* synthetic */ pn(ConcurrentHashMap concurrentHashMap, int i, wh.i iVar) {
        this((i & 1) != 0 ? new ConcurrentHashMap() : concurrentHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ pn a(pn pnVar, ConcurrentHashMap concurrentHashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            concurrentHashMap = pnVar.a;
        }
        return pnVar.a((ConcurrentHashMap<String, JSONObject>) concurrentHashMap);
    }

    private final ConcurrentHashMap<String, JSONObject> a() {
        return this.a;
    }

    public final pn a(ConcurrentHashMap<String, JSONObject> concurrentHashMap) {
        wh.p.g(concurrentHashMap, "networkDataMap");
        return new pn(concurrentHashMap);
    }

    public final void a(AbstractAdapter abstractAdapter) {
        wh.p.g(abstractAdapter, je.E1);
        Set<Map.Entry<String, JSONObject>> setEntrySet = this.a.entrySet();
        wh.p.f(setEntrySet, "networkDataMap.entries");
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (com.ironsource.mediationsdk.c.a((String) ((Map.Entry) obj).getKey(), abstractAdapter)) {
                arrayList.add(obj);
            }
        }
        for (Map.Entry entry : arrayList) {
            Object key = entry.getKey();
            wh.p.f(key, "it.key");
            Object value = entry.getValue();
            wh.p.f(value, "it.value");
            abstractAdapter.setNetworkData(new com.ironsource.mediationsdk.v((String) key, (JSONObject) value));
        }
    }

    public final void a(AdapterBaseWrapper adapterBaseWrapper) {
        Set<Map.Entry<String, JSONObject>> setEntrySet = this.a.entrySet();
        wh.p.f(setEntrySet, "networkDataMap.entries");
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (com.ironsource.mediationsdk.c.a((String) ((Map.Entry) obj).getKey(), adapterBaseWrapper)) {
                arrayList.add(obj);
            }
        }
        for (Map.Entry entry : arrayList) {
            AdapterBaseInterface adapterBaseInterface = adapterBaseWrapper != null ? adapterBaseWrapper.getAdapterBaseInterface() : null;
            wh.p.e(adapterBaseInterface, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNetworkDataInterface");
            Object key = entry.getKey();
            wh.p.f(key, "it.key");
            Object value = entry.getValue();
            wh.p.f(value, "it.value");
            ((AdapterNetworkDataInterface) adapterBaseInterface).setNetworkData(new com.ironsource.mediationsdk.v((String) key, (JSONObject) value));
        }
    }

    public final void a(com.ironsource.mediationsdk.v vVar) {
        wh.p.g(vVar, "networkData");
        if (!this.a.containsKey(vVar.a())) {
            this.a.put(vVar.a(), vVar.allData());
            return;
        }
        try {
            ConcurrentHashMap<String, JSONObject> concurrentHashMap = this.a;
            String strA = vVar.a();
            JSONObject jSONObjectJsonObjectInit = this.a.get(vVar.a());
            if (jSONObjectJsonObjectInit == null) {
                jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
            }
            JSONObject jSONObjectDeepMergeJSONObjects = IronSourceUtils.deepMergeJSONObjects(jSONObjectJsonObjectInit, vVar.allData());
            wh.p.f(jSONObjectDeepMergeJSONObjects, "deepMergeJSONObjects(\n  …), networkData.allData())");
            concurrentHashMap.put(strA, jSONObjectDeepMergeJSONObjects);
        } catch (Exception e) {
            IronLog.INTERNAL.error("error while merging network data: " + e.getMessage());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pn) && wh.p.b(this.a, ((pn) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "NetworkDataStore(networkDataMap=" + this.a + ')';
    }
}
