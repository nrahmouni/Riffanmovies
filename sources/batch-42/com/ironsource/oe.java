package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class oe {
    private final dk a;

    public oe(dk dkVar) {
        wh.p.g(dkVar, "globalDataWriter");
        this.a = dkVar;
    }

    public final void a(JSONObject jSONObject) {
        wh.p.g(jSONObject, "metaDataJson");
        if (jSONObject.has(com.ironsource.mediationsdk.metadata.a.i)) {
            try {
                Object objRemove = jSONObject.remove(com.ironsource.mediationsdk.metadata.a.i);
                wh.p.e(objRemove, "null cannot be cast to non-null type java.util.ArrayList<*>{ kotlin.collections.TypeAliasesKt.ArrayList<*> }");
                ArrayList arrayList = (ArrayList) objRemove;
                if (!arrayList.isEmpty()) {
                    Object obj = arrayList.get(0);
                    wh.p.e(obj, "null cannot be cast to non-null type kotlin.String");
                    this.a.e((String) obj);
                }
            } catch (ClassCastException e) {
                n9.d().a(e);
                IronLog.INTERNAL.error("got the following error " + e.getMessage());
            }
        }
    }
}
