package com.applovin.impl.sdk;

import com.applovin.impl.l4;
import com.applovin.impl.o1;
import com.applovin.impl.t6;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class b {
    private final k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakReference f194c;
    private t6 d;

    public static b a(o1 o1Var, a.InterfaceC0009a interfaceC0009a, k kVar) {
        b bVar = new b(o1Var, interfaceC0009a, kVar);
        bVar.a(o1Var.getTimeToLiveMillis());
        return bVar;
    }

    public o1 b() {
        return (o1) this.f193b.get();
    }

    private b(o1 o1Var, a.InterfaceC0009a interfaceC0009a, k kVar) {
        this.f193b = new WeakReference(o1Var);
        this.f194c = new WeakReference(interfaceC0009a);
        this.a = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        d();
        this.a.f().a(this);
    }

    public void a(long j) {
        a();
        if (((Boolean) this.a.a(l4.X0)).booleanValue() || !this.a.m0().isApplicationPaused()) {
            this.d = t6.a(j, this.a, new a0(this));
        }
    }

    public void d() {
        a();
        o1 o1VarB = b();
        if (o1VarB == null) {
            return;
        }
        o1VarB.setExpired();
        a.InterfaceC0009a interfaceC0009a = (a.InterfaceC0009a) this.f194c.get();
        if (interfaceC0009a == null) {
            return;
        }
        interfaceC0009a.onAdExpired(o1VarB);
    }

    public void a() {
        t6 t6Var = this.d;
        if (t6Var != null) {
            t6Var.a();
            this.d = null;
        }
    }
}
