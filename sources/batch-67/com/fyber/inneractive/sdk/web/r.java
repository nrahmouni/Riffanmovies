package com.fyber.inneractive.sdk.web;

import android.content.Context;
import android.content.IntentFilter;
import com.fyber.inneractive.sdk.util.AbstractC0022o;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f271a;

    public r(I i) {
        this.f271a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        I i = this.f271a;
        if (i.V == null) {
            try {
                IAlog.a("%sregistering orientation broadcast receiver", new Object[]{IAlog.a(i)});
                this.f271a.V = new E(this.f271a);
                if (AbstractC0022o.a(this.f271a.b) != null) {
                    I i2 = this.f271a;
                    E e = i2.V;
                    Context contextA = AbstractC0022o.a(i2.b);
                    I i3 = e.c;
                    i3.getClass();
                    IAlog.a("%sregister screen broadcast receiver", new Object[]{IAlog.a(i3)});
                    e.f245a = contextA;
                    contextA.registerReceiver(e, new IntentFilter("android.intent.action.CONFIGURATION_CHANGED"));
                }
            } catch (Exception e2) {
                I i4 = this.f271a;
                i4.getClass();
                IAlog.f("%sfailed registering orientation broadcast recevier", new Object[]{IAlog.a(i4)});
                if (IAlog.a >= 3) {
                    e2.printStackTrace();
                }
            }
        }
    }
}
