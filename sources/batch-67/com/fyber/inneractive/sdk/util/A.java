package com.fyber.inneractive.sdk.util;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f216a = new CopyOnWriteArrayList();
    public boolean b;
    public Context c;
    public C0030x d;

    public static void a(A a2, Context context, Intent intent) {
        boolean zIsKeyguardLocked;
        synchronized (a2) {
            try {
                zIsKeyguardLocked = ((KeyguardManager) context.getSystemService("keyguard")).isKeyguardLocked();
            } catch (Exception unused) {
                IAlog.a("%sFailed to get lock screen status", new Object[]{IAlog.a(a2)});
                zIsKeyguardLocked = false;
            }
            if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                a2.b = true;
            } else if (("android.intent.action.SCREEN_ON".equals(intent.getAction()) && !zIsKeyguardLocked) || "android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                a2.b = false;
            }
            IAlog.a("%sNew screen state is locked: %s. number of listeners: %d", new Object[]{IAlog.a(a2), Boolean.valueOf(a2.b), Integer.valueOf(a2.f216a.size())});
            for (InterfaceC0032z interfaceC0032z : a2.f216a) {
                boolean z = a2.b;
                com.fyber.inneractive.sdk.renderers.k kVar = (com.fyber.inneractive.sdk.renderers.k) interfaceC0032z;
                kVar.getClass();
                IAlog.a("%sgot onLockScreenStateChanged with: %s", new Object[]{IAlog.a(kVar), Boolean.valueOf(z)});
                if (z) {
                    kVar.c(false);
                    com.fyber.inneractive.sdk.renderers.d dVar = kVar.y;
                    if (dVar != null && dVar.g) {
                        dVar.g = false;
                        r.b.removeCallbacks(dVar.j);
                    }
                } else {
                    kVar.K();
                    com.fyber.inneractive.sdk.renderers.d dVar2 = kVar.y;
                    if (dVar2 != null && !dVar2.h && !dVar2.g && dVar2.f != 0) {
                        dVar2.f = 0L;
                        dVar2.g = true;
                        dVar2.a();
                    }
                }
            }
        }
    }
}
