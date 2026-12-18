package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Oc {
    public final Rc a;
    public final LinkedHashSet b;

    public final void a(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        synchronized (Nc.class) {
            if (((rb) this.a).A.get()) {
                return;
            }
            Nc.a();
            u5.b(Pc.a(jSONObject, u5.b()));
            JSONObject jSONObjectA = Pc.a(u5.b());
            for (InMobiUnifiedIdInterface inMobiUnifiedIdInterface : this.b) {
                if (jSONObjectA == null) {
                    Pc.a(inMobiUnifiedIdInterface, null, new Error("No local data present"));
                } else {
                    Pc.a(inMobiUnifiedIdInterface, jSONObjectA, null);
                }
            }
            this.b.clear();
            ih.s sVar = ih.s.a;
        }
    }

    public Oc(Rc rc, LinkedHashSet linkedHashSet) {
        wh.p.g(rc, "networkRequest");
        wh.p.g(linkedHashSet, "inMobiUnifiedIdInterfaceSet");
        this.a = rc;
        this.b = linkedHashSet;
    }

    public final void a(i9 i9Var) {
        synchronized (Nc.class) {
            try {
                Objects.toString(i9Var != null ? i9Var.a : null);
                Objects.toString(i9Var != null ? i9Var.a : null);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (i9Var != null) {
                    linkedHashMap.put("errorCode", i9Var.a);
                }
                ic icVar = ic.a;
                ic.b("UnifiedIdNetworkResponseFailure", linkedHashMap, mc.a);
                if (((rb) this.a).A.get()) {
                    return;
                }
                Nc.a();
                a();
                ih.s sVar = ih.s.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        JSONObject jSONObjectA = Pc.a(u5.b());
        try {
            if (jSONObjectA != null && jSONObjectA.has("ufids") && jSONObjectA.getJSONArray("ufids").length() > 0) {
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    Pc.a((InMobiUnifiedIdInterface) it.next(), jSONObjectA, null);
                }
            } else {
                Iterator it2 = this.b.iterator();
                while (it2.hasNext()) {
                    Pc.a((InMobiUnifiedIdInterface) it2.next(), null, new Error("Fetching the unifiedIds from ID Service has failed and there are no unified ids present in cache"));
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        } finally {
            this.b.clear();
        }
    }
}
