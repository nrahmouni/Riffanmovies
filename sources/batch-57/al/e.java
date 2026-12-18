package al;

/* JADX INFO: compiled from: Timeout.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class e {
    public static final vk.c e = vk.b.a(e.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f25a;
    public long b;
    public volatile long c = System.currentTimeMillis();
    public a d;

    /* JADX INFO: compiled from: Timeout.java */
    public static class a {
        public e c;
        public long d;
        public long e = 0L;
        public boolean f = false;
        public a b = this;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f26a = this;

        public void e() {
        }

        public void f() {
        }

        public void d() {
            e eVar = this.c;
            if (eVar != null) {
                synchronized (eVar.f25a) {
                    h();
                    this.e = 0L;
                }
            }
        }

        public final void g(a aVar) {
            a aVar2 = this.f26a;
            aVar2.b = aVar;
            this.f26a = aVar;
            aVar.f26a = aVar2;
            this.f26a.b = this;
        }

        public final void h() {
            a aVar = this.f26a;
            aVar.b = this.b;
            this.b.f26a = aVar;
            this.b = this;
            this.f26a = this;
            this.f = false;
        }
    }

    public e() {
        a aVar = new a();
        this.d = aVar;
        this.f25a = new Object();
        aVar.c = this;
    }

    public void b() {
        synchronized (this.f25a) {
            a aVar = this.d;
            aVar.b = aVar;
            aVar.f26a = aVar;
        }
    }

    public a c() {
        synchronized (this.f25a) {
            long j = this.c - this.b;
            a aVar = this.d;
            a aVar2 = aVar.f26a;
            if (aVar2 == aVar) {
                return null;
            }
            if (aVar2.e > j) {
                return null;
            }
            aVar2.h();
            aVar2.f = true;
            return aVar2;
        }
    }

    public long d() {
        return this.b;
    }

    public long e() {
        return this.c;
    }

    public long f() {
        synchronized (this.f25a) {
            a aVar = this.d;
            a aVar2 = aVar.f26a;
            if (aVar2 == aVar) {
                return -1L;
            }
            long j = (this.b + aVar2.e) - this.c;
            if (j < 0) {
                j = 0;
            }
            return j;
        }
    }

    public void g(a aVar) {
        h(aVar, 0L);
    }

    public void h(a aVar, long j) {
        synchronized (this.f25a) {
            if (aVar.e != 0) {
                aVar.h();
                aVar.e = 0L;
            }
            aVar.c = this;
            aVar.f = false;
            aVar.d = j;
            aVar.e = this.c + j;
            a aVar2 = this.d.b;
            while (aVar2 != this.d && aVar2.e > aVar.e) {
                aVar2 = aVar2.b;
            }
            aVar2.g(aVar);
        }
    }

    public void i(long j) {
        this.b = j;
    }

    public void k(long j) {
        this.c = j;
    }

    public void l() {
        a aVar;
        long j = this.c - this.b;
        while (true) {
            try {
                synchronized (this.f25a) {
                    try {
                        a aVar2 = this.d;
                        aVar = aVar2.f26a;
                        if (aVar != aVar2 && aVar.e <= j) {
                            aVar.h();
                            aVar.f = true;
                            aVar.e();
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                aVar.f();
            } catch (Throwable th2) {
                e.c("EXCEPTION ", th2);
            }
        }
    }

    public void m(long j) {
        this.c = j;
        l();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        for (a aVar = this.d.f26a; aVar != this.d; aVar = aVar.f26a) {
            stringBuffer.append("-->");
            stringBuffer.append(aVar);
        }
        return stringBuffer.toString();
    }

    public long j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.c = jCurrentTimeMillis;
        return jCurrentTimeMillis;
    }

    public e(Object obj) {
        a aVar = new a();
        this.d = aVar;
        this.f25a = obj;
        aVar.c = this;
    }
}
