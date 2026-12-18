package com.unity3d.ads.core.data.manager;

import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import com.unity3d.services.store.gpbl.listeners.SkuDetailsResponseListener;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements SkuDetailsResponseListener {
    public final /* synthetic */ List a;
    public final /* synthetic */ int b;
    public final /* synthetic */ List c;
    public final /* synthetic */ TransactionEventManager d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PurchaseBridge f41e;

    public /* synthetic */ b(List list, int i2, List list2, TransactionEventManager transactionEventManager, PurchaseBridge purchaseBridge) {
        this.a = list;
        this.b = i2;
        this.c = list2;
        this.d = transactionEventManager;
        this.f41e = purchaseBridge;
    }

    public final void onSkuDetailsUpdated(BillingResultBridge billingResultBridge, List list) {
        TransactionEventManager.onPurchasesReceived.1.f(this.a, this.b, this.c, this.d, this.f41e, billingResultBridge, list);
    }
}
