package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface cv {

    public interface a {
        void a();
    }

    public static final class b {
        private long a;
        private long b;

        public final long a() {
            return this.b;
        }

        public final void a(long j) {
            this.b = j;
        }

        public final long b() {
            return this.a;
        }

        public final void b(long j) {
            this.a = j;
        }
    }

    public interface c {
        cv a(b bVar);
    }

    public static final class d implements c {
        @Override // com.ironsource.cv.c
        public cv a(b bVar) {
            wh.p.g(bVar, "timerConfig");
            return new e(new ev(bVar.b()));
        }
    }

    public static final class e implements cv {
        private final ev a;

        public static final class a implements ev.a {
            public final /* synthetic */ a a;

            public a(a aVar) {
                this.a = aVar;
            }

            public void a() {
                this.a.a();
            }
        }

        public e(ev evVar) {
            wh.p.g(evVar, "timer");
            this.a = evVar;
        }

        @Override // com.ironsource.cv
        public void a(a aVar) {
            wh.p.g(aVar, "callback");
            this.a.a(new a(aVar));
        }

        @Override // com.ironsource.cv
        public void cancel() {
            this.a.e();
        }
    }

    void a(a aVar);

    void cancel();
}
