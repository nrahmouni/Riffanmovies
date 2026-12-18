package com.fyber.inneractive.sdk.web;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.fyber.inneractive.sdk.util.AbstractC0022o;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class E extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f245a;
    public int b = -1;
    public final /* synthetic */ I c;

    public final void a() {
        try {
            I i = this.c;
            i.getClass();
            IAlog.a("%sunregister screen broadcast receiver called", new Object[]{IAlog.a(i)});
            if (this.f245a != null) {
                I i2 = this.c;
                i2.getClass();
                IAlog.a("%sunregistering broadcast receiver", new Object[]{IAlog.a(i2)});
                this.f245a.unregisterReceiver(this);
                this.f245a = null;
            }
        } catch (Throwable th) {
            IAlog.f("IAmraidWebViewControllerBase: OrientationBroadcastReceiver: unregister: exception: %s", new Object[]{th.toString()});
        }
    }

    public E(I i) {
        this.c = i;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int iC;
        if (this.f245a == null || !"android.intent.action.CONFIGURATION_CHANGED".equals(intent.getAction()) || (iC = AbstractC0022o.c()) == this.b) {
            return;
        }
        this.b = iC;
        I i = this.c;
        C0045m c0045m = i.b;
        if (c0045m != null) {
            c0045m.getViewTreeObserver().removeOnPreDrawListener(i.n0);
            i.b.getViewTreeObserver().addOnPreDrawListener(i.n0);
        }
    }
}
