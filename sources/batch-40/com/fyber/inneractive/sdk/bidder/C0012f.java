package com.fyber.inneractive.sdk.bidder;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.bidder.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class C0012f extends BroadcastReceiver {
    public final InterfaceC0011e a;

    public final void a() {
        com.fyber.inneractive.sdk.util.o.a.registerReceiver(this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
        com.fyber.inneractive.sdk.util.o.a.registerReceiver(this, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        com.fyber.inneractive.sdk.util.o.a.registerReceiver(this, new IntentFilter("android.app.action.INTERRUPTION_FILTER_CHANGED"));
        com.fyber.inneractive.sdk.util.o.a.registerReceiver(this, new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED"));
        com.fyber.inneractive.sdk.util.o.a.registerReceiver(this, new IntentFilter("android.intent.action.AIRPLANE_MODE"));
        if (com.fyber.inneractive.sdk.util.o.a("android.permission.BLUETOOTH")) {
            com.fyber.inneractive.sdk.util.o.a.registerReceiver(this, new IntentFilter("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED"));
            com.fyber.inneractive.sdk.util.o.a.registerReceiver(this, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z;
        if (intent == null || intent.getAction() == null) {
            return;
        }
        String action = intent.getAction();
        action.getClass();
        switch (action) {
            case "android.intent.action.BATTERY_CHANGED":
                C0008b c0008b = (C0008b) this.a;
                c0008b.b.getClass();
                int intExtra = intent.getIntExtra("plugged", -1);
                z = intExtra == 1 || intExtra == 2 || intExtra == 4;
                Boolean bool = c0008b.c.B;
                if (bool == null || bool.booleanValue() != z) {
                    c0008b.c.B = Boolean.valueOf(z);
                    c0008b.d();
                }
                c0008b.b.getClass();
                if (!TextUtils.equals(c0008b.c.C, com.fyber.inneractive.sdk.serverapi.b.a((intent.getIntExtra("level", -1) * 100) / intent.getIntExtra("scale", -1)))) {
                    C0010d c0010d = c0008b.c;
                    c0008b.b.getClass();
                    c0010d.C = com.fyber.inneractive.sdk.serverapi.b.a((intent.getIntExtra("level", -1) * 100) / intent.getIntExtra("scale", -1));
                    c0008b.d();
                    break;
                }
                break;
            case "android.bluetooth.adapter.action.STATE_CHANGED":
            case "android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED":
                C0008b c0008b2 = (C0008b) this.a;
                c0008b2.getClass();
                Boolean bool2 = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", Integer.MIN_VALUE) == 2 ? Boolean.TRUE : null;
                C0010d c0010d2 = c0008b2.c;
                if (c0010d2.t != bool2) {
                    c0010d2.t = bool2;
                    c0008b2.d();
                    break;
                }
                break;
            case "android.intent.action.AIRPLANE_MODE":
                C0008b c0008b3 = (C0008b) this.a;
                c0008b3.c.w = Boolean.valueOf(intent.getBooleanExtra("state", false));
                c0008b3.d();
                break;
            case "android.os.action.POWER_SAVE_MODE_CHANGED":
                C0008b c0008b4 = (C0008b) this.a;
                c0008b4.c.u = com.fyber.inneractive.sdk.serverapi.b.n();
                c0008b4.d();
                break;
            case "android.media.RINGER_MODE_CHANGED":
                C0008b c0008b5 = (C0008b) this.a;
                c0008b5.getClass();
                int intExtra2 = intent.getIntExtra("android.media.EXTRA_RINGER_MODE", -1);
                z = intExtra2 == 0 || intExtra2 == 1;
                Boolean bool3 = c0008b5.c.y;
                if (bool3 == null || bool3.booleanValue() != z) {
                    c0008b5.c.y = Boolean.valueOf(z);
                    c0008b5.d();
                    break;
                }
                break;
            case "android.app.action.INTERRUPTION_FILTER_CHANGED":
                ((C0008b) this.a).c();
                break;
        }
    }

    public C0012f(InterfaceC0011e interfaceC0011e) {
        this.a = interfaceC0011e;
    }
}
