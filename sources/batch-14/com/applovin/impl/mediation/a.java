package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.a7;
import com.applovin.impl.t2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a extends com.applovin.impl.b {
    private final com.applovin.impl.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f88b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f89c;
    private InterfaceC0007a d;
    private t2 e;
    private String f;

    /* JADX INFO: renamed from: com.applovin.impl.mediation.a$a, reason: collision with other inner class name */
    public interface InterfaceC0007a {
        void a(t2 t2Var);
    }

    public void a(t2 t2Var, InterfaceC0007a interfaceC0007a) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f88b.a("AdActivityObserver", "Starting for ad " + t2Var.getAdUnitId() + "...");
        }
        a();
        this.d = interfaceC0007a;
        this.e = t2Var;
        this.a.a(this);
    }

    public a(com.applovin.impl.sdk.k kVar) {
        this.f88b = kVar.O();
        this.a = kVar.e();
        this.f89c = a7.a(com.applovin.impl.sdk.k.o(), "AdActivityObserver", kVar);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity.getClass().getName().equals(this.f89c) && this.e.p0()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f88b.a("AdActivityObserver", "App relaunched via launcher without an ad hidden callback, manually invoking ad hidden");
            }
            if (this.d != null) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f88b.a("AdActivityObserver", "Invoking callback...");
                }
                this.d.a(this.e);
            }
            a();
            return;
        }
        if (this.f == null) {
            this.f = activity.getClass().getName();
            if (com.applovin.impl.sdk.o.a()) {
                this.f88b.a("AdActivityObserver", "Started tracking ad Activity: " + this.f);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity.getClass().getName().equals(this.f)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f88b.a("AdActivityObserver", "Ad Activity destroyed: " + this.f);
            }
            if (this.d != null) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f88b.a("AdActivityObserver", "Invoking callback...");
                }
                this.d.a(this.e);
            }
            a();
        }
    }

    public void a() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f88b.a("AdActivityObserver", "Cancelling...");
        }
        this.a.b(this);
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
