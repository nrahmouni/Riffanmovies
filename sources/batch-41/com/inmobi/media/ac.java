package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ac extends BroadcastReceiver {
    public static final void a(Intent intent, Context context) {
        wh.p.g(intent, "$intent");
        wh.p.g(context, "$context");
        cc.a(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        wh.p.g(context, "context");
        wh.p.g(intent, "intent");
        Kb.a(new z6.l4(intent, context));
    }
}
