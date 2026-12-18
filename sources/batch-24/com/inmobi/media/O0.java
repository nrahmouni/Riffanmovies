package com.inmobi.media;

import android.os.Handler;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class O0 {
    public final /* synthetic */ Q0 a;
    public final /* synthetic */ WeakReference b;

    public static final void b(Q0 q0, WeakReference weakReference) {
        wh.p.g(q0, "this$0");
        wh.p.g(weakReference, "$listenerWeakReference");
        f5 f5Var = q0.j;
        if (f5Var != null) {
            String strE = Q0.e();
            wh.p.f(strE, "<get-TAG>(...)");
            ((g5) f5Var).a(strE, "callback- onAdDisplayed");
        }
        q0.b((E0) weakReference.get());
    }

    public final void a() {
        f5 f5Var = this.a.j;
        if (f5Var != null) {
            String strE = Q0.e();
            StringBuilder sbA = j6.a(strE, "<get-TAG>(...)", "Ad interaction for placement id: ");
            sbA.append(this.a.I());
            ((g5) f5Var).a(strE, sbA.toString());
        }
        if (this.a.Z()) {
            f5 f5Var2 = this.a.j;
            if (f5Var2 != null) {
                String strE2 = Q0.e();
                wh.p.f(strE2, "<get-TAG>(...)");
                ((g5) f5Var2).b(strE2, "ad unit is destroyed");
                return;
            }
            return;
        }
        E0 e0 = (E0) this.b.get();
        if (e0 != null) {
            f5 f5Var3 = this.a.j;
            if (f5Var3 != null) {
                String strE3 = Q0.e();
                wh.p.f(strE3, "<get-TAG>(...)");
                ((g5) f5Var3).a(strE3, "callback - onAdInteraction");
            }
            e0.a(new HashMap());
            return;
        }
        f5 f5Var4 = this.a.j;
        if (f5Var4 != null) {
            String strE4 = Q0.e();
            wh.p.f(strE4, "<get-TAG>(...)");
            ((g5) f5Var4).b(strE4, "Listener was garbage collected.Unable to give callback");
        }
    }

    public O0(Q0 q0, WeakReference weakReference) {
        this.a = q0;
        this.b = weakReference;
    }

    public final void c() {
        f5 f5Var = this.a.j;
        if (f5Var != null) {
            String strE = Q0.e();
            wh.p.f(strE, "<get-TAG>(...)");
            ((g5) f5Var).a(strE, "onAdDisplayFailed native interaction callback");
        }
        if (this.a.Z()) {
            f5 f5Var2 = this.a.j;
            if (f5Var2 != null) {
                String strE2 = Q0.e();
                wh.p.f(strE2, "<get-TAG>(...)");
                ((g5) f5Var2).b(strE2, "callback onAdDisplayFailed failed. already destroyed.");
                return;
            }
            return;
        }
        E0 e0 = (E0) this.b.get();
        if (e0 != null) {
            f5 f5Var3 = this.a.j;
            if (f5Var3 != null) {
                String strE3 = Q0.e();
                wh.p.f(strE3, "<get-TAG>(...)");
                ((g5) f5Var3).a(strE3, "callback - onAdShowFailed");
            }
            this.a.a(e0, (short) 91);
            return;
        }
        f5 f5Var4 = this.a.j;
        if (f5Var4 != null) {
            String strE4 = Q0.e();
            wh.p.f(strE4, "<get-TAG>(...)");
            ((g5) f5Var4).b(strE4, "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void d() {
        f5 f5Var = this.a.j;
        if (f5Var != null) {
            String strE = Q0.e();
            wh.p.f(strE, "<get-TAG>(...)");
            ((g5) f5Var).c(strE, "onAdDisplay ");
        }
        this.a.b((byte) 4);
        if (!this.a.Z()) {
            Handler handlerD = this.a.D();
            if (handlerD != null) {
                handlerD.post(new z6.r1(this.a, this.b));
                return;
            }
            return;
        }
        f5 f5Var2 = this.a.j;
        if (f5Var2 != null) {
            String strE2 = Q0.e();
            wh.p.f(strE2, "<get-TAG>(...)");
            ((g5) f5Var2).b(strE2, "onAdDisplay callback failed. adunit destroyed.");
        }
    }

    public final void e() {
        f5 f5Var = this.a.j;
        if (f5Var != null) {
            String strE = Q0.e();
            wh.p.f(strE, "<get-TAG>(...)");
            ((g5) f5Var).c(strE, "onAdFullScreenWillDisplay");
        }
        if (this.a.Z()) {
            f5 f5Var2 = this.a.j;
            if (f5Var2 != null) {
                String strE2 = Q0.e();
                wh.p.f(strE2, "<get-TAG>(...)");
                ((g5) f5Var2).a(strE2, "onAdFullScreenWillDisplay callback failed. adunit destroyed");
                return;
            }
            return;
        }
        E0 e0 = (E0) this.b.get();
        if (e0 != null) {
            f5 f5Var3 = this.a.j;
            if (f5Var3 != null) {
                String strE3 = Q0.e();
                wh.p.f(strE3, "<get-TAG>(...)");
                ((g5) f5Var3).a(strE3, "callback - onAdScreenWillDisplay");
            }
            e0.e();
            return;
        }
        f5 f5Var4 = this.a.j;
        if (f5Var4 != null) {
            String strE4 = Q0.e();
            wh.p.f(strE4, "<get-TAG>(...)");
            ((g5) f5Var4).b(strE4, "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void f() {
        f5 f5Var = this.a.j;
        if (f5Var != null) {
            String strE = Q0.e();
            StringBuilder sbA = j6.a(strE, "<get-TAG>(...)", "Successfully impressed ad for placement id: ");
            sbA.append(this.a.I());
            ((g5) f5Var).a(strE, sbA.toString());
        }
        if (this.a.Z()) {
            f5 f5Var2 = this.a.j;
            if (f5Var2 != null) {
                String strE2 = Q0.e();
                wh.p.f(strE2, "<get-TAG>(...)");
                ((g5) f5Var2).b(strE2, "ad unit is destroyed");
                return;
            }
            return;
        }
        E0 e0 = (E0) this.b.get();
        if (e0 != null) {
            f5 f5Var3 = this.a.j;
            if (f5Var3 != null) {
                String strE3 = Q0.e();
                wh.p.f(strE3, "<get-TAG>(...)");
                ((g5) f5Var3).a(strE3, "callback - onAdImpressed");
            }
            e0.c();
            return;
        }
        f5 f5Var4 = this.a.j;
        if (f5Var4 != null) {
            String strE4 = Q0.e();
            wh.p.f(strE4, "<get-TAG>(...)");
            ((g5) f5Var4).b(strE4, "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void g() {
        f5 f5Var = this.a.j;
        if (f5Var != null) {
            String strE = Q0.e();
            wh.p.f(strE, "<get-TAG>(...)");
            ((g5) f5Var).a(strE, "onUserLeftApplication");
        }
        if (this.a.Z()) {
            return;
        }
        E0 e0 = (E0) this.b.get();
        if (e0 != null) {
            e0.h();
            return;
        }
        f5 f5Var2 = this.a.j;
        if (f5Var2 != null) {
            ((g5) f5Var2).b("InMobi", "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void h() {
        f5 f5Var = this.a.j;
        if (f5Var != null) {
            String strE = Q0.e();
            wh.p.f(strE, "<get-TAG>(...)");
            ((g5) f5Var).a(strE, "onUserSkippedMedia");
        }
        if (this.a.Z()) {
            return;
        }
        E0 e0 = (E0) this.b.get();
        if (e0 != null) {
            e0.i();
            return;
        }
        f5 f5Var2 = this.a.j;
        if (f5Var2 != null) {
            ((g5) f5Var2).b("InMobi", "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void b() {
        f5 f5Var = this.a.j;
        if (f5Var != null) {
            String strE = Q0.e();
            wh.p.f(strE, "<get-TAG>(...)");
            ((g5) f5Var).a(strE, "onAdDismissed");
        }
        if (this.a.Z()) {
            return;
        }
        f5 f5Var2 = this.a.j;
        if (f5Var2 != null) {
            ((g5) f5Var2).a("InMobi", "Ad dismissed for placement id: " + this.a.I());
        }
        Handler handlerD = this.a.D();
        if (handlerD != null) {
            handlerD.post(new z6.q1(this.a, this.b));
        }
    }

    public static final void a(Q0 q0, WeakReference weakReference) {
        wh.p.g(q0, "this$0");
        wh.p.g(weakReference, "$listenerWeakReference");
        q0.a((E0) weakReference.get());
    }
}
