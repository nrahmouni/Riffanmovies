package com.inmobi.media;

import android.content.Context;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class ua extends FunctionReferenceImpl implements vh.l {
    public ua(wa waVar) {
        super(1, waVar, wa.class, "instantiateBillingClientV7", "instantiateBillingClientV7(Landroid/content/Context;)Lcom/android/billingclient/api/BillingClient;", 0);
    }

    public final Object invoke(Object obj) {
        Context context = (Context) obj;
        wh.p.g(context, "p0");
        ((wa) ((CallableReference) this).receiver).getClass();
        return wa.b(context);
    }
}
