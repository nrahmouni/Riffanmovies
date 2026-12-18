package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class u3 extends kp {
    public static final a f = new a(null);
    private static final String g = "AppLifecycleTrigger";
    private final com.ironsource.lifecycle.b d;
    private final qk e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public static final class b implements qk {
        public b() {
        }

        @Override // com.ironsource.qk
        public void a() {
            u3.this.a(false);
        }

        @Override // com.ironsource.qk
        public void b() {
        }

        @Override // com.ironsource.qk
        public void c() {
        }

        @Override // com.ironsource.qk
        public void d() {
            u3.this.a(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(com.ironsource.lifecycle.b bVar) {
        super(false, 1, null);
        wh.p.g(bVar, "lifeCycleObserver");
        this.d = bVar;
        b bVar2 = new b();
        this.e = bVar2;
        bVar.a(bVar2);
        a(bVar.e());
    }

    @Override // com.ironsource.kp
    public String b() {
        return g;
    }

    public final void e() {
        this.d.b(this.e);
    }
}
