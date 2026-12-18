package com.ironsource;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface g9 {
    public static final c a = c.a;

    public static final class a implements g9 {
        private final te b;
        private final cv c;
        private final AtomicBoolean d;

        /* JADX INFO: renamed from: com.ironsource.g9$a$a, reason: collision with other inner class name */
        public static final class C0011a implements cv.a {
            public final /* synthetic */ d a;
            public final /* synthetic */ a b;

            public C0011a(d dVar, a aVar) {
                this.a = dVar;
                this.b = aVar;
            }

            public void a() {
                this.a.a(new xe.a(new ue.a(this.b.b.b())));
                this.b.d.set(false);
            }
        }

        public a(te teVar, cv cvVar) {
            wh.p.g(teVar, "config");
            wh.p.g(cvVar, "timer");
            this.b = teVar;
            this.c = cvVar;
            this.d = new AtomicBoolean(false);
        }

        @Override // com.ironsource.g9
        public synchronized void a() {
            this.c.cancel();
            this.d.set(false);
        }

        @Override // com.ironsource.g9
        public synchronized void a(d dVar) {
            wh.p.g(dVar, "callback");
            if (this.d.compareAndSet(false, true)) {
                this.c.a(new C0011a(dVar, this));
            }
        }
    }

    public static final class b implements g9 {
        public static final b b = new b();

        private b() {
        }

        @Override // com.ironsource.g9
        public void a() {
        }

        @Override // com.ironsource.g9
        public void a(d dVar) {
            wh.p.g(dVar, "callback");
        }
    }

    public static final class c {
        public static final /* synthetic */ c a = new c();

        private c() {
        }

        public final g9 a() {
            return b.b;
        }

        public final g9 a(ve veVar) {
            wh.p.g(veVar, "featureFlag");
            if (!veVar.c()) {
                return b.b;
            }
            se seVar = new se(veVar);
            cv.b bVar = new cv.b();
            bVar.b(seVar.a());
            bVar.a(seVar.a());
            return new a(seVar, new cv.d().a(bVar));
        }
    }

    public interface d {
        void a(xe xeVar);
    }

    static g9 a(ve veVar) {
        return a.a(veVar);
    }

    void a();

    void a(d dVar);
}
