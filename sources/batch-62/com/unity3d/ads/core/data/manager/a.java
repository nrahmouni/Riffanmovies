package com.unity3d.ads.core.data.manager;

import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.listeners.PurchasesResponseListener;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements PurchasesResponseListener {
    public final /* synthetic */ TransactionEventManager a;

    public /* synthetic */ a(TransactionEventManager transactionEventManager) {
        this.a = transactionEventManager;
    }

    public final void onPurchaseResponse(BillingResultBridge billingResultBridge, List list) {
        TransactionEventManager.invoke.1.f(this.a, billingResultBridge, list);
    }
}
