package com.inmobi.media;

import android.content.Context;
import com.android.billingclient.api.BillingClient;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class da extends Lambda implements vh.l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da() {
        super(1);
        String str = fa.a;
    }

    public final Object invoke(Object obj) throws JSONException {
        e6 e6VarA;
        ga gaVar = (ga) obj;
        fa.d = 2;
        if (gaVar == null) {
            wa waVar = fa.b;
            if (waVar != null) {
                waVar.a = null;
                BillingClient billingClient = waVar.b;
                if (billingClient != null) {
                    billingClient.endConnection();
                }
            }
            fa.b = null;
        } else {
            gaVar.toString();
            JSONObject jSONObject = new JSONObject();
            int i = gaVar.a;
            if (i > 0) {
                jSONObject.put("p", i);
            }
            int i2 = gaVar.b;
            if (i2 > 0) {
                jSONObject.put("s", i2);
            }
            String string = jSONObject.length() == 0 ? null : jSONObject.toString();
            if (string != null) {
                fa.a = string;
                wh.p.g(string, "nipMapJSON");
                wh.p.g(string, "nipMapJSON");
                Context contextD = Kb.d();
                if (contextD != null) {
                    ConcurrentHashMap concurrentHashMap = e6.b;
                    e6VarA = d6.a(contextD, "purchase_store");
                } else {
                    e6VarA = null;
                }
                if (e6VarA != null) {
                    e6.a(e6VarA, "purchase_pref", string, false, 4, (Object) null);
                }
            }
            wa waVar2 = fa.b;
            if (waVar2 != null) {
                waVar2.a = null;
                BillingClient billingClient2 = waVar2.b;
                if (billingClient2 != null) {
                    billingClient2.endConnection();
                }
            }
            fa.b = null;
        }
        return ih.s.a;
    }
}
