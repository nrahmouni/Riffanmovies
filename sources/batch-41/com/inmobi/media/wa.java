package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.QueryPurchasesParams;
import com.google.protobuf.ByteString;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class wa {
    public da a;
    public BillingClient b;
    public final AtomicInteger c = new AtomicInteger(0);
    public final ga d = new ga();
    public final int e = 2;

    public static final void a(BillingResult billingResult, List list) {
        wh.p.g(billingResult, "<anonymous parameter 0>");
    }

    public static final void b(BillingResult billingResult, List list) {
        wh.p.g(billingResult, "<anonymous parameter 0>");
    }

    public static BillingClient b(Context context) {
        try {
            return BillingClient.newBuilder(context).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).setListener(new z6.b7()).build();
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            return null;
        } catch (NoClassDefFoundError e2) {
            w5 w5Var2 = w5.a;
            d2 d2Var = new d2(e2);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
            return null;
        }
    }

    public final void a(Context context, da daVar) {
        vh.l uaVar;
        wh.p.g(context, "context");
        wh.p.g(daVar, "onComplete");
        try {
            this.a = daVar;
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), ByteString.CONCATENATE_BY_COPY_SIZE);
            wh.p.f(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            String string = bundle != null ? bundle.getString("com.google.android.play.billingclient.version") : null;
            if (string == null) {
                a(new ia((short) 2236), (ga) null);
                return;
            }
            if (fi.y.O(string, "6", false, 2, null)) {
                uaVar = new ta(this);
            } else {
                uaVar = fi.y.O(string, "7", false, 2, null) ? new ua(this) : new va(this);
            }
            BillingClient billingClient = (BillingClient) uaVar.invoke(context);
            if (billingClient == null) {
                a(new ia((short) 2233), (ga) null);
                return;
            }
            this.b = billingClient;
            sa saVar = new sa(this);
            wh.p.g(saVar, "onComplete");
            BillingClient billingClient2 = this.b;
            if (billingClient2 != null) {
                billingClient2.startConnection(new qa(this, saVar));
            }
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            a(new ia((short) 2237), (ga) null);
        }
    }

    public static final void b(wa waVar, vh.l lVar, BillingResult billingResult, List list) {
        wh.p.g(waVar, "this$0");
        wh.p.g(lVar, "$onComplete");
        wh.p.g(billingResult, "<anonymous parameter 0>");
        wh.p.g(list, "purchasesResult");
        ga gaVar = waVar.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Purchase purchase = (Purchase) obj;
            if (purchase.getPurchaseState() == 1 && purchase.isAcknowledged()) {
                arrayList.add(obj);
            }
        }
        gaVar.b = arrayList.size();
        Kb.a(new z6.e7(lVar, waVar));
    }

    public static final void b(vh.l lVar, wa waVar) {
        wh.p.g(lVar, "$onComplete");
        wh.p.g(waVar, "this$0");
        lVar.invoke(waVar.d);
    }

    public final void a(la laVar, ga gaVar) {
        ma.a(laVar);
        da daVar = this.a;
        if (daVar != null) {
            daVar.invoke(gaVar);
        }
    }

    public static BillingClient a(Context context) {
        try {
            return BillingClient.newBuilder(context).enablePendingPurchases().setListener(new z6.b7()).build();
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            return null;
        } catch (NoClassDefFoundError e2) {
            w5 w5Var2 = w5.a;
            d2 d2Var = new d2(e2);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
            return null;
        }
    }

    public final void a(ra raVar) {
        wh.p.g(raVar, "onComplete");
        QueryPurchasesParams.Builder builderNewBuilder = QueryPurchasesParams.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder(...)");
        builderNewBuilder.setProductType("inapp");
        QueryPurchasesParams.Builder builderNewBuilder2 = QueryPurchasesParams.newBuilder();
        wh.p.f(builderNewBuilder2, "newBuilder(...)");
        builderNewBuilder2.setProductType("subs");
        BillingClient billingClient = this.b;
        if (billingClient != null) {
            billingClient.queryPurchasesAsync(builderNewBuilder.build(), new z6.c7(this, raVar));
        }
        BillingClient billingClient2 = this.b;
        if (billingClient2 != null) {
            billingClient2.queryPurchasesAsync(builderNewBuilder2.build(), new z6.c7(this, raVar));
        }
    }

    public static final void a(wa waVar, vh.l lVar, BillingResult billingResult, List list) {
        wh.p.g(waVar, "this$0");
        wh.p.g(lVar, "$onComplete");
        wh.p.g(billingResult, "<anonymous parameter 0>");
        wh.p.g(list, "purchasesResult");
        ga gaVar = waVar.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Purchase purchase = (Purchase) obj;
            if (purchase.getPurchaseState() == 1 && purchase.isAcknowledged()) {
                arrayList.add(obj);
            }
        }
        gaVar.a = arrayList.size();
        Kb.a(new z6.d7(lVar, waVar));
    }

    public static final void a(vh.l lVar, wa waVar) {
        wh.p.g(lVar, "$onComplete");
        wh.p.g(waVar, "this$0");
        lVar.invoke(waVar.d);
    }
}
