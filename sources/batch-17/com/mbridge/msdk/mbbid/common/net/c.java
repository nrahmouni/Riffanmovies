package com.mbridge.msdk.mbbid.common.net;

import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: BidResponseHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class c extends com.mbridge.msdk.foundation.same.net.c<JSONObject> {
    private static final String a = "c";

    public abstract void a(int i, String str);

    public abstract void a(BidResponsedEx bidResponsedEx);

    private void a(List<g> list, JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("status");
        if (200 != iOptInt) {
            a(iOptInt, jSONObject.optString("msg"));
            return;
        }
        BidResponsedEx bidResponsedEx = BidResponsedEx.parseBidResponsedEx(jSONObject.optJSONObject("data"), ((com.mbridge.msdk.foundation.same.net.c) this).unitId);
        if (bidResponsedEx != null) {
            a(bidResponsedEx);
        } else {
            a(iOptInt, jSONObject.optString("msg"));
        }
    }

    public void onError(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
        o0.b(a, "errorCode = " + aVar.a);
        a(aVar.a, com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
    }

    public c(String str, String str2) {
        ((com.mbridge.msdk.foundation.same.net.c) this).unitId = str2;
        ((com.mbridge.msdk.foundation.same.net.c) this).placementId = str;
    }

    public void onSuccess(e<JSONObject> eVar) {
        com.mbridge.msdk.foundation.same.net.toolbox.a aVar;
        super.onSuccess(eVar);
        if (eVar != null && (aVar = eVar.b) != null) {
            a(aVar.b, (JSONObject) eVar.c);
        }
    }
}
