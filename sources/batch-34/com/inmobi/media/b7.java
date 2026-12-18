package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b7 extends BroadcastReceiver implements R6 {
    public final String a;
    public final /* synthetic */ f7 b;

    public b7(f7 f7Var, String str) {
        wh.p.g(str, "jsCallbackNamespace");
        this.b = f7Var;
        this.a = str;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        wh.p.g(context, "context");
        wh.p.g(intent, "intent");
        if (wh.p.b("android.intent.action.HEADSET_PLUG", intent.getAction())) {
            int intExtra = intent.getIntExtra(com.ironsource.a9.h.P, 0);
            f5 f5Var = this.b.b;
            if (f5Var != null) {
                ((g5) f5Var).a("MraidMediaProcessor", "Headphone plugged state changed: " + intExtra);
            }
            f7 f7Var = this.b;
            String str = this.a;
            boolean z = 1 == intExtra;
            f5 f5Var2 = f7Var.b;
            if (f5Var2 != null) {
                ((g5) f5Var2).c("MraidMediaProcessor", "fireHeadphonePluggedEvent");
            }
            Ya ya = f7Var.a;
            if (ya != null) {
                ya.a(str, "fireHeadphonePluggedEvent(" + z + ");");
            }
        }
    }

    @Override // com.inmobi.media.R6
    public final void a() {
        Context contextD = Kb.d();
        if (contextD == null) {
            return;
        }
        contextD.unregisterReceiver(this);
    }

    @Override // com.inmobi.media.R6
    public final void b() {
        Context contextD = Kb.d();
        if (contextD == null) {
            return;
        }
        y2.a(contextD, this, new IntentFilter("android.intent.action.HEADSET_PLUG"));
    }
}
