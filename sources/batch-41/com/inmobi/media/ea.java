package com.inmobi.media;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ea extends Lambda implements vh.a {
    public static final ea a = new ea();

    public ea() {
        super(0);
    }

    public final Object invoke() {
        boolean z;
        try {
            Class.forName("com.android.billingclient.api.BillingClient");
            z = true;
        } catch (ClassNotFoundException | Exception unused) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
