package com.ironsource;

import android.os.Handler;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class yt implements jp {
    private final Handler a;
    private final long b;
    private long c;
    private long d;
    private long e;
    private final b f;

    public static final class a {
        private final long a;
        private final long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public static /* synthetic */ a a(a aVar, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = aVar.a;
            }
            if ((i & 2) != 0) {
                j2 = aVar.b;
            }
            return aVar.a(j, j2);
        }

        public final long a() {
            return this.a;
        }

        public final a a(long j, long j2) {
            return new a(j, j2);
        }

        public final long b() {
            return this.b;
        }

        public final long c() {
            return this.a;
        }

        public final long d() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b;
        }

        public int hashCode() {
            return (Long.hashCode(this.a) * 31) + Long.hashCode(this.b);
        }

        public String toString() {
            return "Status(remainingTime=" + this.a + ", timePassed=" + this.b + ')';
        }
    }

    public static final class b extends lr {
        public final /* synthetic */ Runnable a;

        public b(Runnable runnable) {
            this.a = runnable;
        }

        public void a() {
            this.a.run();
        }
    }

    public yt(Handler handler, Runnable runnable, long j) {
        wh.p.g(handler, "handler");
        wh.p.g(runnable, "task");
        this.a = handler;
        this.b = j;
        this.f = new b(runnable);
        this.e = c();
        a();
    }

    private final long c() {
        return System.currentTimeMillis();
    }

    private final long d() {
        return this.b - this.c;
    }

    public a a() {
        if (e()) {
            this.d = c();
            this.e = 0L;
            this.a.postDelayed(this.f, d());
        }
        return new a(d(), this.c);
    }

    public a b() {
        if (!e()) {
            long jC = c();
            this.e = jC;
            this.c += jC - this.d;
            this.a.removeCallbacks(this.f);
        }
        return new a(d(), this.c);
    }

    public final boolean e() {
        return this.e > 0;
    }
}
