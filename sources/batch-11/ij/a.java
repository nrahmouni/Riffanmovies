package ij;

import ej.c;
import ej.e;
import ej.j;
import ej.k;
import ej.l;

/* JADX INFO: compiled from: IRenderer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface a {

    /* JADX INFO: renamed from: ij.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IRenderer.java */
    public interface InterfaceC0009a {
        void a(c cVar);
    }

    /* JADX INFO: compiled from: IRenderer.java */
    public static class b {
        public boolean a;
        public int c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f65e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f66f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l;
        public long m;
        public long n;
        public long o;
        public boolean p;
        public long q;
        public long r;
        public long s;
        public boolean u;
        public e b = new e();
        public k t = new fj.e(4);

        public int a(int i, int i2) {
            if (i == 1) {
                int i3 = this.f66f + i2;
                this.f66f = i3;
                return i3;
            }
            if (i == 4) {
                int i5 = this.i + i2;
                this.i = i5;
                return i5;
            }
            if (i == 5) {
                int i6 = this.h + i2;
                this.h = i6;
                return i6;
            }
            if (i == 6) {
                int i7 = this.g + i2;
                this.g = i7;
                return i7;
            }
            if (i != 7) {
                return 0;
            }
            int i8 = this.j + i2;
            this.j = i8;
            return i8;
        }

        public int b(int i) {
            int i2 = this.k + i;
            this.k = i2;
            return i2;
        }

        public void c(c cVar) {
            if (this.u) {
                return;
            }
            this.t.a(cVar);
        }

        public void d() {
            this.l = this.k;
            this.k = 0;
            this.j = 0;
            this.i = 0;
            this.h = 0;
            this.g = 0;
            this.f66f = 0;
            this.m = 0L;
            this.o = 0L;
            this.n = 0L;
            this.q = 0L;
            this.p = false;
            synchronized (this) {
                this.t.clear();
            }
        }

        public void e(b bVar) {
            if (bVar == null) {
                return;
            }
            this.l = bVar.l;
            this.f66f = bVar.f66f;
            this.g = bVar.g;
            this.h = bVar.h;
            this.i = bVar.i;
            this.j = bVar.j;
            this.k = bVar.k;
            this.m = bVar.m;
            this.n = bVar.n;
            this.o = bVar.o;
            this.p = bVar.p;
            this.q = bVar.q;
            this.r = bVar.r;
            this.s = bVar.s;
        }
    }

    void a(InterfaceC0009a interfaceC0009a);

    void b(boolean z);

    void c(j jVar);

    void clear();

    void d(boolean z);

    void e();

    void f(l lVar, k kVar, long j, b bVar);

    void release();
}
