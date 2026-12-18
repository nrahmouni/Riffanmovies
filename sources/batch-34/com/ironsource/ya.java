package com.ironsource;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ya {
    public static final ya a = new ya();

    private ya() {
    }

    private final int a(Context context, int i) {
        return yh.b.b(i / context.getResources().getDisplayMetrics().density);
    }

    public final int a(Context context) {
        wh.p.g(context, "context");
        return a(context, context.getResources().getDisplayMetrics().heightPixels);
    }

    public final int b(Context context) {
        wh.p.g(context, "context");
        return a(context, context.getResources().getDisplayMetrics().widthPixels);
    }
}
