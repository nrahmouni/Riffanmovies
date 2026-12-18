package com.inmobi.media;

import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class qa implements BillingClientStateListener {
    public final /* synthetic */ wa a;
    public final /* synthetic */ sa b;

    public static final void a(vh.l lVar, pa paVar) {
        wh.p.g(lVar, "$onComplete");
        wh.p.g(paVar, "$result");
        lVar.invoke(paVar);
    }

    public qa(wa waVar, sa saVar) {
        this.a = waVar;
        this.b = saVar;
    }

    public static final void a(vh.l lVar, wa waVar) {
        wh.p.g(lVar, "$onComplete");
        wh.p.g(waVar, "this$0");
        waVar.getClass();
        lVar.invoke(new na("Billing Service Disconnected", -1));
    }

    public final void onBillingServiceDisconnected() {
        this.a.getClass();
        Kb.a(new z6.w5(this.b, this.a));
    }

    public final void onBillingSetupFinished(BillingResult billingResult) {
        pa naVar;
        wh.p.g(billingResult, "billingResult");
        this.a.getClass();
        Objects.toString(billingResult);
        if (billingResult.getResponseCode() == 0) {
            naVar = oa.a;
        } else {
            int responseCode = billingResult.getResponseCode();
            String debugMessage = billingResult.getDebugMessage();
            wh.p.f(debugMessage, "getDebugMessage(...)");
            naVar = new na(debugMessage, responseCode);
        }
        Kb.a(new z6.x5(this.b, naVar));
    }
}
