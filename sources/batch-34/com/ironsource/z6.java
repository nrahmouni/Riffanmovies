package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class z6 {
    private final m2 a;
    private final g2 b;
    private final e6 c;
    private final ih.h d;
    private final ih.h e;
    private final boolean f;
    private final boolean g;
    private final boolean h;

    public static final class a extends Lambda implements vh.a<am> {
        public a() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(z6 z6Var) {
            wh.p.g(z6Var, "this$0");
            z6Var.c.e();
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final am invoke() {
            return new am(new i30(z6.this), com.ironsource.lifecycle.b.d(), new dv());
        }
    }

    public static final class b extends Lambda implements vh.a<am> {
        public b() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(z6 z6Var) {
            wh.p.g(z6Var, "this$0");
            z6Var.c.f();
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final am invoke() {
            return new am(new j30(z6.this), com.ironsource.lifecycle.b.d(), new dv());
        }
    }

    public z6(m2 m2Var, g2 g2Var, e6 e6Var) {
        wh.p.g(m2Var, "loadingData");
        wh.p.g(g2Var, "interactionData");
        wh.p.g(e6Var, "mListener");
        this.a = m2Var;
        this.b = g2Var;
        this.c = e6Var;
        this.d = kotlin.b.b(new a());
        this.e = kotlin.b.b(new b());
        this.f = m2Var.b() > 0;
        this.g = g2Var.b() > 0;
        this.h = m2Var.a() == m2.a.MANUAL_WITH_LOAD_ON_SHOW;
    }

    private final void a(long j) {
        if (this.h && this.f) {
            c().a(j);
        }
    }

    private final void b(long j) {
        if (this.h && this.g) {
            d().a(j);
        }
    }

    private final am c() {
        return (am) this.d.getValue();
    }

    private final am d() {
        return (am) this.e.getValue();
    }

    private final void f() {
        if (this.h) {
            c().b();
        }
    }

    private final void g() {
        if (this.h) {
            d().b();
        }
    }

    public final void a() {
        IronLog.INTERNAL.verbose();
        f();
    }

    public final void b() {
        IronLog.INTERNAL.verbose();
        g();
    }

    public final void e() {
        IronLog.INTERNAL.verbose();
        b(this.b.b());
    }

    public final void h() {
        if (!this.f) {
            IronLog.INTERNAL.verbose("banner reload interval is disabled");
        } else {
            IronLog.INTERNAL.verbose();
            a(this.a.b());
        }
    }
}
